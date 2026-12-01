package net.hecco.bountifulfares.registry.util;

import net.hecco.bountifulfares.BountifulFares;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.storage.loot.LootTable;

public class BFLootTables
{
    public static final ResourceKey<LootTable> MANSION_GOLDEN_APPLE_NURSERY = create("chests/woodland_mansion_apple_sapling_room");

    private static ResourceKey<LootTable> create(String id) {
        return ResourceKey.create(Registries.LOOT_TABLE, BountifulFares.id(id));
    }
}
