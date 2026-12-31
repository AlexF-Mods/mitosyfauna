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
 * El Mohán: gigante encorvado de roca y musgo, con cuernos de madera de río, barba de algas y tabaco encendido.
 * El fardo solo se ve cuando lleva botín robado.
 */
public class MohanModel extends EntityModel<FolkRenderState> {

    public static final ModelLayerLocation LAYER = new ModelLayerLocation(MitosYFaunaMod.id("mohan"), "main");

    private final ModelPart body;
    private final ModelPart chest;
    private final ModelPart fern;
    private final ModelPart rightForearm;
    private final ModelPart leftForearm;
    private final ModelPart hair;
    private final ModelPart head;
    private final ModelPart beard;
    private final ModelPart rightArm;
    private final ModelPart leftArm;
    private final ModelPart rightLeg;
    private final ModelPart leftLeg;
    private final ModelPart stolenBundle;

    public MohanModel(ModelPart root) {
        super(root);
        this.body = root.getChild("body");
        this.chest = body.getChild("chest");
        this.fern = chest.getChild("boulder").getChild("fern");
        this.rightForearm = root.getChild("right_arm").getChild("right_forearm");
        this.leftForearm = root.getChild("left_arm").getChild("left_forearm");
        this.hair = root.getChild("head").getChild("hair");
        this.head = root.getChild("head");
        this.beard = root.getChild("head").getChild("beard");
        this.rightArm = root.getChild("right_arm");
        this.leftArm = root.getChild("left_arm");
        this.rightLeg = root.getChild("right_leg");
        this.leftLeg = root.getChild("left_leg");
        this.stolenBundle = root.getChild("left_arm").getChild("left_forearm").getChild("stolen_bundle");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();

        root.addOrReplaceChild("right_leg",
                CubeListBuilder.create()
                        .texOffs(28, 20).addBox(-3.0F, 0.0F, -3.0F, 6.0F, 10.0F, 6.0F),
                PartPose.offset(-4.0F, 14.0F, 1.0F));
        root.addOrReplaceChild("left_leg",
                CubeListBuilder.create()
                        .texOffs(28, 20).addBox(-3.0F, 0.0F, -3.0F, 6.0F, 10.0F, 6.0F),
                PartPose.offset(4.0F, 14.0F, 1.0F));
        PartDefinition body = root.addOrReplaceChild("body",
                CubeListBuilder.create()
                        .texOffs(48, 0).addBox(-6.0F, -7.0F, -4.0F, 12.0F, 9.0F, 8.0F),
                PartPose.offset(0.0F, 14.0F, 1.0F));
        PartDefinition chest = body.addOrReplaceChild("chest",
                CubeListBuilder.create()
                        .texOffs(0, 0).addBox(-7.0F, -10.0F, -5.0F, 14.0F, 10.0F, 10.0F),
                PartPose.offsetAndRotation(0.0F, -6.0F, 0.0F, 0.32F, 0.0F, 0.0F));
        PartDefinition boulder = chest.addOrReplaceChild("boulder",
                CubeListBuilder.create()
                        .texOffs(52, 20).addBox(-5.0F, -4.0F, -2.0F, 10.0F, 8.0F, 8.0F),
                PartPose.offsetAndRotation(0.0F, -9.0F, 2.0F, -0.1F, 0.1F, 0.06F));
        PartDefinition fern = boulder.addOrReplaceChild("fern",
                CubeListBuilder.create()
                        .texOffs(90, 37).addBox(-6.0F, -7.0F, 0.0F, 12.0F, 7.0F, 0.0F),
                PartPose.offsetAndRotation(-1.0F, -4.0F, 1.0F, 0.0F, 0.6F, 0.0F));
        fern.addOrReplaceChild("fern_cross",
                CubeListBuilder.create()
                        .texOffs(0, 50).addBox(-6.0F, -7.0F, 0.0F, 12.0F, 7.0F, 0.0F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 1.57F, 0.0F));
        boulder.addOrReplaceChild("mushroom",
                CubeListBuilder.create()
                        .texOffs(106, 50).addBox(-0.5F, -2.0F, -0.5F, 1.0F, 2.0F, 1.0F)
                        .texOffs(82, 50).addBox(-1.5F, -4.0F, -1.5F, 3.0F, 2.0F, 3.0F),
                PartPose.offsetAndRotation(3.5F, -4.0F, -1.0F, 0.0F, 0.0F, 0.2F));
        boulder.addOrReplaceChild("mushroom_small",
                CubeListBuilder.create()
                        .texOffs(106, 50).addBox(-0.5F, -1.0F, -0.5F, 1.0F, 2.0F, 1.0F)
                        .texOffs(82, 50).addBox(-1.5F, -3.0F, -1.5F, 3.0F, 2.0F, 3.0F),
                PartPose.offsetAndRotation(4.5F, -3.5F, 3.0F, 0.2F, 0.0F, 0.5F));
        PartDefinition head = root.addOrReplaceChild("head",
                CubeListBuilder.create()
                        .texOffs(88, 20).addBox(-4.0F, -5.0F, -6.0F, 8.0F, 7.0F, 7.0F)
                        .texOffs(24, 50).addBox(-5.0F, -6.0F, -7.0F, 10.0F, 3.0F, 4.0F)
                        .texOffs(56, 50).addBox(-1.5F, -2.0F, -8.0F, 3.0F, 4.0F, 2.0F),
                PartPose.offset(0.0F, -1.0F, -6.0F));
        head.addOrReplaceChild("beard",
                CubeListBuilder.create()
                        .texOffs(48, 37).addBox(-4.5F, 0.0F, -0.5F, 9.0F, 9.0F, 2.0F)
                        .texOffs(78, 37).addBox(-2.5F, 6.0F, -1.0F, 5.0F, 7.0F, 1.0F),
                PartPose.offsetAndRotation(0.0F, 1.5F, -6.4F, -0.12F, 0.0F, 0.0F));
        head.addOrReplaceChild("hair",
                CubeListBuilder.create()
                        .texOffs(0, 37).addBox(-5.0F, 0.0F, 0.0F, 10.0F, 11.0F, 2.0F),
                PartPose.offsetAndRotation(0.0F, -5.0F, 0.5F, 0.25F, 0.0F, 0.0F));
        head.addOrReplaceChild("tobacco",
                CubeListBuilder.create()
                        .texOffs(66, 50).addBox(-0.5F, -0.5F, -5.0F, 1.0F, 1.0F, 5.0F),
                PartPose.offsetAndRotation(1.8F, 1.6F, -6.0F, 0.12F, -0.35F, 0.0F));
        PartDefinition rightAntler = head.addOrReplaceChild("right_antler",
                CubeListBuilder.create()
                        .texOffs(70, 37).addBox(-1.0F, -7.0F, -1.0F, 2.0F, 7.0F, 2.0F),
                PartPose.offsetAndRotation(-3.4F, -5.0F, -3.0F, -0.15F, 0.0F, -0.5F));
        rightAntler.addOrReplaceChild("right_antler_tip",
                CubeListBuilder.create()
                        .texOffs(52, 50).addBox(-0.5F, -6.0F, -0.5F, 1.0F, 6.0F, 1.0F),
                PartPose.offsetAndRotation(0.0F, -6.0F, 0.0F, 0.2F, 0.0F, 0.75F));
        rightAntler.addOrReplaceChild("right_antler_branch",
                CubeListBuilder.create()
                        .texOffs(78, 50).addBox(-0.5F, -5.0F, -0.5F, 1.0F, 5.0F, 1.0F),
                PartPose.offsetAndRotation(0.0F, -3.5F, 0.0F, -0.5F, 0.0F, -0.8F));
        PartDefinition rightArm = root.addOrReplaceChild("right_arm",
                CubeListBuilder.create()
                        .texOffs(88, 0).addBox(-2.5F, -2.0F, -2.5F, 5.0F, 12.0F, 5.0F),
                PartPose.offsetAndRotation(-8.5F, -3.0F, -2.0F, -0.12F, 0.0F, 0.1F));
        rightArm.addOrReplaceChild("right_forearm",
                CubeListBuilder.create()
                        .texOffs(0, 20).addBox(-3.5F, 0.0F, -3.5F, 7.0F, 10.0F, 7.0F),
                PartPose.offsetAndRotation(0.0F, 9.0F, 0.0F, -0.35F, 0.0F, -0.08F));
        PartDefinition leftAntler = head.addOrReplaceChild("left_antler",
                CubeListBuilder.create()
                        .texOffs(70, 37).addBox(-1.0F, -7.0F, -1.0F, 2.0F, 7.0F, 2.0F),
                PartPose.offsetAndRotation(3.4F, -5.0F, -3.0F, -0.15F, 0.0F, 0.5F));
        leftAntler.addOrReplaceChild("left_antler_tip",
                CubeListBuilder.create()
                        .texOffs(52, 50).addBox(-0.5F, -6.0F, -0.5F, 1.0F, 6.0F, 1.0F),
                PartPose.offsetAndRotation(0.0F, -6.0F, 0.0F, 0.2F, 0.0F, -0.75F));
        leftAntler.addOrReplaceChild("left_antler_branch",
                CubeListBuilder.create()
                        .texOffs(78, 50).addBox(-0.5F, -5.0F, -0.5F, 1.0F, 5.0F, 1.0F),
                PartPose.offsetAndRotation(0.0F, -3.5F, 0.0F, -0.5F, 0.0F, 0.8F));
        PartDefinition leftArm = root.addOrReplaceChild("left_arm",
                CubeListBuilder.create()
                        .texOffs(88, 0).addBox(-2.5F, -2.0F, -2.5F, 5.0F, 12.0F, 5.0F),
                PartPose.offsetAndRotation(8.5F, -3.0F, -2.0F, -0.12F, 0.0F, -0.1F));
        PartDefinition leftForearm = leftArm.addOrReplaceChild("left_forearm",
                CubeListBuilder.create()
                        .texOffs(0, 20).addBox(-3.5F, 0.0F, -3.5F, 7.0F, 10.0F, 7.0F),
                PartPose.offsetAndRotation(0.0F, 9.0F, 0.0F, -0.35F, 0.0F, 0.08F));
        leftForearm.addOrReplaceChild("stolen_bundle",
                CubeListBuilder.create()
                        .texOffs(24, 37).addBox(-3.0F, 0.0F, -3.0F, 6.0F, 7.0F, 6.0F)
                        .texOffs(94, 50).addBox(-1.5F, -2.0F, -1.5F, 3.0F, 2.0F, 3.0F),
                PartPose.offsetAndRotation(0.0F, 9.0F, -1.0F, 0.4F, 0.0F, 0.0F));

        return LayerDefinition.create(mesh, 128, 128);
    }

