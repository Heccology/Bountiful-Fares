package net.hecco.bountifulfares.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.SimpleFabricLootTableProvider;
import net.hecco.bountifulfares.registry.content.BFBlocks;
import net.hecco.bountifulfares.registry.content.BFItems;
import net.hecco.bountifulfares.registry.util.BFLootTables;
import net.minecraft.core.HolderLookup;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.EmptyLootItem;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.minecraft.world.level.storage.loot.providers.number.ConstantValue;
import net.minecraft.world.level.storage.loot.providers.number.UniformGenerator;

import java.util.concurrent.CompletableFuture;
import java.util.function.BiConsumer;

public class BFChestLootTableProvider extends SimpleFabricLootTableProvider {
    public BFChestLootTableProvider(FabricDataOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries, LootContextParamSets.CHEST);
    }

    @Override
    public void generate(BiConsumer<ResourceKey<LootTable>, LootTable.Builder> builder) {
        builder.accept(BFLootTables.MANSION_GOLDEN_APPLE_NURSERY, LootTable.lootTable()
                // Treasure
                .withPool(LootPool.lootPool().setRolls(UniformGenerator.between(1, 3))
                        .add(LootItem.lootTableItem(Items.GOLDEN_APPLE).setWeight(15))
                        .add(LootItem.lootTableItem(Items.DIAMOND_HOE).setWeight(15))
                        .add(LootItem.lootTableItem(Items.LAPIS_LAZULI).setWeight(5))
                )
                // Random
                .withPool(LootPool.lootPool().setRolls(UniformGenerator.between(1, 4))
                        .add(LootItem.lootTableItem(Items.IRON_AXE).setWeight(10))
                        .add(LootItem.lootTableItem(Items.BUCKET).setWeight(10))
                        .add(LootItem.lootTableItem(Items.GOLD_NUGGET).setWeight(10)
                            .apply(SetItemCountFunction.setCount(UniformGenerator.between(1, 3))))
                        .add(LootItem.lootTableItem(BFBlocks.APPLE_SAPLING.get()).setWeight(20))
                        .add(LootItem.lootTableItem(Items.APPLE).setWeight(20))
                        .add(LootItem.lootTableItem(Items.BONE_MEAL).setWeight(20)
                                .apply(SetItemCountFunction.setCount(UniformGenerator.between(1, 8))))
                )
                // Disc
                .withPool(LootPool.lootPool().setRolls(ConstantValue.exactly(1))
                        .add(EmptyLootItem.emptyItem().setWeight(5))
                        .add(LootItem.lootTableItem(BFItems.MUSIC_DISC_CHATEAU.get()).setWeight(5))
                )
                .setRandomSequence(BFLootTables.MANSION_GOLDEN_APPLE_NURSERY.location())
        );

        generateFruit(builder, BFLootTables.HANGING_APPLE, Items.APPLE);
        generateFruit(builder, BFLootTables.HANGING_GOLDEN_APPLE, Items.GOLDEN_APPLE);
        generateFruit(builder, BFLootTables.HANGING_ORANGE, BFItems.ORANGE.get());
        generateFruit(builder, BFLootTables.HANGING_LEMON, BFItems.LEMON.get());
        generateFruit(builder, BFLootTables.HANGING_PLUM, BFItems.PLUM.get());
        generateFruit(builder, BFLootTables.HANGING_HOARY_APPLE, BFItems.HOARY_APPLE.get());
    }

    private static void generateFruit(BiConsumer<ResourceKey<LootTable>, LootTable.Builder> builder, ResourceKey<LootTable> table, Item fruit) {
        builder.accept(table, LootTable.lootTable()
                .withPool(LootPool.lootPool().setRolls(ConstantValue.exactly(1))
                        .add(LootItem.lootTableItem(fruit))
                )
                .setRandomSequence(table.location())
        );
    }
}
