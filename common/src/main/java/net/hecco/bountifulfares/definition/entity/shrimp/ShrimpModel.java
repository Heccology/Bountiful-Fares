package net.hecco.bountifulfares.definition.entity.shrimp;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.world.entity.LivingEntity;

public class ShrimpModel<T extends LivingEntity/*temp*/> extends HierarchicalModel<T> {
    private final ModelPart root;
    private final ModelPart body;
    private final ModelPart right_eye;
    private final ModelPart left_eye;
    private final ModelPart right_antenna;
    private final ModelPart left_antenna;
    private final ModelPart right_legs;
    private final ModelPart left_legs;
    private final ModelPart tail;

    public ShrimpModel(ModelPart root) {
        this.root = root;
        this.body = root.getChild("body");
        this.right_eye = this.body.getChild("right_eye");
        this.left_eye = root.getChild("left_eye");
        this.right_antenna = root.getChild("right_antenna");
        this.left_antenna = root.getChild("left_antenna");
        this.right_legs = root.getChild("right_legs");
        this.left_legs = root.getChild("left_legs");
        this.tail = root.getChild("tail");
    }

    public static LayerDefinition createBodyLayer()
    {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition root = meshdefinition.getRoot();

        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 0).addBox(-1.0F, -2.0F, -3.0F, 3.0F, 2.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offset(-0.5F, 24.0F, 0.0F));
        PartDefinition right_eye = body.addOrReplaceChild("right_eye", CubeListBuilder.create().texOffs(0, 0).addBox(-1.0F, -0.985F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(2.5F, -1.025F, -2.0F));

        PartDefinition left_eye = root.addOrReplaceChild("left_eye", CubeListBuilder.create().texOffs(0, 0).addBox(-1.0F, -0.985F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(-1.0F, 22.975F, -2.0F));

        PartDefinition right_antenna = root.addOrReplaceChild("right_antenna", CubeListBuilder.create().texOffs(13, 6).addBox(0.0F, 0.0F, -3.0F, 1.0F, 0.0F, 3.0F, new CubeDeformation(0.0F))
                .texOffs(16, 1).addBox(0.0F, -4.0F, -3.0F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(15, 0).addBox(0.0F, -4.0F, -3.0F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 23.0F, -3.0F, 0.0F, -0.3491F, 0.0F));

        PartDefinition left_antenna = root.addOrReplaceChild("left_antenna", CubeListBuilder.create().texOffs(13, 6).addBox(-1.0F, 0.0F, -3.0F, 1.0F, 0.0F, 3.0F, new CubeDeformation(0.0F))
                .texOffs(16, 1).addBox(-1.0F, -4.0F, -3.0F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(15, 0).addBox(-1.0F, -4.0F, -3.0F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, 23.0F, -3.0F, 0.0F, 0.3491F, 0.0F));

        PartDefinition right_legs = root.addOrReplaceChild("right_legs", CubeListBuilder.create(), PartPose.offset(1.5F, 24.0F, 0.5F));
        PartDefinition cube_r1 = right_legs.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(0, 10).addBox(0.0F, 0.0F, -2.5F, 0.0F, 2.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.4363F));

        PartDefinition left_legs = root.addOrReplaceChild("left_legs", CubeListBuilder.create(), PartPose.offset(-1.5F, 24.0F, 0.5F));
        PartDefinition cube_r2 = left_legs.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(0, 10).mirror().addBox(0.0F, 0.0F, -2.5F, 0.0F, 2.0F, 5.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.4363F));

        PartDefinition tail = root.addOrReplaceChild("tail", CubeListBuilder.create().texOffs(0, 7).addBox(-1.5F, 0.0F, 0.0F, 3.0F, 2.0F, 6.0F, new CubeDeformation(-0.025F)), PartPose.offsetAndRotation(0.0F, 21.975F, 2.0F, -0.5236F, 0.0F, 0.0F));

        return LayerDefinition.create(meshdefinition, 32, 32);
    }

    @Override
    public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        // kweh
    }

    @Override
    public ModelPart root() {
        return this.root;
    }
}
