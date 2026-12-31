package io.github.alexf6.mitosyfauna.client.renderer;

import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.util.Mth;

/**
 * Estado de renderizado compartido para los mobs del mod con propiedades semánticas explícitas.
 */
public class FolkRenderState extends LivingEntityRenderState {
    /** Edad en ticks, desfasada en cada personaje, para los gestos de reposo. */
    public float idleTicks;
    public boolean angry = false;
    public boolean holdingStolen = false;
    /** Avance del golpe normal, de 0 a 1. */
    public float swing;
    /** Ticks del ataque especial en curso, 0 si no hay. */
    public float specialTicks;
    /** De 0, en tierra, a 1, nadando tendido. */
    public float swimAmount;

    /** Curva del golpe: sube y vuelve a cero, para sumarla a una pose sin saltos. */
    public float strike() {
        return Mth.sin(Mth.sqrt(this.swing) * Mth.PI);
    }
}
