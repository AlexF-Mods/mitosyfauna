package io.github.alexf6.mitosyfauna.client;

import io.github.alexf6.mitosyfauna.MitosYFaunaMod;
import io.github.alexf6.mitosyfauna.client.model.LloronaModel;
import io.github.alexf6.mitosyfauna.client.model.MohanModel;
import io.github.alexf6.mitosyfauna.client.model.PatasolaModel;
import io.github.alexf6.mitosyfauna.client.model.SombreronModel;
import io.github.alexf6.mitosyfauna.client.renderer.FolkMobRenderer;
import io.github.alexf6.mitosyfauna.client.renderer.WaterJetRenderer;
import io.github.alexf6.mitosyfauna.entity.ModEntities;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.ModelLayerRegistry;
import net.minecraft.resources.Identifier;

/**
 * Inicializador cliente de Mitos y Fauna: registra capas geométricas 3D y renderizadores de entidades.
 */
public class MitosYFaunaClient implements ClientModInitializer {

    private static final Identifier MOHAN_TEX = MitosYFaunaMod.id("textures/entity/mohan.png");
    private static final Identifier PATASOLA_TEX = MitosYFaunaMod.id("textures/entity/patasola.png");
    private static final Identifier LLORONA_TEX = MitosYFaunaMod.id("textures/entity/llorona.png");
    private static final Identifier SOMBRERON_TEX = MitosYFaunaMod.id("textures/entity/sombreron.png");

    @Override
    public void onInitializeClient() {
        ModelLayerRegistry.registerModelLayer(MohanModel.LAYER, MohanModel::createBodyLayer);
        ModelLayerRegistry.registerModelLayer(PatasolaModel.LAYER, PatasolaModel::createBodyLayer);
        ModelLayerRegistry.registerModelLayer(LloronaModel.LAYER, LloronaModel::createBodyLayer);
        ModelLayerRegistry.registerModelLayer(SombreronModel.LAYER, SombreronModel::createBodyLayer);
        ModelLayerRegistry.registerModelLayer(WaterJetRenderer.LAYER, WaterJetRenderer::createLayer);

        EntityRendererRegistry.register(ModEntities.MOHAN, ctx -> new FolkMobRenderer<>(
                ctx, new MohanModel(ctx.bakeLayer(MohanModel.LAYER)), 0.55F,
                state -> MOHAN_TEX,
                (entity, state) -> state.holdingStolen = entity.isHoldingStolenItem()
        ));
        EntityRendererRegistry.register(ModEntities.PATASOLA, ctx -> new FolkMobRenderer<>(
                ctx, new PatasolaModel(ctx.bakeLayer(PatasolaModel.LAYER)), 0.45F, PATASOLA_TEX
        ));
        EntityRendererRegistry.register(ModEntities.LLORONA, ctx -> new FolkMobRenderer<>(
                ctx, new LloronaModel(ctx.bakeLayer(LloronaModel.LAYER)), 0.5F, LLORONA_TEX
        ));
        EntityRendererRegistry.register(ModEntities.SOMBRERON, ctx -> new FolkMobRenderer<>(
                ctx, new SombreronModel(ctx.bakeLayer(SombreronModel.LAYER)), 0.55F,
                state -> SOMBRERON_TEX,
                (entity, state) -> state.angry = entity.isAngry()
        ));

        EntityRendererRegistry.register(ModEntities.FOLK_PROJECTILE, WaterJetRenderer::new);
    }
}
