package com.mrbysco.instrumentalmobs.datagen.data;

import com.mrbysco.instrumentalmobs.registration.InstrumentalEntities;
import com.mrbysco.instrumentalmobs.registration.InstrumentalRegistry;
import com.mrbysco.instrumentalmobs.registration.RegistryObject;
import net.minecraft.advancements.predicates.entity.EntityPredicate;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.registries.Registries;
import net.minecraft.core.registries.SingleRegistryBootstrap;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.data.loot.EntityLootSubProvider;
import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.data.loot.LootTableSubProvider;
import net.minecraft.tags.EntityTypeTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.storage.loot.BuiltInLootTables;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.entries.TagEntry;
import net.minecraft.world.level.storage.loot.functions.EnchantedCountIncreaseFunction;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.minecraft.world.level.storage.loot.predicates.LootItemEntityPropertyCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemKilledByPlayerCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemRandomChanceWithEnchantedBonusCondition;
import net.minecraft.world.level.storage.loot.providers.number.floats.ContextFloatProviders;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProviders;

import java.util.List;
import java.util.Set;
import java.util.stream.Stream;

import static com.mrbysco.instrumentalmobs.registration.InstrumentalEntities.CYMBAL_HUSK;
import static com.mrbysco.instrumentalmobs.registration.InstrumentalEntities.DRUM_ZOMBIE;
import static com.mrbysco.instrumentalmobs.registration.InstrumentalEntities.FRENCH_HORN_CREEPER;
import static com.mrbysco.instrumentalmobs.registration.InstrumentalEntities.MARACA_SPIDER;
import static com.mrbysco.instrumentalmobs.registration.InstrumentalEntities.MICROPHONE_GHAST;
import static com.mrbysco.instrumentalmobs.registration.InstrumentalEntities.MICROPHONE_WAVE;
import static com.mrbysco.instrumentalmobs.registration.InstrumentalEntities.SOUND_WAVE;
import static com.mrbysco.instrumentalmobs.registration.InstrumentalEntities.TRUMPET_SKELETON;
import static com.mrbysco.instrumentalmobs.registration.InstrumentalEntities.TUBA_ENDERMAN;
import static com.mrbysco.instrumentalmobs.registration.InstrumentalEntities.XYLOPHONE_SKELETON;
import static com.mrbysco.instrumentalmobs.registration.InstrumentalRegistry.DRUM_BLOCK;
import static com.mrbysco.instrumentalmobs.registration.InstrumentalRegistry.DRUM_ITEM;

public class InstrumentalLoot {

	public static SingleRegistryBootstrap<LootTable> create() {
		return new LootTableProvider(
				BuiltInLootTables.all(),
				List.of(
						new LootTableProvider.SubProviderEntry(InstrumentalBlocks::new, LootContextParamSets.BLOCK),
						new LootTableProvider.SubProviderEntry(InstrumentalEntityLoot::new, LootContextParamSets.ENTITY)
				)
		);
	}

	private static class InstrumentalBlocks extends BlockLootSubProvider {

		protected InstrumentalBlocks(LootTableSubProvider.Context context) {
			super(Set.of(), FeatureFlags.REGISTRY.allFlags(), context);
		}

		@Override
		public void generate() {
			this.dropOther(DRUM_BLOCK.get(), DRUM_ITEM.get());
		}

		@Override
		protected Iterable<Block> getKnownBlocks() {
			return (Iterable<Block>) InstrumentalRegistry.BLOCKS.getEntries().stream().map(RegistryObject::get)::iterator;
		}
	}

	private static class InstrumentalEntityLoot extends EntityLootSubProvider {
		private final HolderGetter<EntityType<?>> entities;
		private final HolderGetter<Enchantment> enchantments;

		protected InstrumentalEntityLoot(LootTableSubProvider.Context context) {
			super(FeatureFlags.REGISTRY.allFlags(), context);
			this.entities = output.lookup(Registries.ENTITY_TYPE);
			this.enchantments = output.lookup(Registries.ENCHANTMENT);
		}

