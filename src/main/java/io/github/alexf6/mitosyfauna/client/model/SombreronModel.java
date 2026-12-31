package io.github.alexf6.mitosyfauna.client.model;

import io.github.alexf6.mitosyfauna.logic.IdleMotion;
import io.github.alexf6.mitosyfauna.MitosYFaunaMod;
import io.github.alexf6.mitosyfauna.client.renderer.FolkRenderState;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.util.Mth;

/**
 * El Sombrerón: fantasma de un viejo arriero, con cara de calavera, bigotes enormes, poncho de rayas, farol y un
 * sombrero con velas encendidas. Levanta el farol y abre la boca cuando persigue a alguien.
 */
public class SombreronModel extends EntityModel<FolkRenderState> {

    public static final ModelLayerLocation LAYER = new ModelLayerLocation(MitosYFaunaMod.id("sombreron"), "main");

    private final ModelPart body;
    private final ModelPart guitar;
    private final ModelPart hat;
    private final ModelPart rightMoustache;
    private final ModelPart leftMoustache;
    private final ModelPart lasso;
    private final ModelPart head;
    private final ModelPart jaw;
    private final ModelPart ponchoHem;
    private final ModelPart rightArm;
    private final ModelPart lantern;
    private final ModelPart leftArm;
    private final ModelPart rightLeg;
    private final ModelPart leftLeg;

