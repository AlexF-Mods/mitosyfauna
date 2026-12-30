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
import net.minecraft.world.phys.Vec3;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.function.Predicate;

/**
 * Reparte los acechos: como mucho uno por jugador, en la superficie y en un bioma con mito. Llegan de noche, salvo
 * quien cobra una deuda o cuida un tesoro.
 * No se guardan: al salir del mundo el mito se queda con las ganas.
 */
public final class Hauntings {

    private static final int CHECK_TICKS = 600;
    private static final int TICKS_PER_MINUTE = 1200;
    /** Con un mito a esta distancia no llega otro. */
    private static final double CROWDED_RANGE = 64.0;
    private static final int MAX_DEPTH = 4;
    /** Bloques entre dos revisiones para contar como viajero. */
    private static final double TRAVEL_DISTANCE = 40.0;

    private static final Map<UUID, Haunting> ACTIVE = new HashMap<>();
    private static final Map<UUID, Long> LAST = new HashMap<>();
    private static final Map<UUID, Vec3> LAST_SEEN = new HashMap<>();

    private Hauntings() {
    }

    public static void init() {
        Treasures.init();
        ForestDebt.init();
        Shouts.init();
        ServerTickEvents.END_SERVER_TICK.register(Hauntings::tick);
        ServerLifecycleEvents.SERVER_STOPPED.register(server -> {
            ACTIVE.clear();
            LAST.clear();
            LAST_SEEN.clear();
            ForestDebt.clear();
            Shouts.clear();
        });
    }

    /** Llama ya a un mito del lugar. Devuelve {@code false} si aquí o a esta hora no responde ninguno. */
    public static boolean call(ServerPlayer player) {
        boolean answered = !ACTIVE.containsKey(player.getUUID()) && canBeHaunted(player) && start(player, myth -> true);
        if (answered) {
            Achievements.calledMyth(player);
        }
        return answered;
    }

    /** El dueño de un tesoro viene por quien lo toca, a cualquier hora. */
    static void awaken(ServerPlayer player, Myth myth) {
        if (!ACTIVE.containsKey(player.getUUID()) && isPrey(player) && allowsMyths(player)) {
            begin(player, myth, Haunting.Cause.TREASURE);
            Achievements.wokeOwner(player);
        }
    }

    private static void tick(MinecraftServer server) {
        boolean check = server.getTickCount() % CHECK_TICKS == 0;
        for (ServerPlayer player : server.getPlayerList().getPlayers()) {
            Haunting haunting = ACTIVE.get(player.getUUID());
            if (haunting != null) {
                if (!isPrey(player) || haunting.needsNight() && !isNight(player) || !haunting.tick(player.level(), player)) {
                    ACTIVE.remove(player.getUUID());
                }
            } else if (check) {
                consider(player);
            }
        }
        if (check) {
            ACTIVE.keySet().removeIf(id -> server.getPlayerList().getPlayer(id) == null);
            LAST_SEEN.keySet().removeIf(id -> server.getPlayerList().getPlayer(id) == null);
        }
    }

    /** Primero cobra la Madremonte, que no depende de la suerte ni de la hora; después, el azar de la noche. */
    private static void consider(ServerPlayer player) {
        Vec3 before = LAST_SEEN.put(player.getUUID(), player.position());
        boolean travelling = before != null && before.distanceTo(player.position()) >= TRAVEL_DISTANCE;
        if (ForestDebt.owes(player) && isDue(player, 0.0) && collectDebt(player)) {
            return;
        }
        if (isDue(player, player.getRandom().nextDouble()) && canBeHaunted(player)) {
            start(player, myth -> myth.comesFor(travelling));
        }
    }

    private static boolean collectDebt(ServerPlayer player) {
        ServerLevel level = player.level();
        if (!isPrey(player) || !Myth.MADREMONTE.haunts(level.getBiome(player.blockPosition()))
                || !isOnSurface(level, player.blockPosition()) || !allowsMyths(player)) {
            return false;
        }
        ForestDebt.forgive(player);
        if (Myth.MADREMONTE.isWardedBy(level, player)) {
            Achievements.calmed(player, Myth.MADREMONTE);
            return false;
        }
        begin(player, Myth.MADREMONTE, Haunting.Cause.FELLED_TREES);
        return true;
    }

    private static boolean isDue(ServerPlayer player, double roll) {
        MitosYFaunaConfig config = MitosYFaunaConfig.get();
        long gap = (long) (config.minutesBetweenHauntings() * TICKS_PER_MINUTE);
        Long last = LAST.get(player.getUUID());
        long since = last == null ? gap : player.level().getGameTime() - last;
        return HauntingPlan.starts(roll, config.hauntingChance(), since, gap);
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

    private static boolean start(ServerPlayer player, Predicate<Myth> wanted) {
        List<Myth> myths = Myth.haunting(player.level().getBiome(player.blockPosition())).stream().filter(wanted).toList();
        if (myths.isEmpty()) {
            return false;
        }
        begin(player, myths.get(player.getRandom().nextInt(myths.size())), Haunting.Cause.NIGHT);
        return true;
    }

    private static void begin(ServerPlayer player, Myth myth, Haunting.Cause cause) {
        ACTIVE.put(player.getUUID(), new Haunting(myth, player.getRandom().nextFloat() * 360.0F, cause));
        LAST.put(player.getUUID(), player.level().getGameTime());
    }
}
