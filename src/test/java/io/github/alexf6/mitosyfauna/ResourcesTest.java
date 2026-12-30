package io.github.alexf6.mitosyfauna;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;

/** Referencias rotas entre modelos, texturas y traducciones: se detectan aquí, no jugando. */
class ResourcesTest {

    private static final String ID = "mitosyfauna";
    private static final List<String> MYTHS = List.of("mohan", "patasola", "llorona", "sombreron");
    private static final Path ROOT = Path.of("src/main/resources");
    private static final Path ASSETS = ROOT.resolve("assets/" + ID);
    private static final Pattern REFERENCE = Pattern.compile("\"" + ID + ":((?:block|item)/[a-z0-9_/]+)\"");

    @Test
    void everyModelAndTextureReferenceExists() throws IOException {
        List<String> missing = new ArrayList<>();
        for (String folder : List.of("items", "blockstates", "models")) {
            for (Path file : jsonFiles(ASSETS.resolve(folder))) {
                Matcher m = REFERENCE.matcher(Files.readString(file));
                while (m.find()) {
                    if (!Files.exists(ASSETS.resolve("models/" + m.group(1) + ".json"))
                            && !Files.exists(ASSETS.resolve("textures/" + m.group(1) + ".png"))) {
                        missing.add(file + " -> " + m.group(1));
                    }
                }
            }
        }
        assertEquals(List.of(), missing);
    }

    @Test
    void everyItemHasANameAndAllLanguagesShareTheSameKeys() throws IOException {
        Set<String> base = keys(ASSETS.resolve("lang/en_us.json"));
        for (Path file : jsonFiles(ASSETS.resolve("lang"))) {
            assertEquals(base, keys(file), file.toString());
        }
        for (Path file : jsonFiles(ASSETS.resolve("items"))) {
            String name = file.getFileName().toString().replace(".json", "");
            assertTrue(base.contains("item." + ID + "." + name) || base.contains("block." + ID + "." + name), name);
        }
    }

    @Test
    void everySoundHasItsFileAndSubtitle() throws IOException {
        Set<String> texts = keys(ASSETS.resolve("lang/en_us.json"));
        JsonObject sounds = JsonParser.parseString(Files.readString(ASSETS.resolve("sounds.json"))).getAsJsonObject();
        for (String myth : MYTHS) {
            for (String voice : List.of("ambient", "hurt", "death", "omen", "special", "leave")) {
                JsonObject sound = sounds.getAsJsonObject("entity." + myth + "." + voice);
                assertTrue(texts.contains(sound.get("subtitle").getAsString()), myth + " " + voice);
                sound.getAsJsonArray("sounds").forEach(file -> assertTrue(
                        Files.exists(ASSETS.resolve("sounds/" + file.getAsString().replace(ID + ":", "") + ".ogg")), file.toString()));
            }
        }
    }

    @Test
    void everyMythHasItsTrailBiomesAndMessages() throws IOException {
        Set<String> texts = keys(ASSETS.resolve("lang/en_us.json"));
        for (String myth : MYTHS) {
            assertTrue(Files.exists(ASSETS.resolve("particles/" + myth + "_print.json")), myth);
            assertTrue(Files.exists(ROOT.resolve("data/" + ID + "/tags/worldgen/biome/haunted_by/" + myth + ".json")), myth);
            assertTrue(texts.containsAll(List.of("haunting." + ID + "." + myth + ".omen", "haunting." + ID + "." + myth + ".warded")), myth);
        }
    }

    @Test
    void everyBlockDropsSomething() throws IOException {
        for (Path file : jsonFiles(ASSETS.resolve("blockstates"))) {
            assertTrue(Files.exists(ROOT.resolve("data/" + ID + "/loot_table/blocks/" + file.getFileName())), file.toString());
        }
    }

    private static Set<String> keys(Path file) throws IOException {
        return JsonParser.parseString(Files.readString(file)).getAsJsonObject().keySet();
    }

    private static List<Path> jsonFiles(Path folder) throws IOException {
        if (!Files.exists(folder)) {
            return List.of();
        }
        try (Stream<Path> files = Files.walk(folder)) {
            return files.filter(f -> f.toString().endsWith(".json")).toList();
        }
    }
}
