package io.github.alexf6.mitosyfauna.entity;

import io.github.alexf6.mitosyfauna.MitosYFaunaConfig;
import io.github.alexf6.mitosyfauna.haunt.Myth;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.tags.FluidTags;
import net.minecraft.tags.TagKey;
import net.minecraft.util.Mth;
import net.minecraft.world.BossEvent;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.pathfinder.PathType;
import net.minecraft.world.phys.Vec3;

/**
 * El Hombre Caimán: el pescador del Magdalena que tomó una pócima para espiar y no pudo volver a ser hombre. Nada
 * rápido; al morder a un jugador lo agarra, lo arrastra al agua más cercana y gira con él.
 */
public class HombreCaimanEntity extends MythBossEntity {

    public static final int GRAB_TICKS = 24;

    private static final int GRAB_COOLDOWN = 160;
    private static final int GRAB_BITE_TICKS = 11;
    private static final int GRAB_TURN_TICKS = 6;
    private static final float GRAB_DAMAGE = 2.0F;
    private static final float GRAB_TURN_DEGREES = 60.0F;
    private static final double GRAB_REACH_SQ = 3.5 * 3.5;
    private static final double DRAG_SPEED = 0.16;
    private static final int WATER_RANGE = 7;
    private static final int WATER_DEPTH = 3;
    private static final float SWIM_STEP = 0.1F;
    private static final double CHASE_SPEED = 1.15;
    /** Empuje vertical por tick al bucear. */
    private static final double DIVE_PUSH = 0.03;
    /** Bloques por debajo de él desde los que deja de flotar y se sumerge. */
    private static final double DIVE_DEPTH = 0.6;

    private int grabCooldown = 40;
    private ServerPlayer grabbed;
    private BlockPos lair;
    private float swimAmount;
    private float lastSwimAmount;

    public HombreCaimanEntity(EntityType<? extends Monster> entityType, Level level) {
        super(entityType, level, BossEvent.BossBarColor.GREEN);
        this.setPathfindingMalus(PathType.WATER, 0.0F);
        this.setPathfindingMalus(PathType.WATER_BORDER, 0.0F);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Monster.createMonsterAttributes()
                .add(Attributes.MAX_HEALTH, 85.0)
                .add(Attributes.MOVEMENT_SPEED, 0.27)
                .add(Attributes.WATER_MOVEMENT_EFFICIENCY, 1.0)
                .add(Attributes.ATTACK_DAMAGE, 8.0)
                .add(Attributes.ARMOR, 6.0)
                .add(Attributes.STEP_HEIGHT, 1.0)
                .add(Attributes.KNOCKBACK_RESISTANCE, 0.5)
                .add(Attributes.FOLLOW_RANGE, 28.0);
    }

    @Override
    protected double configuredMaxHealth() {
        return MitosYFaunaConfig.get().hombreCaimanMaxHp();
    }

    @Override
    protected Myth myth() {
        return Myth.HOMBRE_CAIMAN;
    }

    @Override
    protected void registerGoals() {
        registerHuntingGoals(CHASE_SPEED, 0.8);
    }

    @Override
    public boolean canBreatheUnderwater() {
        return true;
    }

    @Override
    public float swimAmount(float partialTick) {
        return Mth.lerp(partialTick, lastSwimAmount, swimAmount);
    }

    @Override
    public void tick() {
        super.tick();
        this.lastSwimAmount = this.swimAmount;
        this.swimAmount = Mth.approach(this.swimAmount, this.isInWater() ? 1.0F : 0.0F, SWIM_STEP);
    }

    @Override
    protected void customServerAiStep(ServerLevel level) {
        super.customServerAiStep(level);
        if (grabCooldown > 0) {
            grabCooldown--;
        }
        if (grabbed != null) {
            keepGrabbing(level);
        } else if (isDivingAfterPrey()) {
            dive(getTarget());
        }
    }

