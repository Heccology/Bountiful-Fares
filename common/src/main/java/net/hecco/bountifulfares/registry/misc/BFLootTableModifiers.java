package net.hecco.bountifulfares.registry.misc;

import net.hecco.bountifulfares.BountifulFares;
import net.hecco.bountifulfares.definition.platform.Services;
import net.hecco.bountifulfares.registry.content.BFItems;
import net.hecco.nexuslib.lib.loader_agnostic.lootModifier.NLLootEditor;
import net.hecco.nexuslib.platform.NLServices;
import net.minecraft.advancements.critereon.BlockPredicate;
import net.minecraft.advancements.critereon.ItemPredicate;
import net.minecraft.advancements.critereon.LocationPredicate;
import net.minecraft.advancements.critereon.StatePropertiesPredicate;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.DoublePlantBlock;
import net.minecraft.world.level.block.state.properties.DoubleBlockHalf;
import net.minecraft.world.level.storage.loot.BuiltInLootTables;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.EmptyLootItem;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.entries.LootPoolEntryContainer;
import net.minecraft.world.level.storage.loot.functions.ApplyBonusCount;
import net.minecraft.world.level.storage.loot.functions.ApplyExplosionDecay;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.predicates.*;
import net.minecraft.world.level.storage.loot.providers.number.ConstantValue;

import java.util.List;

public class BFLootTableModifiers {
    private static final ResourceKey<LootTable> SHORT_GRASS_ID = Blocks.SHORT_GRASS.getLootTable();
    private static final ResourceKey<LootTable> TALL_GRASS_ID = Blocks.TALL_GRASS.getLootTable();
    private static final ResourceKey<LootTable> FERN_ID = Blocks.FERN.getLootTable();
    private static final ResourceKey<LootTable> LARGE_FERN_ID = Blocks.LARGE_FERN.getLootTable();

    private static final ResourceKey<LootTable> GUARDIAN_ID = ResourceKey.create(Registries.LOOT_TABLE, ResourceLocation.withDefaultNamespace("entities/guardian"));

    private static final ResourceKey<LootTable> SNIFFER_DIGGING_ID = BuiltInLootTables.SNIFFER_DIGGING;
    private static final ResourceKey<LootTable> WOODLAND_MANSION = BuiltInLootTables.WOODLAND_MANSION;

    public static void doLootTables() {
        modify();
        replace();
    }

    private static void modify() {
        boolean do_lapisberries = Services.PLATFORM.get().getBoolConfigValue("enableLapisberrySeeds");
        boolean do_hoaryseeds = Services.PLATFORM.get().getBoolConfigValue("enableHoarySeeds");
        boolean do_spongekinseed_guardian = Services.PLATFORM.get().getBoolConfigValue("enableGuardianSpongekinSeeds");

        // Sniffer Digging table (registers only what is set in Config)
        NLLootEditor.Modify.add(SNIFFER_DIGGING_ID, (key, tableBuilder, nlbuilder, replaced, wrapper) -> {
             nlbuilder.nexusLib$withAll(pools -> {
                 // Lapisberries
                 if (do_lapisberries) pools.add((LootItem.lootTableItem(BFItems.LAPISBERRY_SEEDS.get())));
                 // Hoary Seeds
                 if (do_hoaryseeds) pools.add((LootItem.lootTableItem(BFItems.HOARY_SEEDS.get())));
            });
        });
        // Guardian
        NLLootEditor.Modify.add(GUARDIAN_ID, (key, tableBuilder, nlbuilder, replaced, wrapper) -> {
            if (do_spongekinseed_guardian) {
                nlbuilder.nexusLib$addPools(List.of(
                        LootPool.lootPool()
                                .setRolls(ConstantValue.exactly(1.0F))
                                .add(LootItem.lootTableItem(BFItems.SPONGEKIN_SEEDS.get()).setWeight(1))
                                .add(EmptyLootItem.emptyItem().setWeight(9))
                        .build()
                    )
                );
            }
        });
        // Woodland Mansion
        NLLootEditor.Modify.add(WOODLAND_MANSION, (key, builder, nlbuilder, changed, wrapper) -> {
            nlbuilder.nexusLib$addPools(List.of(
                    LootPool.lootPool().setRolls(ConstantValue.exactly(1))
                            .add(EmptyLootItem.emptyItem().setWeight(7))
                            .add(LootItem.lootTableItem(BFItems.MUSIC_DISC_CHATEAU.get()).setWeight(1))
                            .build()
            ));


        });
    }

