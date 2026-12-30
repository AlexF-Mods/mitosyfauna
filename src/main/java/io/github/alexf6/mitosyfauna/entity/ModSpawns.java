package io.github.alexf6.mitosyfauna.entity;

import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.minecraft.tags.BiomeTags;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.SpawnPlacementTypes;
import net.minecraft.world.entity.SpawnPlacements;
import net.minecraft.world.level.biome.Biomes;
import net.minecraft.world.level.levelgen.Heightmap;

/**
 * Registra las reglas de colocación ({@link SpawnPlacements}) y distribución por biomas
 * para los mitos nocturnos.
 */
public final class ModSpawns {

    private ModSpawns() {
    }

    public static void init() {
        registerPlacements();
        registerBiomes();
    }

    private static void registerPlacements() {
        SpawnPlacements.register(ModEntities.MOHAN, SpawnPlacementTypes.ON_GROUND,
                Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, MythBossEntity::checkNocturnalMythSpawnRules);
        SpawnPlacements.register(ModEntities.PATASOLA, SpawnPlacementTypes.ON_GROUND,
                Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, MythBossEntity::checkNocturnalMythSpawnRules);
        SpawnPlacements.register(ModEntities.LLORONA, SpawnPlacementTypes.ON_GROUND,
                Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, MythBossEntity::checkNocturnalMythSpawnRules);
        SpawnPlacements.register(ModEntities.SOMBRERON, SpawnPlacementTypes.ON_GROUND,
                Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, MythBossEntity::checkNocturnalMythSpawnRules);
    }

    private static void registerBiomes() {
        // Mitos nocturnos
        BiomeModifications.addSpawn(
                BiomeSelectors.tag(BiomeTags.IS_RIVER)
                        .or(BiomeSelectors.includeByKey(Biomes.SWAMP, Biomes.MANGROVE_SWAMP)),
                MobCategory.MONSTER, ModEntities.MOHAN, 5, 1, 1
        );
        BiomeModifications.addSpawn(
                BiomeSelectors.tag(BiomeTags.IS_FOREST)
                        .or(BiomeSelectors.includeByKey(Biomes.DARK_FOREST, Biomes.OLD_GROWTH_BIRCH_FOREST, Biomes.OLD_GROWTH_PINE_TAIGA)),
                MobCategory.MONSTER, ModEntities.PATASOLA, 5, 1, 1
        );
        BiomeModifications.addSpawn(
                BiomeSelectors.tag(BiomeTags.IS_RIVER)
                        .or(BiomeSelectors.includeByKey(Biomes.SWAMP, Biomes.MANGROVE_SWAMP, Biomes.DARK_FOREST)),
                MobCategory.MONSTER, ModEntities.LLORONA, 5, 1, 1
        );
        BiomeModifications.addSpawn(
                BiomeSelectors.includeByKey(Biomes.PLAINS, Biomes.SUNFLOWER_PLAINS, Biomes.SAVANNA)
                        .or(BiomeSelectors.tag(BiomeTags.IS_FOREST)),
                MobCategory.MONSTER, ModEntities.SOMBRERON, 5, 1, 1
        );
    }

}
