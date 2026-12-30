package io.github.alexf6.mitosyfauna.haunt;

import io.github.alexf6.mitosyfauna.MitosYFaunaMod;
import io.github.alexf6.mitosyfauna.ModParticles;
import io.github.alexf6.mitosyfauna.ModSounds;
import io.github.alexf6.mitosyfauna.entity.ModEntities;
import io.github.alexf6.mitosyfauna.entity.MythBossEntity;
import io.github.alexf6.mitosyfauna.logic.HauntingPlan;
import net.minecraft.core.Holder;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.storage.loot.LootTable;

import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.Optional;

/**
 * Lo que distingue a cada mito fuera de su pelea: dónde acecha, qué rastro deja y qué lo ahuyenta.
 * Los biomas son la etiqueta {@code mitosyfauna:haunted_by/<mito>}. Añadir un mito es añadir una entrada.
 */
public enum Myth {

    MOHAN(ModEntities.MOHAN, ModSounds.MOHAN, new Trail(ModParticles.MOHAN_PRINT, 0.9, 0.28), Ward.OFFERING),
    PATASOLA(ModEntities.PATASOLA, ModSounds.PATASOLA, new Trail(ModParticles.PATASOLA_PRINT, 1.5, 0.0), Ward.TAMED_COMPANION),
    LLORONA(ModEntities.LLORONA, ModSounds.LLORONA, new Trail(ModParticles.LLORONA_PRINT, 0.8, 0.16), Ward.LIT_CANDLE),
    SOMBRERON(ModEntities.SOMBRERON, ModSounds.SOMBRERON, new Trail(ModParticles.SOMBRERON_PRINT, 0.7, 0.24), Ward.HAT),
    MADREMONTE(ModEntities.MADREMONTE, ModSounds.MADREMONTE, new Trail(ModParticles.MADREMONTE_PRINT, 1.0, 0.35), Ward.SAPLINGS, Lure.FELLED_TREES),
    SILBON(ModEntities.SILBON, ModSounds.SILBON, new Trail(ModParticles.SILBON_PRINT, 1.2, 0.18), Ward.DOG_OR_CHILI, Lure.TRAVELLERS),
    CANDILEJA(ModEntities.CANDILEJA, ModSounds.CANDILEJA, new Trail(ModParticles.CANDILEJA_PRINT, 1.6, 0.0), Ward.SHOUT, Lure.TRAVELLERS),
    HOMBRE_CAIMAN(ModEntities.HOMBRE_CAIMAN, ModSounds.HOMBRE_CAIMAN, new Trail(ModParticles.HOMBRE_CAIMAN_PRINT, 0.9, 0.3), Ward.FOOD);

    /** A quién busca por su cuenta. La vela de ánimas los llama a todos por igual. */
    private enum Lure { ANYONE, TRAVELLERS, FELLED_TREES }

    /** Huella, bloques entre pisadas y separación de los pies. */
    public record Trail(SimpleParticleType print, double stride, double side) {
    }

    private final EntityType<? extends MythBossEntity> entity;
    private final ModSounds.Voice voice;
    private final Trail trail;
    private final Ward ward;
    private final Lure lure;
    private final TagKey<Biome> biomes;
    private final ResourceKey<LootTable> treasure;

    Myth(EntityType<? extends MythBossEntity> entity, ModSounds.Voice voice, Trail trail, Ward ward) {
        this(entity, voice, trail, ward, Lure.ANYONE);
    }

    Myth(EntityType<? extends MythBossEntity> entity, ModSounds.Voice voice, Trail trail, Ward ward, Lure lure) {
        this.entity = entity;
        this.voice = voice;
        this.trail = trail;
        this.ward = ward;
        this.lure = lure;
        this.biomes = TagKey.create(Registries.BIOME, MitosYFaunaMod.id("haunted_by/" + key()));
        this.treasure = ResourceKey.create(Registries.LOOT_TABLE, MitosYFaunaMod.id("chests/" + key() + "_treasure"));
    }

    public static List<Myth> haunting(Holder<Biome> biome) {
        return Arrays.stream(values()).filter(myth -> myth.haunts(biome)).toList();
    }

    boolean haunts(Holder<Biome> biome) {
        return biome.is(biomes);
    }

    /** Si puede tocarle por azar a este jugador. Al que cobra árboles talados lo trae {@link ForestDebt}. */
    boolean comesFor(boolean travelling) {
        return lure == Lure.ANYONE || lure == Lure.TRAVELLERS && travelling;
    }

    /** A qué distancia se oye su señal cuando está a {@code real} bloques: el silbido del Silbón engaña. */
    double soundsFrom(double real) {
        return this == SILBON ? HauntingPlan.decoyDistance(real) : real;
    }

    /** Si puede aparecer en medio del agua, sin suelo firme cerca. */
    boolean risesFromWater() {
        return this == MOHAN || this == HOMBRE_CAIMAN;
    }

    /** Dueño de un cofre sin abrir, según su botín {@code chests/<mito>_treasure}. */
    public static Optional<Myth> guarding(ResourceKey<LootTable> loot) {
        return Arrays.stream(values()).filter(myth -> myth.treasure.equals(loot)).findFirst();
    }

    public EntityType<? extends MythBossEntity> entity() {
        return entity;
    }

    public ModSounds.Voice voice() {
        return voice;
    }

    public Trail trail() {
        return trail;
    }

    /** Si el jugador cumple lo que la leyenda manda para que este mito no lo toque. */
    public boolean isWardedBy(ServerLevel level, Player player) {
        return ward.protects(level, player);
    }

    /** Gasta la protección, si se gasta, y se lo cuenta al jugador. */
    public void acceptWard(ServerLevel level, Player player) {
        ward.accept(level, player);
        player.sendOverlayMessage(message("warded"));
        if (player instanceof ServerPlayer calmer) {
            Achievements.calmed(calmer, this);
        }
    }

    public Component omenMessage() {
        return message("omen");
    }

    private Component message(String kind) {
        return Component.translatable("haunting.mitosyfauna." + key() + "." + kind);
    }

    String key() {
        return name().toLowerCase(Locale.ROOT);
    }
}