    /** Bajo el agua la ruta de tierra lo desvía: con la presa a la vista va derecho hacia ella. */
    private boolean isDivingAfterPrey() {
        LivingEntity prey = getTarget();
        return prey != null && this.isInWater() && prey.isUnderWater() && getSensing().hasLineOfSight(prey);
    }

    private void dive(LivingEntity prey) {
        this.getNavigation().stop();
        this.getMoveControl().setWantedPosition(prey.getX(), prey.getY(), prey.getZ(), CHASE_SPEED);
        // Si choca con un escalón del fondo, sube para pasarlo por encima.
        double push = this.horizontalCollision ? DIVE_PUSH : Mth.clamp(prey.getY() - this.getY(), -DIVE_PUSH, DIVE_PUSH);
        this.setDeltaMovement(this.getDeltaMovement().add(0.0, push, 0.0));
    }

    /** No flota mientras su presa esté más hondo: bucear no es una escapatoria. */
    @Override
    protected void jumpInLiquid(TagKey<Fluid> fluid) {
        if (this.horizontalCollision || !isDivingAfterPrey() || getTarget().getY() > this.getY() - DIVE_DEPTH) {
            super.jumpInLiquid(fluid);
        }
    }

    @Override
    public boolean doHurtTarget(ServerLevel level, Entity target) {
        boolean hit = super.doHurtTarget(level, target);
        if (hit && grabCooldown <= 0 && target instanceof ServerPlayer player && player.isAlive()
                && MitosYFaunaConfig.get().enableCaimanDeathRoll()) {
            this.grabbed = player;
            this.grabCooldown = GRAB_COOLDOWN;
            this.lair = nearestWater(level);
            startSpecial(GRAB_TICKS);
            this.playSound(myth().voice().special(), 1.3F, 1.0F);
        }
        return hit;
    }

    private BlockPos nearestWater(ServerLevel level) {
        for (BlockPos pos : BlockPos.withinBoxByManhattanDistance(this.blockPosition(), WATER_RANGE, WATER_DEPTH, WATER_RANGE)) {
            if (level.getFluidState(pos).is(FluidTags.WATER)) {
                return pos.immutable();
            }
        }
        return null;
    }

    /** Suelta si el jugador muere o se aleja, por ejemplo con una perla: el agarre nunca atrapa del todo. */
    private void keepGrabbing(ServerLevel level) {
        if (!isUsingSpecial() || !grabbed.isAlive() || grabbed.level() != level || this.distanceToSqr(grabbed) > GRAB_REACH_SQ) {
            this.grabbed = null;
            stopSpecial();
            return;
        }
        this.getNavigation().stop();
        if (lair != null) {
            Vec3 drag = Vec3.atCenterOf(lair).subtract(this.position()).multiply(1, 0, 1);
            if (drag.lengthSqr() > 1.0) {
                drag = drag.normalize().scale(DRAG_SPEED);
                this.setDeltaMovement(drag.x, this.getDeltaMovement().y, drag.z);
                this.needsSync = true;
            }
        }
        Vec3 pull = this.position().subtract(grabbed.position()).multiply(1, 0, 1);
        double gap = pull.length();
        Vec3 held = gap > 1.2 ? pull.scale(DRAG_SPEED * 1.4 / gap) : Vec3.ZERO;
        grabbed.setDeltaMovement(held.x, Math.min(0.0, grabbed.getDeltaMovement().y), held.z);
        grabbed.syncVelocity = true;
        grabbed.addEffect(new MobEffectInstance(MobEffects.SLOWNESS, 10, 4));

        int ticks = specialTicks();
        if (ticks % GRAB_TURN_TICKS == 0) {
            grabbed.forceSetRotation(GRAB_TURN_DEGREES, true, 0.0F, true);
            level.sendParticles(this.isInWater() ? ParticleTypes.SPLASH : ParticleTypes.POOF,
                    getX(), getY() + 0.5, getZ(), 14, 0.7, 0.3, 0.7, 0.05);
        }
        if (ticks % GRAB_BITE_TICKS == 0) {
            grabbed.hurtServer(level, this.damageSources().mobAttack(this), GRAB_DAMAGE);
        }
    }
}
