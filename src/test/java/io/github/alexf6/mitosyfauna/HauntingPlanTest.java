package io.github.alexf6.mitosyfauna;

import io.github.alexf6.mitosyfauna.logic.HauntingPlan;
import io.github.alexf6.mitosyfauna.logic.HauntingPlan.Print;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class HauntingPlanTest {

    @Test
    void nightWrapsAroundEveryDay() {
        assertFalse(HauntingPlan.isNight(12999));
        assertTrue(HauntingPlan.isNight(13000));
        assertTrue(HauntingPlan.isNight(24000L * 7 + 18000));
        assertFalse(HauntingPlan.isNight(23500));
        assertTrue(HauntingPlan.isNight(-6000));
    }

    @Test
    void startsOnlyAfterTheGapAndNeverWithZeroChance() {
        assertTrue(HauntingPlan.starts(0.05, 0.1, 100, 100));
        assertFalse(HauntingPlan.starts(0.05, 0.1, 99, 100));
        assertFalse(HauntingPlan.starts(0.1, 0.1, 100, 100));
        assertFalse(HauntingPlan.starts(0.0, 0.0, 100, 0));
    }

    @Test
    void everySignIsCloserThanTheOneBefore() {
        for (int beat = 1; beat <= HauntingPlan.OMENS; beat++) {
            assertTrue(HauntingPlan.distance(beat) < HauntingPlan.distance(beat - 1));
        }
        assertEquals(30.0, HauntingPlan.distance(-3));
        assertEquals(12.0, HauntingPlan.distance(99));
        assertFalse(HauntingPlan.arrives(HauntingPlan.OMENS - 1));
        assertTrue(HauntingPlan.arrives(HauntingPlan.OMENS));
        assertFalse(HauntingPlan.givesUp(HauntingPlan.OMENS));
        assertTrue(HauntingPlan.givesUp(HauntingPlan.OMENS + 4));
    }

    @Test
    void theWhistleSoundsCloserTheFartherHeIs() {
        for (int beat = 1; beat <= HauntingPlan.OMENS; beat++) {
            assertTrue(HauntingPlan.decoyDistance(HauntingPlan.distance(beat))
                    > HauntingPlan.decoyDistance(HauntingPlan.distance(beat - 1)));
        }
        assertEquals(4.0, HauntingPlan.decoyDistance(500));
        assertEquals(30.0, HauntingPlan.decoyDistance(0));
    }

    @Test
    void trailWalksTowardThePlayerAlternatingFeet() {
        // Rumbo 0 es el sur (+z): el mito viene del sur y camina hacia el norte.
        List<Print> prints = HauntingPlan.trail(10, 20, 0, 6, 3, 1, 0.3);
        assertEquals(3, prints.size());
        assertEquals(26, prints.get(0).z(), 1e-9);
        assertEquals(24, prints.get(2).z(), 1e-9);
        assertEquals(-0.6, prints.get(0).x() - prints.get(1).x(), 1e-9);
        assertEquals(180.0F, prints.get(0).yaw());
        for (Print print : HauntingPlan.trail(0, 0, 90, 5, 2, 1, 0)) {
            assertEquals(0, print.z(), 1e-9);
            assertTrue(print.x() < 0);
        }
        assertEquals(List.of(), HauntingPlan.trail(0, 0, 0, 3, 3, 1, 0));
        assertEquals(4, HauntingPlan.trail(0, 0, 0, 1, 0, 0, 0).size());
    }
}
