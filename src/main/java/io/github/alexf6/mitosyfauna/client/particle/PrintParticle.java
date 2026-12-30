package io.github.alexf6.mitosyfauna.client.particle;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.ParticleProvider;
import net.minecraft.client.particle.SingleQuadParticle;
import net.minecraft.client.particle.SpriteSet;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.core.particles.SimpleParticleType;
import org.joml.Quaternionf;

/** Huella pintada en el suelo, girada hacia donde camina el mito. Dura 45 s y se desvanece al final. */
public final class PrintParticle extends SingleQuadParticle {

    private static final int LIFETIME_TICKS = 900;
    private static final int FADE_TICKS = 100;
    private static final float HALF_SIZE = 0.28F;

    private final Quaternionf flat;

    private PrintParticle(ClientLevel level, double x, double y, double z, float yaw, TextureAtlasSprite sprite) {
        super(level, x, y, z, sprite);
        this.lifetime = LIFETIME_TICKS;
        this.quadSize = HALF_SIZE;
        this.flat = new Quaternionf().rotateY((float) Math.toRadians(180.0F - yaw)).rotateX((float) (-Math.PI / 2));
    }

    public static ParticleProvider<SimpleParticleType> provider(SpriteSet sprites) {
        return (type, level, x, y, z, yaw, unusedY, unusedZ, random) ->
                new PrintParticle(level, x, y, z, (float) yaw, sprites.get(random));
    }

    @Override
    public void tick() {
        xo = x;
        yo = y;
        zo = z;
        if (++age >= lifetime) {
            remove();
        }
        setAlpha(Math.min(1.0F, (lifetime - age) / (float) FADE_TICKS));
    }

    @Override
    public FacingCameraMode getFacingCameraMode() {
        return (target, camera, partialTick) -> target.set(flat);
    }

    @Override
    protected Layer getLayer() {
        return Layer.TRANSLUCENT;
    }
}
