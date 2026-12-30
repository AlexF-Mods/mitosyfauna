package io.github.alexf6.mitosyfauna.client;

import io.github.alexf6.mitosyfauna.client.model.CandilejaModel;
import io.github.alexf6.mitosyfauna.client.model.HombreCaimanModel;
import io.github.alexf6.mitosyfauna.client.model.LloronaModel;
import io.github.alexf6.mitosyfauna.client.model.MadremonteModel;
import io.github.alexf6.mitosyfauna.client.model.MohanModel;
import io.github.alexf6.mitosyfauna.client.model.PatasolaModel;
import io.github.alexf6.mitosyfauna.client.model.SilbonModel;
import io.github.alexf6.mitosyfauna.client.model.SombreronModel;
import io.github.alexf6.mitosyfauna.client.renderer.FolkMobRenderer;
import io.github.alexf6.mitosyfauna.client.renderer.WaterJetRenderer;
import io.github.alexf6.mitosyfauna.entity.CandilejaEntity;
import io.github.alexf6.mitosyfauna.entity.ModEntities;
import io.github.alexf6.mitosyfauna.ModParticles;
import io.github.alexf6.mitosyfauna.client.particle.PrintParticle;
import io.github.alexf6.mitosyfauna.client.particle.RoadCandleParticle;
import io.github.alexf6.mitosyfauna.haunt.Myth;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.particle.v1.ParticleProviderRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.ModelLayerRegistry;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.lighting.LightEngine;

/**
 * Inicializador cliente de Mitos y Fauna: registra capas geométricas 3D y renderizadores de entidades.
 */
public class MitosYFaunaClient implements ClientModInitializer {

    @Override
    public void onInitializeClient() {
        ModelLayerRegistry.registerModelLayer(MohanModel.LAYER, MohanModel::createBodyLayer);
        ModelLayerRegistry.registerModelLayer(PatasolaModel.LAYER, PatasolaModel::createBodyLayer);
        ModelLayerRegistry.registerModelLayer(LloronaModel.LAYER, LloronaModel::createBodyLayer);
        ModelLayerRegistry.registerModelLayer(SombreronModel.LAYER, SombreronModel::createBodyLayer);
        ModelLayerRegistry.registerModelLayer(MadremonteModel.LAYER, MadremonteModel::createBodyLayer);
        ModelLayerRegistry.registerModelLayer(SilbonModel.LAYER, SilbonModel::createBodyLayer);
        ModelLayerRegistry.registerModelLayer(CandilejaModel.LAYER, CandilejaModel::createBodyLayer);
        ModelLayerRegistry.registerModelLayer(HombreCaimanModel.LAYER, HombreCaimanModel::createBodyLayer);
        ModelLayerRegistry.registerModelLayer(WaterJetRenderer.LAYER, WaterJetRenderer::createLayer);

        ParticleProviderRegistry particles = ParticleProviderRegistry.getInstance();
        for (Myth myth : Myth.values()) {
            particles.register(myth.trail().print(), PrintParticle::provider);
        }
        particles.register(ModParticles.ROAD_CANDLE, RoadCandleParticle::provider);

        EntityRendererRegistry.register(ModEntities.MOHAN, ctx -> new FolkMobRenderer<>(
                ctx, new MohanModel(ctx.bakeLayer(MohanModel.LAYER)), 0.75F, "mohan",
                (entity, state) -> state.holdingStolen = entity.isHoldingStolenItem()
        ));
        EntityRendererRegistry.register(ModEntities.PATASOLA, ctx -> new FolkMobRenderer<>(
                ctx, new PatasolaModel(ctx.bakeLayer(PatasolaModel.LAYER)), 0.45F, "patasola", (entity, state) -> { }
        ));
        EntityRendererRegistry.register(ModEntities.LLORONA, ctx -> new FolkMobRenderer<>(
                ctx, new LloronaModel(ctx.bakeLayer(LloronaModel.LAYER)), 0.4F, "llorona", (entity, state) -> { }
        ));
        EntityRendererRegistry.register(ModEntities.SOMBRERON, ctx -> new FolkMobRenderer<>(
                ctx, new SombreronModel(ctx.bakeLayer(SombreronModel.LAYER)), 0.6F, "sombreron",
                (entity, state) -> state.angry = entity.isAngry()
        ));

        EntityRendererRegistry.register(ModEntities.MADREMONTE, ctx -> new FolkMobRenderer<>(
                ctx, new MadremonteModel(ctx.bakeLayer(MadremonteModel.LAYER)), 0.8F, "madremonte", (entity, state) -> { }
        ));
        EntityRendererRegistry.register(ModEntities.SILBON, ctx -> new FolkMobRenderer<>(
                ctx, new SilbonModel(ctx.bakeLayer(SilbonModel.LAYER)), 0.5F, "silbon", (entity, state) -> { }
        ));
        EntityRendererRegistry.register(ModEntities.CANDILEJA, ctx -> new FolkMobRenderer<CandilejaEntity, CandilejaModel>(
                ctx, new CandilejaModel(ctx.bakeLayer(CandilejaModel.LAYER)), 0.4F, "candileja", (entity, state) -> { }
        ) {
            /** Es una hoguera: se ve igual de día que de noche. */
            @Override
            protected int getBlockLightLevel(CandilejaEntity entity, BlockPos pos) {
                return LightEngine.MAX_LEVEL;
            }
        });
        EntityRendererRegistry.register(ModEntities.HOMBRE_CAIMAN, ctx -> new FolkMobRenderer<>(
                ctx, new HombreCaimanModel(ctx.bakeLayer(HombreCaimanModel.LAYER)), 0.7F, "hombre_caiman", (entity, state) -> { }
        ));

        EntityRendererRegistry.register(ModEntities.FOLK_PROJECTILE, WaterJetRenderer::new);
    }
}
