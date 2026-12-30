package io.github.alexf6.mitosyfauna.entity;

import io.github.alexf6.mitosyfauna.MitosYFaunaConfig;
import io.github.alexf6.mitosyfauna.haunt.Myth;
import io.github.alexf6.mitosyfauna.logic.HauntingPlan;
import io.github.alexf6.mitosyfauna.logic.HorrorAiLogic;
import io.github.alexf6.mitosyfauna.logic.HorrorAiLogic.Vec3d;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerBossEvent;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.BossEvent;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.SpawnGroupData;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.world.phys.AABB;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;

/**
 * Clase base compartida para los mitos y leyendas nocturnos del mod.
 * Centraliza la barra de jefe opcional por proximidad, la vida configurable en spawn,
 * los sonidos direccionales desorientadores, la voz y el respeto a la protección de su leyenda.
 */
public abstract class MythBossEntity extends Monster {

    private static final double BOSS_BAR_RANGE = 28.0;
    private static final double WARD_RANGE = 16.0;
    private static final int WARD_CHECK_TICKS = 20;
    /** Ticks que un mito golpeado ignora la protección de quien lo golpeó. */
    private static final int GRUDGE_TICKS = 400;

    private final ServerBossEvent bossEvent;
    private static final EntityDataAccessor<Boolean> DATA_SPECIAL =
            SynchedEntityData.defineId(MythBossEntity.class, EntityDataSerializers.BOOLEAN);

    private int horrorSoundCooldown = 40;
    /** Ticks desde que empezó el ataque especial; el cliente los cuenta por su lado. */
    private int specialTicks;
    private int specialLength;
    private UUID grudgeAgainst;
    private int grudgeSince;
    /** Llegó de noche por un acecho: se va al amanecer. Los de huevo o comando se quedan. */
    private boolean leavesAtDawn;

    protected MythBossEntity(
            EntityType<? extends Monster> entityType,
            Level level,
            BossEvent.BossBarColor barColor
    ) {
        super(entityType, level);
        this.bossEvent = new ServerBossEvent(this.getUUID(), this.getDisplayName(), barColor, BossEvent.BossBarOverlay.PROGRESS);
        this.bossEvent.setVisible(true);
        this.xpReward = 25;
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(DATA_SPECIAL, false);
    }

    @Override
    public void tick() {
        super.tick();
        this.specialTicks = isUsingSpecial() ? this.specialTicks + 1 : 0;
        if (!this.level().isClientSide() && this.specialTicks > this.specialLength) {
            stopSpecial();
        }
    }

    /** Empieza un ataque con animación propia, que dura {@code ticks} salvo que {@link #stopSpecial} lo corte. */
    protected final void startSpecial(int ticks) {
        this.specialTicks = 0;
        this.specialLength = ticks;
        this.entityData.set(DATA_SPECIAL, true);
    }

    protected final void stopSpecial() {
        this.specialTicks = 0;
        this.entityData.set(DATA_SPECIAL, false);
    }

    protected final boolean isUsingSpecial() {
        return this.entityData.get(DATA_SPECIAL);
    }

    protected final int specialTicks() {
        return specialTicks;
    }

    /** Avance del ataque especial para animarlo; 0 si no hay ninguno. */
    public float specialTicks(float partialTick) {
        return specialTicks == 0 ? 0.0F : specialTicks - 1 + partialTick;
    }

    /** De 0, erguido, a 1, tendido en el agua, para los mitos que nadan. Solo para dibujarlos. */
    public float swimAmount(float partialTick) {
        return 0.0F;
    }

    protected abstract double configuredMaxHealth();

    protected abstract Myth myth();

