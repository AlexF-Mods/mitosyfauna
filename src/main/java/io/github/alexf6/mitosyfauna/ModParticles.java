package io.github.alexf6.mitosyfauna;

import net.fabricmc.fabric.api.particle.v1.FabricParticleTypes;
import net.minecraft.core.Registry;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.core.registries.BuiltInRegistries;

/** Rastros de los mitos. En las huellas, la velocidad X de la partícula lleva el rumbo en grados. */
public final class ModParticles {

    public static final SimpleParticleType MOHAN_PRINT = register("mohan_print");
    public static final SimpleParticleType PATASOLA_PRINT = register("patasola_print");
    public static final SimpleParticleType LLORONA_PRINT = register("llorona_print");
    public static final SimpleParticleType SOMBRERON_PRINT = register("sombreron_print");
    public static final SimpleParticleType MADREMONTE_PRINT = register("madremonte_print");
    public static final SimpleParticleType SILBON_PRINT = register("silbon_print");
    public static final SimpleParticleType CANDILEJA_PRINT = register("candileja_print");
    public static final SimpleParticleType HOMBRE_CAIMAN_PRINT = register("hombre_caiman_print");
    public static final SimpleParticleType ROAD_CANDLE = register("road_candle");

    private ModParticles() {
    }

    private static SimpleParticleType register(String name) {
        return Registry.register(BuiltInRegistries.PARTICLE_TYPE, MitosYFaunaMod.id(name), FabricParticleTypes.simple(true));
    }

    /** Fuerza la carga de la clase. */
    public static void init() {
    }
}
