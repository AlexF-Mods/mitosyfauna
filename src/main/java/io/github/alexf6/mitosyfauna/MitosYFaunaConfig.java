package io.github.alexf6.mitosyfauna;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;
import net.fabricmc.loader.api.FabricLoader;

import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.nio.file.Files;
import java.nio.file.Path;

/**
 * Configuración persistente de {@code mitosyfauna} guardada en {@code config/mitosyfauna.json}.
 * Valida y acota los valores directamente en el constructor canónico del registro.
 */
public record MitosYFaunaConfig(
        boolean enableMythBossBars,
        boolean enableHorrorDirectionalSounds,
        boolean enableMohanItemStealing,
        boolean enableSombreronMountSpooking,
        boolean enableMadremonteDisorientation,
        boolean enableCaimanDeathRoll,
        double mohanMaxHp,
        double patasolaMaxHp,
        double lloronaMaxHp,
        double sombreronMaxHp,
        double madremonteMaxHp,
        double silbonMaxHp,
        double candilejaMaxHp,
        double hombreCaimanMaxHp,
        double directionalSoundRadius,
        double hauntingChance,
        double minutesBetweenHauntings,
        int logsToAngerMadremonte
) {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final String FILE_NAME = MitosYFaunaMod.MOD_ID + ".json";

    public MitosYFaunaConfig {
        mohanMaxHp = clamp(mohanMaxHp, 20.0, 500.0);
        patasolaMaxHp = clamp(patasolaMaxHp, 20.0, 500.0);
        lloronaMaxHp = clamp(lloronaMaxHp, 20.0, 500.0);
        sombreronMaxHp = clamp(sombreronMaxHp, 20.0, 500.0);
        madremonteMaxHp = clamp(madremonteMaxHp, 20.0, 500.0);
        silbonMaxHp = clamp(silbonMaxHp, 20.0, 500.0);
        candilejaMaxHp = clamp(candilejaMaxHp, 20.0, 500.0);
        hombreCaimanMaxHp = clamp(hombreCaimanMaxHp, 20.0, 500.0);
        directionalSoundRadius = clamp(directionalSoundRadius, 4.0, 32.0);
        hauntingChance = clamp(hauntingChance, 0.0, 1.0);
        minutesBetweenHauntings = clamp(minutesBetweenHauntings, 1.0, 1440.0);
        logsToAngerMadremonte = Math.max(0, Math.min(4096, logsToAngerMadremonte));
    }

    public static MitosYFaunaConfig defaults() {
        return new MitosYFaunaConfig(
                true,
                true,
                true,
                true,
                true,
                true,
                70.0,
                60.0,
                65.0,
                80.0,
                90.0,
                70.0,
                60.0,
                85.0,
                14.0,
                0.1,
                15.0,
                48
        );
    }

    private static double clamp(double value, double min, double max) {
        if (Double.isNaN(value) || Double.isInfinite(value)) {
            return min;
        }
        return Math.max(min, Math.min(max, value));
    }

    public static MitosYFaunaConfig get() {
        return Holder.INSTANCE;
    }

    public static void load() {
        Path configPath = FabricLoader.getInstance().getConfigDir().resolve(FILE_NAME);
        Holder.INSTANCE = loadOrCreate(configPath);
    }

    static MitosYFaunaConfig loadOrCreate(Path path) {
        if (Files.exists(path)) {
            try (Reader reader = Files.newBufferedReader(path)) {
                Raw raw = GSON.fromJson(reader, Raw.class);
                if (raw != null) {
                    MitosYFaunaConfig merged = raw.toConfig(defaults());
                    write(path, merged);
                    return merged;
                }
                MitosYFaunaMod.LOGGER.warn("Archivo de configuración vacío en {}; usando valores por defecto.", path);
                return defaults();
            } catch (Exception e) {
                MitosYFaunaMod.LOGGER.warn(
                        "No se pudo leer {}; usando valores por defecto sin sobrescribir el archivo.", path, e
                );
                return defaults();
            }
        }
        MitosYFaunaConfig defaults = defaults();
        write(path, defaults);
        return defaults;
    }

    private static void write(Path path, MitosYFaunaConfig config) {
        try {
            Files.createDirectories(path.getParent());
            // Las opciones de fauna y comercio se mudaron a faunacriolla y comerciocriollo, que las leen de este archivo
            // la primera vez: se conservan las claves que este mod ya no usa.
            JsonObject json = existingKeys(path);
            GSON.toJsonTree(config).getAsJsonObject().entrySet().forEach(e -> json.add(e.getKey(), e.getValue()));
            try (Writer writer = Files.newBufferedWriter(path)) {
                GSON.toJson(json, writer);
            }
        } catch (IOException e) {
            MitosYFaunaMod.LOGGER.warn("No se pudo guardar {}", path, e);
        }
    }

    private static JsonObject existingKeys(Path path) throws IOException {
        if (!Files.exists(path)) {
            return new JsonObject();
        }
        try (Reader reader = Files.newBufferedReader(path)) {
            return GSON.fromJson(reader, JsonObject.class);
        }
    }

    private static final class Holder {
        private static volatile MitosYFaunaConfig INSTANCE = defaults();
    }

    private static final class Raw {
        Boolean enableMythBossBars;
        Boolean enableHorrorDirectionalSounds;
        Boolean enableMohanItemStealing;
        Boolean enableSombreronMountSpooking;
        Boolean enableMadremonteDisorientation;
        Boolean enableCaimanDeathRoll;
        Double mohanMaxHp;
        Double patasolaMaxHp;
        Double lloronaMaxHp;
        Double sombreronMaxHp;
        Double madremonteMaxHp;
        Double silbonMaxHp;
        Double candilejaMaxHp;
        Double hombreCaimanMaxHp;
        Double directionalSoundRadius;
        Double hauntingChance;
        Double minutesBetweenHauntings;
        Integer logsToAngerMadremonte;

        MitosYFaunaConfig toConfig(MitosYFaunaConfig d) {
            return new MitosYFaunaConfig(
                    enableMythBossBars != null ? enableMythBossBars : d.enableMythBossBars,
                    enableHorrorDirectionalSounds != null ? enableHorrorDirectionalSounds : d.enableHorrorDirectionalSounds,
                    enableMohanItemStealing != null ? enableMohanItemStealing : d.enableMohanItemStealing,
                    enableSombreronMountSpooking != null ? enableSombreronMountSpooking : d.enableSombreronMountSpooking,
                    enableMadremonteDisorientation != null ? enableMadremonteDisorientation : d.enableMadremonteDisorientation,
                    enableCaimanDeathRoll != null ? enableCaimanDeathRoll : d.enableCaimanDeathRoll,
                    mohanMaxHp != null ? mohanMaxHp : d.mohanMaxHp,
                    patasolaMaxHp != null ? patasolaMaxHp : d.patasolaMaxHp,
                    lloronaMaxHp != null ? lloronaMaxHp : d.lloronaMaxHp,
                    sombreronMaxHp != null ? sombreronMaxHp : d.sombreronMaxHp,
                    madremonteMaxHp != null ? madremonteMaxHp : d.madremonteMaxHp,
                    silbonMaxHp != null ? silbonMaxHp : d.silbonMaxHp,
                    candilejaMaxHp != null ? candilejaMaxHp : d.candilejaMaxHp,
                    hombreCaimanMaxHp != null ? hombreCaimanMaxHp : d.hombreCaimanMaxHp,
                    directionalSoundRadius != null ? directionalSoundRadius : d.directionalSoundRadius,
                    hauntingChance != null ? hauntingChance : d.hauntingChance,
                    minutesBetweenHauntings != null ? minutesBetweenHauntings : d.minutesBetweenHauntings,
                    logsToAngerMadremonte != null ? logsToAngerMadremonte : d.logsToAngerMadremonte
            );
        }
    }
}
