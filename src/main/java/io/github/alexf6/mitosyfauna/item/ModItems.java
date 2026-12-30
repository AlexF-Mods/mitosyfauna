package io.github.alexf6.mitosyfauna.item;

import io.github.alexf6.mitosyfauna.MitosYFaunaMod;
import io.github.alexf6.mitosyfauna.entity.ModEntities;
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTab;
import net.minecraft.core.Registry;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.SpawnEggItem;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.minecraft.world.item.component.Weapon;
import net.minecraft.world.item.equipment.Equippable;

import java.util.List;
import java.util.function.Function;
import java.util.stream.Stream;

/** Registro de las reliquias de los mitos y sus huevos generadores. */
public final class ModItems {

    /** Lo que el Mohán no se atreve a robar. */
    public static final TagKey<Item> RELICS = TagKey.create(Registries.ITEM, MitosYFaunaMod.id("relics"));

    // Reliquias de los mitos nocturnos
    public static final Item MOHAN_AMULET = register("mohan_amulet",
            p -> new FolkLoreItem(p.stacksTo(1), "item.mitosyfauna.mohan_amulet.desc", ItemAbilities::useMohanAmulet));
    public static final Item PATASOLA_CLAW = register("patasola_claw",
            p -> new FolkLoreItem(p.stacksTo(1), "item.mitosyfauna.patasola_claw.desc", ItemAbilities::usePatasolaClaw));
    public static final Item LLORONA_TEAR = register("llorona_tear",
            p -> new FolkLoreItem(p.stacksTo(1), "item.mitosyfauna.llorona_tear.desc", ItemAbilities::useLloronaTear));
    public static final Item MADREMONTE_ORCHID = register("madremonte_orchid",
            p -> new FolkLoreItem(p.stacksTo(1), "item.mitosyfauna.madremonte_orchid.desc", ItemAbilities::useMadremonteOrchid));
    public static final Item CANDILEJA_EMBER = register("candileja_ember",
            p -> new FolkLoreItem(p.stacksTo(1).fireResistant(), "item.mitosyfauna.candileja_ember.desc", ItemAbilities::useCandilejaEmber));
    public static final Item CAIMAN_FLASK = register("caiman_flask",
            p -> new FolkLoreItem(p.stacksTo(1), "item.mitosyfauna.caiman_flask.desc", ItemAbilities::useCaimanFlask));

    // Para tratar con los mitos
    public static final Item TOBACCO = register("tobacco",
            p -> new FolkLoreItem(p, "item.mitosyfauna.tobacco.desc"));
    public static final Item SOUL_CANDLE = register("soul_candle",
            p -> new FolkLoreItem(p.stacksTo(16), "item.mitosyfauna.soul_candle.desc", ItemAbilities::useSoulCandle));

    // Reliquia equipable
    public static final Item SOMBRERON_HAT = registerEquippable(
            "sombreron_hat", EquipmentSlot.HEAD, 280);

    // Reliquia de combate: 7 de daño y 1.2 golpes por segundo
    public static final Item SILBON_FEMUR = register("silbon_femur",
            p -> new BoneClubItem(p.durability(450).repairable(Items.BONE).enchantable(12)
                    .component(DataComponents.WEAPON, new Weapon(1))
                    .attributes(ItemAttributeModifiers.builder()
                            .add(Attributes.ATTACK_DAMAGE, new AttributeModifier(Item.BASE_ATTACK_DAMAGE_ID, 6.0,
                                    AttributeModifier.Operation.ADD_VALUE), EquipmentSlotGroup.MAINHAND)
                            .add(Attributes.ATTACK_SPEED, new AttributeModifier(Item.BASE_ATTACK_SPEED_ID, -2.8,
                                    AttributeModifier.Operation.ADD_VALUE), EquipmentSlotGroup.MAINHAND)
                            .build()),
                    "item.mitosyfauna.silbon_femur.desc"));

