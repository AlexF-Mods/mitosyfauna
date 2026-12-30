package io.github.alexf6.mitosyfauna.entity;

import io.github.alexf6.mitosyfauna.MitosYFaunaMod;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;

/**
 * Registro centralizado de los mitos y del chorro de agua del Mohán.
 */
public final class ModEntities {

    // Mitos y leyendas nocturnos
    public static final EntityType<MohanEntity> MOHAN = register(
            "mohan",
            EntityType.Builder.of(MohanEntity::new, MobCategory.MONSTER)
                    .sized(0.85F, 1.95F)
                    .clientTrackingRange(10)
    );

    public static final EntityType<PatasolaEntity> PATASOLA = register(
            "patasola",
            EntityType.Builder.of(PatasolaEntity::new, MobCategory.MONSTER)
                    .sized(0.75F, 1.9F)
                    .clientTrackingRange(10)
    );

    public static final EntityType<LloronaEntity> LLORONA = register(
            "llorona",
            EntityType.Builder.of(LloronaEntity::new, MobCategory.MONSTER)
                    .sized(0.75F, 1.95F)
                    .clientTrackingRange(10)
    );

    public static final EntityType<SombreronEntity> SOMBRERON = register(
            "sombreron",
            EntityType.Builder.of(SombreronEntity::new, MobCategory.MONSTER)
                    .sized(0.8F, 2.75F)
                    .clientTrackingRange(10)
    );

    public static final EntityType<MadremonteEntity> MADREMONTE = register(
            "madremonte",
            EntityType.Builder.of(MadremonteEntity::new, MobCategory.MONSTER)
                    // Más baja que su modelo: así cabe bajo las copas y las hojas la atraviesan
                    .sized(0.95F, 1.95F)
                    .clientTrackingRange(10)
    );

    public static final EntityType<SilbonEntity> SILBON = register(
            "silbon",
            EntityType.Builder.of(SilbonEntity::new, MobCategory.MONSTER)
                    .sized(0.8F, 2.9F)
                    .clientTrackingRange(10)
    );

    public static final EntityType<CandilejaEntity> CANDILEJA = register(
            "candileja",
            EntityType.Builder.of(CandilejaEntity::new, MobCategory.MONSTER)
                    .sized(0.95F, 1.4F)
                    .fireImmune()
                    .clientTrackingRange(10)
    );

    public static final EntityType<HombreCaimanEntity> HOMBRE_CAIMAN = register(
            "hombre_caiman",
            EntityType.Builder.of(HombreCaimanEntity::new, MobCategory.MONSTER)
                    .sized(0.95F, 1.95F)
                    .clientTrackingRange(10)
    );

    // Chorro de agua del Mohán
    public static final EntityType<FolkProjectile> FOLK_PROJECTILE = register(
            "folk_projectile",
            EntityType.Builder.<FolkProjectile>of(FolkProjectile::new, MobCategory.MISC)
                    .sized(0.35F, 0.35F)
                    .clientTrackingRange(8)
                    .updateInterval(10)
    );

    private ModEntities() {
    }

    private static <T extends Entity> EntityType<T> register(String name, EntityType.Builder<T> builder) {
        ResourceKey<EntityType<?>> key = ResourceKey.create(Registries.ENTITY_TYPE, MitosYFaunaMod.id(name));
        return Registry.register(BuiltInRegistries.ENTITY_TYPE, key, builder.build(key));
    }

    public static void init() {
        FabricDefaultAttributeRegistry.register(MOHAN, MohanEntity.createAttributes());
        FabricDefaultAttributeRegistry.register(PATASOLA, PatasolaEntity.createAttributes());
        FabricDefaultAttributeRegistry.register(LLORONA, LloronaEntity.createAttributes());
        FabricDefaultAttributeRegistry.register(SOMBRERON, SombreronEntity.createAttributes());
        FabricDefaultAttributeRegistry.register(MADREMONTE, MadremonteEntity.createAttributes());
        FabricDefaultAttributeRegistry.register(SILBON, SilbonEntity.createAttributes());
        FabricDefaultAttributeRegistry.register(CANDILEJA, CandilejaEntity.createAttributes());
        FabricDefaultAttributeRegistry.register(HOMBRE_CAIMAN, HombreCaimanEntity.createAttributes());
    }
}
