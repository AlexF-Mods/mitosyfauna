package io.github.alexf6.mitosyfauna;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.regex.MatchResult;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Stream;
import java.util.zip.GZIPInputStream;
import org.junit.jupiter.api.Test;

/** Referencias rotas entre modelos, texturas y traducciones: se detectan aquí, no jugando. */
class ResourcesTest {

    private static final String ID = "mitosyfauna";
    private static final List<String> MYTHS = List.of("mohan", "patasola", "llorona", "sombreron", "madremonte", "silbon", "candileja", "hombre_caiman");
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
            assertTrue(Files.exists(ROOT.resolve("data/" + ID + "/loot_table/entities/" + myth + ".json")), myth);
            assertTrue(Files.exists(ROOT.resolve("data/" + ID + "/tags/worldgen/biome/haunted_by/" + myth + ".json")), myth);
            assertTrue(texts.containsAll(List.of("haunting." + ID + "." + myth + ".omen", "haunting." + ID + "." + myth + ".warded")), myth);
        }
    }

    /** Una estructura con un botín o un libro que no existe se genera igual, pero vacía: hay que verlo aquí. */
    @Test
    void lairsUseLootAndBooksThatExist() throws IOException {
        Set<String> texts = keys(ASSETS.resolve("lang/en_us.json"));
        for (String lair : List.of("mohan_cave", "abandoned_house")) {
            for (String part : List.of("structure", "structure_set", "template_pool")) {
                assertTrue(Files.exists(ROOT.resolve("data/" + ID + "/worldgen/" + part + "/" + lair + ".json")), lair + " " + part);
            }
            String nbt;
            try (InputStream in = new GZIPInputStream(Files.newInputStream(ROOT.resolve("data/" + ID + "/structure/" + lair + ".nbt")))) {
                nbt = new String(in.readAllBytes(), StandardCharsets.ISO_8859_1);
            }
            List<String> loot = Pattern.compile(ID + ":chests/[a-z_]+").matcher(nbt).results().map(MatchResult::group).toList();
            assertEquals(2, loot.size(), lair);
            loot.forEach(table -> assertTrue(
                    Files.exists(ROOT.resolve("data/" + ID + "/loot_table/" + table.replace(ID + ":", "") + ".json")), table));
            List<String> pages = Pattern.compile("book\\." + ID + "\\.[a-z]+\\.(title|\\d)").matcher(nbt).results().map(MatchResult::group).toList();
            assertTrue(pages.size() > 1 && texts.containsAll(pages), pages.toString());
        }
    }

    @Test
    void everyBlockDropsSomething() throws IOException {
        for (Path file : jsonFiles(ASSETS.resolve("blockstates"))) {
            assertTrue(Files.exists(ROOT.resolve("data/" + ID + "/loot_table/blocks/" + file.getFileName())), file.toString());
        }
    }

    @Test
    void everyAdvancementHasTextsAndAnExistingParent() throws IOException {
        Path folder = ROOT.resolve("data/" + ID + "/advancement");
        Set<String> texts = keys(ASSETS.resolve("lang/en_us.json"));
        for (Path file : jsonFiles(folder)) {
            String name = file.getFileName().toString().replace(".json", "");
            assertTrue(texts.contains("advancements." + ID + "." + name + ".title"), name);
            assertTrue(texts.contains("advancements." + ID + "." + name + ".description"), name);
            JsonObject advancement = JsonParser.parseString(Files.readString(file)).getAsJsonObject();
            if (advancement.has("parent")) {
                String parent = advancement.get("parent").getAsString().replace(ID + ":", "");
                assertTrue(Files.exists(folder.resolve(parent + ".json")), name);
            }
        }
        for (String myth : MYTHS) {
            assertTrue(Files.exists(folder.resolve("calm_" + myth + ".json")), myth);
        }
        for (String all : List.of("calm_all", "defeat_all")) {
            JsonObject criteria = JsonParser.parseString(Files.readString(folder.resolve(all + ".json"))).getAsJsonObject().getAsJsonObject("criteria");
            assertEquals(Set.copyOf(MYTHS), criteria.keySet(), all);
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
