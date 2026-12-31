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
 * La Llorona: espíritu ahogado que flota sobre un vestido roto y mece un chal vacío. Al atacar suelta el chal y estira los brazos.
 */
public class LloronaModel extends EntityModel<FolkRenderState> {

    public static final ModelLayerLocation LAYER = new ModelLayerLocation(MitosYFaunaMod.id("llorona"), "main");

    private final ModelPart rightLock;
    private final ModelPart leftLock;
    private final ModelPart head;
    private final ModelPart hairBack;
    private final ModelPart rightArm;
    private final ModelPart leftArm;
    private final ModelPart shawl;
    private final ModelPart body;
    private final ModelPart skirtMiddle;
    private final ModelPart skirtBottom;

    public LloronaModel(ModelPart root) {
        super(root);
        this.rightLock = root.getChild("head").getChild("hair").getChild("lock_right");
        this.leftLock = root.getChild("head").getChild("hair").getChild("lock_left");
        this.head = root.getChild("head");
        this.hairBack = root.getChild("head").getChild("hair").getChild("hair_back");
        this.rightArm = root.getChild("right_arm");
        this.leftArm = root.getChild("left_arm");
        this.shawl = root.getChild("shawl");
        this.body = root.getChild("body");
        this.skirtMiddle = root.getChild("body").getChild("skirt_top").getChild("skirt_middle");
        this.skirtBottom = root.getChild("body").getChild("skirt_top").getChild("skirt_middle").getChild("skirt_bottom");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();

        PartDefinition body = root.addOrReplaceChild("body",
                CubeListBuilder.create()
                        .texOffs(50, 21).addBox(-3.0F, 0.0F, -2.0F, 6.0F, 9.0F, 4.0F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.1F, 0.0F, 0.0F));
        PartDefinition skirtTop = body.addOrReplaceChild("skirt_top",
                CubeListBuilder.create()
                        .texOffs(70, 21).addBox(-4.0F, 0.0F, -3.0F, 8.0F, 6.0F, 6.0F),
                PartPose.offsetAndRotation(0.0F, 8.0F, 0.0F, 0.06F, 0.0F, 0.0F));
        PartDefinition skirtMiddle = skirtTop.addOrReplaceChild("skirt_middle",
                CubeListBuilder.create()
                        .texOffs(6, 21).addBox(-5.0F, 0.0F, -3.5F, 10.0F, 6.0F, 8.0F),
                PartPose.offsetAndRotation(0.0F, 4.0F, 0.0F, 0.12F, 0.0F, 0.0F));
        skirtMiddle.addOrReplaceChild("skirt_bottom",
                CubeListBuilder.create()
                        .texOffs(22, 0).addBox(-6.0F, 0.0F, -4.0F, 12.0F, 8.0F, 10.0F),
                PartPose.offsetAndRotation(0.0F, 4.0F, 0.5F, 0.16F, 0.0F, 0.0F));
        PartDefinition head = root.addOrReplaceChild("head",
                CubeListBuilder.create()
                        .texOffs(98, 0).addBox(-3.5F, -9.0F, -3.5F, 7.0F, 9.0F, 7.0F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -1.0F, 0.18F, 0.0F, 0.0F));
        PartDefinition hair = head.addOrReplaceChild("hair",
                CubeListBuilder.create()
                        .texOffs(66, 0).addBox(-4.0F, -9.6F, -4.0F, 8.0F, 10.0F, 8.0F),
                PartPose.offset(0.0F, 0.0F, 0.0F));
        hair.addOrReplaceChild("lock_right",
                CubeListBuilder.create()
                        .texOffs(0, 21).addBox(-1.0F, 0.0F, -0.6F, 2.0F, 15.0F, 1.0F),
                PartPose.offsetAndRotation(-3.4F, -6.0F, -4.0F, -0.05F, 0.0F, 0.06F));
        hair.addOrReplaceChild("lock_left",
                CubeListBuilder.create()
                        .texOffs(0, 21).addBox(-1.0F, 0.0F, -0.6F, 2.0F, 15.0F, 1.0F),
                PartPose.offsetAndRotation(3.4F, -6.0F, -4.0F, -0.05F, 0.0F, -0.06F));
        hair.addOrReplaceChild("hair_back",
                CubeListBuilder.create()
                        .texOffs(0, 0).addBox(-4.5F, 0.0F, 0.0F, 9.0F, 19.0F, 2.0F),
                PartPose.offsetAndRotation(0.0F, -3.0F, 3.0F, 0.12F, 0.0F, 0.0F));
        PartDefinition lily = hair.addOrReplaceChild("lily",
                CubeListBuilder.create()
                        .texOffs(22, 37).addBox(-4.0F, -3.0F, 0.0F, 8.0F, 5.0F, 0.0F),
                PartPose.offsetAndRotation(3.2F, -8.2F, -3.4F, 0.0F, -0.5F, 0.15F));
        lily.addOrReplaceChild("lily_cross",
                CubeListBuilder.create()
                        .texOffs(38, 37).addBox(-4.0F, -3.0F, 0.0F, 8.0F, 5.0F, 0.0F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 1.57F, 0.0F));
        root.addOrReplaceChild("right_arm",
                CubeListBuilder.create()
                        .texOffs(42, 21).addBox(-1.0F, -1.0F, -1.0F, 2.0F, 12.0F, 2.0F)
                        .texOffs(98, 21).addBox(-2.0F, 3.0F, -2.0F, 4.0F, 7.0F, 4.0F),
                PartPose.offsetAndRotation(-4.0F, 1.5F, -0.5F, -0.95F, 0.5F, 0.0F));
        root.addOrReplaceChild("left_arm",
                CubeListBuilder.create()
                        .texOffs(42, 21).addBox(-1.0F, -1.0F, -1.0F, 2.0F, 12.0F, 2.0F)
                        .texOffs(98, 21).addBox(-2.0F, 3.0F, -2.0F, 4.0F, 7.0F, 4.0F),
                PartPose.offsetAndRotation(4.0F, 1.5F, -0.5F, -0.95F, -0.5F, 0.0F));
        root.addOrReplaceChild("shawl",
                CubeListBuilder.create()
                        .texOffs(0, 37).addBox(-4.0F, -1.0F, -1.5F, 8.0F, 3.0F, 3.0F)
                        .texOffs(54, 37).addBox(-3.0F, 2.0F, -0.5F, 2.0F, 4.0F, 1.0F),
                PartPose.offsetAndRotation(0.0F, 8.0F, -8.0F, 0.12F, 0.0F, 0.08F));

        return LayerDefinition.create(mesh, 128, 128);
    }

