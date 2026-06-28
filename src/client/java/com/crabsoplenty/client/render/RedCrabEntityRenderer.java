package com.crabsoplenty.client.render;

import com.crabsoplenty.CrabsOPlentyMod;
import com.crabsoplenty.client.model.RedCrabModel;
import com.crabsoplenty.entity.RedCrabEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.resources.Identifier;

public class RedCrabEntityRenderer extends MobRenderer<RedCrabEntity, LivingEntityRenderState, RedCrabModel> {
	private static final Identifier TEXTURE = CrabsOPlentyMod.id("textures/entity/red_crab.png");

	// Crabs scuttle sideways: we turn the rendered body 90° from the way it's heading.
	// This is purely visual — the crab still pathfinds and moves normally.
	private static final float SIDEWAYS_OFFSET_DEGREES = 90.0F;

	public RedCrabEntityRenderer(EntityRendererProvider.Context context) {
		super(context, new RedCrabModel(context.bakeLayer(RedCrabModel.LAYER)), 0.4F);
	}

	@Override
	public LivingEntityRenderState createRenderState() {
		return new LivingEntityRenderState();
	}

	@Override
	public void extractRenderState(RedCrabEntity entity, LivingEntityRenderState state, float partialTick) {
		super.extractRenderState(entity, state, partialTick);
		state.bodyRot += SIDEWAYS_OFFSET_DEGREES;
		state.yRot += SIDEWAYS_OFFSET_DEGREES;
	}

	@Override
	public Identifier getTextureLocation(LivingEntityRenderState state) {
		return TEXTURE;
	}
}
