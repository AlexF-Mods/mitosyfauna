package io.github.alexf6.mitosyfauna.client.renderer;

import net.minecraft.client.model.EntityModel;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.EyesLayer;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.resources.Identifier;

/** Dibuja encima del modelo las partes que brillan en la oscuridad: ojos, lágrimas, brasa o estrellas. */
public class GlowLayer<M extends EntityModel<FolkRenderState>> extends EyesLayer<FolkRenderState, M> {

    private final RenderType renderType;

    public GlowLayer(RenderLayerParent<FolkRenderState, M> parent, Identifier texture) {
        super(parent);
        this.renderType = RenderTypes.eyes(texture);
    }

    @Override
    public RenderType renderType() {
        return renderType;
    }
}
