package io.github.alexf6.mitosyfauna;

import io.github.alexf6.mitosyfauna.logic.HorrorAiLogic;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class MohanStealTest {

    @Test
    void mohanStealValidationEnforcesAllSafeguards() {
        assertTrue(HorrorAiLogic.canMohanSteal(true, false, false, false, 0));
        assertFalse(HorrorAiLogic.canMohanSteal(false, false, false, false, 0));
        assertFalse(HorrorAiLogic.canMohanSteal(true, true, false, false, 0));
        assertFalse(HorrorAiLogic.canMohanSteal(true, false, true, false, 0));
        assertFalse(HorrorAiLogic.canMohanSteal(true, false, false, true, 0));
        assertFalse(HorrorAiLogic.canMohanSteal(true, false, false, false, 12));
    }
}
