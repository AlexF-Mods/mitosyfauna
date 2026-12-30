package io.github.alexf6.mitosyfauna.haunt;

import io.github.alexf6.mitosyfauna.logic.Shouting;
import net.fabricmc.fabric.api.message.v1.ServerMessageEvents;
import net.minecraft.world.entity.player.Player;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/** Quién gritó hace poco por el chat: a la Candileja la espantan los gritos y las malas palabras. */
final class Shouts {

    private static final int ECHO_TICKS = 200;

    private static final Map<UUID, Long> LAST = new HashMap<>();

    private Shouts() {
    }

    static void init() {
        ServerMessageEvents.CHAT_MESSAGE.register((message, sender, type) -> {
            if (Shouting.isShout(message.signedContent())) {
                LAST.put(sender.getUUID(), sender.level().getGameTime());
            }
        });
    }

    static boolean stillEchoes(Player player) {
        Long when = LAST.get(player.getUUID());
        return when != null && player.level().getGameTime() - when < ECHO_TICKS;
    }

    static void clear() {
        LAST.clear();
    }
}