    public SombreronModel(ModelPart root) {
        super(root);
        this.body = root.getChild("body");
        this.guitar = root.getChild("body").getChild("guitar");
        this.hat = root.getChild("head").getChild("hat");
        this.rightMoustache = root.getChild("head").getChild("moustache").getChild("right_moustache_tip");
        this.leftMoustache = root.getChild("head").getChild("moustache").getChild("left_moustache_tip");
        this.lasso = root.getChild("left_arm").getChild("lasso");
        this.head = root.getChild("head");
        this.jaw = root.getChild("head").getChild("jaw");
        this.ponchoHem = root.getChild("body").getChild("poncho").getChild("poncho_hem");
        this.rightArm = root.getChild("right_arm");
        this.lantern = root.getChild("right_arm").getChild("lantern");
        this.leftArm = root.getChild("left_arm");
        this.rightLeg = root.getChild("right_leg");
        this.leftLeg = root.getChild("left_leg");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();

        root.addOrReplaceChild("right_leg",
                CubeListBuilder.create()
                        .texOffs(96, 69).addBox(-2.0F, -1.0F, -2.0F, 4.0F, 5.0F, 4.0F)
                        .texOffs(54, 69).addBox(-2.5F, 3.0F, -4.0F, 5.0F, 5.0F, 6.0F)
                        .texOffs(32, 90).addBox(-1.5F, 4.0F, 2.0F, 3.0F, 3.0F, 0.0F),
                PartPose.offset(-3.8F, 16.0F, 0.0F));
        root.addOrReplaceChild("left_leg",
                CubeListBuilder.create()
                        .texOffs(96, 69).addBox(-2.0F, -1.0F, -2.0F, 4.0F, 5.0F, 4.0F)
                        .texOffs(54, 69).addBox(-2.5F, 3.0F, -4.0F, 5.0F, 5.0F, 6.0F)
                        .texOffs(32, 90).addBox(-1.5F, 4.0F, 2.0F, 3.0F, 3.0F, 0.0F),
                PartPose.offset(3.8F, 16.0F, 0.0F));
        PartDefinition body = root.addOrReplaceChild("body",
                CubeListBuilder.create()
                        .texOffs(0, 27).addBox(-6.0F, -14.0F, -4.0F, 12.0F, 15.0F, 8.0F),
                PartPose.offset(0.0F, 16.0F, 0.0F));
        PartDefinition poncho = body.addOrReplaceChild("poncho",
                CubeListBuilder.create()
                        .texOffs(0, 50).addBox(-7.5F, 0.0F, -5.0F, 15.0F, 9.0F, 10.0F),
                PartPose.offset(0.0F, -15.5F, 0.0F));
        poncho.addOrReplaceChild("poncho_hem",
                CubeListBuilder.create()
                        .texOffs(40, 27).addBox(-9.0F, 0.0F, -6.5F, 18.0F, 9.0F, 13.0F),
                PartPose.offsetAndRotation(0.0F, 8.0F, 0.0F, 0.03F, 0.0F, 0.0F));
        PartDefinition head = root.addOrReplaceChild("head",
                CubeListBuilder.create()
                        .texOffs(50, 50).addBox(-4.0F, -9.0F, -4.5F, 8.0F, 8.0F, 8.0F),
                PartPose.offset(0.0F, 0.0F, -1.5F));
        head.addOrReplaceChild("jaw",
                CubeListBuilder.create()
                        .texOffs(0, 82).addBox(-3.0F, 0.0F, -3.4F, 6.0F, 3.0F, 5.0F),
                PartPose.offset(0.0F, -1.0F, -1.0F));
        PartDefinition moustache = head.addOrReplaceChild("moustache",
                CubeListBuilder.create()
                        .texOffs(0, 90).addBox(-5.0F, -1.0F, -1.5F, 10.0F, 2.0F, 2.0F),
                PartPose.offset(0.0F, -2.2F, -4.6F));
        moustache.addOrReplaceChild("right_moustache_tip",
                CubeListBuilder.create()
                        .texOffs(98, 82).addBox(-1.0F, -4.0F, -0.8F, 2.0F, 4.0F, 1.0F),
                PartPose.offsetAndRotation(-4.6F, 0.4F, -0.5F, 0.0F, 0.0F, -0.5F));
        moustache.addOrReplaceChild("left_moustache_tip",
                CubeListBuilder.create()
                        .texOffs(98, 82).addBox(-1.0F, -4.0F, -0.8F, 2.0F, 4.0F, 1.0F),
                PartPose.offsetAndRotation(4.6F, 0.4F, -0.5F, 0.0F, 0.0F, 0.5F));
        PartDefinition hat = head.addOrReplaceChild("hat",
                CubeListBuilder.create()
                        .texOffs(0, 0).addBox(-13.0F, -1.0F, -13.0F, 26.0F, 1.0F, 26.0F)
                        .texOffs(38, 90).addBox(-13.0F, -3.0F, -13.0F, 26.0F, 2.0F, 1.0F)
                        .texOffs(38, 90).addBox(-13.0F, -3.0F, 12.0F, 26.0F, 2.0F, 1.0F),
                PartPose.offsetAndRotation(0.0F, -7.5F, 0.5F, -0.1F, 0.0F, 0.05F));
        hat.addOrReplaceChild("crown",
                CubeListBuilder.create()
                        .texOffs(82, 50).addBox(-5.0F, -6.0F, -5.0F, 10.0F, 6.0F, 10.0F)
                        .texOffs(22, 69).addBox(-4.0F, -10.0F, -4.0F, 8.0F, 4.0F, 8.0F)
                        .texOffs(22, 82).addBox(-3.0F, -12.0F, -3.0F, 6.0F, 2.0F, 6.0F),
                PartPose.offset(0.0F, -1.0F, 0.0F));
        hat.addOrReplaceChild("candle_1",
                CubeListBuilder.create()
                        .texOffs(74, 82).addBox(-1.0F, -4.0F, -1.0F, 2.0F, 4.0F, 2.0F)
                        .texOffs(92, 90).addBox(-0.5F, -6.5F, -0.5F, 1.0F, 2.0F, 1.0F),
                PartPose.offset(-9.5F, -1.0F, -9.5F));
        hat.addOrReplaceChild("candle_2",
                CubeListBuilder.create()
                        .texOffs(104, 82).addBox(-1.0F, -3.0F, -1.0F, 2.0F, 3.0F, 2.0F)
                        .texOffs(92, 90).addBox(-0.5F, -5.5F, -0.5F, 1.0F, 2.0F, 1.0F),
                PartPose.offset(9.0F, -1.0F, -9.0F));
        hat.addOrReplaceChild("candle_3",
                CubeListBuilder.create()
                        .texOffs(104, 82).addBox(-1.0F, -3.0F, -1.0F, 2.0F, 3.0F, 2.0F)
                        .texOffs(92, 90).addBox(-0.5F, -5.5F, -0.5F, 1.0F, 2.0F, 1.0F),
                PartPose.offset(-9.0F, -1.0F, 8.5F));
        hat.addOrReplaceChild("candle_4",
                CubeListBuilder.create()
                        .texOffs(74, 82).addBox(-1.0F, -4.0F, -1.0F, 2.0F, 4.0F, 2.0F)
                        .texOffs(92, 90).addBox(-0.5F, -6.5F, -0.5F, 1.0F, 2.0F, 1.0F),
                PartPose.offset(9.5F, -1.0F, 9.0F));
        PartDefinition rightArm = root.addOrReplaceChild("right_arm",
                CubeListBuilder.create()
                        .texOffs(0, 69).addBox(-2.0F, -1.0F, -2.0F, 4.0F, 9.0F, 4.0F)
                        .texOffs(62, 82).addBox(-1.5F, 8.0F, -1.5F, 3.0F, 4.0F, 3.0F),
                PartPose.offsetAndRotation(-8.0F, 2.5F, -1.0F, -0.5F, 0.0F, 0.32F));
        PartDefinition leftArm = root.addOrReplaceChild("left_arm",
                CubeListBuilder.create()
                        .texOffs(0, 69).addBox(-2.0F, -1.0F, -2.0F, 4.0F, 9.0F, 4.0F)
                        .texOffs(62, 82).addBox(-1.5F, 8.0F, -1.5F, 3.0F, 4.0F, 3.0F),
                PartPose.offsetAndRotation(8.0F, 2.5F, -1.0F, -0.5F, 0.0F, -0.32F));
        rightArm.addOrReplaceChild("lantern",
                CubeListBuilder.create()
                        .texOffs(112, 69).addBox(-2.0F, 2.0F, -2.0F, 4.0F, 5.0F, 4.0F)
                        .texOffs(96, 90).addBox(-1.0F, 1.0F, -1.0F, 2.0F, 1.0F, 2.0F)
                        .texOffs(104, 90).addBox(-1.5F, -1.0F, 0.0F, 3.0F, 2.0F, 0.0F),
                PartPose.offsetAndRotation(0.0F, 11.5F, 0.0F, 0.5F, 0.0F, -0.3F));
        leftArm.addOrReplaceChild("lasso",
                CubeListBuilder.create()
                        .texOffs(46, 82).addBox(-4.0F, -1.0F, 0.0F, 8.0F, 8.0F, 0.0F),
                PartPose.offsetAndRotation(1.2F, 11.0F, 0.0F, 0.5F, 1.2F, 0.3F));
        body.addOrReplaceChild("guitar",
                CubeListBuilder.create()
                        .texOffs(76, 69).addBox(-4.0F, 0.0F, -1.0F, 8.0F, 9.0F, 2.0F)
                        .texOffs(82, 82).addBox(-3.0F, -4.0F, -1.0F, 6.0F, 4.0F, 2.0F)
                        .texOffs(16, 69).addBox(-1.0F, -15.0F, -0.5F, 2.0F, 12.0F, 1.0F)
                        .texOffs(24, 90).addBox(-1.5F, -18.0F, -0.5F, 3.0F, 3.0F, 1.0F),
                PartPose.offsetAndRotation(1.0F, -5.0F, 7.6F, 0.06F, 0.0F, 0.75F));

        return LayerDefinition.create(mesh, 128, 128);
    }

