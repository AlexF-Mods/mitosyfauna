package io.github.alexf6.mitosyfauna.client.model;

import io.github.alexf6.mitosyfauna.MitosYFaunaMod;
import io.github.alexf6.mitosyfauna.client.renderer.FolkRenderState;
import io.github.alexf6.mitosyfauna.entity.HombreCaimanEntity;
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
 * El Hombre Caimán: cuerpo de caimán con pantalón y pañuelo de pescador; entre las fauces se le ve la cara de hombre.
 * En tierra camina erguido; en el agua se tiende y nada con la cola. Al agarrar a alguien gira sobre sí mismo.
 */
public class HombreCaimanModel extends EntityModel<FolkRenderState> {

    public static final ModelLayerLocation LAYER = new ModelLayerLocation(MitosYFaunaMod.id("hombre_caiman"), "main");

    /** Giro para quedar tendido, en radianes, y cuánto baja el modelo para seguir a ras de agua. */
    private static final float LYING = 1.4F;
    private static final float SWIM_DROP = 13.0F;
    private final ModelPart head;
    private final ModelPart upperJaw;
    private final ModelPart lowerJaw;
    private final ModelPart body;
    private final ModelPart hips;
    private final ModelPart rightLeg;
    private final ModelPart rightShin;
    private final ModelPart leftLeg;
    private final ModelPart leftShin;
    private final ModelPart rightArm;
    private final ModelPart rightForearm;
    private final ModelPart leftArm;
    private final ModelPart leftForearm;
    private final ModelPart[] tail;

