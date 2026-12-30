package io.github.alexf6.mitosyfauna.haunt;

import io.github.alexf6.mitosyfauna.ModParticles;
import io.github.alexf6.mitosyfauna.entity.MythBossEntity;
import io.github.alexf6.mitosyfauna.logic.HauntingPlan;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.phys.Vec3;

import java.util.List;

/** Un mito acercándose a un jugador: señales cada vez más próximas, siempre desde el mismo lado, y al final él. */
final class Haunting {

    private static final float OMEN_VOLUME = 2.2F;
    /** Desnivel máximo entre el jugador y una huella o el sitio donde aparece el mito. */
    private static final int MAX_STEP = 8;
    private static final int PRINTS_PER_CANDLE = 5;
    private static final double ARRIVAL_SPREAD = 60.0;

    private final Myth myth;
    private final float bearing;
    private int ticks;

    Haunting(Myth myth, float bearing) {
        this.myth = myth;
        this.bearing = bearing;
    }

    /** Avanza un tick. Devuelve {@code false} cuando el acecho terminó. */
    boolean tick(ServerLevel level, ServerPlayer player) {
        int now = ticks++;
        if (now % HauntingPlan.BEAT_TICKS != 0) {
            return true;
        }
        int beat = now / HauntingPlan.BEAT_TICKS;
        if (beat == 0) {
            player.sendOverlayMessage(myth.omenMessage());
        } else if (myth.isWardedBy(level, player)) {
            sound(level, player, myth.voice().leave(), HauntingPlan.distance(beat));
            myth.acceptWard(level, player);
            return false;
        }
        if (HauntingPlan.arrives(beat)) {
            return !arrive(level, player) && !HauntingPlan.givesUp(beat);
        }
        sound(level, player, myth.voice().omen(), HauntingPlan.distance(beat));
        leaveTrail(level, player, beat);
        return true;
    }

    private void sound(ServerLevel level, ServerPlayer player, SoundEvent sound, double distance) {
        double rad = Math.toRadians(bearing);
        level.playSound(null, player.getX() - Math.sin(rad) * distance, player.getY() + 1, player.getZ() + Math.cos(rad) * distance,
                sound, SoundSource.HOSTILE, OMEN_VOLUME, 0.95F + player.getRandom().nextFloat() * 0.1F);
    }

    private void leaveTrail(ServerLevel level, ServerPlayer player, int beat) {
        Myth.Trail trail = myth.trail();
        List<HauntingPlan.Print> prints = HauntingPlan.trail(player.getX(), player.getZ(), bearing,
                HauntingPlan.distance(beat), HauntingPlan.distance(beat + 1), trail.stride(), trail.side());
        for (int i = 0; i < prints.size(); i++) {
            HauntingPlan.Print print = prints.get(i);
            Vec3 ground = ground(level, player, print.x(), print.z());
            if (ground == null) {
                continue;
            }
            // Con cuenta 0, el desplazamiento llega al cliente como velocidad: ahí viaja el rumbo.
            level.sendParticles(trail.print(), true, false, ground.x, ground.y + 0.02, ground.z, 0, print.yaw(), 0, 0, 1);
            if (myth == Myth.SOMBRERON && i % PRINTS_PER_CANDLE == 0) {
                level.sendParticles(ModParticles.ROAD_CANDLE, true, false, ground.x + 0.8, ground.y + 0.3, ground.z, 0, 0, 0, 0, 1);
            }
        }
    }

    /** Suelo firme de esa columna, o {@code null} si es agua, no está cargada o queda muy lejos en altura. */
    private static Vec3 ground(ServerLevel level, ServerPlayer player, double x, double z) {
        BlockPos column = BlockPos.containing(x, player.getY(), z);
        if (!level.isLoaded(column)) {
            return null;
        }
        BlockPos top = level.getHeightmapPos(Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, column);
        BlockState floor = level.getBlockState(top.below());
        if (Math.abs(top.getY() - player.getY()) > MAX_STEP || !floor.getFluidState().isEmpty()
                || floor.getCollisionShape(level, top.below()).isEmpty()) {
            return null;
        }
        return new Vec3(x, top.getY() - 1 + floor.getCollisionShape(level, top.below()).max(Direction.Axis.Y), z);
    }

    private boolean arrive(ServerLevel level, ServerPlayer player) {
        double angle = Math.toRadians(bearing + (player.getRandom().nextDouble() - 0.5) * ARRIVAL_SPREAD);
        double distance = HauntingPlan.distance(HauntingPlan.OMENS);
        Vec3 spot = ground(level, player, player.getX() - Math.sin(angle) * distance, player.getZ() + Math.cos(angle) * distance);
        if (spot == null) {
            return false;
        }
        MythBossEntity entity = myth.entity().create(level, EntitySpawnReason.EVENT);
        if (entity == null) {
            return false;
        }
        entity.snapTo(spot.x, spot.y, spot.z, bearing + 180.0F, 0.0F);
        if (!level.noCollision(entity)) {
            return false;
        }
        entity.finalizeSpawn(level, level.getCurrentDifficultyAt(entity.blockPosition()), EntitySpawnReason.EVENT, null);
        entity.hunt(player);
        level.addFreshEntity(entity);
        return true;
    }
}
