package com.crabsoplenty.registry;

import com.crabsoplenty.CrabsOPlentyMod;
import java.util.function.Function;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.SpawnEggItem;

public final class ModItems {
	public static final Item RED_CRAB_SPAWN_EGG = register("red_crab_spawn_egg",
		key -> new SpawnEggItem(new Item.Properties().spawnEgg(ModEntities.RED_CRAB).setId(key)));

	private ModItems() {
	}

	private static Item register(String path, Function<ResourceKey<Item>, Item> factory) {
		ResourceKey<Item> key = ResourceKey.create(BuiltInRegistries.ITEM.key(), CrabsOPlentyMod.id(path));
		return Registry.register(BuiltInRegistries.ITEM, key, factory.apply(key));
	}

	// Called from the mod initializer so this class loads and its items register.
	// In 26.2 the creative "Spawn Eggs" tab is registry-populated, so the egg shows up
	// there automatically; it's also always available via /give crabsoplenty:red_crab_spawn_egg.
	public static void register() {
	}
}
