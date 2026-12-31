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
 * El Silbón: llanero flaco y encorvado que silba bajo un sombrero deshecho. Carga en un costal los huesos de su padre,
 * lleva un fémur en la mano y un perro sigue mordiéndole la pierna. Levanta el hueso cuando persigue a alguien.
 */
public class SilbonModel extends EntityModel<FolkRenderState> {

    public static final ModelLayerLocation LAYER = new ModelLayerLocation(MitosYFaunaMod.id("silbon"), "main");

    private final ModelPart hips;
    private final ModelPart chest;
    private final ModelPart rightHair;
    private final ModelPart leftHair;
    private final ModelPart rightForearm;
    private final ModelPart head;
    private final ModelPart sack;
    private final ModelPart rightLeg;
    private final ModelPart rightShin;
    private final ModelPart leftLeg;
    private final ModelPart leftShin;
    private final ModelPart rightArm;
    private final ModelPart leftArm;
    private final ModelPart leftForearm;

    public SilbonModel(ModelPart root) {
        super(root);
        this.hips = root.getChild("hips");
        this.chest = root.getChild("hips").getChild("body").getChild("chest");
        this.rightHair = root.getChild("head").getChild("hair_right");
        this.leftHair = root.getChild("head").getChild("hair_left");
        this.rightForearm = root.getChild("right_arm").getChild("right_forearm");
        this.head = root.getChild("head");
        this.sack = root.getChild("hips").getChild("body").getChild("chest").getChild("sack");
        this.rightLeg = root.getChild("right_leg");
        this.rightShin = root.getChild("right_leg").getChild("right_shin");
        this.leftLeg = root.getChild("left_leg");
        this.leftShin = root.getChild("left_leg").getChild("left_shin");
        this.rightArm = root.getChild("right_arm");
        this.leftArm = root.getChild("left_arm");
        this.leftForearm = root.getChild("left_arm").getChild("left_forearm");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();

        PartDefinition rightLeg = root.addOrReplaceChild("right_leg",
                CubeListBuilder.create()
                        .texOffs(0, 23).addBox(-2.0F, -1.0F, -2.0F, 4.0F, 13.0F, 4.0F),
                PartPose.offsetAndRotation(-2.6F, 1.0F, 2.0F, -0.12F, 0.0F, 0.03F));
        PartDefinition rightShin = rightLeg.addOrReplaceChild("right_shin",
                CubeListBuilder.create()
                        .texOffs(40, 40).addBox(-1.6F, -0.6F, -1.6F, 3.0F, 6.0F, 3.0F)
                        .texOffs(64, 23).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 12.0F, 2.0F),
                PartPose.offsetAndRotation(0.0F, 11.5F, 0.0F, 0.3F, 0.0F, 0.0F));
        rightShin.addOrReplaceChild("right_foot",
                CubeListBuilder.create()
                        .texOffs(52, 40).addBox(-1.5F, -0.5F, -5.0F, 3.0F, 2.0F, 7.0F),
                PartPose.offsetAndRotation(0.0F, 11.3F, 0.0F, -0.18F, 0.0F, 0.0F));
        PartDefinition leftLeg = root.addOrReplaceChild("left_leg",
                CubeListBuilder.create()
                        .texOffs(0, 23).addBox(-2.0F, -1.0F, -2.0F, 4.0F, 13.0F, 4.0F),
                PartPose.offsetAndRotation(2.6F, 1.0F, 2.0F, -0.32F, 0.0F, -0.03F));
        PartDefinition leftShin = leftLeg.addOrReplaceChild("left_shin",
                CubeListBuilder.create()
                        .texOffs(40, 40).addBox(-1.6F, -0.6F, -1.6F, 3.0F, 6.0F, 3.0F)
                        .texOffs(64, 23).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 12.0F, 2.0F),
                PartPose.offsetAndRotation(0.0F, 11.5F, 0.0F, 0.55F, 0.0F, 0.0F));
        leftShin.addOrReplaceChild("left_foot",
                CubeListBuilder.create()
                        .texOffs(52, 40).addBox(-1.5F, -0.5F, -5.0F, 3.0F, 2.0F, 7.0F),
                PartPose.offsetAndRotation(0.0F, 11.3F, 0.0F, -0.23F, 0.0F, 0.0F));
        leftShin.addOrReplaceChild("dog_skull",
                CubeListBuilder.create()
                        .texOffs(52, 52).addBox(-2.0F, -2.5F, -5.0F, 4.0F, 3.0F, 4.0F)
                        .texOffs(92, 52).addBox(-1.0F, -1.5F, -1.5F, 2.0F, 2.0F, 4.0F),
                PartPose.offsetAndRotation(0.6F, 7.5F, 2.4F, 0.15F, 2.5F, 0.1F));
        PartDefinition hips = root.addOrReplaceChild("hips",
                CubeListBuilder.create()
                        .texOffs(100, 40).addBox(-3.0F, -3.0F, -2.0F, 6.0F, 4.0F, 4.0F)
                        .texOffs(68, 52).addBox(-3.5F, -3.5F, -2.5F, 7.0F, 2.0F, 5.0F),
                PartPose.offset(0.0F, 2.0F, 2.0F));
        PartDefinition body = hips.addOrReplaceChild("body",
                CubeListBuilder.create()
                        .texOffs(110, 23).addBox(-2.0F, -9.0F, -1.5F, 4.0F, 10.0F, 3.0F),
                PartPose.offsetAndRotation(0.0F, -2.0F, 0.0F, 0.5F, 0.0F, 0.0F));
        PartDefinition chest = body.addOrReplaceChild("chest",
                CubeListBuilder.create()
                        .texOffs(72, 23).addBox(-4.0F, -8.0F, -2.5F, 8.0F, 9.0F, 5.0F),
                PartPose.offsetAndRotation(0.0F, -8.0F, 0.0F, 0.28F, 0.0F, 0.0F));
        chest.addOrReplaceChild("neck",
                CubeListBuilder.create()
                        .texOffs(120, 40).addBox(-1.0F, -5.0F, -1.0F, 2.0F, 6.0F, 2.0F),
                PartPose.offsetAndRotation(0.0F, -7.5F, -1.0F, 0.35F, 0.0F, 0.0F));
        PartDefinition head = root.addOrReplaceChild("head",
                CubeListBuilder.create()
                        .texOffs(24, 23).addBox(-3.0F, -8.0F, -3.0F, 6.0F, 9.0F, 6.0F),
                PartPose.offsetAndRotation(0.0F, -20.0F, -12.0F, 0.05F, 0.0F, 0.0F));
        head.addOrReplaceChild("lips",
                CubeListBuilder.create()
                        .texOffs(12, 60).addBox(-1.0F, -1.0F, -1.0F, 2.0F, 2.0F, 2.0F),
                PartPose.offset(0.0F, -0.4F, -3.6F));
        head.addOrReplaceChild("hair_right",
                CubeListBuilder.create()
                        .texOffs(98, 23).addBox(-0.5F, 0.0F, -2.5F, 1.0F, 9.0F, 5.0F),
                PartPose.offsetAndRotation(-3.0F, -6.0F, 0.0F, 0.0F, 0.0F, 0.08F));
        head.addOrReplaceChild("hair_left",
                CubeListBuilder.create()
                        .texOffs(98, 23).addBox(-0.5F, 0.0F, -2.5F, 1.0F, 9.0F, 5.0F),
                PartPose.offsetAndRotation(3.0F, -6.0F, 0.0F, 0.0F, 0.0F, -0.08F));
        head.addOrReplaceChild("hat",
                CubeListBuilder.create()
                        .texOffs(42, 0).addBox(-10.0F, -1.0F, -10.0F, 20.0F, 1.0F, 20.0F)
                        .texOffs(0, 40).addBox(-3.5F, -5.5F, -3.5F, 7.0F, 5.0F, 7.0F),
                PartPose.offsetAndRotation(0.0F, -6.8F, 0.0F, -0.16F, 0.1F, 0.1F));
        PartDefinition sack = chest.addOrReplaceChild("sack",
                CubeListBuilder.create()
                        .texOffs(0, 0).addBox(-6.0F, -4.0F, 0.0F, 12.0F, 14.0F, 9.0F)
                        .texOffs(72, 40).addBox(-4.0F, -7.0F, 1.5F, 8.0F, 3.0F, 6.0F)
                        .texOffs(0, 52).addBox(-4.5F, -4.6F, 0.8F, 9.0F, 1.0F, 7.0F),
                PartPose.offsetAndRotation(1.0F, -6.0F, 3.0F, -0.3F, 0.0F, 0.12F));
        sack.addOrReplaceChild("bone_1",
                CubeListBuilder.create()
                        .texOffs(32, 52).addBox(-0.5F, -7.0F, -0.5F, 1.0F, 7.0F, 1.0F)
                        .texOffs(20, 60).addBox(-1.5F, -8.5F, -0.5F, 3.0F, 2.0F, 1.0F),
                PartPose.offsetAndRotation(-2.5F, -6.0F, 3.0F, 0.2F, 0.0F, -0.35F));
        sack.addOrReplaceChild("bone_2",
                CubeListBuilder.create()
                        .texOffs(32, 52).addBox(-0.5F, -7.0F, -0.5F, 1.0F, 7.0F, 1.0F)
                        .texOffs(20, 60).addBox(-1.5F, -8.5F, -0.5F, 3.0F, 2.0F, 1.0F),
                PartPose.offsetAndRotation(0.0F, -6.0F, 5.0F, -0.2F, 0.0F, 0.1F));
        sack.addOrReplaceChild("bone_3",
                CubeListBuilder.create()
                        .texOffs(32, 52).addBox(-0.5F, -7.0F, -0.5F, 1.0F, 7.0F, 1.0F)
                        .texOffs(20, 60).addBox(-1.5F, -8.5F, -0.5F, 3.0F, 2.0F, 1.0F),
                PartPose.offsetAndRotation(2.6F, -6.0F, 4.0F, 0.1F, 0.0F, 0.5F));
        sack.addOrReplaceChild("father_skull",
                CubeListBuilder.create()
                        .texOffs(36, 52).addBox(-2.5F, -2.5F, -1.5F, 5.0F, 5.0F, 3.0F),
                PartPose.offsetAndRotation(-3.0F, -3.8F, 9.0F, 0.25F, -0.25F, -0.2F));
        PartDefinition rightArm = root.addOrReplaceChild("right_arm",
                CubeListBuilder.create()
                        .texOffs(48, 23).addBox(-1.0F, -1.0F, -1.0F, 2.0F, 13.0F, 2.0F)
                        .texOffs(28, 40).addBox(-1.5F, -1.5F, -1.5F, 3.0F, 9.0F, 3.0F),
                PartPose.offsetAndRotation(-4.6F, -15.3F, -6.8F, -0.5F, 0.0F, 0.14F));
        PartDefinition rightForearm = rightArm.addOrReplaceChild("right_forearm",
                CubeListBuilder.create()
                        .texOffs(56, 23).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 13.0F, 2.0F),
                PartPose.offsetAndRotation(0.0F, 11.5F, 0.0F, -0.25F, 0.0F, -0.08F));
        rightForearm.addOrReplaceChild("right_finger_1",
                CubeListBuilder.create()
                        .texOffs(104, 52).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 5.0F, 1.0F),
                PartPose.offsetAndRotation(-1.0F, 12.5F, 0.0F, -0.15F, 0.0F, 0.16F));
        rightForearm.addOrReplaceChild("right_finger_2",
                CubeListBuilder.create()
                        .texOffs(104, 52).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 5.0F, 1.0F),
                PartPose.offsetAndRotation(0.0F, 12.5F, 0.0F, -0.15F, 0.0F, 0.0F));
        rightForearm.addOrReplaceChild("right_finger_3",
                CubeListBuilder.create()
                        .texOffs(104, 52).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 5.0F, 1.0F),
                PartPose.offsetAndRotation(1.0F, 12.5F, 0.0F, -0.15F, 0.0F, -0.16F));
        PartDefinition leftArm = root.addOrReplaceChild("left_arm",
                CubeListBuilder.create()
                        .texOffs(48, 23).addBox(-1.0F, -1.0F, -1.0F, 2.0F, 13.0F, 2.0F)
                        .texOffs(28, 40).addBox(-1.5F, -1.5F, -1.5F, 3.0F, 9.0F, 3.0F),
                PartPose.offsetAndRotation(4.6F, -15.3F, -6.8F, -0.75F, 0.0F, -0.3F));
        PartDefinition leftForearm = leftArm.addOrReplaceChild("left_forearm",
                CubeListBuilder.create()
                        .texOffs(56, 23).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 13.0F, 2.0F),
                PartPose.offsetAndRotation(0.0F, 11.5F, 0.0F, -0.7F, 0.0F, 0.1F));
        leftForearm.addOrReplaceChild("left_finger_1",
                CubeListBuilder.create()
                        .texOffs(104, 52).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 5.0F, 1.0F),
                PartPose.offsetAndRotation(-1.0F, 12.5F, 0.0F, -0.15F, 0.0F, 0.16F));
        leftForearm.addOrReplaceChild("left_finger_2",
                CubeListBuilder.create()
                        .texOffs(104, 52).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 5.0F, 1.0F),
                PartPose.offsetAndRotation(0.0F, 12.5F, 0.0F, -0.15F, 0.0F, 0.0F));
        leftForearm.addOrReplaceChild("left_finger_3",
                CubeListBuilder.create()
                        .texOffs(104, 52).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 5.0F, 1.0F),
                PartPose.offsetAndRotation(1.0F, 12.5F, 0.0F, -0.15F, 0.0F, -0.16F));
        leftForearm.addOrReplaceChild("femur",
                CubeListBuilder.create()
                        .texOffs(16, 23).addBox(-1.0F, -9.0F, -1.0F, 2.0F, 14.0F, 2.0F)
                        .texOffs(108, 52).addBox(-2.0F, -11.0F, -1.5F, 4.0F, 3.0F, 3.0F)
                        .texOffs(0, 60).addBox(-1.5F, 4.5F, -1.5F, 3.0F, 2.0F, 3.0F),
                PartPose.offsetAndRotation(0.0F, 14.5F, -1.0F, 1.35F, 0.0F, 0.15F));

        return LayerDefinition.create(mesh, 128, 128);
    }

    /** Suma el movimiento a la pose inicial, que {@code super} restaura en cada fotograma. */
    @Override
    public void setupAnim(FolkRenderState state) {
        super.setupAnim(state);
        this.head.xRot += state.xRot * Mth.DEG_TO_RAD;
        this.head.yRot += state.yRot * Mth.DEG_TO_RAD;

        float swing = Mth.cos(state.walkAnimationPos * 0.45F) * state.walkAnimationSpeed;
        float breath = Mth.sin(state.ageInTicks * 0.06F);
        this.rightLeg.xRot += swing * 0.7F;
        this.leftLeg.xRot -= swing * 0.7F;
        // La rodilla solo dobla hacia atrás
        this.rightShin.xRot += Math.max(0.0F, -swing) * 0.6F;
        this.leftShin.xRot += Math.max(0.0F, swing) * 0.6F;
        this.head.zRot += breath * 0.03F;
        this.sack.zRot += swing * 0.08F + breath * 0.02F;
        this.rightArm.xRot -= swing * 0.15F;
        this.leftArm.xRot += state.angry ? -1.3F + breath * 0.12F : swing * 0.4F;
        // Abierto hacia fuera, para no taparse la cara al alzar el hueso
        this.leftArm.zRot += state.angry ? 0.65F : 0.0F;
        this.leftArm.xRot += state.strike() * 1.7F;
        this.leftForearm.xRot += state.angry ? -0.4F : breath * 0.04F;
        dangle(state, swing, breath);
    }

    /** Alto y descoyuntado: el tronco cabecea a cada zancada y el pelo y el brazo suelto van detrás. */
    private void dangle(FolkRenderState state, float swing, float breath) {
        float speed = Math.min(1.0F, state.walkAnimationSpeed);
        float bob = Mth.cos(state.walkAnimationPos * 0.9F) * 0.8F * speed + breath * 0.3F;
        for (ModelPart part : new ModelPart[] {hips, head, rightArm, leftArm}) {
            part.y += bob;
        }
        this.chest.xRot -= breath * 0.03F;
        this.chest.yRot += swing * 0.08F;
        float late = Mth.cos(state.walkAnimationPos * 0.45F - 0.9F) * speed;
        this.rightForearm.xRot -= Math.max(0.0F, late) * 0.4F + breath * 0.05F;
        this.rightHair.zRot += late * 0.12F + breath * 0.04F;
        this.leftHair.zRot += late * 0.12F + breath * 0.04F;

        // Ladea la cabeza a tirones, como si escuchara los pasos del viajero
        float listen = IdleMotion.window(state.idleTicks, 230.0F, 60.0F, 5.0F) * (1.0F - speed);
        this.head.zRot -= listen * (0.4F + Mth.sin(state.ageInTicks * 0.9F) * 0.03F);
    }
}
