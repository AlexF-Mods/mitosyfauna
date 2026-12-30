package io.github.alexf6.mitosyfauna.haunt;

import io.github.alexf6.mitosyfauna.MitosYFaunaMod;
import net.minecraft.advancements.AdvancementHolder;
import net.minecraft.server.level.ServerPlayer;

/** Logros que el juego no sabe detectar solo. Los demás son datos: {@code data/mitosyfauna/advancement}. */
final class Achievements {

    private Achievements() {
    }

    /** Lo calmó como manda la leyenda. */
    static void calmed(ServerPlayer player, Myth myth) {
        award(player, "calm_" + myth.key(), "calmed");
        award(player, "calm_all", myth.key());
    }

    static void wokeOwner(ServerPlayer player) {
        award(player, "wake_owner", "woken");
    }

    static void calledMyth(ServerPlayer player) {
        award(player, "call_myth", "called");
    }

    /** Un datapack puede quitar el logro: entonces no pasa nada. */
    private static void award(ServerPlayer player, String name, String criterion) {
        AdvancementHolder advancement = player.level().getServer().getAdvancements().get(MitosYFaunaMod.id(name));
        if (advancement != null) {
            player.getAdvancements().award(advancement, criterion);
        }
    }
}
