package io.github.alexf6.mitosyfauna.entity;

import io.github.alexf6.mitosyfauna.MitosYFaunaConfig;
import io.github.alexf6.mitosyfauna.MitosYFaunaMod;
import io.github.alexf6.mitosyfauna.haunt.Myth;
import io.github.alexf6.mitosyfauna.logic.HauntingPlan;
import io.github.alexf6.mitosyfauna.logic.HorrorAiLogic;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.BossEvent;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;

/**
 * El Silbón: ánima de los llanos que carga los huesos de su padre. Su silbido engaña: suena al lado cuando está lejos
 * y lejos cuando ya llegó. Golpea con un fémur, y más fuerte a quien ya viene herido.
 */
public class SilbonEntity extends MythBossEntity {

    private static final Identifier WOUNDED_PREY = MitosYFaunaMod.id("wounded_prey");
    private static final int WHISTLE_TICKS = 170;
    private static final float WHISTLE_VOLUME = 2.2F;

    public SilbonEntity(EntityType<? extends Monster> entityType, Level level) {
        super(entityType, level, BossEvent.BossBarColor.WHITE);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Monster.createMonsterAttributes()
                .add(Attributes.MAX_HEALTH, 70.0)
                .add(Attributes.MOVEMENT_SPEED, 0.3)
                .add(Attributes.ATTACK_DAMAGE, 7.0)
                .add(Attributes.FOLLOW_RANGE, 32.0);
    }

    @Override
    protected double configuredMaxHealth() {
        return MitosYFaunaConfig.get().silbonMaxHp();
    }

    @Override
    protected Myth myth() {
        return Myth.SILBON;
    }

    @Override
    protected void registerGoals() {
        registerHuntingGoals(1.2, 0.9);
    }

    @Override
    protected void customServerAiStep(ServerLevel level) {
        super.customServerAiStep(level);
        if (this.getTarget() instanceof Player player && player.isAlive()) {
            tryPlayDirectionalLure(level, player, myth().voice().omen(), WHISTLE_VOLUME, 1.0F, WHISTLE_TICKS,
                    HauntingPlan.decoyDistance(this.distanceTo(player)));
        }
    }

    @Override
    public boolean doHurtTarget(ServerLevel level, Entity target) {
        AttributeInstance damage = this.getAttribute(Attributes.ATTACK_DAMAGE);
        if (damage != null && target instanceof LivingEntity prey) {
            damage.addOrUpdateTransientModifier(new AttributeModifier(WOUNDED_PREY,
                    HorrorAiLogic.woundedBonus(prey.getHealth(), prey.getMaxHealth()),
                    AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL));
        }
        boolean hit = super.doHurtTarget(level, target);
        if (hit) {
            this.playSound(myth().voice().special(), 1.0F, 0.9F + this.random.nextFloat() * 0.2F);
        }
        return hit;
    }
}