    /** Suma el movimiento a la pose inicial, que {@code super} restaura en cada fotograma. */
    @Override
    public void setupAnim(FolkRenderState state) {
        super.setupAnim(state);
        this.head.xRot += state.xRot * Mth.DEG_TO_RAD;
        this.head.yRot += state.yRot * Mth.DEG_TO_RAD;

        float swing = Mth.cos(state.walkAnimationPos * 0.5F) * state.walkAnimationSpeed;
        float breath = Mth.sin(state.ageInTicks * 0.06F);
        this.rightLeg.xRot += swing * 0.8F;
        this.leftLeg.xRot -= swing * 0.8F;
        this.rightArm.xRot -= swing * 0.6F - breath * 0.03F;
        this.leftArm.xRot += state.holdingStolen ? -0.7F : swing * 0.6F + breath * 0.03F;
        this.rightArm.xRot -= state.strike() * 1.5F;
        this.beard.xRot += breath * 0.05F + Math.abs(swing) * 0.1F;
        this.hair.xRot += Math.abs(swing) * 0.12F - breath * 0.03F;
        this.fern.xRot += Mth.sin(state.idleTicks * 0.09F) * 0.08F + swing * 0.1F;
        lumber(state, swing, breath);
        this.stolenBundle.visible = state.holdingStolen;
    }

    /** Pisa como una piedra que anda: el tronco se hunde en cada paso y los antebrazos llegan tarde. */
    private void lumber(FolkRenderState state, float swing, float breath) {
        float speed = Math.min(1.0F, state.walkAnimationSpeed);
        float drop = (1.0F - Mth.cos(state.walkAnimationPos)) * 0.6F * speed - breath * 0.25F;
        for (ModelPart part : new ModelPart[] {body, head, rightArm, leftArm}) {
            part.y += drop;
        }
        this.body.zRot += swing * 0.05F;
        this.head.zRot -= swing * 0.06F;
        this.chest.xRot += breath * 0.025F + state.strike() * 0.2F;

        float late = Mth.cos(state.walkAnimationPos * 0.5F - 0.8F) * state.walkAnimationSpeed;
        this.rightForearm.xRot -= Math.max(0.0F, late) * 0.45F;
        this.leftForearm.xRot -= Math.max(0.0F, -late) * 0.45F;

        // Cada cierto rato husmea el aire
        float sniff = IdleMotion.window(state.idleTicks, 280.0F, 70.0F, 16.0F) * (1.0F - speed);
        this.head.xRot -= sniff * (0.25F + Mth.sin(state.ageInTicks * 0.8F) * 0.04F);
    }
}
