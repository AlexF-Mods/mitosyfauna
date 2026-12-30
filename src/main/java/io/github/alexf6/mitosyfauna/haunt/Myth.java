package io.github.alexf6.mitosyfauna.haunt;

import io.github.alexf6.mitosyfauna.MitosYFaunaMod;
import io.github.alexf6.mitosyfauna.ModParticles;
import io.github.alexf6.mitosyfauna.ModSounds;
import io.github.alexf6.mitosyfauna.entity.ModEntities;
import io.github.alexf6.mitosyfauna.entity.MythBossEntity;
import net.minecraft.core.Holder;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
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
    SOMBRERON(ModEntities.SOMBRERON, ModSounds.SOMBRERON, new Trail(ModParticles.SOMBRERON_PRINT, 0.7, 0.24), Ward.HAT);

    /** Huella, bloques entre pisadas y separación de los pies. */
    public record Trail(SimpleParticleType print, double stride, double side) {
    }

    private final EntityType<? extends MythBossEntity> entity;
    private final ModSounds.Voice voice;
    private final Trail trail;
    private final Ward ward;
    private final TagKey<Biome> biomes;
    private final ResourceKey<LootTable> treasure;

    Myth(EntityType<? extends MythBossEntity> entity, ModSounds.Voice voice, Trail trail, Ward ward) {
        this.entity = entity;
        this.voice = voice;
        this.trail = trail;
        this.ward = ward;
        this.biomes = TagKey.create(Registries.BIOME, MitosYFaunaMod.id("haunted_by/" + key()));
        this.treasure = ResourceKey.create(Registries.LOOT_TABLE, MitosYFaunaMod.id("chests/" + key() + "_treasure"));
    }

    public static List<Myth> haunting(Holder<Biome> biome) {
        return Arrays.stream(values()).filter(myth -> biome.is(myth.biomes)).toList();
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
    }

    public Component omenMessage() {
        return message("omen");
    }

    private Component message(String kind) {
        return Component.translatable("haunting.mitosyfauna." + key() + "." + kind);
    }

    private String key() {
        return name().toLowerCase(Locale.ROOT);
    }
}
