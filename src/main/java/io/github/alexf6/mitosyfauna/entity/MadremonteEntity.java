package io.github.alexf6.mitosyfauna.entity;

import io.github.alexf6.mitosyfauna.MitosYFaunaConfig;
import io.github.alexf6.mitosyfauna.haunt.Myth;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.BossEvent;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;

/**
 * La Madremonte: dueña del monte, viene por quien tala sin sembrar. Es lenta, pero sujeta con raíces a quien huye
 * y lo hace perder el rumbo.
 */
public class MadremonteEntity extends MythBossEntity {

    private static final double ROOT_RANGE_SQ = 14.0 * 14.0;
    private static final float ROOT_DAMAGE = 2.0F;
    private static final int ROOT_TICKS = 40;
    private static final int ROOT_COOLDOWN = 130;
    /** Lentitud VII: a partir de ese nivel la velocidad queda en cero. */
    private static final int HELD_IN_PLACE = 6;

    private static final double CONFUSE_RANGE_SQ = 18.0 * 18.0;
    private static final int CONFUSE_TICKS = 80;
    private static final int CONFUSE_COOLDOWN = 260;

    private int rootCooldown = 50;
    private int confuseCooldown = 120;

    public MadremonteEntity(EntityType<? extends Monster> entityType, Level level) {
        super(entityType, level, BossEvent.BossBarColor.GREEN);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Monster.createMonsterAttributes()
                .add(Attributes.MAX_HEALTH, 90.0)
                .add(Attributes.MOVEMENT_SPEED, 0.25)
                .add(Attributes.ATTACK_DAMAGE, 8.0)
                .add(Attributes.STEP_HEIGHT, 1.0)
                .add(Attributes.KNOCKBACK_RESISTANCE, 0.7)
                .add(Attributes.FOLLOW_RANGE, 28.0);
    }

    @Override
    protected double configuredMaxHealth() {
        return MitosYFaunaConfig.get().madremonteMaxHp();
    }

    @Override
    protected Myth myth() {
        return Myth.MADREMONTE;
    }

    @Override
    protected void registerGoals() {
        registerHuntingGoals(1.1, 0.8);
    }

    @Override
    protected void customServerAiStep(ServerLevel level) {
        super.customServerAiStep(level);
        if (rootCooldown > 0) {
            rootCooldown--;
        }
        if (confuseCooldown > 0) {
            confuseCooldown--;
        }
        if (!(this.getTarget() instanceof ServerPlayer player) || !player.isAlive()) {
            return;
        }
        double distSq = this.distanceToSqr(player);
        if (rootCooldown <= 0 && distSq <= ROOT_RANGE_SQ && player.onGround()) {
            holdWithRoots(level, player);
            rootCooldown = ROOT_COOLDOWN;
        } else if (confuseCooldown <= 0 && distSq <= CONFUSE_RANGE_SQ && this.hasLineOfSight(player)
                && MitosYFaunaConfig.get().enableMadremonteDisorientation()) {
            loseTheWay(level, player);
            confuseCooldown = CONFUSE_COOLDOWN;
        }
    }

    private void holdWithRoots(ServerLevel level, Player player) {
        player.hurtServer(level, this.damageSources().mobAttack(this), ROOT_DAMAGE);
        player.addEffect(new MobEffectInstance(MobEffects.SLOWNESS, ROOT_TICKS, HELD_IN_PLACE));
        level.sendParticles(new BlockParticleOption(ParticleTypes.BLOCK, Blocks.MANGROVE_ROOTS.defaultBlockState()),
                player.getX(), player.getY() + 0.3, player.getZ(), 45, 0.45, 0.3, 0.45, 0.05);
        level.playSound(null, player.getX(), player.getY(), player.getZ(), myth().voice().special(), getSoundSource(), 1.2F, 1.0F);
    }

    /** El monte se cierra y el jugador queda mirando hacia otro lado. */
    private void loseTheWay(ServerLevel level, ServerPlayer player) {
        player.forceSetRotation(120.0F + this.random.nextFloat() * 120.0F, true, 0.0F, true);
        player.addEffect(new MobEffectInstance(MobEffects.DARKNESS, CONFUSE_TICKS, 0));
        level.sendParticles(new BlockParticleOption(ParticleTypes.BLOCK, Blocks.JUNGLE_LEAVES.defaultBlockState()),
                player.getX(), player.getEyeY(), player.getZ(), 60, 1.2, 0.8, 1.2, 0.1);
        level.playSound(null, player.getX(), player.getY(), player.getZ(), myth().voice().ambient(), getSoundSource(), 1.4F, 0.8F);
    }
}
