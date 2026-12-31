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
 * La Patasola: fiera de la selva sobre una sola pata que termina en raíces, con costillas al aire y brazos larguísimos.
 * La mandíbula se abre cuando ataca.
 */
public class PatasolaModel extends EntityModel<FolkRenderState> {

    public static final ModelLayerLocation LAYER = new ModelLayerLocation(MitosYFaunaMod.id("patasola"), "main");

    private static final float HOP_RATE = 0.9F;
    private static final float HOP_HEIGHT = 4.0F;

    private final ModelPart foot;
    private final ModelPart leaves;
    private final ModelPart mane;
    private final ModelPart maneBack;
    private final ModelPart rightForearm;
    private final ModelPart leftForearm;
    private final ModelPart head;
    private final ModelPart jaw;
    private final ModelPart body;
    private final ModelPart rightArm;
    private final ModelPart leftArm;
    private final ModelPart singleLeg;
    private final ModelPart shin;

    public PatasolaModel(ModelPart root) {
        super(root);
        this.foot = root.getChild("single_leg").getChild("shin").getChild("foot");
        this.leaves = root.getChild("body").getChild("leaves");
        this.mane = root.getChild("head").getChild("mane");
        this.maneBack = root.getChild("body").getChild("ribs").getChild("mane_back");
        this.rightForearm = root.getChild("right_arm").getChild("right_forearm");
        this.leftForearm = root.getChild("left_arm").getChild("left_forearm");
        this.head = root.getChild("head");
        this.jaw = root.getChild("head").getChild("jaw");
        this.body = root.getChild("body");
        this.rightArm = root.getChild("right_arm");
        this.leftArm = root.getChild("left_arm");
        this.singleLeg = root.getChild("single_leg");
        this.shin = root.getChild("single_leg").getChild("shin");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();

        PartDefinition singleLeg = root.addOrReplaceChild("single_leg",
                CubeListBuilder.create()
                        .texOffs(0, 0).addBox(-3.0F, 0.0F, -3.0F, 6.0F, 10.0F, 6.0F),
                PartPose.offsetAndRotation(0.0F, 7.0F, 2.0F, -0.42F, 0.0F, 0.0F));
        PartDefinition shin = singleLeg.addOrReplaceChild("shin",
                CubeListBuilder.create()
                        .texOffs(0, 16).addBox(-2.0F, -1.0F, -2.0F, 4.0F, 9.0F, 4.0F),
                PartPose.offsetAndRotation(0.0F, 9.0F, 0.0F, 0.95F, 0.0F, 0.0F));
        PartDefinition foot = shin.addOrReplaceChild("foot",
                CubeListBuilder.create()
                        .texOffs(34, 29).addBox(-2.5F, -1.0F, -2.5F, 5.0F, 3.0F, 5.0F),
                PartPose.offsetAndRotation(0.0F, 7.0F, 0.0F, -0.53F, 0.0F, 0.0F));
        foot.addOrReplaceChild("toe_right",
                CubeListBuilder.create()
                        .texOffs(54, 29).addBox(-1.0F, -1.0F, -6.0F, 2.0F, 2.0F, 6.0F),
                PartPose.offsetAndRotation(-1.8F, 1.0F, -1.5F, 0.2F, 0.55F, 0.0F));
        foot.addOrReplaceChild("toe_middle",
                CubeListBuilder.create()
                        .texOffs(54, 29).addBox(-1.0F, -1.0F, -6.0F, 2.0F, 2.0F, 6.0F),
                PartPose.offsetAndRotation(0.0F, 1.0F, -1.5F, 0.15F, 0.0F, 0.0F));
        foot.addOrReplaceChild("toe_left",
                CubeListBuilder.create()
                        .texOffs(54, 29).addBox(-1.0F, -1.0F, -6.0F, 2.0F, 2.0F, 6.0F),
                PartPose.offsetAndRotation(1.8F, 1.0F, -1.5F, 0.2F, -0.55F, 0.0F));
        foot.addOrReplaceChild("toe_back",
                CubeListBuilder.create()
                        .texOffs(96, 29).addBox(-1.0F, -1.0F, 0.0F, 2.0F, 2.0F, 4.0F),
                PartPose.offsetAndRotation(0.0F, 1.0F, 1.5F, -0.2F, 0.0F, 0.0F));
        PartDefinition body = root.addOrReplaceChild("body",
                CubeListBuilder.create()
                        .texOffs(86, 16).addBox(-3.0F, -7.0F, -2.0F, 6.0F, 8.0F, 4.0F),
                PartPose.offsetAndRotation(0.0F, 8.0F, 1.0F, 0.42F, 0.0F, 0.0F));
        body.addOrReplaceChild("leaves",
                CubeListBuilder.create()
                        .texOffs(16, 16).addBox(-4.0F, 0.0F, -3.0F, 8.0F, 7.0F, 6.0F),
                PartPose.offsetAndRotation(0.0F, -0.5F, 0.0F, -0.3F, 0.0F, 0.0F));
        PartDefinition ribs = body.addOrReplaceChild("ribs",
                CubeListBuilder.create()
                        .texOffs(46, 0).addBox(-5.0F, -9.0F, -3.0F, 10.0F, 9.0F, 6.0F),
                PartPose.offsetAndRotation(0.0F, -6.0F, 0.0F, 0.38F, 0.0F, 0.0F));
        PartDefinition head = root.addOrReplaceChild("head",
                CubeListBuilder.create()
                        .texOffs(44, 16).addBox(-4.0F, -6.0F, -5.0F, 8.0F, 6.0F, 7.0F)
                        .texOffs(70, 29).addBox(-3.0F, -3.0F, -10.0F, 6.0F, 3.0F, 5.0F),
                PartPose.offset(0.0F, -3.0F, -8.0F));
        head.addOrReplaceChild("jaw",
                CubeListBuilder.create()
                        .texOffs(0, 29).addBox(-3.0F, 0.0F, -6.5F, 6.0F, 2.0F, 7.0F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -3.0F, 0.32F, 0.0F, 0.0F));
        head.addOrReplaceChild("mane",
                CubeListBuilder.create()
                        .texOffs(78, 0).addBox(-5.0F, -3.0F, -1.0F, 10.0F, 10.0F, 5.0F),
                PartPose.offsetAndRotation(0.0F, -5.0F, 0.0F, -0.35F, 0.0F, 0.0F));
        ribs.addOrReplaceChild("mane_back",
                CubeListBuilder.create()
                        .texOffs(24, 0).addBox(-4.0F, -1.0F, 0.0F, 8.0F, 13.0F, 3.0F),
                PartPose.offsetAndRotation(0.0F, -9.0F, 2.0F, -0.25F, 0.0F, 0.0F));
        PartDefinition rightBranch = head.addOrReplaceChild("right_branch",
                CubeListBuilder.create()
                        .texOffs(26, 29).addBox(-1.0F, -7.0F, -1.0F, 2.0F, 7.0F, 2.0F),
                PartPose.offsetAndRotation(-3.0F, -6.0F, -1.0F, 0.25F, 0.0F, -0.45F));
        rightBranch.addOrReplaceChild("right_twig",
                CubeListBuilder.create()
                        .texOffs(108, 29).addBox(-0.5F, -5.0F, -0.5F, 1.0F, 5.0F, 1.0F),
                PartPose.offsetAndRotation(0.0F, -5.0F, 0.0F, -0.4F, 0.0F, -0.7F));
        PartDefinition rightArm = root.addOrReplaceChild("right_arm",
                CubeListBuilder.create()
                        .texOffs(108, 0).addBox(-1.5F, -1.0F, -1.5F, 3.0F, 11.0F, 3.0F),
                PartPose.offsetAndRotation(-5.5F, -3.0F, -4.0F, -0.25F, 0.0F, 0.16F));
        PartDefinition rightForearm = rightArm.addOrReplaceChild("right_forearm",
                CubeListBuilder.create()
                        .texOffs(74, 16).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 10.0F, 3.0F),
                PartPose.offsetAndRotation(0.0F, 9.0F, 0.0F, -0.6F, 0.0F, -0.1F));
        rightForearm.addOrReplaceChild("right_claw_1",
                CubeListBuilder.create()
                        .texOffs(92, 29).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 6.0F, 1.0F),
                PartPose.offsetAndRotation(-1.2F, 9.5F, -0.5F, -0.25F, 0.0F, 0.25F));
        rightForearm.addOrReplaceChild("right_claw_2",
                CubeListBuilder.create()
                        .texOffs(92, 29).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 6.0F, 1.0F),
                PartPose.offsetAndRotation(0.0F, 9.5F, -0.5F, -0.25F, 0.0F, 0.0F));
        rightForearm.addOrReplaceChild("right_claw_3",
                CubeListBuilder.create()
                        .texOffs(92, 29).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 6.0F, 1.0F),
                PartPose.offsetAndRotation(1.2F, 9.5F, -0.5F, -0.25F, 0.0F, -0.25F));
        PartDefinition leftBranch = head.addOrReplaceChild("left_branch",
                CubeListBuilder.create()
                        .texOffs(26, 29).addBox(-1.0F, -7.0F, -1.0F, 2.0F, 7.0F, 2.0F),
                PartPose.offsetAndRotation(3.0F, -6.0F, -1.0F, 0.25F, 0.0F, 0.45F));
        leftBranch.addOrReplaceChild("left_twig",
                CubeListBuilder.create()
                        .texOffs(108, 29).addBox(-0.5F, -5.0F, -0.5F, 1.0F, 5.0F, 1.0F),
                PartPose.offsetAndRotation(0.0F, -5.0F, 0.0F, -0.4F, 0.0F, 0.7F));
        PartDefinition leftArm = root.addOrReplaceChild("left_arm",
                CubeListBuilder.create()
                        .texOffs(108, 0).addBox(-1.5F, -1.0F, -1.5F, 3.0F, 11.0F, 3.0F),
                PartPose.offsetAndRotation(5.5F, -3.0F, -4.0F, -0.25F, 0.0F, -0.16F));
        PartDefinition leftForearm = leftArm.addOrReplaceChild("left_forearm",
                CubeListBuilder.create()
                        .texOffs(74, 16).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 10.0F, 3.0F),
                PartPose.offsetAndRotation(0.0F, 9.0F, 0.0F, -0.6F, 0.0F, 0.1F));
        leftForearm.addOrReplaceChild("left_claw_1",
                CubeListBuilder.create()
                        .texOffs(92, 29).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 6.0F, 1.0F),
                PartPose.offsetAndRotation(-1.2F, 9.5F, -0.5F, -0.25F, 0.0F, 0.25F));
        leftForearm.addOrReplaceChild("left_claw_2",
                CubeListBuilder.create()
                        .texOffs(92, 29).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 6.0F, 1.0F),
                PartPose.offsetAndRotation(0.0F, 9.5F, -0.5F, -0.25F, 0.0F, 0.0F));
        leftForearm.addOrReplaceChild("left_claw_3",
                CubeListBuilder.create()
                        .texOffs(92, 29).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 6.0F, 1.0F),
                PartPose.offsetAndRotation(1.2F, 9.5F, -0.5F, -0.25F, 0.0F, -0.25F));

        return LayerDefinition.create(mesh, 128, 128);
    }

    /** Suma el movimiento a la pose inicial, que {@code super} restaura en cada fotograma. */
    @Override
    public void setupAnim(FolkRenderState state) {
        super.setupAnim(state);
        this.head.xRot += state.xRot * Mth.DEG_TO_RAD;
        this.head.yRot += state.yRot * Mth.DEG_TO_RAD;

        float hop = Mth.sin(state.walkAnimationPos * HOP_RATE) * state.walkAnimationSpeed;
        float breath = Mth.sin(state.ageInTicks * 0.1F);
        leap(state);
        this.body.xRot += breath * 0.02F;
        float reach = state.angry ? -0.9F : 0.0F;
        this.rightArm.xRot += reach + hop * 0.5F + breath * 0.04F;
        this.leftArm.xRot += reach - hop * 0.5F - breath * 0.04F;
        this.rightArm.xRot += state.strike() * 1.1F;
        this.leftArm.xRot += state.strike() * 0.8F;
        this.jaw.xRot += state.angry ? 0.35F + breath * 0.1F : breath * 0.04F;
    }

    /** Avanza a saltos sobre su única pierna: la encoge en el aire y la melena y las hojas caen después. */
    private void leap(FolkRenderState state) {
        float speed = Math.min(1.0F, state.walkAnimationSpeed);
        float wave = Mth.sin(state.walkAnimationPos * HOP_RATE);
        float air = Math.max(0.0F, wave) * speed;
        float crouch = Math.max(0.0F, -wave) * speed;
        this.root.y -= air * HOP_HEIGHT;
        this.singleLeg.xRot -= air * 0.35F;
        this.shin.xRot += air * 0.65F;
        this.foot.xRot += air * 0.35F;
        this.body.xRot += crouch * 0.12F;
        this.head.y += crouch;
        this.head.z -= crouch;

        float late = Mth.sin(state.walkAnimationPos * HOP_RATE - 0.9F) * speed;
        this.mane.xRot -= late * 0.18F;
        this.maneBack.xRot += late * 0.22F;
        this.leaves.xRot += late * 0.3F + Mth.sin(state.idleTicks * 0.07F) * 0.04F;
        this.rightForearm.xRot -= Math.max(0.0F, late) * 0.4F;
        this.leftForearm.xRot -= Math.max(0.0F, late) * 0.4F;

        // Tuerce el cuello de golpe, como quien oye algo
        float twist = IdleMotion.window(state.idleTicks, 210.0F, 36.0F, 4.0F) * (1.0F - speed);
        this.head.zRot += twist * 0.5F;
    }
}
