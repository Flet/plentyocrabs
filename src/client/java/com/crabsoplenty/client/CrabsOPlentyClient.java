package com.crabsoplenty.client;

import com.crabsoplenty.client.model.RedCrabModel;
import com.crabsoplenty.client.render.RedCrabEntityRenderer;
import com.crabsoplenty.registry.ModEntities;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.ModelLayerRegistry;
import net.minecraft.client.renderer.entity.EntityRenderers;

public class CrabsOPlentyClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		ModelLayerRegistry.registerModelLayer(RedCrabModel.LAYER, RedCrabModel::createBodyLayer);
		EntityRenderers.register(ModEntities.RED_CRAB, RedCrabEntityRenderer::new);
	}
}
