package io.github.alexf6.mitosyfauna.entity;

import io.github.alexf6.mitosyfauna.MitosYFaunaConfig;
import io.github.alexf6.mitosyfauna.haunt.Myth;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.BossEvent;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.pathfinder.PathType;
import net.minecraft.world.phys.Vec3;

/**
 * La Candileja: la abuela que malcrió a sus nietos y arde con ellos en una bola de fuego. Persigue a quien viaja de
 * noche, lo quema al tocarlo y rueda contra él. El agua la va apagando. Nunca incendia bloques.
 */
public class CandilejaEntity extends MythBossEntity {

    public static final int ROLL_TICKS = 20;

    private static final double ROLL_MIN_SQ = 3.5 * 3.5;
    private static final double ROLL_MAX_SQ = 13.0 * 13.0;
    private static final double ROLL_SPEED = 0.62;
    private static final int ROLL_COOLDOWN = 110;
    private static final float BURN_SECONDS = 4.0F;

    private int rollCooldown = 60;
    private Vec3 rollDirection = Vec3.ZERO;
    private boolean rollHit;

    public CandilejaEntity(EntityType<? extends Monster> entityType, Level level) {
        super(entityType, level, BossEvent.BossBarColor.YELLOW);
        this.setPathfindingMalus(PathType.WATER, -1.0F);
        this.setPathfindingMalus(PathType.FIRE, 0.0F);
        this.setPathfindingMalus(PathType.FIRE_IN_NEIGHBOR, 0.0F);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Monster.createMonsterAttributes()
                .add(Attributes.MAX_HEALTH, 60.0)
                .add(Attributes.MOVEMENT_SPEED, 0.32)
                .add(Attributes.ATTACK_DAMAGE, 6.0)
                .add(Attributes.STEP_HEIGHT, 1.0)
                .add(Attributes.FOLLOW_RANGE, 30.0);
    }

    @Override
    protected double configuredMaxHealth() {
        return MitosYFaunaConfig.get().candilejaMaxHp();
    }

    @Override
    protected Myth myth() {
        return Myth.CANDILEJA;
    }

    @Override
    protected void registerGoals() {
        registerHuntingGoals(1.1, 0.9);
    }

    @Override
    public boolean isSensitiveToWater() {
        return true;
    }

    @Override
    protected void customServerAiStep(ServerLevel level) {
        super.customServerAiStep(level);
        if (rollCooldown > 0) {
            rollCooldown--;
        }
        if (isUsingSpecial()) {
            keepRolling(level);
            return;
        }
        LivingEntity target = this.getTarget();
        if (target != null && target.isAlive() && rollCooldown <= 0 && this.onGround() && this.hasLineOfSight(target)) {
            double distSq = this.distanceToSqr(target);
            if (distSq >= ROLL_MIN_SQ && distSq <= ROLL_MAX_SQ) {
                startRolling(target);
            }
        }
    }

    /** Embiste en línea recta hacia donde estaba el objetivo: moverse de lado la esquiva. */
    private void startRolling(LivingEntity target) {
        this.rollDirection = target.position().subtract(this.position()).multiply(1, 0, 1).normalize();
        this.rollHit = false;
        this.rollCooldown = ROLL_COOLDOWN;
        startSpecial(ROLL_TICKS);
        this.playSound(myth().voice().special(), 1.4F, 1.0F);
    }

    private void keepRolling(ServerLevel level) {
        this.getNavigation().stop();
        this.setDeltaMovement(rollDirection.x * ROLL_SPEED, this.getDeltaMovement().y, rollDirection.z * ROLL_SPEED);
        this.needsSync = true;
        level.sendParticles(ParticleTypes.FLAME, getX(), getY() + 0.3, getZ(), 4, 0.3, 0.2, 0.3, 0.01);
        LivingEntity target = this.getTarget();
        if (!rollHit && target != null && this.getBoundingBox().inflate(0.4).intersects(target.getBoundingBox())) {
            rollHit = true;
            this.doHurtTarget(level, target);
        }
    }

    @Override
    public boolean doHurtTarget(ServerLevel level, Entity target) {
        boolean hit = super.doHurtTarget(level, target);
        if (hit) {
            target.igniteForSeconds(BURN_SECONDS);
        }
        return hit;
    }
}
