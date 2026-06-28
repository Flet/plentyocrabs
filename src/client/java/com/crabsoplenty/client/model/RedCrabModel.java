package com.crabsoplenty.client.model;

import com.crabsoplenty.CrabsOPlentyMod;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.util.Mth;

/**
 * Placeholder model for the Red Crab, built in code so the crab is visible in-game
 * today: a flat shell body, two front claws, two eye-stalks, and four legs that
 * swing a little while it walks. The texture map is 64x32.
 *
 * <p>Blockbench workflow: build the real crab, then use
 * <em>File &rarr; Export &rarr; Java Entity</em> (Mojang mappings). Paste the
 * generated {@code createBodyLayer()} body over the one below and update the
 * {@link ModelPart} fields / {@link #setupAnim} to match the new part names.
 * Keep the {@link #LAYER} and class name the same so the renderer keeps working.
 */
public class RedCrabModel extends EntityModel<LivingEntityRenderState> {
	public static final ModelLayerLocation LAYER =
		new ModelLayerLocation(CrabsOPlentyMod.id("red_crab"), "main");

	private final ModelPart leftClaw;
	private final ModelPart rightClaw;
	private final ModelPart legFrontLeft;
	private final ModelPart legFrontRight;
	private final ModelPart legBackLeft;
	private final ModelPart legBackRight;

	public RedCrabModel(ModelPart root) {
		super(root);
		ModelPart body = root.getChild("body");
		this.leftClaw = body.getChild("left_claw");
		this.rightClaw = body.getChild("right_claw");
		this.legFrontLeft = body.getChild("leg_front_left");
		this.legFrontRight = body.getChild("leg_front_right");
		this.legBackLeft = body.getChild("leg_back_left");
		this.legBackRight = body.getChild("leg_back_right");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();

		PartDefinition body = root.addOrReplaceChild("body",
			CubeListBuilder.create().texOffs(0, 0).addBox(-5.0F, 0.0F, -4.0F, 10.0F, 4.0F, 8.0F),
			PartPose.offset(0.0F, 20.0F, 0.0F));

		body.addOrReplaceChild("eye_left",
			CubeListBuilder.create().texOffs(54, 0).addBox(-0.5F, -3.0F, -0.5F, 1.0F, 3.0F, 1.0F),
			PartPose.offset(-2.0F, 0.0F, -4.0F));
		body.addOrReplaceChild("eye_right",
			CubeListBuilder.create().texOffs(54, 4).addBox(-0.5F, -3.0F, -0.5F, 1.0F, 3.0F, 1.0F),
			PartPose.offset(2.0F, 0.0F, -4.0F));

		// Big chunky claws that jut out and forward from the front corners of the shell.
		body.addOrReplaceChild("left_claw",
			CubeListBuilder.create().texOffs(0, 13).addBox(-6.0F, -1.5F, -2.0F, 6.0F, 3.0F, 4.0F),
			PartPose.offset(-5.0F, 1.0F, -4.0F));
		body.addOrReplaceChild("right_claw",
			CubeListBuilder.create().texOffs(22, 13).addBox(0.0F, -1.5F, -2.0F, 6.0F, 3.0F, 4.0F),
			PartPose.offset(5.0F, 1.0F, -4.0F));

		body.addOrReplaceChild("leg_front_left",
			CubeListBuilder.create().texOffs(0, 16).addBox(-3.0F, 0.0F, -0.5F, 3.0F, 1.0F, 1.0F),
			PartPose.offset(-5.0F, 3.0F, -2.0F));
		body.addOrReplaceChild("leg_front_right",
			CubeListBuilder.create().texOffs(10, 16).addBox(0.0F, 0.0F, -0.5F, 3.0F, 1.0F, 1.0F),
			PartPose.offset(5.0F, 3.0F, -2.0F));
		body.addOrReplaceChild("leg_back_left",
			CubeListBuilder.create().texOffs(20, 16).addBox(-3.0F, 0.0F, -0.5F, 3.0F, 1.0F, 1.0F),
			PartPose.offset(-5.0F, 3.0F, 2.0F));
		body.addOrReplaceChild("leg_back_right",
			CubeListBuilder.create().texOffs(30, 16).addBox(0.0F, 0.0F, -0.5F, 3.0F, 1.0F, 1.0F),
			PartPose.offset(5.0F, 3.0F, 2.0F));

		return LayerDefinition.create(mesh, 64, 32);
	}

	@Override
	public void setupAnim(LivingEntityRenderState state) {
		super.setupAnim(state);

		// Legs paddle back and forth as the crab walks (scaled by how fast it moves).
		float swing = Mth.cos(state.walkAnimationPos * 0.6F) * 0.5F * state.walkAnimationSpeed;
		this.legFrontLeft.xRot = swing;
		this.legBackLeft.xRot = -swing;
		this.legFrontRight.xRot = -swing;
		this.legBackRight.xRot = swing;

		// Claws rest slightly raised and bob with the stride.
		this.leftClaw.zRot = -0.15F + swing * 0.5F;
		this.rightClaw.zRot = 0.15F - swing * 0.5F;
	}
}