		@Override
		public void generate() {
			this.add(CYMBAL_HUSK.get(), LootTable.lootTable()
					.withPool(LootPool.lootPool()
							.setRolls(ContextIntProviders.exactly(1))
							.add(LootItem.lootTableItem(Items.ROTTEN_FLESH)
									.apply(SetItemCountFunction.setCount(ContextIntProviders.between(0, 2)))
									.apply(EnchantedCountIncreaseFunction.lootingMultiplier(this.enchantments, ContextFloatProviders.between(0.0F, 1.0F)))))
					.withPool(LootPool.lootPool().setRolls(ContextIntProviders.exactly(1))
							.add(LootItem.lootTableItem(Items.IRON_INGOT))
							.add(LootItem.lootTableItem(Items.CARROT))
							.add(LootItem.lootTableItem(Items.POTATO))
							.when(LootItemKilledByPlayerCondition.killedByPlayer())
							.when(LootItemRandomChanceWithEnchantedBonusCondition.randomChanceAndLootingBoost(this.enchantments, 0.025F, 0.01F))));
			this.add(DRUM_ZOMBIE.get(), LootTable.lootTable()
					.withPool(LootPool.lootPool()
							.setRolls(ContextIntProviders.exactly(1))
							.add(LootItem.lootTableItem(Items.ROTTEN_FLESH)
									.apply(SetItemCountFunction.setCount(ContextIntProviders.between(0, 2)))
									.apply(EnchantedCountIncreaseFunction.lootingMultiplier(this.enchantments, ContextFloatProviders.between(0.0F, 1.0F)))))
					.withPool(LootPool.lootPool().setRolls(ContextIntProviders.exactly(1))
							.add(LootItem.lootTableItem(Items.IRON_INGOT))
							.add(LootItem.lootTableItem(Items.CARROT))
							.add(LootItem.lootTableItem(Items.POTATO))
							.when(LootItemKilledByPlayerCondition.killedByPlayer())
							.when(LootItemRandomChanceWithEnchantedBonusCondition.randomChanceAndLootingBoost(this.enchantments, 0.025F, 0.01F))));
			this.add(FRENCH_HORN_CREEPER.get(), LootTable.lootTable()
					.withPool(LootPool.lootPool()
							.setRolls(ContextIntProviders.exactly(1))
							.add(LootItem.lootTableItem(Items.GUNPOWDER)
									.apply(SetItemCountFunction.setCount(ContextIntProviders.between(0, 2)))
									.apply(EnchantedCountIncreaseFunction.lootingMultiplier(this.enchantments, ContextFloatProviders.between(0.0F, 1.0F)))))
					.withPool(LootPool.lootPool().add(TagEntry.expandTag(this.items.getOrThrow(ItemTags.CREEPER_DROP_MUSIC_DISCS)))
							.when(LootItemEntityPropertyCondition.hasProperties(LootContext.EntityTarget.ATTACKER, EntityPredicate.Builder.entity()
									.of(entities, EntityTypeTags.SKELETONS)))));
			this.add(MARACA_SPIDER.get(), LootTable.lootTable()
					.withPool(LootPool.lootPool()
							.setRolls(ContextIntProviders.exactly(1))
							.add(LootItem.lootTableItem(Items.STRING)
									.apply(SetItemCountFunction.setCount(ContextIntProviders.between(0, 2)))
									.apply(EnchantedCountIncreaseFunction.lootingMultiplier(this.enchantments, ContextFloatProviders.between(0.0F, 1.0F)))))
					.withPool(LootPool.lootPool().setRolls(ContextIntProviders.exactly(1))
							.add(LootItem.lootTableItem(Items.SPIDER_EYE)
									.apply(SetItemCountFunction.setCount(ContextIntProviders.between(-1, 1)))
									.apply(EnchantedCountIncreaseFunction.lootingMultiplier(this.enchantments, ContextFloatProviders.between(0.0F, 1.0F))))
							.when(LootItemKilledByPlayerCondition.killedByPlayer())));
			this.add(MICROPHONE_GHAST.get(), LootTable.lootTable()
					.withPool(LootPool.lootPool()
							.setRolls(ContextIntProviders.exactly(1))
							.add(LootItem.lootTableItem(Items.GHAST_TEAR)
									.apply(SetItemCountFunction.setCount(ContextIntProviders.between(0, 1)))
									.apply(EnchantedCountIncreaseFunction.lootingMultiplier(this.enchantments, ContextFloatProviders.between(0.0F, 1.0F)))))
					.withPool(LootPool.lootPool().setRolls(ContextIntProviders.exactly(1))
							.add(LootItem.lootTableItem(Items.GUNPOWDER)
									.apply(SetItemCountFunction.setCount(ContextIntProviders.between(0, 2)))
									.apply(EnchantedCountIncreaseFunction.lootingMultiplier(this.enchantments, ContextFloatProviders.between(0.0F, 1.0F))))));
			this.add(TUBA_ENDERMAN.get(), LootTable.lootTable()
					.withPool(LootPool.lootPool()
							.setRolls(ContextIntProviders.exactly(1))
							.add(LootItem.lootTableItem(Items.ENDER_PEARL)
									.apply(SetItemCountFunction.setCount(ContextIntProviders.between(0, 1)))
									.apply(EnchantedCountIncreaseFunction.lootingMultiplier(this.enchantments, ContextFloatProviders.between(0.0F, 1.0F))))))
			;
			this.add(XYLOPHONE_SKELETON.get(), LootTable.lootTable()

					.withPool(LootPool.lootPool()
							.setRolls(ContextIntProviders.exactly(1))
							.add(LootItem.lootTableItem(Items.ARROW)
									.apply(SetItemCountFunction.setCount(ContextIntProviders.between(0, 2)))
									.apply(EnchantedCountIncreaseFunction.lootingMultiplier(this.enchantments, ContextFloatProviders.between(0.0F, 1.0F)))))
					.withPool(LootPool.lootPool().setRolls(ContextIntProviders.exactly(1))
							.add(LootItem.lootTableItem(Items.BONE)
									.apply(SetItemCountFunction.setCount(ContextIntProviders.between(0, 2)))
									.apply(EnchantedCountIncreaseFunction.lootingMultiplier(this.enchantments, ContextFloatProviders.between(0.0F, 1.0F))))));
			this.add(TRUMPET_SKELETON.get(), LootTable.lootTable()
					.withPool(LootPool.lootPool()
							.setRolls(ContextIntProviders.exactly(1))
							.add(LootItem.lootTableItem(Items.ARROW)
									.apply(SetItemCountFunction.setCount(ContextIntProviders.between(0, 2)))
									.apply(EnchantedCountIncreaseFunction.lootingMultiplier(this.enchantments, ContextFloatProviders.between(0.0F, 1.0F)))))
					.withPool(LootPool.lootPool().setRolls(ContextIntProviders.exactly(1))
							.add(LootItem.lootTableItem(Items.BONE)
									.apply(SetItemCountFunction.setCount(ContextIntProviders.between(0, 2)))
									.apply(EnchantedCountIncreaseFunction.lootingMultiplier(this.enchantments, ContextFloatProviders.between(0.0F, 1.0F))))));

			this.add(SOUND_WAVE.get(), LootTable.lootTable());
			this.add(MICROPHONE_WAVE.get(), LootTable.lootTable());
		}

		@Override
		protected Stream<EntityType<?>> getKnownEntityTypes() {
			return InstrumentalEntities.ENTITIES.getEntries().stream().map(RegistryObject::get);
		}
	}
}
