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
import net.minecraft.tags.FluidTags;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

import java.util.List;

/** Un mito acercándose a un jugador: señales cada vez más próximas, siempre desde el mismo lado, y al final él. */
final class Haunting {

    /** Qué trajo al mito. Solo el que sale a rondar de noche se va con ella; al del tesoro además se le busca sitio bajo techo. */
    enum Cause { NIGHT, TREASURE, FELLED_TREES }

    private static final float OMEN_VOLUME = 2.2F;
    /** Desnivel máximo entre el jugador y una huella o el sitio donde aparece el mito. */
    private static final int MAX_STEP = 8;
    private static final int PRINTS_PER_CANDLE = 5;
    private static final double ARRIVAL_SPREAD = 60.0;
    private static final int OUTDOOR_TRIES = 10;
    private static final int INDOOR_TRIES = 60;
    private static final double INDOOR_NEAR = 3.0;
    private static final double INDOOR_FAR = 9.0;

    private final Myth myth;
    private final float bearing;
    private final Cause cause;
    private int ticks;

    Haunting(Myth myth, float bearing, Cause cause) {
        this.myth = myth;
        this.bearing = bearing;
        this.cause = cause;
    }

    /** Si se rinde al amanecer. */
    boolean needsNight() {
        return cause == Cause.NIGHT;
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
        sound(level, player, myth.voice().omen(), myth.soundsFrom(HauntingPlan.distance(beat)));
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

    /** Metido hasta el pecho en el agua de esa columna, o {@code null} si ahí no hay agua a la altura del jugador. */
    private static Vec3 waterSurface(ServerLevel level, ServerPlayer player, double x, double z) {
        BlockPos column = BlockPos.containing(x, player.getY(), z);
        if (!level.isLoaded(column)) {
            return null;
        }
        BlockPos surface = level.getHeightmapPos(Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, column).below();
        if (Math.abs(surface.getY() - player.getY()) > MAX_STEP || !level.getFluidState(surface).is(FluidTags.WATER)) {
            return null;
        }
        return new Vec3(x, surface.getY(), z);
    }

    private boolean arrive(ServerLevel level, ServerPlayer player) {
        return cause == Cause.TREASURE && arriveIndoors(level, player) || arriveOutdoors(level, player);
    }

    /** Busca un hueco a la vista del jugador y a su misma altura: el pozo de la cueva, el cuarto de al lado. */
    private boolean arriveIndoors(ServerLevel level, ServerPlayer player) {
        for (int i = 0; i < INDOOR_TRIES; i++) {
            double angle = player.getRandom().nextDouble() * Math.PI * 2;
            double distance = Mth.lerp(player.getRandom().nextDouble(), INDOOR_NEAR, INDOOR_FAR);
            BlockPos pos = BlockPos.containing(player.getX() + Math.cos(angle) * distance,
                    player.getY() + player.getRandom().nextInt(3) - 1, player.getZ() + Math.sin(angle) * distance);
            Vec3 spot = Vec3.atBottomCenterOf(pos);
            BlockState floor = level.getBlockState(pos.below());
            boolean standable = !floor.getCollisionShape(level, pos.below()).isEmpty() || !floor.getFluidState().isEmpty();
            if (standable && canSee(level, player, spot.add(0, 1, 0)) && appear(level, player, spot)) {
                return true;
            }
        }
        return false;
    }

    private static boolean canSee(ServerLevel level, ServerPlayer player, Vec3 spot) {
        return level.clip(new ClipContext(player.getEyePosition(), spot, ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, player))
                .getType() == HitResult.Type.MISS;
    }

    /** Prueba varios sitios: en la selva muchos quedan tapados por hojas o troncos. */
    private boolean arriveOutdoors(ServerLevel level, ServerPlayer player) {
        for (int i = 0; i < OUTDOOR_TRIES; i++) {
            if (arriveFromBearing(level, player)) {
                return true;
            }
        }
        return false;
    }

    private boolean arriveFromBearing(ServerLevel level, ServerPlayer player) {
        double angle = Math.toRadians(bearing + (player.getRandom().nextDouble() - 0.5) * ARRIVAL_SPREAD);
        double distance = HauntingPlan.distance(HauntingPlan.OMENS);
        double x = player.getX() - Math.sin(angle) * distance;
        double z = player.getZ() + Math.cos(angle) * distance;
        Vec3 spot = ground(level, player, x, z);
        if (spot == null && myth.risesFromWater()) {
            spot = waterSurface(level, player, x, z);
        }
        return spot != null && appear(level, player, spot);
    }

    private boolean appear(ServerLevel level, ServerPlayer player, Vec3 spot) {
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
