package io.github.alexf6.mitosyfauna.client.model;

import io.github.alexf6.mitosyfauna.MitosYFaunaMod;
import io.github.alexf6.mitosyfauna.client.renderer.FolkRenderState;
import io.github.alexf6.mitosyfauna.entity.CandilejaEntity;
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
 * La Candileja: olla de barro reventada y llena de fuego, con cara de abuela. Sus dos nietos, ollitas con su propia
 * llama, giran a su alrededor. Abre la boca al perseguir y rueda sobre sí misma al embestir.
 */
public class CandilejaModel extends EntityModel<FolkRenderState> {

    public static final ModelLayerLocation LAYER = new ModelLayerLocation(MitosYFaunaMod.id("candileja"), "main");

    private final ModelPart core;
    private final ModelPart upper;
    private final ModelPart lower;
    private final ModelPart bun;
    private final ModelPart shell;
    private final ModelPart rightOrbit;
    private final ModelPart leftOrbit;
    private final ModelPart rightKid;
    private final ModelPart leftKid;
    private final ModelPart[] hair;
    private final ModelPart[] trail;
    private final ModelPart[] kidHair;
    private final ModelPart[] kidTrail;
    private final ModelPart[] shards;

    public CandilejaModel(ModelPart root) {
        super(root);
        this.core = root.getChild("core");
        this.upper = root.getChild("core").getChild("upper");
        this.lower = root.getChild("core").getChild("lower");
        this.bun = root.getChild("core").getChild("upper").getChild("bun");
        this.shell = root.getChild("core").getChild("shell");
        this.rightOrbit = root.getChild("right_orbit");
        this.leftOrbit = root.getChild("left_orbit");
        this.rightKid = root.getChild("right_orbit").getChild("right_kid");
        this.leftKid = root.getChild("left_orbit").getChild("left_kid");
        this.hair = new ModelPart[] {
                root.getChild("core").getChild("upper").getChild("hair_1"),
                root.getChild("core").getChild("upper").getChild("hair_2"),
                root.getChild("core").getChild("upper").getChild("hair_3"),
                root.getChild("core").getChild("upper").getChild("hair_4"),
                root.getChild("core").getChild("upper").getChild("hair_5"),
                root.getChild("core").getChild("upper").getChild("hair_6"),
                root.getChild("core").getChild("upper").getChild("hair_7")
        };
        this.trail = new ModelPart[] {
                root.getChild("core").getChild("trail_1"),
                root.getChild("core").getChild("trail_2"),
                root.getChild("core").getChild("trail_3"),
                root.getChild("core").getChild("trail_4"),
                root.getChild("core").getChild("trail_5")
        };
        this.kidHair = new ModelPart[] {
                root.getChild("right_orbit").getChild("right_kid").getChild("right_kid_hair_1"),
                root.getChild("right_orbit").getChild("right_kid").getChild("right_kid_hair_2"),
                root.getChild("right_orbit").getChild("right_kid").getChild("right_kid_hair_3"),
                root.getChild("left_orbit").getChild("left_kid").getChild("left_kid_hair_1"),
                root.getChild("left_orbit").getChild("left_kid").getChild("left_kid_hair_2"),
                root.getChild("left_orbit").getChild("left_kid").getChild("left_kid_hair_3")
        };
        this.kidTrail = new ModelPart[] {
                root.getChild("right_orbit").getChild("right_kid").getChild("right_kid_trail"),
                root.getChild("left_orbit").getChild("left_kid").getChild("left_kid_trail")
        };
        this.shards = new ModelPart[] {
                root.getChild("core").getChild("shell").getChild("shard_arm_1").getChild("shard_1"),
                root.getChild("core").getChild("shell").getChild("shard_arm_2").getChild("shard_2"),
                root.getChild("core").getChild("shell").getChild("shard_arm_3").getChild("shard_3"),
                root.getChild("core").getChild("shell").getChild("shard_arm_4").getChild("shard_4"),
                root.getChild("core").getChild("shell").getChild("shard_arm_5").getChild("shard_5")
        };
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();

        PartDefinition core = root.addOrReplaceChild("core",
                CubeListBuilder.create()
                        .texOffs(88, 0).addBox(-4.5F, -4.0F, -4.5F, 9.0F, 8.0F, 9.0F),
                PartPose.offset(0.0F, 12.0F, 0.0F));
        PartDefinition upper = core.addOrReplaceChild("upper",
                CubeListBuilder.create()
                        .texOffs(0, 0).addBox(-5.5F, -7.0F, -9.5F, 11.0F, 8.0F, 11.0F)
                        .texOffs(40, 19).addBox(-6.5F, -5.5F, -7.5F, 13.0F, 4.0F, 7.0F)
                        .texOffs(0, 34).addBox(-3.8F, -8.5F, -7.8F, 8.0F, 2.0F, 8.0F)
                        .texOffs(70, 34).addBox(-1.0F, -3.2F, -11.2F, 2.0F, 3.0F, 2.0F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 4.0F, -0.16F, 0.0F, 0.0F));
        core.addOrReplaceChild("lower",
                CubeListBuilder.create()
                        .texOffs(44, 0).addBox(-5.5F, 0.0F, -9.5F, 11.0F, 7.0F, 11.0F)
                        .texOffs(42, 34).addBox(-3.5F, 7.0F, -7.5F, 7.0F, 1.0F, 7.0F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 4.0F, 0.2F, 0.0F, 0.0F));
        upper.addOrReplaceChild("bun",
                CubeListBuilder.create()
                        .texOffs(80, 19).addBox(-2.5F, -6.0F, -2.5F, 5.0F, 6.0F, 5.0F),
                PartPose.offset(0.0F, -8.5F, -3.8F));
        upper.addOrReplaceChild("hair_1",
                CubeListBuilder.create()
                        .texOffs(0, 19).addBox(-4.0F, -14.0F, 0.0F, 8.0F, 15.0F, 0.0F),
                PartPose.offsetAndRotation(-3.0F, -7.5F, -6.3F, 0.12F, 0.6F, 0.0F));
        upper.addOrReplaceChild("hair_2",
                CubeListBuilder.create()
                        .texOffs(0, 19).addBox(-4.0F, -14.0F, 0.0F, 8.0F, 15.0F, 0.0F),
                PartPose.offsetAndRotation(0.0F, -7.5F, -7.0F, 0.15F, 0.0F, 0.0F));
        upper.addOrReplaceChild("hair_3",
                CubeListBuilder.create()
                        .texOffs(0, 19).addBox(-4.0F, -14.0F, 0.0F, 8.0F, 15.0F, 0.0F),
                PartPose.offsetAndRotation(3.0F, -7.5F, -6.3F, 0.12F, -0.6F, 0.0F));
        upper.addOrReplaceChild("hair_4",
                CubeListBuilder.create()
                        .texOffs(0, 19).addBox(-4.0F, -14.0F, 0.0F, 8.0F, 15.0F, 0.0F),
                PartPose.offsetAndRotation(-3.4F, -7.5F, -2.8F, 0.2F, 1.5F, 0.0F));
        upper.addOrReplaceChild("hair_5",
                CubeListBuilder.create()
                        .texOffs(0, 19).addBox(-4.0F, -14.0F, 0.0F, 8.0F, 15.0F, 0.0F),
                PartPose.offsetAndRotation(3.4F, -7.5F, -2.8F, 0.2F, -1.5F, 0.0F));
        upper.addOrReplaceChild("hair_6",
                CubeListBuilder.create()
                        .texOffs(0, 19).addBox(-4.0F, -14.0F, 0.0F, 8.0F, 15.0F, 0.0F),
                PartPose.offsetAndRotation(-2.0F, -7.5F, -0.8F, 0.2F, 2.7F, 0.0F));
        upper.addOrReplaceChild("hair_7",
                CubeListBuilder.create()
                        .texOffs(0, 19).addBox(-4.0F, -14.0F, 0.0F, 8.0F, 15.0F, 0.0F),
                PartPose.offsetAndRotation(2.0F, -7.5F, -0.8F, 0.2F, -2.7F, 0.0F));
        PartDefinition shell = core.addOrReplaceChild("shell",
                CubeListBuilder.create(),
                PartPose.offset(0.0F, 1.0F, 0.0F));
        PartDefinition shardArm1 = shell.addOrReplaceChild("shard_arm_1",
                CubeListBuilder.create(),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.35F, 0.9F, 0.0F));
        shardArm1.addOrReplaceChild("shard_1",
                CubeListBuilder.create()
                        .texOffs(94, 34).addBox(-2.0F, -1.5F, 0.0F, 4.0F, 3.0F, 1.0F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -10.5F, 0.2F, 0.0F, 0.4F));
        PartDefinition shardArm2 = shell.addOrReplaceChild("shard_arm_2",
                CubeListBuilder.create(),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.5F, -1.1F, 0.0F));
        shardArm2.addOrReplaceChild("shard_2",
                CubeListBuilder.create()
                        .texOffs(94, 34).addBox(-2.0F, -1.5F, 0.0F, 4.0F, 3.0F, 1.0F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -10.5F, 0.2F, 0.0F, -0.3F));
        PartDefinition shardArm3 = shell.addOrReplaceChild("shard_arm_3",
                CubeListBuilder.create(),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.2F, 2.4F, 0.0F));
        shardArm3.addOrReplaceChild("shard_3",
                CubeListBuilder.create()
                        .texOffs(94, 34).addBox(-2.0F, -1.5F, 0.0F, 4.0F, 3.0F, 1.0F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -10.5F, 0.2F, 0.0F, 0.2F));
        PartDefinition shardArm4 = shell.addOrReplaceChild("shard_arm_4",
                CubeListBuilder.create(),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.3F, -2.3F, 0.0F));
        shardArm4.addOrReplaceChild("shard_4",
                CubeListBuilder.create()
                        .texOffs(94, 34).addBox(-2.0F, -1.5F, 0.0F, 4.0F, 3.0F, 1.0F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -10.5F, 0.2F, 0.0F, -0.5F));
        PartDefinition shardArm5 = shell.addOrReplaceChild("shard_arm_5",
                CubeListBuilder.create(),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.75F, 3.1F, 0.0F));
        shardArm5.addOrReplaceChild("shard_5",
                CubeListBuilder.create()
                        .texOffs(94, 34).addBox(-2.0F, -1.5F, 0.0F, 4.0F, 3.0F, 1.0F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -10.5F, 0.2F, 0.0F, 0.7F));
        core.addOrReplaceChild("trail_1",
                CubeListBuilder.create()
                        .texOffs(0, 19).addBox(-4.0F, -14.0F, 0.0F, 8.0F, 15.0F, 0.0F),
                PartPose.offsetAndRotation(-3.5F, -2.0F, 5.0F, -1.2F, -0.35F, 0.0F));
        core.addOrReplaceChild("trail_2",
                CubeListBuilder.create()
                        .texOffs(0, 19).addBox(-4.0F, -14.0F, 0.0F, 8.0F, 15.0F, 0.0F),
                PartPose.offsetAndRotation(0.0F, -3.0F, 5.0F, -1.2F, 0.0F, 0.0F));
        core.addOrReplaceChild("trail_3",
                CubeListBuilder.create()
                        .texOffs(0, 19).addBox(-4.0F, -14.0F, 0.0F, 8.0F, 15.0F, 0.0F),
                PartPose.offsetAndRotation(3.5F, -2.0F, 5.0F, -1.2F, 0.35F, 0.0F));
        core.addOrReplaceChild("trail_4",
                CubeListBuilder.create()
                        .texOffs(0, 19).addBox(-4.0F, -14.0F, 0.0F, 8.0F, 15.0F, 0.0F),
                PartPose.offsetAndRotation(-2.0F, 2.0F, 5.0F, -1.32F, -0.2F, 0.0F));
        core.addOrReplaceChild("trail_5",
                CubeListBuilder.create()
                        .texOffs(0, 19).addBox(-4.0F, -14.0F, 0.0F, 8.0F, 15.0F, 0.0F),
                PartPose.offsetAndRotation(2.0F, 2.0F, 5.0F, -1.32F, 0.2F, 0.0F));
        PartDefinition rightOrbit = root.addOrReplaceChild("right_orbit",
                CubeListBuilder.create(),
                PartPose.offsetAndRotation(0.0F, 12.0F, 0.0F, 0.0F, -0.4F, 0.0F));
        PartDefinition rightKid = rightOrbit.addOrReplaceChild("right_kid",
                CubeListBuilder.create()
                        .texOffs(16, 19).addBox(-3.0F, -3.0F, -3.0F, 6.0F, 6.0F, 6.0F)
                        .texOffs(78, 34).addBox(-2.0F, 3.0F, -2.0F, 4.0F, 1.0F, 4.0F),
                PartPose.offsetAndRotation(-13.5F, 1.5F, -1.0F, 0.0F, 0.4F, -0.12F));
        rightKid.addOrReplaceChild("right_kid_hair_1",
                CubeListBuilder.create()
                        .texOffs(32, 34).addBox(-2.5F, -8.0F, 0.0F, 5.0F, 9.0F, 0.0F),
                PartPose.offsetAndRotation(-1.3F, -2.5F, -1.0F, 0.1F, 0.5F, 0.0F));
        rightKid.addOrReplaceChild("right_kid_hair_2",
                CubeListBuilder.create()
                        .texOffs(32, 34).addBox(-2.5F, -8.0F, 0.0F, 5.0F, 9.0F, 0.0F),
                PartPose.offsetAndRotation(1.3F, -2.5F, -1.0F, 0.1F, -0.5F, 0.0F));
        rightKid.addOrReplaceChild("right_kid_hair_3",
                CubeListBuilder.create()
                        .texOffs(32, 34).addBox(-2.5F, -8.0F, 0.0F, 5.0F, 9.0F, 0.0F),
                PartPose.offsetAndRotation(0.0F, -2.5F, 1.5F, 0.1F, 3.1F, 0.0F));
        rightKid.addOrReplaceChild("right_kid_trail",
                CubeListBuilder.create()
                        .texOffs(32, 34).addBox(-2.5F, -8.0F, 0.0F, 5.0F, 9.0F, 0.0F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 2.5F, -1.25F, 0.0F, 0.0F));
        PartDefinition leftOrbit = root.addOrReplaceChild("left_orbit",
                CubeListBuilder.create(),
                PartPose.offsetAndRotation(0.0F, 12.0F, 0.0F, 0.0F, 0.4F, 0.0F));
        PartDefinition leftKid = leftOrbit.addOrReplaceChild("left_kid",
                CubeListBuilder.create()
                        .texOffs(16, 19).addBox(-3.0F, -3.0F, -3.0F, 6.0F, 6.0F, 6.0F)
                        .texOffs(78, 34).addBox(-2.0F, 3.0F, -2.0F, 4.0F, 1.0F, 4.0F),
                PartPose.offsetAndRotation(13.5F, 1.5F, -1.0F, 0.0F, -0.4F, 0.12F));
        leftKid.addOrReplaceChild("left_kid_hair_1",
                CubeListBuilder.create()
                        .texOffs(32, 34).addBox(-2.5F, -8.0F, 0.0F, 5.0F, 9.0F, 0.0F),
                PartPose.offsetAndRotation(-1.3F, -2.5F, -1.0F, 0.1F, 0.5F, 0.0F));
        leftKid.addOrReplaceChild("left_kid_hair_2",
                CubeListBuilder.create()
                        .texOffs(32, 34).addBox(-2.5F, -8.0F, 0.0F, 5.0F, 9.0F, 0.0F),
                PartPose.offsetAndRotation(1.3F, -2.5F, -1.0F, 0.1F, -0.5F, 0.0F));
        leftKid.addOrReplaceChild("left_kid_hair_3",
                CubeListBuilder.create()
                        .texOffs(32, 34).addBox(-2.5F, -8.0F, 0.0F, 5.0F, 9.0F, 0.0F),
                PartPose.offsetAndRotation(0.0F, -2.5F, 1.5F, 0.1F, 3.1F, 0.0F));
        leftKid.addOrReplaceChild("left_kid_trail",
                CubeListBuilder.create()
                        .texOffs(32, 34).addBox(-2.5F, -8.0F, 0.0F, 5.0F, 9.0F, 0.0F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 2.5F, -1.25F, 0.0F, 0.0F));

        return LayerDefinition.create(mesh, 128, 64);
    }

    /** Suma el movimiento a la pose inicial, que {@code super} restaura en cada fotograma. */
    @Override
    public void setupAnim(FolkRenderState state) {
        super.setupAnim(state);
        float age = state.ageInTicks;
        float speed = Math.min(1.0F, state.walkAnimationSpeed);
        float roll = rollAngle(state.specialTicks);
        this.core.y += Mth.sin(age * 0.12F) * 1.2F;
        this.core.xRot += state.xRot * Mth.DEG_TO_RAD * 0.6F + speed * 0.15F + roll;
        this.core.yRot += state.yRot * Mth.DEG_TO_RAD;

        float mouth = (state.angry ? 0.1F + Mth.sin(age * 0.45F) * 0.05F : Mth.sin(age * 0.08F) * 0.03F) + state.strike() * 0.35F;
        this.upper.xRot -= mouth;
        this.lower.xRot += mouth;

        // Los nietos dan vueltas mirando siempre al frente
        float orbit = age * 0.06F;
        this.rightOrbit.yRot += orbit;
        this.leftOrbit.yRot += orbit;
        this.rightKid.yRot -= orbit;
        this.leftKid.yRot -= orbit;
        this.rightKid.y += Mth.sin(age * 0.15F) * 1.5F;
        this.leftKid.y += Mth.sin(age * 0.15F + 2.0F) * 1.5F;
        this.shell.yRot -= age * 0.04F;
        for (int i = 0; i < this.shards.length; i++) {
            this.shards[i].zRot += age * 0.05F + i;
        }

        flicker(this.hair, age, speed * 0.35F, 1.0F);
        flicker(this.kidHair, age * 1.2F, speed * 0.35F, 1.0F);
        flicker(this.trail, age, 0.0F, 0.35F + speed * 0.65F);
        flicker(this.kidTrail, age, 0.0F, 0.2F + speed * 0.8F);
        this.bun.yScale = 1.0F + Mth.sin(age * 0.3F) * 0.12F;
    }

    /** Dos vueltas completas que arrancan y frenan suave, para terminar en la misma postura. */
    private static float rollAngle(float ticks) {
        float t = Mth.clamp(ticks / CandilejaEntity.ROLL_TICKS, 0.0F, 1.0F);
        return t * t * (3.0F - 2.0F * t) * Mth.TWO_PI * 2.0F;
    }

    /** Las llamas se alargan y encogen a destiempo; {@code lean} las inclina hacia atrás. */
    private static void flicker(ModelPart[] flames, float age, float lean, float length) {
        for (int i = 0; i < flames.length; i++) {
            flames[i].yScale = length * (1.0F + Mth.sin(age * 0.4F + i * 1.9F) * 0.18F);
            flames[i].zRot += Mth.sin(age * 0.27F + i * 2.3F) * 0.07F;
            flames[i].xRot -= lean;
        }
    }
}