    /** Suma el movimiento a la pose inicial, que {@code super} restaura en cada fotograma. */
    @Override
    public void setupAnim(FolkRenderState state) {
        super.setupAnim(state);
        this.head.xRot += state.xRot * Mth.DEG_TO_RAD;
        this.head.yRot += state.yRot * Mth.DEG_TO_RAD;

        float sway = Mth.sin(state.ageInTicks * 0.08F);
        float drift = Mth.sin(state.ageInTicks * 0.08F - 1.2F);
        this.skirtMiddle.xRot += drift * 0.06F + state.walkAnimationSpeed * 0.15F;
        this.skirtBottom.xRot += drift * 0.1F + state.walkAnimationSpeed * 0.25F;
        this.skirtBottom.zRot += sway * 0.06F;
        this.hairBack.xRot += drift * 0.05F + state.walkAnimationSpeed * 0.2F;
        this.shawl.visible = !state.angry;
        this.shawl.zRot += sway * 0.1F;
        if (state.angry) {
            this.rightArm.xRot -= 0.6F - sway * 0.1F;
            this.leftArm.xRot -= 0.6F + sway * 0.1F;
            this.rightArm.yRot = 0.0F;
            this.leftArm.yRot = 0.0F;
        } else {
            this.rightArm.xRot += sway * 0.06F;
            this.leftArm.xRot -= sway * 0.06F;
        }
        this.rightArm.xRot -= state.strike() * 0.9F;
        this.leftArm.xRot -= state.strike() * 0.9F;
        haunt(state, sway, drift);
    }

    /** Flota sin pisar el suelo y, mientras no ataca, los sollozos le sacuden la cabeza y los brazos. */
    private void haunt(FolkRenderState state, float sway, float drift) {
        this.root.y += drift * 1.2F - 1.2F;
        this.body.zRot += sway * 0.03F;
        this.head.zRot += drift * 0.05F;
        this.rightLock.zRot += sway * 0.06F;
        this.leftLock.zRot += sway * 0.06F;
        this.rightLock.xRot += state.walkAnimationSpeed * 0.15F;
        this.leftLock.xRot += state.walkAnimationSpeed * 0.15F;
        if (state.angry) {
            return;
        }
        float sob = IdleMotion.window(state.idleTicks, 140.0F, 60.0F, 12.0F);
        float shudder = Mth.sin(state.ageInTicks * 1.3F) * sob;
        this.head.xRot += sob * 0.25F + shudder * 0.05F;
        this.rightArm.xRot -= sob * 0.15F + shudder * 0.03F;
        this.leftArm.xRot -= sob * 0.15F + shudder * 0.03F;
    }
}
