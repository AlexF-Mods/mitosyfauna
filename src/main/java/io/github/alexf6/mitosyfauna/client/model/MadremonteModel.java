package io.github.alexf6.mitosyfauna.client.model;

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
 * La Madremonte: el monte hecho mujer. Falda de hojas, cara de madera con ojos encendidos, manos de rama, raíces por
 * pies y un tucán en el sombrero. Se mece despacio y alza los brazos cuando persigue a alguien.
 */
public class MadremonteModel extends EntityModel<FolkRenderState> {

    public static final ModelLayerLocation LAYER = new ModelLayerLocation(MitosYFaunaMod.id("madremonte"), "main");

    private final ModelPart head;
    private final ModelPart hairBack;
    private final ModelPart hat;
    private final ModelPart birdHead;
    private final ModelPart trunk;
    private final ModelPart trunkLow;
    private final ModelPart rightArm;
    private final ModelPart rightForearm;
    private final ModelPart leftArm;
    private final ModelPart leftForearm;
    private final ModelPart root1;
    private final ModelPart root2;
    private final ModelPart root3;
    private final ModelPart root4;
    private final ModelPart root5;

    public MadremonteModel(ModelPart root) {
        super(root);
        this.head = root.getChild("head");
        this.hairBack = root.getChild("head").getChild("hair_back");
        this.hat = root.getChild("head").getChild("hat");
        this.birdHead = root.getChild("head").getChild("hat").getChild("bird").getChild("bird_head");
        this.trunk = root.getChild("body").getChild("trunk");
        this.trunkLow = root.getChild("body").getChild("trunk").getChild("trunk_low");
        this.rightArm = root.getChild("right_arm");
        this.rightForearm = root.getChild("right_arm").getChild("right_forearm");
        this.leftArm = root.getChild("left_arm");
        this.leftForearm = root.getChild("left_arm").getChild("left_forearm");
        this.root1 = root.getChild("root_1");
        this.root2 = root.getChild("root_2");
        this.root3 = root.getChild("root_3");
        this.root4 = root.getChild("root_4");
        this.root5 = root.getChild("root_5");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();

        PartDefinition body = root.addOrReplaceChild("body",
                CubeListBuilder.create()
                        .texOffs(80, 0).addBox(-3.5F, -13.0F, -2.5F, 7.0F, 14.0F, 5.0F),
                PartPose.offsetAndRotation(0.0F, -2.0F, 0.0F, 0.05F, 0.0F, 0.0F));
        PartDefinition bodice = body.addOrReplaceChild("bodice",
                CubeListBuilder.create()
                        .texOffs(132, 0).addBox(-4.5F, -0.5F, -3.5F, 9.0F, 8.0F, 7.0F),
                PartPose.offset(0.0F, -13.0F, 0.0F));
        PartDefinition trunk = body.addOrReplaceChild("trunk",
                CubeListBuilder.create()
                        .texOffs(164, 0).addBox(-4.0F, -1.0F, -3.5F, 8.0F, 8.0F, 7.0F),
                PartPose.offset(0.0F, 0.0F, 0.0F));
        PartDefinition trunkLow = trunk.addOrReplaceChild("trunk_low",
                CubeListBuilder.create()
                        .texOffs(24, 0).addBox(-6.0F, 0.0F, -5.5F, 12.0F, 13.0F, 11.0F),
                PartPose.offset(0.0F, 6.0F, 0.0F));
        PartDefinition low1 = trunkLow.addOrReplaceChild("low_1",
                CubeListBuilder.create(),
                PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.0F, 0.349066F, 0.0F));
        low1.addOrReplaceChild("low_blade_1",
                CubeListBuilder.create()
                        .texOffs(206, 0).addBox(-4.5F, 0.0F, 0.0F, 9.0F, 14.0F, 0.0F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -6.6F, -0.42F, 0.0F, 0.0F));
        PartDefinition low2 = trunkLow.addOrReplaceChild("low_2",
                CubeListBuilder.create(),
                PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.0F, 1.0472F, 0.0F));
        low2.addOrReplaceChild("low_blade_2",
                CubeListBuilder.create()
                        .texOffs(206, 0).addBox(-4.5F, 0.0F, 0.0F, 9.0F, 14.0F, 0.0F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -6.6F, -0.47F, 0.0F, 0.0F));
        PartDefinition low3 = trunkLow.addOrReplaceChild("low_3",
                CubeListBuilder.create(),
                PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.0F, 1.74533F, 0.0F));
        low3.addOrReplaceChild("low_blade_3",
                CubeListBuilder.create()
                        .texOffs(206, 0).addBox(-4.5F, 0.0F, 0.0F, 9.0F, 14.0F, 0.0F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -6.6F, -0.42F, 0.0F, 0.0F));
        PartDefinition low4 = trunkLow.addOrReplaceChild("low_4",
                CubeListBuilder.create(),
                PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.0F, 2.44346F, 0.0F));
        low4.addOrReplaceChild("low_blade_4",
                CubeListBuilder.create()
                        .texOffs(206, 0).addBox(-4.5F, 0.0F, 0.0F, 9.0F, 14.0F, 0.0F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -6.6F, -0.47F, 0.0F, 0.0F));
        PartDefinition low5 = trunkLow.addOrReplaceChild("low_5",
                CubeListBuilder.create(),
                PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.0F, 3.14159F, 0.0F));
        low5.addOrReplaceChild("low_blade_5",
                CubeListBuilder.create()
                        .texOffs(206, 0).addBox(-4.5F, 0.0F, 0.0F, 9.0F, 14.0F, 0.0F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -6.6F, -0.42F, 0.0F, 0.0F));
        PartDefinition low6 = trunkLow.addOrReplaceChild("low_6",
                CubeListBuilder.create(),
                PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.0F, 3.83972F, 0.0F));
        low6.addOrReplaceChild("low_blade_6",
                CubeListBuilder.create()
                        .texOffs(206, 0).addBox(-4.5F, 0.0F, 0.0F, 9.0F, 14.0F, 0.0F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -6.6F, -0.47F, 0.0F, 0.0F));
        PartDefinition low7 = trunkLow.addOrReplaceChild("low_7",
                CubeListBuilder.create(),
                PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.0F, 4.53786F, 0.0F));
        low7.addOrReplaceChild("low_blade_7",
                CubeListBuilder.create()
                        .texOffs(206, 0).addBox(-4.5F, 0.0F, 0.0F, 9.0F, 14.0F, 0.0F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -6.6F, -0.42F, 0.0F, 0.0F));
        PartDefinition low8 = trunkLow.addOrReplaceChild("low_8",
                CubeListBuilder.create(),
                PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.0F, 5.23599F, 0.0F));
        low8.addOrReplaceChild("low_blade_8",
                CubeListBuilder.create()
                        .texOffs(206, 0).addBox(-4.5F, 0.0F, 0.0F, 9.0F, 14.0F, 0.0F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -6.6F, -0.47F, 0.0F, 0.0F));
        PartDefinition low9 = trunkLow.addOrReplaceChild("low_9",
                CubeListBuilder.create(),
                PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.0F, 5.93412F, 0.0F));
        low9.addOrReplaceChild("low_blade_9",
                CubeListBuilder.create()
                        .texOffs(206, 0).addBox(-4.5F, 0.0F, 0.0F, 9.0F, 14.0F, 0.0F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -6.6F, -0.42F, 0.0F, 0.0F));
        PartDefinition mid1 = trunk.addOrReplaceChild("mid_1",
                CubeListBuilder.create(),
                PartPose.offset(0.0F, 2.0F, 0.0F));
        mid1.addOrReplaceChild("mid_blade_1",
                CubeListBuilder.create()
                        .texOffs(224, 0).addBox(-4.0F, 0.0F, 0.0F, 8.0F, 14.0F, 0.0F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -4.9F, -0.36F, 0.0F, 0.0F));
        PartDefinition mid2 = trunk.addOrReplaceChild("mid_2",
                CubeListBuilder.create(),
                PartPose.offsetAndRotation(0.0F, 2.0F, 0.0F, 0.0F, 0.785398F, 0.0F));
        mid2.addOrReplaceChild("mid_blade_2",
                CubeListBuilder.create()
                        .texOffs(224, 0).addBox(-4.0F, 0.0F, 0.0F, 8.0F, 14.0F, 0.0F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -4.9F, -0.41F, 0.0F, 0.0F));
        PartDefinition mid3 = trunk.addOrReplaceChild("mid_3",
                CubeListBuilder.create(),
                PartPose.offsetAndRotation(0.0F, 2.0F, 0.0F, 0.0F, 1.5708F, 0.0F));
        mid3.addOrReplaceChild("mid_blade_3",
                CubeListBuilder.create()
                        .texOffs(224, 0).addBox(-4.0F, 0.0F, 0.0F, 8.0F, 14.0F, 0.0F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -4.9F, -0.36F, 0.0F, 0.0F));
        PartDefinition mid4 = trunk.addOrReplaceChild("mid_4",
                CubeListBuilder.create(),
                PartPose.offsetAndRotation(0.0F, 2.0F, 0.0F, 0.0F, 2.35619F, 0.0F));
        mid4.addOrReplaceChild("mid_blade_4",
                CubeListBuilder.create()
                        .texOffs(224, 0).addBox(-4.0F, 0.0F, 0.0F, 8.0F, 14.0F, 0.0F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -4.9F, -0.41F, 0.0F, 0.0F));
        PartDefinition mid5 = trunk.addOrReplaceChild("mid_5",
                CubeListBuilder.create(),
                PartPose.offsetAndRotation(0.0F, 2.0F, 0.0F, 0.0F, 3.14159F, 0.0F));
        mid5.addOrReplaceChild("mid_blade_5",
                CubeListBuilder.create()
                        .texOffs(224, 0).addBox(-4.0F, 0.0F, 0.0F, 8.0F, 14.0F, 0.0F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -4.9F, -0.36F, 0.0F, 0.0F));
        PartDefinition mid6 = trunk.addOrReplaceChild("mid_6",
                CubeListBuilder.create(),
                PartPose.offsetAndRotation(0.0F, 2.0F, 0.0F, 0.0F, 3.92699F, 0.0F));
        mid6.addOrReplaceChild("mid_blade_6",
                CubeListBuilder.create()
                        .texOffs(224, 0).addBox(-4.0F, 0.0F, 0.0F, 8.0F, 14.0F, 0.0F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -4.9F, -0.41F, 0.0F, 0.0F));
        PartDefinition mid7 = trunk.addOrReplaceChild("mid_7",
                CubeListBuilder.create(),
                PartPose.offsetAndRotation(0.0F, 2.0F, 0.0F, 0.0F, 4.71239F, 0.0F));
        mid7.addOrReplaceChild("mid_blade_7",
                CubeListBuilder.create()
                        .texOffs(224, 0).addBox(-4.0F, 0.0F, 0.0F, 8.0F, 14.0F, 0.0F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -4.9F, -0.36F, 0.0F, 0.0F));
        PartDefinition mid8 = trunk.addOrReplaceChild("mid_8",
                CubeListBuilder.create(),
                PartPose.offsetAndRotation(0.0F, 2.0F, 0.0F, 0.0F, 5.49779F, 0.0F));
        mid8.addOrReplaceChild("mid_blade_8",
                CubeListBuilder.create()
                        .texOffs(224, 0).addBox(-4.0F, 0.0F, 0.0F, 8.0F, 14.0F, 0.0F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -4.9F, -0.41F, 0.0F, 0.0F));
        PartDefinition top1 = body.addOrReplaceChild("top_1",
                CubeListBuilder.create(),
                PartPose.offsetAndRotation(0.0F, -4.0F, 0.0F, 0.0F, 0.448799F, 0.0F));
        top1.addOrReplaceChild("top_blade_1",
                CubeListBuilder.create()
                        .texOffs(94, 26).addBox(-3.5F, 0.0F, 0.0F, 7.0F, 12.0F, 0.0F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -3.4F, -0.3F, 0.0F, 0.0F));
        PartDefinition top2 = body.addOrReplaceChild("top_2",
                CubeListBuilder.create(),
                PartPose.offsetAndRotation(0.0F, -4.0F, 0.0F, 0.0F, 1.3464F, 0.0F));
        top2.addOrReplaceChild("top_blade_2",
                CubeListBuilder.create()
                        .texOffs(94, 26).addBox(-3.5F, 0.0F, 0.0F, 7.0F, 12.0F, 0.0F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -3.4F, -0.35F, 0.0F, 0.0F));
        PartDefinition top3 = body.addOrReplaceChild("top_3",
                CubeListBuilder.create(),
                PartPose.offsetAndRotation(0.0F, -4.0F, 0.0F, 0.0F, 2.24399F, 0.0F));
        top3.addOrReplaceChild("top_blade_3",
                CubeListBuilder.create()
                        .texOffs(94, 26).addBox(-3.5F, 0.0F, 0.0F, 7.0F, 12.0F, 0.0F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -3.4F, -0.3F, 0.0F, 0.0F));
        PartDefinition top4 = body.addOrReplaceChild("top_4",
                CubeListBuilder.create(),
                PartPose.offsetAndRotation(0.0F, -4.0F, 0.0F, 0.0F, 3.14159F, 0.0F));
        top4.addOrReplaceChild("top_blade_4",
                CubeListBuilder.create()
                        .texOffs(94, 26).addBox(-3.5F, 0.0F, 0.0F, 7.0F, 12.0F, 0.0F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -3.4F, -0.35F, 0.0F, 0.0F));
        PartDefinition top5 = body.addOrReplaceChild("top_5",
                CubeListBuilder.create(),
                PartPose.offsetAndRotation(0.0F, -4.0F, 0.0F, 0.0F, 4.03919F, 0.0F));
        top5.addOrReplaceChild("top_blade_5",
                CubeListBuilder.create()
                        .texOffs(94, 26).addBox(-3.5F, 0.0F, 0.0F, 7.0F, 12.0F, 0.0F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -3.4F, -0.3F, 0.0F, 0.0F));
        PartDefinition top6 = body.addOrReplaceChild("top_6",
                CubeListBuilder.create(),
                PartPose.offsetAndRotation(0.0F, -4.0F, 0.0F, 0.0F, 4.93679F, 0.0F));
        top6.addOrReplaceChild("top_blade_6",
                CubeListBuilder.create()
                        .texOffs(94, 26).addBox(-3.5F, 0.0F, 0.0F, 7.0F, 12.0F, 0.0F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -3.4F, -0.35F, 0.0F, 0.0F));
        PartDefinition top7 = body.addOrReplaceChild("top_7",
                CubeListBuilder.create(),
                PartPose.offsetAndRotation(0.0F, -4.0F, 0.0F, 0.0F, 5.83439F, 0.0F));
        top7.addOrReplaceChild("top_blade_7",
                CubeListBuilder.create()
                        .texOffs(94, 26).addBox(-3.5F, 0.0F, 0.0F, 7.0F, 12.0F, 0.0F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -3.4F, -0.3F, 0.0F, 0.0F));
        PartDefinition root1 = root.addOrReplaceChild("root_1",
                CubeListBuilder.create()
                        .texOffs(20, 26).addBox(-1.5F, -1.0F, -9.0F, 3.0F, 3.0F, 10.0F),
                PartPose.offsetAndRotation(-6.0F, 18.0F, -7.0F, 0.62F, 0.5F, 0.0F));
        root1.addOrReplaceChild("root_tip_1",
                CubeListBuilder.create()
                        .texOffs(158, 26).addBox(-1.0F, -1.0F, -6.0F, 2.0F, 2.0F, 7.0F),
                PartPose.offsetAndRotation(0.0F, 0.6F, -8.4F, -0.5F, -0.25F, 0.0F));
        PartDefinition root2 = root.addOrReplaceChild("root_2",
                CubeListBuilder.create()
                        .texOffs(20, 26).addBox(-1.5F, -1.0F, -9.0F, 3.0F, 3.0F, 10.0F),
                PartPose.offsetAndRotation(6.0F, 18.0F, -7.0F, 0.62F, -0.5F, 0.0F));
        root2.addOrReplaceChild("root_tip_2",
                CubeListBuilder.create()
                        .texOffs(158, 26).addBox(-1.0F, -1.0F, -6.0F, 2.0F, 2.0F, 7.0F),
                PartPose.offsetAndRotation(0.0F, 0.6F, -8.4F, -0.5F, 0.25F, 0.0F));
        PartDefinition root3 = root.addOrReplaceChild("root_3",
                CubeListBuilder.create()
                        .texOffs(20, 26).addBox(-1.5F, -1.0F, -9.0F, 3.0F, 3.0F, 10.0F),
                PartPose.offsetAndRotation(-7.5F, 18.0F, 6.0F, 0.62F, 2.5F, 0.0F));
        root3.addOrReplaceChild("root_tip_3",
                CubeListBuilder.create()
                        .texOffs(158, 26).addBox(-1.0F, -1.0F, -6.0F, 2.0F, 2.0F, 7.0F),
                PartPose.offsetAndRotation(0.0F, 0.6F, -8.4F, -0.5F, -0.25F, 0.0F));
        PartDefinition root4 = root.addOrReplaceChild("root_4",
                CubeListBuilder.create()
                        .texOffs(20, 26).addBox(-1.5F, -1.0F, -9.0F, 3.0F, 3.0F, 10.0F),
                PartPose.offsetAndRotation(7.5F, 18.0F, 6.0F, 0.62F, -2.5F, 0.0F));
        root4.addOrReplaceChild("root_tip_4",
                CubeListBuilder.create()
                        .texOffs(158, 26).addBox(-1.0F, -1.0F, -6.0F, 2.0F, 2.0F, 7.0F),
                PartPose.offsetAndRotation(0.0F, 0.6F, -8.4F, -0.5F, 0.25F, 0.0F));
        PartDefinition root5 = root.addOrReplaceChild("root_5",
                CubeListBuilder.create()
                        .texOffs(20, 26).addBox(-1.5F, -1.0F, -9.0F, 3.0F, 3.0F, 10.0F),
                PartPose.offsetAndRotation(0.0F, 18.0F, -8.0F, 0.62F, 0.0F, 0.0F));
        root5.addOrReplaceChild("root_tip_5",
                CubeListBuilder.create()
                        .texOffs(158, 26).addBox(-1.0F, -1.0F, -6.0F, 2.0F, 2.0F, 7.0F),
                PartPose.offsetAndRotation(0.0F, 0.6F, -8.4F, -0.5F, -0.25F, 0.0F));
        bodice.addOrReplaceChild("orchid",
                CubeListBuilder.create()
                        .texOffs(228, 26).addBox(-3.5F, -3.5F, 0.0F, 7.0F, 7.0F, 0.0F),
                PartPose.offsetAndRotation(-2.4F, 2.5F, -3.9F, -0.15F, 0.2F, -0.2F));
        PartDefinition head = root.addOrReplaceChild("head",
                CubeListBuilder.create()
                        .texOffs(104, 0).addBox(-3.5F, -9.0F, -3.5F, 7.0F, 9.0F, 7.0F),
                PartPose.offsetAndRotation(0.0F, -15.5F, -1.0F, 0.1F, 0.0F, 0.0F));
        head.addOrReplaceChild("hair_back",
                CubeListBuilder.create()
                        .texOffs(0, 0).addBox(-5.0F, 0.0F, 0.0F, 10.0F, 24.0F, 2.0F),
                PartPose.offsetAndRotation(0.0F, -7.0F, 2.6F, 0.1F, 0.0F, 0.0F));
        head.addOrReplaceChild("lock_right",
                CubeListBuilder.create()
                        .texOffs(70, 0).addBox(-1.0F, 0.0F, -1.5F, 2.0F, 17.0F, 3.0F),
                PartPose.offsetAndRotation(-4.0F, -7.0F, -1.5F, 0.0F, 0.0F, 0.05F));
        head.addOrReplaceChild("lock_left",
                CubeListBuilder.create()
                        .texOffs(70, 0).addBox(-1.0F, 0.0F, -1.5F, 2.0F, 17.0F, 3.0F),
                PartPose.offsetAndRotation(4.0F, -7.0F, -1.5F, 0.0F, 0.0F, -0.05F));
        PartDefinition hat = head.addOrReplaceChild("hat",
                CubeListBuilder.create()
                        .texOffs(108, 26).addBox(-4.5F, -2.0F, -4.5F, 9.0F, 2.0F, 9.0F),
                PartPose.offsetAndRotation(0.0F, -9.2F, 0.0F, -0.2F, 0.0F, 0.05F));
        PartDefinition leaf1 = hat.addOrReplaceChild("leaf_1",
                CubeListBuilder.create(),
                PartPose.offset(0.0F, -2.0F, 0.0F));
        leaf1.addOrReplaceChild("blade_1",
                CubeListBuilder.create()
                        .texOffs(54, 26).addBox(-4.0F, 0.0F, -12.0F, 8.0F, 0.02F, 12.0F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -3.0F, 0.1F, 0.0F, 0.0F));
        PartDefinition leaf2 = hat.addOrReplaceChild("leaf_2",
                CubeListBuilder.create(),
                PartPose.offsetAndRotation(0.0F, -2.5F, 0.0F, 0.0F, 0.785398F, 0.0F));
        leaf2.addOrReplaceChild("blade_2",
                CubeListBuilder.create()
                        .texOffs(54, 26).addBox(-4.0F, 0.0F, -12.0F, 8.0F, 0.02F, 12.0F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -3.0F, 0.22F, 0.0F, 0.0F));
        PartDefinition leaf3 = hat.addOrReplaceChild("leaf_3",
                CubeListBuilder.create(),
                PartPose.offsetAndRotation(0.0F, -2.0F, 0.0F, 0.0F, 1.5708F, 0.0F));
        leaf3.addOrReplaceChild("blade_3",
                CubeListBuilder.create()
                        .texOffs(54, 26).addBox(-4.0F, 0.0F, -12.0F, 8.0F, 0.02F, 12.0F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -3.0F, 0.1F, 0.0F, 0.0F));
        PartDefinition leaf4 = hat.addOrReplaceChild("leaf_4",
                CubeListBuilder.create(),
                PartPose.offsetAndRotation(0.0F, -2.5F, 0.0F, 0.0F, 2.35619F, 0.0F));
        leaf4.addOrReplaceChild("blade_4",
                CubeListBuilder.create()
                        .texOffs(54, 26).addBox(-4.0F, 0.0F, -12.0F, 8.0F, 0.02F, 12.0F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -3.0F, 0.22F, 0.0F, 0.0F));
        PartDefinition leaf5 = hat.addOrReplaceChild("leaf_5",
                CubeListBuilder.create(),
                PartPose.offsetAndRotation(0.0F, -2.0F, 0.0F, 0.0F, 3.14159F, 0.0F));
        leaf5.addOrReplaceChild("blade_5",
                CubeListBuilder.create()
                        .texOffs(54, 26).addBox(-4.0F, 0.0F, -12.0F, 8.0F, 0.02F, 12.0F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -3.0F, 0.1F, 0.0F, 0.0F));
        PartDefinition leaf6 = hat.addOrReplaceChild("leaf_6",
                CubeListBuilder.create(),
                PartPose.offsetAndRotation(0.0F, -2.5F, 0.0F, 0.0F, 3.92699F, 0.0F));
        leaf6.addOrReplaceChild("blade_6",
                CubeListBuilder.create()
                        .texOffs(54, 26).addBox(-4.0F, 0.0F, -12.0F, 8.0F, 0.02F, 12.0F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -3.0F, 0.22F, 0.0F, 0.0F));
        PartDefinition leaf7 = hat.addOrReplaceChild("leaf_7",
                CubeListBuilder.create(),
                PartPose.offsetAndRotation(0.0F, -2.0F, 0.0F, 0.0F, 4.71239F, 0.0F));
        leaf7.addOrReplaceChild("blade_7",
                CubeListBuilder.create()
                        .texOffs(54, 26).addBox(-4.0F, 0.0F, -12.0F, 8.0F, 0.02F, 12.0F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -3.0F, 0.1F, 0.0F, 0.0F));
        PartDefinition leaf8 = hat.addOrReplaceChild("leaf_8",
                CubeListBuilder.create(),
                PartPose.offsetAndRotation(0.0F, -2.5F, 0.0F, 0.0F, 5.49779F, 0.0F));
        leaf8.addOrReplaceChild("blade_8",
                CubeListBuilder.create()
                        .texOffs(54, 26).addBox(-4.0F, 0.0F, -12.0F, 8.0F, 0.02F, 12.0F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -3.0F, 0.22F, 0.0F, 0.0F));
        PartDefinition crown1 = hat.addOrReplaceChild("crown_1",
                CubeListBuilder.create(),
                PartPose.offsetAndRotation(0.0F, -1.6F, 0.0F, 0.0F, 0.3F, 0.0F));
        crown1.addOrReplaceChild("crown_blade_1",
                CubeListBuilder.create()
                        .texOffs(192, 26).addBox(-4.0F, 0.0F, -8.0F, 8.0F, 0.02F, 8.0F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -1.5F, 0.5F, 0.0F, 0.0F));
        PartDefinition crown2 = hat.addOrReplaceChild("crown_2",
                CubeListBuilder.create(),
                PartPose.offsetAndRotation(0.0F, -1.6F, 0.0F, 0.0F, 1.3472F, 0.0F));
        crown2.addOrReplaceChild("crown_blade_2",
                CubeListBuilder.create()
                        .texOffs(192, 26).addBox(-4.0F, 0.0F, -8.0F, 8.0F, 0.02F, 8.0F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -1.5F, 0.5F, 0.0F, 0.0F));
        PartDefinition crown3 = hat.addOrReplaceChild("crown_3",
                CubeListBuilder.create(),
                PartPose.offsetAndRotation(0.0F, -1.6F, 0.0F, 0.0F, 2.3944F, 0.0F));
        crown3.addOrReplaceChild("crown_blade_3",
                CubeListBuilder.create()
                        .texOffs(192, 26).addBox(-4.0F, 0.0F, -8.0F, 8.0F, 0.02F, 8.0F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -1.5F, 0.5F, 0.0F, 0.0F));
        PartDefinition crown4 = hat.addOrReplaceChild("crown_4",
                CubeListBuilder.create(),
                PartPose.offsetAndRotation(0.0F, -1.6F, 0.0F, 0.0F, 3.44159F, 0.0F));
        crown4.addOrReplaceChild("crown_blade_4",
                CubeListBuilder.create()
                        .texOffs(192, 26).addBox(-4.0F, 0.0F, -8.0F, 8.0F, 0.02F, 8.0F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -1.5F, 0.5F, 0.0F, 0.0F));
        PartDefinition crown5 = hat.addOrReplaceChild("crown_5",
                CubeListBuilder.create(),
                PartPose.offsetAndRotation(0.0F, -1.6F, 0.0F, 0.0F, 4.48879F, 0.0F));
        crown5.addOrReplaceChild("crown_blade_5",
                CubeListBuilder.create()
                        .texOffs(192, 26).addBox(-4.0F, 0.0F, -8.0F, 8.0F, 0.02F, 8.0F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -1.5F, 0.5F, 0.0F, 0.0F));
        PartDefinition crown6 = hat.addOrReplaceChild("crown_6",
                CubeListBuilder.create(),
                PartPose.offsetAndRotation(0.0F, -1.6F, 0.0F, 0.0F, 5.53599F, 0.0F));
        crown6.addOrReplaceChild("crown_blade_6",
                CubeListBuilder.create()
                        .texOffs(192, 26).addBox(-4.0F, 0.0F, -8.0F, 8.0F, 0.02F, 8.0F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -1.5F, 0.5F, 0.0F, 0.0F));
        hat.addOrReplaceChild("hat_orchid",
                CubeListBuilder.create()
                        .texOffs(228, 26).addBox(-3.5F, -3.5F, 0.0F, 7.0F, 7.0F, 0.0F),
                PartPose.offsetAndRotation(-3.2F, -3.6F, -5.2F, -0.5F, 0.35F, 0.2F));
        hat.addOrReplaceChild("heliconia_1",
                CubeListBuilder.create()
                        .texOffs(144, 26).addBox(-3.5F, 0.0F, 0.0F, 7.0F, 10.0F, 0.0F),
                PartPose.offsetAndRotation(-6.5F, 0.0F, -5.0F, 0.0F, 0.4F, 0.12F));
        hat.addOrReplaceChild("heliconia_2",
                CubeListBuilder.create()
                        .texOffs(144, 26).addBox(-3.5F, 0.0F, 0.0F, 7.0F, 10.0F, 0.0F),
                PartPose.offsetAndRotation(6.5F, 0.0F, -4.0F, 0.0F, -0.4F, -0.12F));
        PartDefinition rightArm = root.addOrReplaceChild("right_arm",
                CubeListBuilder.create()
                        .texOffs(194, 0).addBox(-1.5F, -1.0F, -1.5F, 3.0F, 12.0F, 3.0F)
                        .texOffs(0, 26).addBox(-2.5F, -1.5F, -2.5F, 5.0F, 9.0F, 5.0F),
                PartPose.offsetAndRotation(-5.0F, -14.0F, -0.5F, -0.35F, 0.0F, 0.3F));
        PartDefinition rightForearm = rightArm.addOrReplaceChild("right_forearm",
                CubeListBuilder.create()
                        .texOffs(46, 26).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 11.0F, 2.0F)
                        .texOffs(0, 40).addBox(-2.0F, 8.0F, -1.5F, 4.0F, 3.0F, 3.0F),
                PartPose.offsetAndRotation(0.0F, 10.0F, 0.0F, -0.75F, 0.0F, -0.12F));
        rightForearm.addOrReplaceChild("right_finger_1",
                CubeListBuilder.create()
                        .texOffs(224, 26).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 7.0F, 1.0F),
                PartPose.offsetAndRotation(-1.6F, 10.5F, -0.5F, -0.3F, 0.0F, 0.3F));
        rightForearm.addOrReplaceChild("right_finger_2",
                CubeListBuilder.create()
                        .texOffs(224, 26).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 7.0F, 1.0F),
                PartPose.offsetAndRotation(-0.4F, 10.5F, -0.5F, -0.3F, 0.0F, 0.08F));
        rightForearm.addOrReplaceChild("right_finger_3",
                CubeListBuilder.create()
                        .texOffs(224, 26).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 7.0F, 1.0F),
                PartPose.offsetAndRotation(0.8F, 10.5F, -0.5F, -0.3F, 0.0F, -0.1F));
        rightForearm.addOrReplaceChild("right_finger_4",
                CubeListBuilder.create()
                        .texOffs(224, 26).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 7.0F, 1.0F),
                PartPose.offsetAndRotation(1.8F, 10.5F, -0.5F, -0.3F, 0.0F, -0.35F));
        PartDefinition leftArm = root.addOrReplaceChild("left_arm",
                CubeListBuilder.create()
                        .texOffs(194, 0).addBox(-1.5F, -1.0F, -1.5F, 3.0F, 12.0F, 3.0F)
                        .texOffs(0, 26).addBox(-2.5F, -1.5F, -2.5F, 5.0F, 9.0F, 5.0F),
                PartPose.offsetAndRotation(5.0F, -14.0F, -0.5F, -0.35F, 0.0F, -0.3F));
        PartDefinition leftForearm = leftArm.addOrReplaceChild("left_forearm",
                CubeListBuilder.create()
                        .texOffs(46, 26).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 11.0F, 2.0F)
                        .texOffs(0, 40).addBox(-2.0F, 8.0F, -1.5F, 4.0F, 3.0F, 3.0F),
                PartPose.offsetAndRotation(0.0F, 10.0F, 0.0F, -0.75F, 0.0F, 0.12F));
        leftForearm.addOrReplaceChild("left_finger_1",
                CubeListBuilder.create()
                        .texOffs(224, 26).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 7.0F, 1.0F),
                PartPose.offsetAndRotation(-1.6F, 10.5F, -0.5F, -0.3F, 0.0F, 0.3F));
        leftForearm.addOrReplaceChild("left_finger_2",
                CubeListBuilder.create()
                        .texOffs(224, 26).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 7.0F, 1.0F),
                PartPose.offsetAndRotation(-0.4F, 10.5F, -0.5F, -0.3F, 0.0F, 0.08F));
        leftForearm.addOrReplaceChild("left_finger_3",
                CubeListBuilder.create()
                        .texOffs(224, 26).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 7.0F, 1.0F),
                PartPose.offsetAndRotation(0.8F, 10.5F, -0.5F, -0.3F, 0.0F, -0.1F));
        leftForearm.addOrReplaceChild("left_finger_4",
                CubeListBuilder.create()
                        .texOffs(224, 26).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 7.0F, 1.0F),
                PartPose.offsetAndRotation(1.8F, 10.5F, -0.5F, -0.3F, 0.0F, -0.35F));
        PartDefinition bird = hat.addOrReplaceChild("bird",
                CubeListBuilder.create()
                        .texOffs(176, 26).addBox(-1.5F, -4.0F, -1.5F, 3.0F, 4.0F, 5.0F),
                PartPose.offsetAndRotation(5.0F, -2.4F, -2.0F, 0.12F, -0.75F, -0.04F));
        bird.addOrReplaceChild("bird_head",
                CubeListBuilder.create()
                        .texOffs(14, 40).addBox(-1.5F, -3.0F, -1.5F, 3.0F, 3.0F, 3.0F)
                        .texOffs(242, 26).addBox(-0.5F, -2.5F, -6.5F, 1.0F, 2.0F, 5.0F),
                PartPose.offset(0.0F, -4.0F, -0.5F));
        bird.addOrReplaceChild("bird_tail",
                CubeListBuilder.create()
                        .texOffs(26, 40).addBox(-1.0F, 0.0F, 0.0F, 2.0F, 1.0F, 4.0F),
                PartPose.offsetAndRotation(0.0F, -1.0F, 3.0F, -0.5F, 0.0F, 0.0F));

        return LayerDefinition.create(mesh, 256, 64);
    }

    /** Suma el movimiento a la pose inicial, que {@code super} restaura en cada fotograma. */
    @Override
    public void setupAnim(FolkRenderState state) {
        super.setupAnim(state);
        this.head.xRot += state.xRot * Mth.DEG_TO_RAD;
        this.head.yRot += state.yRot * Mth.DEG_TO_RAD;

        float sway = Mth.sin(state.ageInTicks * 0.05F);
        float drift = Mth.sin(state.ageInTicks * 0.05F - 1.1F);
        float step = Mth.cos(state.walkAnimationPos * 0.5F) * state.walkAnimationSpeed;
        this.trunk.zRot += sway * 0.02F + step * 0.05F;
        this.trunkLow.zRot += drift * 0.03F + step * 0.07F;
        this.hairBack.xRot += drift * 0.04F + state.walkAnimationSpeed * 0.15F;
        this.hat.zRot += sway * 0.02F;
        // El tucán mira a los lados a tirones, no de forma continua
        this.birdHead.yRot += Mth.floor(state.ageInTicks / 35.0F) % 3 * 0.6F - 0.6F;
        this.root1.xRot += step * 0.25F;
        this.root4.xRot += step * 0.25F;
        this.root5.xRot += step * 0.15F;
        this.root2.xRot -= step * 0.25F;
        this.root3.xRot -= step * 0.25F;
        float raise = state.angry ? -1.0F : 0.0F;
        this.rightArm.xRot += raise + sway * 0.05F - step * 0.2F;
        this.leftArm.xRot += raise - sway * 0.05F + step * 0.2F;
        this.rightArm.xRot += state.strike() * 1.0F;
        this.leftArm.xRot += state.strike() * 1.0F;
        this.rightForearm.xRot += drift * 0.06F;
        this.leftForearm.xRot -= drift * 0.06F;
    }
}
