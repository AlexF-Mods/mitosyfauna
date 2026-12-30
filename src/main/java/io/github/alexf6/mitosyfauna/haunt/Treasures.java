package io.github.alexf6.mitosyfauna.haunt;

import net.fabricmc.fabric.api.event.player.PlayerBlockBreakEvents;
import net.fabricmc.fabric.api.event.player.UseBlockCallback;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.RandomizableContainer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;

/** Abrir o romper por primera vez el tesoro de un mito lo despierta. Después de eso es un cofre cualquiera. */
final class Treasures {

    private Treasures() {
    }

    static void init() {
        UseBlockCallback.EVENT.register((player, level, hand, hit) -> {
            touch(level, player, hit.getBlockPos());
            return InteractionResult.PASS;
        });
        PlayerBlockBreakEvents.BEFORE.register((level, player, pos, state, blockEntity) -> {
            touch(level, player, pos);
            return true;
        });
    }

    private static void touch(Level level, Player player, BlockPos pos) {
        if (player instanceof ServerPlayer thief && level.getBlockEntity(pos) instanceof RandomizableContainer chest
                && chest.getLootTable() != null) {
            Myth.guarding(chest.getLootTable()).ifPresent(myth -> Hauntings.awaken(thief, myth));
        }
    }
}
