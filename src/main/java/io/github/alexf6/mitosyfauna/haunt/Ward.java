package io.github.alexf6.mitosyfauna.haunt;

import io.github.alexf6.mitosyfauna.MitosYFaunaMod;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.TamableAnimal;
import net.minecraft.world.entity.animal.equine.AbstractHorse;
import net.minecraft.world.entity.animal.wolf.Wolf;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.AbstractCandleBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.minecraft.world.phys.Vec3;

import java.util.List;

/** Las protecciones de las leyendas. Todas buscan en un radio fijo y pequeño alrededor del jugador. */
interface Ward {

    TagKey<Item> OFFERINGS = TagKey.create(Registries.ITEM, MitosYFaunaMod.id("mohan_offerings"));
    TagKey<Item> HATS = TagKey.create(Registries.ITEM, MitosYFaunaMod.id("sombreron_hats"));
    ResourceKey<LootTable> MOHAN_GIFT = ResourceKey.create(Registries.LOOT_TABLE, MitosYFaunaMod.id("gameplay/mohan_gift"));

    TagKey<Item> SILBON_REPELLENTS = TagKey.create(Registries.ITEM, MitosYFaunaMod.id("silbon_repellents"));

    double OFFERING_RANGE = 12.0;
    double COMPANION_RANGE = 10.0;
    int CANDLE_RANGE = 5;
    int CANDLE_HEIGHT = 2;
    int SAPLING_RANGE = 6;
    int SAPLING_HEIGHT = 3;
    int SAPLINGS_NEEDED = 3;

    boolean protects(ServerLevel level, Player player);

    /** Qué pasa cuando el mito respeta la protección. */
    default void accept(ServerLevel level, Player player) {
    }

    /** Los pescadores le dejan tabaco y aguardiente en el agua; él responde con pescado. */
    Ward OFFERING = new Ward() {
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
            LootParams params = new LootParams.Builder(level)
                    .withParameter(LootContextParams.ORIGIN, where)
                    .create(LootContextParamSets.CHEST);
            for (ItemStack gift : level.getServer().reloadableRegistries().getLootTable(MOHAN_GIFT).getRandomItems(params)) {
                level.addFreshEntity(new ItemEntity(level, player.getX(), player.getY() + 0.5, player.getZ(), gift));
            }
        }

        private static List<ItemEntity> offerings(ServerLevel level, Player player) {
            return level.getEntitiesOfClass(ItemEntity.class, player.getBoundingBox().inflate(OFFERING_RANGE),
                    item -> item.isInWater() && item.getItem().is(OFFERINGS));
        }
    };

    /** La Patasola no se acerca a quien anda con animales de casa. */
    Ward TAMED_COMPANION = (level, player) -> !level.getEntitiesOfClass(LivingEntity.class,
            player.getBoundingBox().inflate(COMPANION_RANGE),
            animal -> animal instanceof TamableAnimal pet && pet.isTame()
                    || animal instanceof AbstractHorse horse && horse.isTamed()).isEmpty();

    /** A la Llorona la detienen las velas encendidas a las ánimas. */
    Ward LIT_CANDLE = (level, player) -> {
        BlockPos center = player.blockPosition();
        for (BlockPos pos : BlockPos.betweenClosed(
                center.offset(-CANDLE_RANGE, -CANDLE_HEIGHT, -CANDLE_RANGE),
                center.offset(CANDLE_RANGE, CANDLE_HEIGHT, CANDLE_RANGE))) {
            BlockState state = level.getBlockState(pos);
            if (state.getBlock() instanceof AbstractCandleBlock && state.getValue(AbstractCandleBlock.LIT)) {
                return true;
            }
        }
        return false;
    };

    /** «Si te alcanzo, te lo pongo»: a quien ya lleva sombrero, el Sombrerón no tiene qué ponerle. */
    Ward HAT = (level, player) -> player.getItemBySlot(EquipmentSlot.HEAD).is(HATS);

    /** La Madremonte perdona a quien siembra: tres retoños cerca del jugador. */
    Ward SAPLINGS = (level, player) -> {
        BlockPos center = player.blockPosition();
        int planted = 0;
        for (BlockPos pos : BlockPos.betweenClosed(
                center.offset(-SAPLING_RANGE, -SAPLING_HEIGHT, -SAPLING_RANGE),
                center.offset(SAPLING_RANGE, SAPLING_HEIGHT, SAPLING_RANGE))) {
            if (level.getBlockState(pos).is(BlockTags.SAPLINGS) && ++planted >= SAPLINGS_NEEDED) {
                return true;
            }
        }
        return false;
    };

    /** Los perros que lo mordieron y el ají con que lo castigaron: al Silbón lo espantan los dos. */
    Ward DOG_OR_CHILI = (level, player) -> player.getInventory().contains(SILBON_REPELLENTS)
            || !level.getEntitiesOfClass(Wolf.class, player.getBoundingBox().inflate(COMPANION_RANGE), Wolf::isTame).isEmpty();
}
