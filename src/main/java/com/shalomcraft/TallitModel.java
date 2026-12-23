package com.shalomcraft;

import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;

/**
 * The tallit's worn model: the standard chestplate body box plus four tzitzit tassel cuboids at the hem
 * corners, which lean opposite the wearer's recent horizontal motion. This is a cosmetic lag, not a cloth
 * simulation: walk or strafe one way and the tassels trail the other way, like a pendulum catching up.
 */
public class TallitModel<T extends LivingEntity> extends HumanoidModel<T> {
    private final ModelPart tasselFrontLeft;
    private final ModelPart tasselFrontRight;
    private final ModelPart tasselBackLeft;
    private final ModelPart tasselBackRight;

    public TallitModel(ModelPart root) {
        super(root);
        this.tasselFrontLeft = this.body.getChild("tassel_front_left");
        this.tasselFrontRight = this.body.getChild("tassel_front_right");
        this.tasselBackLeft = this.body.getChild("tassel_back_left");
        this.tasselBackRight = this.body.getChild("tassel_back_right");
    }

    /** Same body box as a vanilla chestplate's outer layer, with four short tassel cuboids added at the hem. */
    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = HumanoidModel.createMesh(new CubeDeformation(1.0F), 0.0F);
        PartDefinition bodyDef = mesh.getRoot().getChild("body");
        for (float[] corner : new float[][]{{-3.5F, -2.5F}, {3.5F, -2.5F}, {-3.5F, 2.5F}, {3.5F, 2.5F}}) {
            String name = (corner[0] < 0 ? "left" : "right");
            name = (corner[1] < 0 ? "front_" : "back_") + name;
            bodyDef.addOrReplaceChild("tassel_" + name,
                    CubeListBuilder.create().texOffs(0, 0).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 4.0F, 1.0F),
                    PartPose.offset(corner[0], 12.0F, corner[1]));
        }
        return LayerDefinition.create(mesh, 64, 32);
    }

    @Override
    public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        super.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);

        double vx = entity.getDeltaMovement().x;
        double vz = entity.getDeltaMovement().z;
        float yaw = entity.getYRot() * Mth.DEG_TO_RAD;
        // Rotate the world-space velocity into the body's own facing, so "forward" and "sideways" stay
        // meaningful no matter which way the wearer is turned.
        float forward = (float) (vx * Mth.sin(-yaw) + vz * Mth.cos(yaw));
        float sideways = (float) (-vx * Mth.cos(yaw) - vz * Mth.sin(yaw));
        float lean = Mth.clamp(forward, -0.5F, 0.5F) * 0.7F;
        float sway = Mth.clamp(sideways, -0.5F, 0.5F) * 0.7F;

        for (ModelPart tassel : new ModelPart[]{tasselFrontLeft, tasselFrontRight, tasselBackLeft, tasselBackRight}) {
            tassel.xRot = -lean;
            tassel.zRot = sway;
        }
    }
}
