package io.github.alexf6.mitosyfauna;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import io.github.alexf6.mitosyfauna.logic.Shouting;
import org.junit.jupiter.api.Test;

class ShoutingTest {

    @Test
    void exclamationsAndCapitalsAreShouts() {
        assertTrue(Shouting.isShout("fuera de aquí!"));
        assertTrue(Shouting.isShout("LÁRGUESE VIEJA"));
        assertTrue(Shouting.isShout("GO 123 AWAY"));
    }

    @Test
    void normalTalkIsNotAShout() {
        assertFalse(Shouting.isShout(""));
        assertFalse(Shouting.isShout("hola"));
        assertFalse(Shouting.isShout("Hola A Todos"));
        assertFalse(Shouting.isShout("OK"));
        assertFalse(Shouting.isShout("123 ..."));
    }
}
