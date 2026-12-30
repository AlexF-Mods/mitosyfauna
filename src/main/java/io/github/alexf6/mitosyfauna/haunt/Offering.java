package io.github.alexf6.mitosyfauna.haunt;

import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.minecraft.world.phys.Vec3;

import java.util.List;

/**
 * Algo tirado cerca del jugador que el mito acepta: se lleva uno y, si tiene con qué, deja un regalo.
 *
 * @param inWater si hay que echarlo al agua
 * @param gift    tabla del regalo, o {@code null} si no deja nada
 */
record Offering(TagKey<Item> accepted, boolean inWater, ResourceKey<LootTable> gift) implements Ward {

    private static final double RANGE = 12.0;

    @Override
    public boolean protects(ServerLevel level, Player player) {
        return !offerings(level, player).isEmpty();
    }

    @Override
    public void accept(ServerLevel level, Player player) {
        List<ItemEntity> offerings = offerings(level, player);
        if (offerings.isEmpty()) {
            return;
        }
        ItemEntity offering = offerings.getFirst();
        Vec3 where = offering.position();
        ItemStack rest = offering.getItem().copy();
        rest.shrink(1);
        if (rest.isEmpty()) {
            offering.discard();
        } else {
            offering.setItem(rest);
        }
        if (gift == null) {
            return;
        }
        LootParams params = new LootParams.Builder(level)
                .withParameter(LootContextParams.ORIGIN, where)
                .create(LootContextParamSets.CHEST);
        for (ItemStack stack : level.getServer().reloadableRegistries().getLootTable(gift).getRandomItems(params)) {
            level.addFreshEntity(new ItemEntity(level, player.getX(), player.getY() + 0.5, player.getZ(), stack));
        }
    }

    private List<ItemEntity> offerings(ServerLevel level, Player player) {
        return level.getEntitiesOfClass(ItemEntity.class, player.getBoundingBox().inflate(RANGE),
                item -> (!inWater || item.isInWater()) && item.getItem().is(accepted));
    }
}
