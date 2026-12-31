package io.github.alexf6.mitosyfauna.logic;

/**
 * Gestos de reposo que se repiten cada cierto tiempo: sacudir una oreja, agachar la cabeza, suspirar.
 * Los tiempos van en ticks y todas las funciones son O(1).
 */
public final class IdleMotion {

    private static final int DESYNC_STEPS = 101;
    private static final int DESYNC_TICKS = 13;

    private IdleMotion() {
    }

    /** Edad desplazada según el id, para que dos animales juntos no hagan el mismo gesto a la vez. */
    public static float desync(float ageTicks, int entityId) {
        return ageTicks + Math.floorMod(entityId, DESYNC_STEPS) * DESYNC_TICKS;
    }

    /**
     * Fuerza del gesto, de 0 a 1: empieza cada {@code period} ticks, dura {@code length} y entra y sale
     * con suavidad en {@code ramp} ticks. Fuera de ese rato vale 0.
     */
    public static float window(float ageTicks, float period, float length, float ramp) {
        float time = ageTicks - (float) Math.floor(ageTicks / period) * period;
        if (time >= length) {
            return 0.0F;
        }
        float edge = Math.min(1.0F, Math.min(time, length - time) / ramp);
        return edge * edge * (3.0F - 2.0F * edge);
    }
}
