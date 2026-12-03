package net.hecco.bountifulfares.mixin.gameplay;

import net.hecco.bountifulfares.BountifulFares;
import net.hecco.bountifulfares.definition.util.BFItemRemap;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.Tag;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.Optional;

@Mixin(ItemStack.class)
public class ItemStackMixin {
    @Inject(method = "parse", at = @At("HEAD"))
    private static void bountifulfares$lightRemapCheck(HolderLookup.Provider lookupProvider, Tag tag, CallbackInfoReturnable<Optional<ItemStack>> cir) {
        if (tag instanceof CompoundTag tag1 && tag1.contains("id", Tag.TAG_STRING)) {
            String str = tag1.getString("id");
            if (BFItemRemap.HASH.containsKey(str)) {
                String str2 = BFItemRemap.HASH.get(str);
                tag1.putString("id", str2);
                BountifulFares.LOGGER.warn("Found an item using old id of {}, migrating to {}", str, str2);
            }
        }
    }
}