    //TODO: create loot table override to just completely remove apples from leaves loot tables
    private static void replace() {
        boolean do_grass_override = Services.PLATFORM.get().getBoolConfigValue("grassLootTableOverride");

        // Short Grass
        NLLootEditor.Replace.add(SHORT_GRASS_ID, (key, original, wrapperLookup) -> {
            if (do_grass_override) {
                LootTable.Builder builder = newGrassDropsShort(Blocks.SHORT_GRASS, BFItems.GRASS_SEEDS.get(), wrapperLookup);
                if (NLServices.PLATFORM.isModLoaded(BountifulFares.FARMERS_DELIGHT_MOD_ID)) builder = addFDStraw(builder);
                return builder.build();
            }
            return original;
        });
        // Tall Grass
        NLLootEditor.Replace.add(TALL_GRASS_ID, (key, original, source) -> {
            if (do_grass_override) {
                LootTable.Builder builder = newGrassDropsTall(Blocks.TALL_GRASS, Blocks.SHORT_GRASS, BFItems.GRASS_SEEDS.get());
                if (NLServices.PLATFORM.isModLoaded(BountifulFares.FARMERS_DELIGHT_MOD_ID)) builder = addFDStraw(builder);
                return builder.build();
            }
            return original;
        });
        // Short Fern
        NLLootEditor.Replace.add(FERN_ID, (key, original, wrapperLookup) -> {
            if (do_grass_override) {
                LootTable.Builder builder = newGrassDropsShort(Blocks.FERN, BFItems.GRASS_SEEDS.get(), wrapperLookup);
                if (NLServices.PLATFORM.isModLoaded(BountifulFares.FARMERS_DELIGHT_MOD_ID)) builder = addFDStraw(builder);
                return builder.build();
            }
            return original;
        });
        // Large Fern
        NLLootEditor.Replace.add(LARGE_FERN_ID, (key, original, wrapperLookup) -> {
            if (do_grass_override) {
                LootTable.Builder builder = newGrassDropsTall(Blocks.LARGE_FERN, Blocks.FERN, BFItems.GRASS_SEEDS.get());
                if (NLServices.PLATFORM.isModLoaded(BountifulFares.FARMERS_DELIGHT_MOD_ID)) builder = addFDStraw(builder);
                return builder.build();
            }
            return null;
        });
    }

    /** A hacky, yet functional method of rebuilding short grass drops. Contains an input for the seed to drop as well. */
    public static LootTable.Builder newGrassDropsShort(Block grass, Item seed, HolderLookup.Provider wrapper) {

        HolderLookup.RegistryLookup<Enchantment> impl = wrapper.lookupOrThrow(Registries.ENCHANTMENT);

        return LootTable.lootTable().withPool(LootPool.lootPool()
                .setRolls(ConstantValue.exactly(1.0F))
                .add(LootItem.lootTableItem(grass)
                                .when(BlockLootSubProvider.HAS_SHEARS)
                                .otherwise(LootItem.lootTableItem(seed)
                                        .when(LootItemRandomChanceCondition.randomChance(0.125F))
                                        .apply(ApplyExplosionDecay.explosionDecay())
                                        .apply(ApplyBonusCount.addUniformBonusCount(impl.getOrThrow(Enchantments.FORTUNE), 2)))
                )
        );
    }

    /** A method of rebuilding tall grass drops. Contains an input for the seed to drop as well. */
    public static LootTable.Builder newGrassDropsTall(Block tallPlant, Block shortPlant, Item seed) {
        LootPoolEntryContainer.Builder<?> builder = LootItem.lootTableItem(shortPlant)
                .apply(SetItemCountFunction.setCount(ConstantValue.exactly(2.0F)))
                .when(BlockLootSubProvider.HAS_SHEARS)
                .otherwise(
                        (LootItem.lootTableItem(seed)
                                .when(ExplosionCondition.survivesExplosion())
                                .when(LootItemRandomChanceCondition.randomChance(0.125F)))
                );
        return LootTable.lootTable()
                .withPool(
                        LootPool.lootPool()
                                .add(builder)
                                .when(
                                        LootItemBlockStatePropertyCondition.hasBlockStateProperties(tallPlant).setProperties(StatePropertiesPredicate.Builder.properties().hasProperty(DoublePlantBlock.HALF, DoubleBlockHalf.LOWER))
                                )
                                .when(
                                        LocationCheck.checkLocation(
                                                LocationPredicate.Builder.location()
                                                        .setBlock(BlockPredicate.Builder.block().of(tallPlant).setProperties(StatePropertiesPredicate.Builder.properties().hasProperty(DoublePlantBlock.HALF, DoubleBlockHalf.UPPER))),
                                                new BlockPos(0, 1, 0)
                                        )
                                )
                )
                .withPool(
                        LootPool.lootPool()
                                .add(builder)
                                .when(
                                        LootItemBlockStatePropertyCondition.hasBlockStateProperties(tallPlant).setProperties(StatePropertiesPredicate.Builder.properties().hasProperty(DoublePlantBlock.HALF, DoubleBlockHalf.UPPER))
                                )
                                .when(
                                        LocationCheck.checkLocation(
                                                LocationPredicate.Builder.location()
                                                        .setBlock(BlockPredicate.Builder.block().of(tallPlant).setProperties(StatePropertiesPredicate.Builder.properties().hasProperty(DoublePlantBlock.HALF, DoubleBlockHalf.LOWER))),
                                                new BlockPos(0, -1, 0)
                                        )
                                )
                );
    }

    /** Reimplements straw grabbing in FD. Lazy workaround, but the disabling of the feature entirely still works. */
    public static LootTable.Builder addFDStraw(LootTable.Builder builder)
    {
        return builder.withPool(LootPool.lootPool()
                .add(LootItem.lootTableItem(BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath(BountifulFares.FARMERS_DELIGHT_MOD_ID, "straw")))
                        .when(LootItemRandomChanceCondition.randomChance(0.2F))
                        .when(MatchTool.toolMatches(ItemPredicate.Builder.item().of(
                                TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath(BountifulFares.FARMERS_DELIGHT_MOD_ID, "straw_harvesters")))
                                )
                        )
                )
        );
    }
}