    // Huevos generadores
    public static final Item MOHAN_SPAWN_EGG = registerSpawnEgg("mohan_spawn_egg", ModEntities.MOHAN);
    public static final Item PATASOLA_SPAWN_EGG = registerSpawnEgg("patasola_spawn_egg", ModEntities.PATASOLA);
    public static final Item LLORONA_SPAWN_EGG = registerSpawnEgg("llorona_spawn_egg", ModEntities.LLORONA);
    public static final Item SOMBRERON_SPAWN_EGG = registerSpawnEgg("sombreron_spawn_egg", ModEntities.SOMBRERON);
    public static final Item MADREMONTE_SPAWN_EGG = registerSpawnEgg("madremonte_spawn_egg", ModEntities.MADREMONTE);
    public static final Item SILBON_SPAWN_EGG = registerSpawnEgg("silbon_spawn_egg", ModEntities.SILBON);
    public static final Item CANDILEJA_SPAWN_EGG = registerSpawnEgg("candileja_spawn_egg", ModEntities.CANDILEJA);
    public static final Item HOMBRE_CAIMAN_SPAWN_EGG = registerSpawnEgg("hombre_caiman_spawn_egg", ModEntities.HOMBRE_CAIMAN);

    public static final ResourceKey<CreativeModeTab> TAB_KEY = ResourceKey.create(
            Registries.CREATIVE_MODE_TAB,
            MitosYFaunaMod.id("mitosyfauna")
    );

    private static final List<Item> MATERIAL_ITEMS = List.of(
            MOHAN_AMULET,
            PATASOLA_CLAW,
            LLORONA_TEAR,
            MADREMONTE_ORCHID,
            CANDILEJA_EMBER,
            CAIMAN_FLASK,
            TOBACCO,
            SOUL_CANDLE
    );
    private static final List<Item> GEAR_ITEMS = List.of(
            SOMBRERON_HAT,
            SILBON_FEMUR
    );
    private static final List<Item> SPAWN_EGG_ITEMS = List.of(
            MOHAN_SPAWN_EGG,
            PATASOLA_SPAWN_EGG,
            LLORONA_SPAWN_EGG,
            SOMBRERON_SPAWN_EGG,
            MADREMONTE_SPAWN_EGG,
            SILBON_SPAWN_EGG,
            CANDILEJA_SPAWN_EGG,
            HOMBRE_CAIMAN_SPAWN_EGG
    );
    private static final List<Item> ALL_ITEMS = Stream.of(MATERIAL_ITEMS, GEAR_ITEMS, SPAWN_EGG_ITEMS)
            .flatMap(List::stream)
            .toList();

    private ModItems() {
    }

    /** Sin textura de armadura: vanilla dibuja en la cabeza el modelo del propio ítem. */
    private static Item registerEquippable(
            String name,
            EquipmentSlot slot,
            int durability
    ) {
        return register(name, props -> new FolkLoreItem(
                props.stacksTo(1)
                        .durability(durability)
                        .component(
                                DataComponents.EQUIPPABLE,
                                Equippable.builder(slot)
                                        .setEquipSound(SoundEvents.ARMOR_EQUIP_LEATHER)
                                        .build()
                        ),
                "item.mitosyfauna." + name + ".desc"
        ));
    }

    private static Item registerSpawnEgg(String name, EntityType<? extends Mob> entityType) {
        ResourceKey<Item> key = ResourceKey.create(Registries.ITEM, MitosYFaunaMod.id(name));
        return Registry.register(
                BuiltInRegistries.ITEM,
                key,
                new SpawnEggItem(new Item.Properties().spawnEgg(entityType).setId(key))
        );
    }

    private static Item register(String name, Function<Item.Properties, Item> factory) {
        ResourceKey<Item> key = ResourceKey.create(Registries.ITEM, MitosYFaunaMod.id(name));
        return Registry.register(BuiltInRegistries.ITEM, key, factory.apply(new Item.Properties().setId(key)));
    }

    public static void init() {
        Registry.register(
                BuiltInRegistries.CREATIVE_MODE_TAB,
                TAB_KEY,
                FabricCreativeModeTab.builder()
                        .icon(() -> new ItemStack(SOMBRERON_HAT))
                        .title(Component.translatable("itemGroup.mitosyfauna.mitosyfauna"))
                        .displayItems((params, output) -> ALL_ITEMS.forEach(output::accept))
                        .build()
        );

        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.INGREDIENTS)
                .register(tab -> MATERIAL_ITEMS.forEach(tab::accept));
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.COMBAT)
                .register(tab -> GEAR_ITEMS.forEach(tab::accept));
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.SPAWN_EGGS)
                .register(tab -> SPAWN_EGG_ITEMS.forEach(tab::accept));
    }
}
