package com.mrbysco.instrumentalmobs.datagen;

import com.mrbysco.instrumentalmobs.Constants;
import com.mrbysco.instrumentalmobs.datagen.assets.InstrumentalLanguageProvider;
import com.mrbysco.instrumentalmobs.datagen.assets.InstrumentalModelProvider;
import com.mrbysco.instrumentalmobs.datagen.assets.InstrumentalSoundProvider;
import com.mrbysco.instrumentalmobs.datagen.data.InstrumentalAdvancementProvider;
import com.mrbysco.instrumentalmobs.datagen.data.InstrumentalLoot;
import com.mrbysco.instrumentalmobs.datagen.data.InstrumentalRecipeProvider;
import com.mrbysco.instrumentalmobs.modifier.AddRelativeSpawnBiomeModifier;
import com.mrbysco.instrumentalmobs.registration.InstrumentalEntities;
import net.minecraft.core.Cloner;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.RegistryAccess;
import net.minecraft.core.RegistrySetBuilder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.minecraft.data.registries.VanillaRegistries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EntityTypes;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.common.data.DatapackBuiltinEntriesProvider;
import net.neoforged.neoforge.common.world.BiomeModifier;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

import java.util.Set;
import java.util.concurrent.CompletableFuture;

@EventBusSubscriber
public class InstrumentalDataGen {
	@SubscribeEvent
	public static void gatherData(GatherDataEvent.Client event) {
		DataGenerator generator = event.getGenerator();
		PackOutput packOutput = generator.getPackOutput();
		CompletableFuture<HolderLookup.Provider> lookupProvider = event.getLookupProvider();

		generator.addProvider(true, new DatapackBuiltinEntriesProvider(
				packOutput, CompletableFuture.supplyAsync(InstrumentalDataGen::getProvider), Set.of(Constants.MOD_ID)));

		generator.addProvider(true, new InstrumentalAdvancementProvider(packOutput, lookupProvider));
		generator.addProvider(true, new InstrumentalLoot(packOutput, lookupProvider));
		generator.addProvider(true, new InstrumentalRecipeProvider.Runner(packOutput, lookupProvider));

		generator.addProvider(true, new InstrumentalLanguageProvider(packOutput));
		generator.addProvider(true, new InstrumentalSoundProvider(packOutput));
		generator.addProvider(true, new InstrumentalModelProvider(packOutput));
	}

	private static RegistrySetBuilder.PatchedRegistries getProvider() {
		final RegistrySetBuilder registryBuilder = new RegistrySetBuilder();
		registryBuilder.add(Registries.DAMAGE_TYPE, InstrumentalDamageTypeProvider::bootstrap);
		registryBuilder.add(NeoForgeRegistries.Keys.BIOME_MODIFIERS, context -> {
			registerModifier(context, EntityTypes.HUSK, InstrumentalEntities.CYMBAL_HUSK.get(), 5);
			registerModifier(context, EntityTypes.ZOMBIE, InstrumentalEntities.DRUM_ZOMBIE.get(), 5);
			registerModifier(context, EntityTypes.CREEPER, InstrumentalEntities.FRENCH_HORN_CREEPER.get(), 5);
			registerModifier(context, EntityTypes.SPIDER, InstrumentalEntities.MARACA_SPIDER.get(), 5);
			registerModifier(context, EntityTypes.GHAST, InstrumentalEntities.MICROPHONE_GHAST.get(), 5);
			registerModifier(context, EntityTypes.ENDERMAN, InstrumentalEntities.TUBA_ENDERMAN.get(), 5);
			registerModifier(context, EntityTypes.SKELETON, InstrumentalEntities.XYLOPHONE_SKELETON.get(), 5);
			registerModifier(context, EntityTypes.SKELETON, InstrumentalEntities.TRUMPET_SKELETON.get(), 5);
		});
		// We need the BIOME registry to be present, so we can use a biome tag, doesn't matter that it's empty
		registryBuilder.add(Registries.BIOME, context -> {
		});
		RegistryAccess.Frozen regAccess = RegistryAccess.fromRegistryOfRegistries(BuiltInRegistries.REGISTRY);
		Cloner.Factory cloner$factory = new Cloner.Factory();
		net.neoforged.neoforge.registries.DataPackRegistriesHooks.getDataPackRegistriesWithDimensions().forEach(data -> data.runWithArguments(cloner$factory::addCodec));
		return registryBuilder.buildPatch(regAccess, VanillaRegistries.createLookup(), cloner$factory);
	}

	private static void registerModifier(BootstrapContext<BiomeModifier> context, EntityType<?> originalType, EntityType<?> newType, int relativeWeight) {
		context.register(getModifierKey(newType), new AddRelativeSpawnBiomeModifier(
				originalType, newType, relativeWeight));
	}

	private static ResourceKey<BiomeModifier> getModifierKey(EntityType<?> type) {
		return ResourceKey.create(NeoForgeRegistries.Keys.BIOME_MODIFIERS, BuiltInRegistries.ENTITY_TYPE.getKey(type));
	}
}