    public HombreCaimanModel(ModelPart root) {
        super(root);
        this.head = root.getChild("head");
        this.upperJaw = root.getChild("head").getChild("upper_jaw");
        this.lowerJaw = root.getChild("head").getChild("lower_jaw");
        this.body = root.getChild("body");
        this.hips = root.getChild("hips");
        this.rightLeg = root.getChild("right_leg");
        this.rightShin = root.getChild("right_leg").getChild("right_shin");
        this.leftLeg = root.getChild("left_leg");
        this.leftShin = root.getChild("left_leg").getChild("left_shin");
        this.rightArm = root.getChild("right_arm");
        this.rightForearm = root.getChild("right_arm").getChild("right_forearm");
        this.leftArm = root.getChild("left_arm");
        this.leftForearm = root.getChild("left_arm").getChild("left_forearm");
        this.tail = new ModelPart[] {
                root.getChild("hips").getChild("tail_1"),
                root.getChild("hips").getChild("tail_1").getChild("tail_2"),
                root.getChild("hips").getChild("tail_1").getChild("tail_2").getChild("tail_3"),
                root.getChild("hips").getChild("tail_1").getChild("tail_2").getChild("tail_3").getChild("tail_4")
        };
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();

        PartDefinition hips = root.addOrReplaceChild("hips",
                CubeListBuilder.create()
                        .texOffs(154, 23).addBox(-5.0F, -3.0F, -3.5F, 10.0F, 5.0F, 7.0F)
                        .texOffs(0, 49).addBox(-5.5F, -4.0F, -4.0F, 11.0F, 1.0F, 8.0F),
                PartPose.offset(0.0F, 12.0F, 1.0F));
        PartDefinition rightLeg = root.addOrReplaceChild("right_leg",
                CubeListBuilder.create()
                        .texOffs(204, 0).addBox(-2.5F, -1.0F, -3.0F, 5.0F, 8.0F, 6.0F),
                PartPose.offsetAndRotation(-3.2F, 13.0F, 1.0F, -0.25F, 0.12F, 0.0F));
        PartDefinition rightShin = rightLeg.addOrReplaceChild("right_shin",
                CubeListBuilder.create()
                        .texOffs(78, 49).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 5.0F, 3.0F),
                PartPose.offsetAndRotation(0.0F, 6.5F, 1.0F, 0.55F, 0.0F, 0.0F));
        rightShin.addOrReplaceChild("right_foot",
                CubeListBuilder.create()
                        .texOffs(38, 49).addBox(-2.5F, -1.0F, -5.0F, 5.0F, 2.0F, 7.0F),
                PartPose.offsetAndRotation(0.0F, 4.4F, 0.2F, -0.3F, 0.0F, 0.0F));
        PartDefinition leftLeg = root.addOrReplaceChild("left_leg",
                CubeListBuilder.create()
                        .texOffs(204, 0).addBox(-2.5F, -1.0F, -3.0F, 5.0F, 8.0F, 6.0F),
                PartPose.offsetAndRotation(3.2F, 13.0F, 1.0F, -0.25F, -0.12F, 0.0F));
        PartDefinition leftShin = leftLeg.addOrReplaceChild("left_shin",
                CubeListBuilder.create()
                        .texOffs(78, 49).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 5.0F, 3.0F),
                PartPose.offsetAndRotation(0.0F, 6.5F, 1.0F, 0.55F, 0.0F, 0.0F));
        leftShin.addOrReplaceChild("left_foot",
                CubeListBuilder.create()
                        .texOffs(38, 49).addBox(-2.5F, -1.0F, -5.0F, 5.0F, 2.0F, 7.0F),
                PartPose.offsetAndRotation(0.0F, 4.4F, 0.2F, -0.3F, 0.0F, 0.0F));
        PartDefinition body = root.addOrReplaceChild("body",
                CubeListBuilder.create()
                        .texOffs(0, 0).addBox(-6.0F, -14.0F, -4.0F, 12.0F, 15.0F, 8.0F),
                PartPose.offsetAndRotation(0.0F, 9.0F, 1.0F, 0.16F, 0.0F, 0.0F));
        body.addOrReplaceChild("scute_1",
                CubeListBuilder.create()
                        .texOffs(138, 49).addBox(-3.5F, -1.0F, 0.0F, 2.0F, 3.0F, 2.0F)
                        .texOffs(138, 49).addBox(1.5F, -1.0F, 0.0F, 2.0F, 3.0F, 2.0F),
                PartPose.offsetAndRotation(0.0F, -12.0F, 4.0F, -0.35F, 0.0F, 0.0F));
        body.addOrReplaceChild("scute_2",
                CubeListBuilder.create()
                        .texOffs(138, 49).addBox(-3.5F, -1.0F, 0.0F, 2.0F, 3.0F, 2.0F)
                        .texOffs(138, 49).addBox(1.5F, -1.0F, 0.0F, 2.0F, 3.0F, 2.0F),
                PartPose.offsetAndRotation(0.0F, -8.0F, 4.0F, -0.35F, 0.0F, 0.0F));
        body.addOrReplaceChild("scute_3",
                CubeListBuilder.create()
                        .texOffs(138, 49).addBox(-3.5F, -1.0F, 0.0F, 2.0F, 3.0F, 2.0F)
                        .texOffs(138, 49).addBox(1.5F, -1.0F, 0.0F, 2.0F, 3.0F, 2.0F),
                PartPose.offsetAndRotation(0.0F, -4.0F, 4.0F, -0.35F, 0.0F, 0.0F));
        PartDefinition scarf = body.addOrReplaceChild("scarf",
                CubeListBuilder.create()
                        .texOffs(128, 37).addBox(-4.5F, -1.0F, -4.2F, 9.0F, 3.0F, 8.0F),
                PartPose.offset(0.0F, -14.0F, -0.3F));
        scarf.addOrReplaceChild("scarf_knot",
                CubeListBuilder.create()
                        .texOffs(118, 49).addBox(-1.5F, 0.0F, -0.6F, 3.0F, 5.0F, 1.0F),
                PartPose.offsetAndRotation(0.0F, 1.6F, -4.4F, -0.15F, 0.0F, 0.08F));
        PartDefinition tail1 = hips.addOrReplaceChild("tail_1",
                CubeListBuilder.create()
                        .texOffs(172, 0).addBox(-4.0F, -3.5F, -0.5F, 8.0F, 7.0F, 8.0F)
                        .texOffs(62, 49).addBox(-3.5F, -5.5F, 0.5F, 1.0F, 2.0F, 7.0F)
                        .texOffs(62, 49).addBox(2.5F, -5.5F, 0.5F, 1.0F, 2.0F, 7.0F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 3.0F, -0.5F, 0.0F, 0.0F));
        PartDefinition tail2 = tail1.addOrReplaceChild("tail_2",
                CubeListBuilder.create()
                        .texOffs(226, 0).addBox(-3.0F, -3.0F, -0.5F, 6.0F, 6.0F, 8.0F)
                        .texOffs(62, 49).addBox(-2.5F, -5.0F, 0.5F, 1.0F, 2.0F, 7.0F)
                        .texOffs(62, 49).addBox(1.5F, -5.0F, 0.5F, 1.0F, 2.0F, 7.0F),
                PartPose.offsetAndRotation(0.0F, 0.3F, 7.4F, 0.05F, 0.0F, 0.0F));
        PartDefinition tail3 = tail2.addOrReplaceChild("tail_3",
                CubeListBuilder.create()
                        .texOffs(188, 23).addBox(-2.5F, -2.0F, -0.5F, 5.0F, 4.0F, 8.0F)
                        .texOffs(62, 49).addBox(-2.0F, -4.0F, 0.5F, 1.0F, 2.0F, 7.0F)
                        .texOffs(62, 49).addBox(1.0F, -4.0F, 0.5F, 1.0F, 2.0F, 7.0F),
                PartPose.offsetAndRotation(0.0F, 0.3F, 7.4F, 0.3F, 0.0F, 0.0F));
        tail3.addOrReplaceChild("tail_4",
                CubeListBuilder.create()
                        .texOffs(214, 23).addBox(-1.5F, -1.5F, -0.5F, 3.0F, 3.0F, 9.0F)
                        .texOffs(204, 37).addBox(-0.5F, -3.5F, 0.5F, 1.0F, 2.0F, 8.0F),
                PartPose.offsetAndRotation(0.0F, 0.3F, 7.4F, 0.12F, 0.0F, 0.0F));
        body.addOrReplaceChild("neck",
                CubeListBuilder.create()
                        .texOffs(0, 37).addBox(-3.5F, -4.0F, -3.5F, 7.0F, 5.0F, 7.0F),
                PartPose.offsetAndRotation(0.0F, -13.5F, 0.0F, -0.05F, 0.0F, 0.0F));
        PartDefinition head = root.addOrReplaceChild("head",
                CubeListBuilder.create()
                        .texOffs(0, 23).addBox(-3.5F, -7.0F, -3.5F, 7.0F, 8.0F, 6.0F)
                        .texOffs(26, 23).addBox(-4.0F, -7.5F, 1.5F, 8.0F, 10.0F, 4.0F)
                        .texOffs(50, 23).addBox(-4.9F, -7.0F, -1.0F, 2.0F, 9.0F, 5.0F)
                        .texOffs(50, 23).addBox(2.9F, -7.0F, -1.0F, 2.0F, 9.0F, 5.0F),
                PartPose.offset(0.0F, -7.0F, -2.5F));
        PartDefinition upperJaw = head.addOrReplaceChild("upper_jaw",
                CubeListBuilder.create()
                        .texOffs(102, 23).addBox(-5.0F, -4.0F, -6.5F, 10.0F, 5.0F, 8.0F)
                        .texOffs(64, 23).addBox(-4.0F, -3.0F, -17.5F, 8.0F, 3.0F, 11.0F)
                        .texOffs(28, 37).addBox(-3.5F, 0.0F, -17.0F, 7.0F, 2.0F, 10.0F)
                        .texOffs(146, 49).addBox(-2.5F, -4.0F, -17.0F, 5.0F, 1.0F, 3.0F)
                        .texOffs(126, 49).addBox(-4.9F, -6.5F, -5.5F, 3.0F, 3.0F, 3.0F)
                        .texOffs(126, 49).addBox(1.9F, -6.5F, -5.5F, 3.0F, 3.0F, 3.0F),
                PartPose.offsetAndRotation(0.0F, -6.6F, 2.5F, -0.24F, 0.0F, 0.0F));
        head.addOrReplaceChild("lower_jaw",
                CubeListBuilder.create()
                        .texOffs(222, 37).addBox(-4.5F, 0.0F, -5.5F, 9.0F, 3.0F, 7.0F)
                        .texOffs(62, 37).addBox(-3.5F, 0.0F, -15.5F, 7.0F, 2.0F, 10.0F)
                        .texOffs(162, 37).addBox(-3.0F, -2.0F, -15.0F, 6.0F, 2.0F, 9.0F),
                PartPose.offsetAndRotation(0.0F, 0.4F, 2.0F, 0.24F, 0.0F, 0.0F));
        upperJaw.addOrReplaceChild("hat",
                CubeListBuilder.create()
                        .texOffs(40, 0).addBox(-8.0F, -1.0F, -8.0F, 16.0F, 1.0F, 16.0F)
                        .texOffs(96, 37).addBox(-4.0F, -5.0F, -4.0F, 8.0F, 4.0F, 8.0F)
                        .texOffs(104, 0).addBox(-8.0F, -2.0F, -8.0F, 1.0F, 1.0F, 16.0F)
                        .texOffs(138, 0).addBox(7.0F, -2.0F, -8.0F, 1.0F, 1.0F, 16.0F),
                PartPose.offsetAndRotation(0.3F, -4.0F, -1.5F, -0.12F, 0.12F, 0.07F));
        PartDefinition rightArm = root.addOrReplaceChild("right_arm",
                CubeListBuilder.create()
                        .texOffs(138, 23).addBox(-2.0F, -1.5F, -2.0F, 4.0F, 9.0F, 4.0F),
                PartPose.offsetAndRotation(-7.2F, -3.0F, -0.5F, -0.15F, 0.0F, 0.16F));
        PartDefinition rightForearm = rightArm.addOrReplaceChild("right_forearm",
                CubeListBuilder.create()
                        .texOffs(192, 37).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 8.0F, 3.0F)
                        .texOffs(102, 49).addBox(-2.0F, 7.0F, -2.0F, 4.0F, 3.0F, 4.0F),
                PartPose.offsetAndRotation(0.0F, 7.0F, 0.0F, -0.55F, 0.0F, -0.1F));
        rightForearm.addOrReplaceChild("right_claw_1",
                CubeListBuilder.create()
                        .texOffs(162, 49).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 3.0F, 1.0F),
                PartPose.offsetAndRotation(-1.3F, 9.8F, -1.0F, -0.25F, 0.0F, 0.0F));
        rightForearm.addOrReplaceChild("right_claw_2",
                CubeListBuilder.create()
                        .texOffs(162, 49).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 3.0F, 1.0F),
                PartPose.offsetAndRotation(0.0F, 9.8F, -1.0F, -0.25F, 0.0F, 0.0F));
        rightForearm.addOrReplaceChild("right_claw_3",
                CubeListBuilder.create()
                        .texOffs(162, 49).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 3.0F, 1.0F),
                PartPose.offsetAndRotation(1.3F, 9.8F, -1.0F, -0.25F, 0.0F, 0.0F));
        PartDefinition leftArm = root.addOrReplaceChild("left_arm",
                CubeListBuilder.create()
                        .texOffs(138, 23).addBox(-2.0F, -1.5F, -2.0F, 4.0F, 9.0F, 4.0F),
                PartPose.offsetAndRotation(7.2F, -3.0F, -0.5F, -0.15F, 0.0F, -0.16F));
        PartDefinition leftForearm = leftArm.addOrReplaceChild("left_forearm",
                CubeListBuilder.create()
                        .texOffs(192, 37).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 8.0F, 3.0F)
                        .texOffs(102, 49).addBox(-2.0F, 7.0F, -2.0F, 4.0F, 3.0F, 4.0F),
                PartPose.offsetAndRotation(0.0F, 7.0F, 0.0F, -0.55F, 0.0F, 0.1F));
        leftForearm.addOrReplaceChild("left_claw_1",
                CubeListBuilder.create()
                        .texOffs(162, 49).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 3.0F, 1.0F),
                PartPose.offsetAndRotation(-1.3F, 9.8F, -1.0F, -0.25F, 0.0F, 0.0F));
        leftForearm.addOrReplaceChild("left_claw_2",
                CubeListBuilder.create()
                        .texOffs(162, 49).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 3.0F, 1.0F),
                PartPose.offsetAndRotation(0.0F, 9.8F, -1.0F, -0.25F, 0.0F, 0.0F));
        leftForearm.addOrReplaceChild("left_claw_3",
                CubeListBuilder.create()
                        .texOffs(162, 49).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 3.0F, 1.0F),
                PartPose.offsetAndRotation(1.3F, 9.8F, -1.0F, -0.25F, 0.0F, 0.0F));
        rightForearm.addOrReplaceChild("bottle",
                CubeListBuilder.create()
                        .texOffs(90, 49).addBox(-1.5F, -1.0F, -1.5F, 3.0F, 5.0F, 3.0F)
                        .texOffs(166, 49).addBox(-0.5F, -3.0F, -0.5F, 1.0F, 2.0F, 1.0F),
                PartPose.offsetAndRotation(0.0F, 9.5F, -2.4F, 1.45F, 0.0F, 0.2F));

        return LayerDefinition.create(mesh, 256, 64);
    }

    /** Suma el movimiento a la pose inicial, que {@code super} restaura en cada fotograma. */
    @Override
    public void setupAnim(FolkRenderState state) {
        super.setupAnim(state);
        this.head.xRot += state.xRot * Mth.DEG_TO_RAD;
        this.head.yRot += state.yRot * Mth.DEG_TO_RAD;

        float age = state.ageInTicks;
        float speed = Math.min(1.0F, state.walkAnimationSpeed);
        float swim = state.swimAmount;
        float land = 1.0F - swim;
        float stride = Mth.cos(state.walkAnimationPos * 0.55F) * speed;
        float breath = Mth.sin(age * 0.07F);

        // En el agua todo el cuerpo se tiende boca abajo, con la cabeza mirando al frente
        ModelPart whole = root();
        whole.xRot += swim * LYING;
        whole.y += swim * SWIM_DROP;
        whole.zRot += swim * rollAngle(state.specialTicks);
        this.head.xRot -= swim * LYING * 0.9F;

        this.rightLeg.xRot += stride * (0.75F * land + 0.3F * swim);
        this.leftLeg.xRot -= stride * (0.75F * land + 0.3F * swim);
        this.rightShin.xRot += Math.max(0.0F, -stride) * 0.5F * land;
        this.leftShin.xRot += Math.max(0.0F, stride) * 0.5F * land;
        this.body.zRot += stride * 0.05F * land;
        this.body.xRot += breath * 0.015F;

        // La onda de la cola avanza de la base a la punta. Tendido, el lado a lado es otro eje
        float wave = 0.07F + speed * 0.12F + swim * 0.08F;
        for (int i = 0; i < this.tail.length; i++) {
            float bend = Mth.sin(age * wave * 1.6F - i * 0.9F) * (0.08F + 0.05F * i + speed * 0.05F);
            this.tail[i].yRot += bend * land;
            this.tail[i].zRot += bend * swim;
        }
        this.tail[0].xRot -= swim * 0.95F;

        float grab = state.specialTicks > 0.0F ? 1.0F : 0.0F;
        float reach = state.angry && grab == 0.0F ? -0.55F * land : 0.0F;
        this.rightArm.xRot += reach - stride * 0.4F * land - state.strike() * 0.6F - grab * 1.0F;
        this.leftArm.xRot += reach + stride * 0.4F * land - state.strike() * 0.6F - grab * 1.0F;
        this.rightForearm.xRot += breath * 0.03F;
        this.leftForearm.xRot -= breath * 0.03F;

        // Abre las fauces al perseguir, las abre más al lanzar el mordisco y las cierra al agarrar
        float jaws = (state.angry ? 0.14F : 0.0F) + breath * 0.02F + state.strike() * 0.3F - grab * 0.2F;
        this.upperJaw.xRot -= jaws;
        this.lowerJaw.xRot += jaws;
        this.head.yRot += grab * land * Mth.sin(age * 1.1F) * 0.5F;
    }

    private static float rollAngle(float ticks) {
        float t = Mth.clamp(ticks / HombreCaimanEntity.GRAB_TICKS, 0.0F, 1.0F);
        return t * t * (3.0F - 2.0F * t) * Mth.TWO_PI * 2.0F;
    }
}