    /** Comportamiento común: perseguir, golpear, vagar en seco y defenderse. Las velocidades multiplican la suya. */
    protected final void registerHuntingGoals(double chaseSpeed, double strollSpeed) {
        this.goalSelector.addGoal(0, new FloatGoal(this));
        this.goalSelector.addGoal(2, new MeleeAttackGoal(this, chaseSpeed, true));
        this.goalSelector.addGoal(5, new WaterAvoidingRandomStrollGoal(this, strollSpeed));
        this.goalSelector.addGoal(6, new LookAtPlayerGoal(this, Player.class, 12.0F));
        this.goalSelector.addGoal(7, new RandomLookAroundGoal(this));

        this.targetSelector.addGoal(1, new HurtByTargetGoal(this));
        this.targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(
                this, Player.class, 10, true, false, this::canPreyOn));
    }

    /** Sale a buscar al jugador que venía acechando. */
    public void hunt(Player player) {
        this.leavesAtDawn = HauntingPlan.isNight(player.level().getOverworldClockTime());
        this.setTarget(player);
        this.playSound(myth().voice().special(), 1.6F, 1.0F);
    }

    /** Si puede elegir a ese jugador como presa: la protección de la leyenda vale hasta que él ataque. */
    protected boolean canPreyOn(LivingEntity candidate, ServerLevel level) {
        return candidate instanceof Player player && (holdsGrudge(player) || !myth().isWardedBy(level, player));
    }

    private boolean holdsGrudge(Player player) {
        return player.getUUID().equals(grudgeAgainst) && this.tickCount - grudgeSince < GRUDGE_TICKS;
    }

    /** Recuerda al jugador aparte: {@code getLastHurtByMob} lo olvida en cuanto muerde su perro. */
    @Override
    public boolean hurtServer(ServerLevel level, DamageSource source, float amount) {
        boolean hurt = super.hurtServer(level, source, amount);
        if (hurt && source.getEntity() instanceof Player player) {
            this.grudgeAgainst = player.getUUID();
            this.grudgeSince = this.tickCount;
        }
        return hurt;
    }

    private void respectWardsAndDawn(ServerLevel level) {
        if (this.leavesAtDawn && !HauntingPlan.isNight(level.getOverworldClockTime())) {
            depart(level);
            return;
        }
        Player player = this.getTarget() instanceof Player target ? target : level.getNearestPlayer(this, WARD_RANGE);
        if (player == null || player.isSpectator() || player.getAbilities().instabuild || this.distanceToSqr(player) > WARD_RANGE * WARD_RANGE
                || canPreyOn(player, level)) {
            return;
        }
        myth().acceptWard(level, player);
        depart(level);
    }

    /** Se desvanece sin morir ni soltar botín. */
    protected void depart(ServerLevel level) {
        level.sendParticles(ParticleTypes.LARGE_SMOKE, getX(), getY(0.5), getZ(), 30, 0.4, 0.8, 0.4, 0.02);
        level.playSound(null, getX(), getEyeY(), getZ(), myth().voice().leave(), SoundSource.HOSTILE, 1.6F, 1.0F);
        this.discard();
    }

    @Override
    protected void addAdditionalSaveData(ValueOutput output) {
        super.addAdditionalSaveData(output);
        output.putBoolean("LeavesAtDawn", leavesAtDawn);
    }

    @Override
    protected void readAdditionalSaveData(ValueInput input) {
        super.readAdditionalSaveData(input);
        this.leavesAtDawn = input.getBooleanOr("LeavesAtDawn", false);
    }

    @Override
    protected SoundEvent getAmbientSound() {
        return myth().voice().ambient();
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source) {
        return myth().voice().hurt();
    }

    @Override
    protected SoundEvent getDeathSound() {
        return myth().voice().death();
    }

    @Override
    public SpawnGroupData finalizeSpawn(
            ServerLevelAccessor level,
            DifficultyInstance difficulty,
            EntitySpawnReason spawnReason,
            SpawnGroupData spawnData
    ) {
        AttributeInstance maxHealth = this.getAttribute(Attributes.MAX_HEALTH);
        if (maxHealth != null) {
            double configured = configuredMaxHealth();
            maxHealth.setBaseValue(configured);
            this.setHealth((float) configured);
        }
        return super.finalizeSpawn(level, difficulty, spawnReason, spawnData);
    }

    @Override
    public void setCustomName(Component name) {
        super.setCustomName(name);
        this.bossEvent.setName(this.getDisplayName());
    }

    @Override
    protected void customServerAiStep(ServerLevel level) {
        super.customServerAiStep(level);
        updateBossBar(level);

        if (horrorSoundCooldown > 0) {
            horrorSoundCooldown--;
        }
        if (this.tickCount % WARD_CHECK_TICKS == 0) {
            respectWardsAndDawn(level);
        }
    }

    private void updateBossBar(ServerLevel level) {
        if (!MitosYFaunaConfig.get().enableMythBossBars() || !this.isAlive()) {
            this.bossEvent.setVisible(false);
            this.bossEvent.removeAllPlayers();
            return;
        }
        this.bossEvent.setVisible(true);
        this.bossEvent.setName(this.getDisplayName());
        this.bossEvent.setProgress(Math.max(0.0F, Math.min(1.0F, this.getHealth() / this.getMaxHealth())));

        AABB box = this.getBoundingBox().inflate(BOSS_BAR_RANGE);
        List<ServerPlayer> nearby = level.getEntitiesOfClass(ServerPlayer.class, box, Player::isAlive);
        Set<ServerPlayer> nearbySet = new HashSet<>(nearby);

        for (ServerPlayer tracked : List.copyOf(this.bossEvent.getPlayers())) {
            if (!nearbySet.contains(tracked)) {
                this.bossEvent.removePlayer(tracked);
            }
        }
        for (ServerPlayer player : nearby) {
            this.bossEvent.addPlayer(player);
        }
    }

    /**
     * Emite un sonido posicional desplazado detrás o a los flancos de la víctima para desorientarla.
     */
    protected void tryPlayDirectionalLure(
            ServerLevel level,
            Player target,
            SoundEvent sound,
            float volume,
            float pitch,
            int nextCooldownTicks
    ) {
        tryPlayDirectionalLure(level, target, sound, volume, pitch, nextCooldownTicks, MitosYFaunaConfig.get().directionalSoundRadius());
    }

    /** Igual, a un radio propio en vez del configurado. */
    protected void tryPlayDirectionalLure(
            ServerLevel level,
            Player target,
            SoundEvent sound,
            float volume,
            float pitch,
            int nextCooldownTicks,
            double radius
    ) {
        if (horrorSoundCooldown > 0 || !MitosYFaunaConfig.get().enableHorrorDirectionalSounds()) {
            return;
        }
        Vec3d lurePos = HorrorAiLogic.computeLureSoundPosition(
                new Vec3d(target.getX(), target.getY() + 0.6, target.getZ()),
                target.getYRot(),
                radius,
                this.random.nextDouble(),
                this.random.nextDouble(),
                (this.random.nextDouble() - 0.5) * 1.5
        );
        level.playSound(null, lurePos.x(), lurePos.y(), lurePos.z(), sound, SoundSource.HOSTILE, volume, pitch);
        horrorSoundCooldown = nextCooldownTicks;
    }

    @Override
    public void die(DamageSource damageSource) {
        super.die(damageSource);
        this.bossEvent.removeAllPlayers();
    }

    @Override
    public void remove(RemovalReason reason) {
        super.remove(reason);
        this.bossEvent.removeAllPlayers();
    }
}
