package net.hecco.bountifulfares.registry.util;

import net.hecco.bountifulfares.BountifulFares;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.storage.loot.LootTable;

public class BFLootTables
{
    public static final ResourceKey<LootTable> MANSION_GOLDEN_APPLE_NURSERY = create("chests/woodland_mansion_apple_sapling_room");

    public static final ResourceKey<LootTable> HANGING_APPLE = create("gameplay/hanging_apple");
    public static final ResourceKey<LootTable> HANGING_ORANGE = create("gameplay/hanging_orange");
    public static final ResourceKey<LootTable> HANGING_LEMON = create("gameplay/hanging_lemon");
    public static final ResourceKey<LootTable> HANGING_PLUM = create("gameplay/hanging_plum");
    public static final ResourceKey<LootTable> HANGING_HOARY_APPLE = create("gameplay/hanging_hoary_apple");
    public static final ResourceKey<LootTable> HANGING_GOLDEN_APPLE = create("gameplay/hanging_golden_apple");

    private static ResourceKey<LootTable> create(String id) {
        return ResourceKey.create(Registries.LOOT_TABLE, BountifulFares.id(id));
    }
}
