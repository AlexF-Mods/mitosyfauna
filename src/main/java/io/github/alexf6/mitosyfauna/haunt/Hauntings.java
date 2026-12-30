package io.github.alexf6.mitosyfauna.haunt;

import io.github.alexf6.mitosyfauna.MitosYFaunaConfig;
import io.github.alexf6.mitosyfauna.entity.MythBossEntity;
import io.github.alexf6.mitosyfauna.logic.HauntingPlan;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.core.BlockPos;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.Difficulty;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.gamerules.GameRules;
import net.minecraft.world.level.levelgen.Heightmap;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/**
 * Reparte los acechos: como mucho uno por jugador, de noche, en la superficie y en un bioma con mito.
 * No se guardan: al salir del mundo el mito se queda con las ganas.
 */
public final class Hauntings {

    private static final int CHECK_TICKS = 600;
    private static final int TICKS_PER_MINUTE = 1200;
    /** Con un mito a esta distancia no llega otro. */
    private static final double CROWDED_RANGE = 64.0;
    private static final int MAX_DEPTH = 4;

    private static final Map<UUID, Haunting> ACTIVE = new HashMap<>();
    private static final Map<UUID, Long> LAST = new HashMap<>();

    private Hauntings() {
    }

    public static void init() {
        Treasures.init();
        ServerTickEvents.END_SERVER_TICK.register(Hauntings::tick);
        ServerLifecycleEvents.SERVER_STOPPED.register(server -> {
            ACTIVE.clear();
            LAST.clear();
        });
    }

    /** Llama ya a un mito del lugar. Devuelve {@code false} si aquí o a esta hora no responde ninguno. */
    public static boolean call(ServerPlayer player) {
        return !ACTIVE.containsKey(player.getUUID()) && canBeHaunted(player) && start(player);
    }

    /** El dueño de un tesoro viene por quien lo toca, a cualquier hora. */
    static void awaken(ServerPlayer player, Myth myth) {
        if (!ACTIVE.containsKey(player.getUUID()) && isPrey(player) && allowsMyths(player)) {
            begin(player, new Haunting(myth, player.getRandom().nextFloat() * 360.0F, true));
        }
    }

    private static void tick(MinecraftServer server) {
        boolean check = server.getTickCount() % CHECK_TICKS == 0;
        for (ServerPlayer player : server.getPlayerList().getPlayers()) {
            Haunting haunting = ACTIVE.get(player.getUUID());
            if (haunting != null) {
                if (!isPrey(player) || !haunting.isGuardian() && !isNight(player) || !haunting.tick(player.level(), player)) {
                    ACTIVE.remove(player.getUUID());
                }
            } else if (check && isDue(player) && canBeHaunted(player)) {
                start(player);
            }
        }
        if (check) {
            ACTIVE.keySet().removeIf(id -> server.getPlayerList().getPlayer(id) == null);
        }
    }

    private static boolean isDue(ServerPlayer player) {
        MitosYFaunaConfig config = MitosYFaunaConfig.get();
        long gap = (long) (config.minutesBetweenHauntings() * TICKS_PER_MINUTE);
        Long last = LAST.get(player.getUUID());
        long since = last == null ? gap : player.level().getGameTime() - last;
        return HauntingPlan.starts(player.getRandom().nextDouble(), config.hauntingChance(), since, gap);
    }

    private static boolean canBeHaunted(ServerPlayer player) {
        ServerLevel level = player.level();
        return isPrey(player) && isNight(player) && isOnSurface(level, player.blockPosition()) && allowsMyths(player);
    }

    private static boolean allowsMyths(ServerPlayer player) {
        ServerLevel level = player.level();
        return level.getDifficulty() != Difficulty.PEACEFUL
                && level.getGameRules().get(GameRules.SPAWN_MONSTERS)
                && level.getEntitiesOfClass(MythBossEntity.class, player.getBoundingBox().inflate(CROWDED_RANGE)).isEmpty();
    }

    private static boolean isPrey(ServerPlayer player) {
        return player.isAlive() && !player.isSpectator() && !player.isSleeping() && !player.getAbilities().instabuild
                && player.level().dimension() == Level.OVERWORLD;
    }

    private static boolean isNight(ServerPlayer player) {
        return HauntingPlan.isNight(player.level().getOverworldClockTime());
    }

    private static boolean isOnSurface(ServerLevel level, BlockPos pos) {
        return pos.getY() >= level.getHeight(Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, pos.getX(), pos.getZ()) - MAX_DEPTH;
    }

    private static boolean start(ServerPlayer player) {
        List<Myth> myths = Myth.haunting(player.level().getBiome(player.blockPosition()));
        if (myths.isEmpty()) {
            return false;
        }
        Myth myth = myths.get(player.getRandom().nextInt(myths.size()));
        begin(player, new Haunting(myth, player.getRandom().nextFloat() * 360.0F, false));
        return true;
    }

    private static void begin(ServerPlayer player, Haunting haunting) {
        ACTIVE.put(player.getUUID(), haunting);
        LAST.put(player.getUUID(), player.level().getGameTime());
    }
}
