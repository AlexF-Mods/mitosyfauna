package io.github.alexf6.mitosyfauna;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvent;

/** Voces de los mitos. {@code omen} es la señal lejana, {@code special} su ataque y {@code leave} cuando se marcha. */
public final class ModSounds {

    /** Las voces de un mito, registradas como {@code entity.<mito>.<voz>}. */
    public record Voice(SoundEvent ambient, SoundEvent hurt, SoundEvent death, SoundEvent omen, SoundEvent special, SoundEvent leave) {
    }

    public static final Voice MOHAN = voice("mohan");
    public static final Voice PATASOLA = voice("patasola");
    public static final Voice LLORONA = voice("llorona");
    public static final Voice SOMBRERON = voice("sombreron");
    public static final Voice MADREMONTE = voice("madremonte");
    public static final Voice SILBON = voice("silbon");
    public static final Voice CANDILEJA = voice("candileja");
    public static final Voice HOMBRE_CAIMAN = voice("hombre_caiman");

    private ModSounds() {
    }

    private static Voice voice(String myth) {
        return new Voice(
                register(myth, "ambient"),
                register(myth, "hurt"),
                register(myth, "death"),
                register(myth, "omen"),
                register(myth, "special"),
                register(myth, "leave"));
    }

    private static SoundEvent register(String myth, String name) {
        Identifier id = MitosYFaunaMod.id("entity." + myth + "." + name);
        return Registry.register(BuiltInRegistries.SOUND_EVENT, id, SoundEvent.createVariableRangeEvent(id));
    }

    /** Fuerza la carga de la clase. */
    public static void init() {
    }
}
