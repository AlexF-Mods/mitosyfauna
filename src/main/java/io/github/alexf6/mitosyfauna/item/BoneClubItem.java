package io.github.alexf6.mitosyfauna.item;

import io.github.alexf6.mitosyfauna.logic.HorrorAiLogic;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;

/** El fémur del Silbón: golpea más fuerte a quien ya está herido, como hacía su dueño. */
public class BoneClubItem extends FolkLoreItem {

    public BoneClubItem(Properties properties, String tooltipKey) {
        super(properties, tooltipKey);
    }

    @Override
    public float getAttackDamageBonus(Entity target, float damage, DamageSource source) {
        return target instanceof LivingEntity prey
                ? damage * (float) HorrorAiLogic.woundedBonus(prey.getHealth(), prey.getMaxHealth())
                : 0.0F;
    }
}
