package com.crabsoplenty;

import com.crabsoplenty.registry.ModEntities;
import com.crabsoplenty.registry.ModItems;
import net.fabricmc.api.ModInitializer;
import net.minecraft.resources.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class CrabsOPlentyMod implements ModInitializer {
	public static final String MOD_ID = "crabsoplenty";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		ModEntities.register();
		ModItems.register();
		LOGGER.info("Crabs o' Plenty initialized.");
	}

	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}
}