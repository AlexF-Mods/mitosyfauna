package io.github.alexf6.mitosyfauna.client.renderer;

import io.github.alexf6.mitosyfauna.logic.IdleMotion;
import io.github.alexf6.mitosyfauna.MitosYFaunaMod;
import io.github.alexf6.mitosyfauna.entity.MythBossEntity;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.Identifier;
import net.minecraft.world.phys.AABB;

import java.util.function.BiConsumer;

/**
 * Renderizador genérico reutilizable para los mobs de Mitos y Fauna.
 * Evita duplicar clases boilerplate manteniendo la extracción segura hacia {@link FolkRenderState}.
 */
public class FolkMobRenderer<T extends MythBossEntity, M extends EntityModel<FolkRenderState>>
        extends MobRenderer<T, FolkRenderState, M> {

    private final Identifier texture;
    private final BiConsumer<T, FolkRenderState> extraExtractor;

    /** {@code name} es el de los archivos {@code textures/entity/<name>.png} y {@code <name>_glow.png}. */
    public FolkMobRenderer(
            EntityRendererProvider.Context context,
            M model,
            float shadowRadius,
            String name,
            BiConsumer<T, FolkRenderState> extraExtractor
    ) {
        super(context, model, shadowRadius);
        this.texture = MitosYFaunaMod.id("textures/entity/" + name + ".png");
        this.extraExtractor = extraExtractor;
        addLayer(new GlowLayer<>(this, MitosYFaunaMod.id("textures/entity/" + name + "_glow.png")));
    }

    @Override
    public FolkRenderState createRenderState() {
        return new FolkRenderState();
    }

    @Override
    public void extractRenderState(T entity, FolkRenderState state, float partialTick) {
        super.extractRenderState(entity, state, partialTick);
        state.idleTicks = IdleMotion.desync(state.ageInTicks, entity.getId());
        state.angry = entity.isAggressive();
        state.holdingStolen = false;
        state.swing = entity.getSwingAnimation(partialTick);
        state.specialTicks = entity.specialTicks(partialTick);
        state.swimAmount = entity.swimAmount(partialTick);
        extraExtractor.accept(entity, state);
    }

    /** Los sombreros y brazos sobresalen de la caja de choque: sin este margen el mito desaparece al mirarlo de cerca. */
    @Override
    protected AABB getBoundingBoxForCulling(T entity, float partialTick) {
        return super.getBoundingBoxForCulling(entity, partialTick).inflate(1.5);
    }

    @Override
    public Identifier getTextureLocation(FolkRenderState state) {
        return texture;
    }
}
