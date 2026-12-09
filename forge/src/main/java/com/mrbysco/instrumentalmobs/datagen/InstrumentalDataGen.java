package com.mrbysco.instrumentalmobs.datagen;

import com.mrbysco.instrumentalmobs.datagen.assets.InstrumentalLanguageProvider;
import com.mrbysco.instrumentalmobs.datagen.assets.InstrumentalModelProvider;
import com.mrbysco.instrumentalmobs.datagen.assets.InstrumentalSoundProvider;
import com.mrbysco.instrumentalmobs.datagen.data.InstrumentalAdvancementProvider;
import com.mrbysco.instrumentalmobs.datagen.data.InstrumentalLoot;
import com.mrbysco.instrumentalmobs.datagen.data.InstrumentalRecipeProvider;
import com.mrbysco.instrumentalmobs.modifier.AddRelativeSpawnBiomeModifier;
import com.mrbysco.instrumentalmobs.registration.InstrumentalEntities;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.common.world.BiomeModifier;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import net.neoforged.neoforge.data.event.GatherDataRegistryEntriesEvent;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

@EventBusSubscriber
public class InstrumentalDataGen {
	@SubscribeEvent
	static void onGatherRegistries(GatherDataRegistryEntriesEvent event) {
		event.recipe(InstrumentalRecipeProvider::new);
		event.advancement(InstrumentalAdvancementProvider::new);
		event.lootTable(
				new LootTableProvider.SubProviderEntry(InstrumentalLoot.InstrumentalBlocks::new, LootContextParamSets.BLOCK),
				new LootTableProvider.SubProviderEntry(InstrumentalLoot.InstrumentalEntityLoot::new, LootContextParamSets.ENTITY)
		);

		event.add(Registries.DAMAGE_TYPE, InstrumentalDamageTypeProvider::bootstrap);
		event.add(NeoForgeRegistries.Keys.BIOME_MODIFIERS, context -> {
			registerModifier(context, EntityTypes.HUSK, InstrumentalEntities.CYMBAL_HUSK.get(), 5);
			registerModifier(context, EntityTypes.ZOMBIE, InstrumentalEntities.DRUM_ZOMBIE.get(), 5);
			registerModifier(context, EntityTypes.CREEPER, InstrumentalEntities.FRENCH_HORN_CREEPER.get(), 5);
			registerModifier(context, EntityTypes.SPIDER, InstrumentalEntities.MARACA_SPIDER.get(), 5);
			registerModifier(context, EntityTypes.GHAST, InstrumentalEntities.MICROPHONE_GHAST.get(), 5);
			registerModifier(context, EntityTypes.ENDERMAN, InstrumentalEntities.TUBA_ENDERMAN.get(), 5);
			registerModifier(context, EntityTypes.SKELETON, InstrumentalEntities.XYLOPHONE_SKELETON.get(), 5);
			registerModifier(context, EntityTypes.SKELETON, InstrumentalEntities.TRUMPET_SKELETON.get(), 5);
		});
	}

	@SubscribeEvent
	public static void gatherData(GatherDataEvent.Client event) {
		event.createProvider(InstrumentalLanguageProvider::new);
		event.createProvider(InstrumentalSoundProvider::new);
		event.createProvider(InstrumentalModelProvider::new);
	}

	private static void registerModifier(BootstrapContext<BiomeModifier> context, EntityType<?> originalType, EntityType<?> newType, int relativeWeight) {
		context.register(getModifierKey(newType), new AddRelativeSpawnBiomeModifier(
				originalType, newType, relativeWeight));
	}

	private static ResourceKey<BiomeModifier> getModifierKey(EntityType<?> type) {
		return ResourceKey.create(NeoForgeRegistries.Keys.BIOME_MODIFIERS, BuiltInRegistries.ENTITY_TYPE.getKey(type));
	}
}
