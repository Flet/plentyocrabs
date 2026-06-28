package com.crabsoplenty.registry;

import com.crabsoplenty.CrabsOPlentyMod;
import com.crabsoplenty.entity.RedCrabEntity;
import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.BiomeTags;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;

public final class ModEntities {
	public static final EntityType<RedCrabEntity> RED_CRAB = Registry.register(
		BuiltInRegistries.ENTITY_TYPE,
		CrabsOPlentyMod.id("red_crab"),
		EntityType.Builder.of(RedCrabEntity::new, MobCategory.CREATURE)
			.sized(0.9F, 0.5F)
			.clientTrackingRange(8)
			.build(ResourceKey.create(BuiltInRegistries.ENTITY_TYPE.key(), CrabsOPlentyMod.id("red_crab")))
	);

	private ModEntities() {
	}

	public static void register() {
		FabricDefaultAttributeRegistry.register(RED_CRAB, RedCrabEntity.createAttributes());

		BiomeModifications.addSpawn(
			BiomeSelectors.tag(BiomeTags.IS_BEACH),
			MobCategory.CREATURE,
			RED_CRAB,
			12,
			2,
			4
		);
	}
}