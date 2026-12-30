package io.github.alexf6.mitosyfauna;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class MitosYFaunaConfigTest {

    @Test
    void defaultsHaveReasonableValues() {
        MitosYFaunaConfig cfg = MitosYFaunaConfig.defaults();
        assertTrue(cfg.enableMythBossBars());
        assertTrue(cfg.enableHorrorDirectionalSounds());
        assertTrue(cfg.enableMohanItemStealing());
        assertTrue(cfg.enableSombreronMountSpooking());
        assertEquals(70.0, cfg.mohanMaxHp());
        assertEquals(60.0, cfg.patasolaMaxHp());
        assertEquals(65.0, cfg.lloronaMaxHp());
        assertEquals(80.0, cfg.sombreronMaxHp());
        assertEquals(90.0, cfg.madremonteMaxHp());
        assertEquals(70.0, cfg.silbonMaxHp());
        assertEquals(60.0, cfg.candilejaMaxHp());
        assertEquals(85.0, cfg.hombreCaimanMaxHp());
        assertEquals(48, cfg.logsToAngerMadremonte());
    }

    @Test
    void constructorClampsOutOfRangeAndInvalidNumbers() {
        MitosYFaunaConfig clean = new MitosYFaunaConfig(
                false, true, false, true, true, true,
                Double.NaN, 1000.0, -5.0, Double.POSITIVE_INFINITY, 0.0, 501.0, -1.0, 900.0,
                99.0,
                7.0, 0.0, -3
        );
        assertFalse(clean.enableMythBossBars());
        assertEquals(20.0, clean.mohanMaxHp());
        assertEquals(500.0, clean.patasolaMaxHp());
        assertEquals(20.0, clean.lloronaMaxHp());
        assertEquals(20.0, clean.sombreronMaxHp());
        assertEquals(20.0, clean.madremonteMaxHp());
        assertEquals(500.0, clean.silbonMaxHp());
        assertEquals(20.0, clean.candilejaMaxHp());
        assertEquals(500.0, clean.hombreCaimanMaxHp());
        assertEquals(0, clean.logsToAngerMadremonte());
        assertEquals(32.0, clean.directionalSoundRadius());
        assertEquals(1.0, clean.hauntingChance());
        assertEquals(1.0, clean.minutesBetweenHauntings());
    }

    @Test
    void loadOrCreateWritesDefaultsAndMergesPartialJson(@TempDir Path tempDir) throws Exception {
        Path configPath = tempDir.resolve("mitosyfauna.json");
        MitosYFaunaConfig created = MitosYFaunaConfig.loadOrCreate(configPath);
        assertTrue(Files.exists(configPath));
        assertEquals(MitosYFaunaConfig.defaults(), created);

        Files.writeString(configPath, "{\"enableMythBossBars\": false, \"mohanMaxHp\": 90, \"pesosPerEmerald\": 20}");
        MitosYFaunaConfig merged = MitosYFaunaConfig.loadOrCreate(configPath);
        assertFalse(merged.enableMythBossBars());
        assertEquals(90.0, merged.mohanMaxHp());
        assertEquals(60.0, merged.patasolaMaxHp());
        // comerciocriollo y faunacriolla leen de aquí las opciones que se mudaron: no se pueden perder
        assertTrue(Files.readString(configPath).contains("\"pesosPerEmerald\": 20"));

        Files.writeString(configPath, "{not valid json");
        MitosYFaunaConfig recovered = MitosYFaunaConfig.loadOrCreate(configPath);
        assertEquals(MitosYFaunaConfig.defaults(), recovered);
        assertEquals("{not valid json", Files.readString(configPath));
    }
}
