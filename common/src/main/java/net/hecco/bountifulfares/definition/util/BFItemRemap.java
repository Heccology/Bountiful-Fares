package net.hecco.bountifulfares.definition.util;

import net.hecco.bountifulfares.BountifulFares;
import net.hecco.bountifulfares.registry.content.BFItems;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.Item;

import java.util.HashMap;
import java.util.Map;

public class BFItemRemap
{
    public static final Map<String, String> HASH;

    public static Map.Entry<String, String> mapTo(String oldID, Item newItem) {
        return Map.entry(BountifulFares.MOD_ID + ":" + oldID, BuiltInRegistries.ITEM.getKey(newItem).toString());
    }

    public static void initValues() {}

    /////////////////////////////////////////

    static {
        HASH = new HashMap<>();

        // Please for the love of god make sure these are still the same items because if there's any nbt change it might kill someone
        Map<String, String> var = Map.ofEntries(
                mapTo("jar", BFItems.CUP.get()),

                mapTo("apple_compote_jar", BFItems.APPLE_COMPOTE_CUP.get()),
                mapTo("orange_compote_jar", BFItems.ORANGE_COMPOTE_CUP.get()),
                mapTo("lemon_compote_jar", BFItems.LEMON_COMPOTE_CUP.get()),
                mapTo("plum_compote_jar", BFItems.PLUM_COMPOTE_CUP.get()),
                mapTo("hoary_compote_jar", BFItems.HOARY_COMPOTE_CUP.get()),

                mapTo("apple_cider_jar", BFItems.APPLE_CIDER_CUP.get()),
                mapTo("plum_cider_jar", BFItems.PLUM_CIDER_CUP.get()),
                mapTo("hoary_cider_jar", BFItems.HOARY_CIDER_CUP.get()),

                mapTo("green_tea_bottle", BFItems.GREEN_TEA_CUP.get()),
                mapTo("black_tea_bottle", BFItems.BLACK_TEA_CUP.get()),
                mapTo("chamomile_tea_bottle", BFItems.CHAMOMILE_TEA_CUP.get()),
                mapTo("honeysuckle_tea_bottle", BFItems.HONEYSUCKLE_TEA_CUP.get()),
                mapTo("bellflower_tea_bottle", BFItems.BELLFLOWER_TEA_CUP.get()),
                mapTo("torchflower_tea_bottle", BFItems.TORCHFLOWER_TEA_CUP.get())
        );
        HASH.putAll(var);
    }
}