    /** Suma el movimiento a la pose inicial, que {@code super} restaura en cada fotograma. */
    @Override
    public void setupAnim(FolkRenderState state) {
        super.setupAnim(state);
        this.head.xRot += state.xRot * Mth.DEG_TO_RAD;
        this.head.yRot += state.yRot * Mth.DEG_TO_RAD;

        float swing = Mth.cos(state.walkAnimationPos * 0.8F) * state.walkAnimationSpeed;
        float breath = Mth.sin(state.ageInTicks * 0.07F);
        this.rightLeg.xRot += swing * 0.9F;
        this.leftLeg.xRot -= swing * 0.9F;
        this.head.zRot += swing * 0.08F;
        this.ponchoHem.zRot += swing * 0.06F;
        this.ponchoHem.xRot += breath * 0.02F + state.walkAnimationSpeed * 0.06F;
        float raise = state.angry ? -0.9F : 0.0F;
        this.rightArm.xRot += raise - swing * 0.3F;
        this.leftArm.xRot += raise + swing * 0.3F;
        this.leftArm.xRot += state.strike() * 1.2F;
        // El farol cuelga: compensa el giro del brazo
        this.lantern.xRot -= raise - swing * 0.3F;
        this.lantern.zRot += breath * 0.08F;
        this.jaw.xRot += state.angry ? 0.35F + breath * 0.08F : 0.0F;
        swagger(state, swing, breath);
    }

    /** Andar chulesco: el cuerpo se mece, la guitarra y el lazo cuelgan y, parado, saluda con el sombrero. */
    private void swagger(FolkRenderState state, float swing, float breath) {
        float speed = Math.min(1.0F, state.walkAnimationSpeed);
        float bob = Mth.cos(state.walkAnimationPos * 1.6F) * 0.6F * speed + breath * 0.15F;
        for (ModelPart part : new ModelPart[] {body, head, rightArm, leftArm}) {
            part.y -= bob;
        }
        this.body.yRot += swing * 0.12F;
        this.guitar.zRot += Mth.cos(state.walkAnimationPos * 0.8F - 0.7F) * 0.1F * speed + breath * 0.02F;
        this.lasso.zRot += swing * 0.15F + breath * 0.05F;
        this.rightMoustache.zRot -= breath * 0.08F;
        this.leftMoustache.zRot += breath * 0.08F;

        float greet = state.angry ? 0.0F : IdleMotion.window(state.idleTicks, 300.0F, 60.0F, 14.0F) * (1.0F - speed);
        this.head.xRot += greet * 0.3F;
        this.hat.xRot += greet * 0.2F;
    }
}
