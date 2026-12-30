package io.github.alexf6.mitosyfauna.logic;

import java.util.ArrayList;
import java.util.List;

/**
 * Ritmo de un acecho: cuándo empieza, a qué distancia suena cada señal y por dónde pasan las huellas.
 * Sin tipos de Minecraft. Distancias en bloques, tiempos en ticks, ángulos en grados con el convenio de Minecraft.
 */
public final class HauntingPlan {

    /** Ticks entre una señal y la siguiente. */
    public static final int BEAT_TICKS = 100;
    /** Señales antes de que el mito aparezca. */
    public static final int OMENS = 6;
    /** Intentos de aparecer antes de rendirse, uno por señal. */
    private static final int ARRIVAL_TRIES = 4;

    private static final double FAR = 30.0;
    private static final double NEAR = 12.0;

    private static final double DECOY_NEAR = 4.0;
    private static final double DECOY_FAR = 30.0;

    private static final long DAY = 24000L;
    private static final long NIGHT_START = 13000L;
    private static final long NIGHT_END = 23500L;

    /** Una huella en el suelo; {@code yaw} es hacia dónde camina. */
    public record Print(double x, double z, float yaw) {
    }

    private HauntingPlan() {
    }

    public static boolean isNight(long clockTime) {
        long time = Math.floorMod(clockTime, DAY);
        return time >= NIGHT_START && time < NIGHT_END;
    }

    /** Si a un jugador que cumple las condiciones le toca un acecho. {@code roll} va de 0 a 1. */
    public static boolean starts(double roll, double chance, long ticksSinceLast, long minGapTicks) {
        return ticksSinceLast >= minGapTicks && roll < chance;
    }

    /** Distancia de la señal {@code beat}: de 30 bloques en la primera a 12 cuando llega el mito. */
    public static double distance(int beat) {
        double progress = Math.max(0, Math.min(OMENS, beat)) / (double) OMENS;
        return FAR + (NEAR - FAR) * progress;
    }

    /**
     * Dónde suena el silbido que engaña: al lado cuando el mito está lejos y lejos cuando está encima.
     *
     * @param real distancia verdadera al mito, en bloques
     */
    public static double decoyDistance(double real) {
        return Math.max(DECOY_NEAR, Math.min(DECOY_FAR, DECOY_NEAR + FAR - real));
    }

    public static boolean arrives(int beat) {
        return beat >= OMENS;
    }

    public static boolean givesUp(int beat) {
        return beat >= OMENS + ARRIVAL_TRIES;
    }

    /**
     * Huellas en línea recta entre dos distancias al jugador, caminando hacia él. O(n) en el número de huellas.
     *
     * @param bearing de dónde viene el mito, en grados
     * @param stride  bloques entre huellas, mínimo 0.25
     * @param side    cuánto se separa cada pie de la línea; 0 para quien tiene un solo pie
     */
    public static List<Print> trail(double playerX, double playerZ, float bearing, double from, double to, double stride, double side) {
        double step = Math.max(0.25, stride);
        double rad = Math.toRadians(bearing);
        double dirX = -Math.sin(rad);
        double dirZ = Math.cos(rad);
        List<Print> prints = new ArrayList<>();
        int foot = 1;
        for (double d = from; d > to; d -= step) {
            prints.add(new Print(
                    playerX + dirX * d - dirZ * side * foot,
                    playerZ + dirZ * d + dirX * side * foot,
                    bearing + 180.0F));
            foot = -foot;
        }
        return prints;
    }
}
