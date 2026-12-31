package io.github.alexf6.mitosyfauna;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import io.github.alexf6.mitosyfauna.logic.IdleMotion;

class IdleMotionTest {

    private static final float EPSILON = 1.0E-4F;

    @Test
    void theGestureStartsAndEndsAtRest() {
        assertEquals(0.0F, IdleMotion.window(0.0F, 100.0F, 20.0F, 5.0F), EPSILON);
        assertEquals(1.0F, IdleMotion.window(10.0F, 100.0F, 20.0F, 5.0F), EPSILON);
        assertEquals(0.0F, IdleMotion.window(20.0F, 100.0F, 20.0F, 5.0F), EPSILON);
        assertEquals(0.0F, IdleMotion.window(60.0F, 100.0F, 20.0F, 5.0F), EPSILON);
    }

    @Test
    void theGestureRepeatsWithoutJumps() {
        assertEquals(1.0F, IdleMotion.window(710.0F, 100.0F, 20.0F, 5.0F), EPSILON);
        float previous = IdleMotion.window(0.0F, 100.0F, 20.0F, 5.0F);
        for (float age = 0.25F; age < 250.0F; age += 0.25F) {
            float now = IdleMotion.window(age, 100.0F, 20.0F, 5.0F);
            assertTrue(now >= 0.0F && now <= 1.0F);
            assertTrue(Math.abs(now - previous) < 0.1F, "Salto en " + age);
            previous = now;
        }
    }

    @Test
    void neighboursAreOutOfStep() {
        assertNotEquals(IdleMotion.desync(5.0F, 7), IdleMotion.desync(5.0F, 8));
        assertTrue(IdleMotion.desync(5.0F, -3) >= 5.0F);
    }
}
