package io.github.alexf6.mitosyfauna.haunt;

import io.github.alexf6.mitosyfauna.MitosYFaunaConfig;
import net.fabricmc.fabric.api.event.player.PlayerBlockBreakEvents;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.LeavesBlock;
import net.minecraft.world.level.block.state.BlockState;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/** Troncos que cada jugador le ha quitado al monte de la Madremonte. No se guardan: al salir del mundo se olvidan. */
final class ForestDebt {

    /** Alto máximo de tronco que se recorre buscando la copa. */
    private static final int MAX_TRUNK = 40;

    private static final Map<UUID, Integer> LOGS = new HashMap<>();

    private ForestDebt() {
    }

    static void init() {
        PlayerBlockBreakEvents.AFTER.register((level, player, pos, state, blockEntity) -> {
            if (player instanceof ServerPlayer feller && !feller.getAbilities().instabuild && state.is(BlockTags.LOGS)
                    && Myth.MADREMONTE.haunts(level.getBiome(pos)) && isLivingTree(level, pos)) {
                LOGS.merge(feller.getUUID(), 1, Integer::sum);
            }
        });
    }

    static boolean owes(ServerPlayer player) {
        int limit = MitosYFaunaConfig.get().logsToAngerMadremonte();
        return limit > 0 && LOGS.getOrDefault(player.getUUID(), 0) >= limit;
    }

    static void forgive(ServerPlayer player) {
        LOGS.remove(player.getUUID());
    }

    static void clear() {
        LOGS.clear();
    }

    /** Un árbol tiene hojas naturales en lo alto del tronco; la viga de una casa, no. */
    private static boolean isLivingTree(Level level, BlockPos felled) {
        BlockPos.MutableBlockPos top = felled.mutable();
        for (int i = 0; i < MAX_TRUNK && level.getBlockState(top.above()).is(BlockTags.LOGS); i++) {
            top.move(0, 1, 0);
        }
        for (BlockPos pos : BlockPos.betweenClosed(top.offset(-1, 0, -1), top.offset(1, 1, 1))) {
            BlockState state = level.getBlockState(pos);
            if (state.getBlock() instanceof LeavesBlock && !state.getValue(LeavesBlock.PERSISTENT)) {
                return true;
            }
        }
        return false;
    }
}
