package io.github.alexf6.mitosyfauna.client.particle;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.ParticleProvider;
import net.minecraft.client.particle.SingleQuadParticle;
import net.minecraft.client.particle.SpriteSet;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.util.LightCoordsUtil;

/** Vela que el Sombrerón deja al borde del camino. Se apaga con humo a los 25 s. */
public final class RoadCandleParticle extends SingleQuadParticle {

    private static final int LIFETIME_TICKS = 500;
    private static final float HALF_SIZE = 0.3F;

    private RoadCandleParticle(ClientLevel level, double x, double y, double z, TextureAtlasSprite sprite) {
        super(level, x, y, z, sprite);
        this.lifetime = LIFETIME_TICKS;
        this.quadSize = HALF_SIZE;
    }

    public static ParticleProvider<SimpleParticleType> provider(SpriteSet sprites) {
        return (type, level, x, y, z, xd, yd, zd, random) -> new RoadCandleParticle(level, x, y, z, sprites.get(random));
    }

    @Override
    public void tick() {
        xo = x;
        yo = y;
        zo = z;
        if (++age >= lifetime) {
            level.addParticle(ParticleTypes.SMOKE, x, y + HALF_SIZE, z, 0, 0.02, 0);
            remove();
        }
    }

    @Override
    public FacingCameraMode getFacingCameraMode() {
        return FacingCameraMode.LOOKAT_Y;
    }

    @Override
    protected int getLightCoords(float partialTick) {
        return LightCoordsUtil.FULL_BRIGHT;
    }

    @Override
    protected Layer getLayer() {
        return Layer.OPAQUE;
    }
}
