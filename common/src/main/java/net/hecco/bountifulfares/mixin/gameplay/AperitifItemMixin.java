package net.hecco.bountifulfares.mixin.gameplay;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import net.hecco.bountifulfares.registry.content.BFEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(Item.class)
public class AperitifItemMixin {
    @WrapOperation(method = "getUseDuration", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/food/FoodProperties;eatDurationTicks()I"))
    private int bountifulfares$appetiteUseModifier(FoodProperties instance, Operation<Integer> original, @Local(argsOnly = true)LivingEntity entity) {
        if (entity.hasEffect(BFEffects.APPETITE)) {
            float amplifier = entity.getEffect(BFEffects.APPETITE).getAmplifier() + 2.5f;
            return (int) (original.call(instance) / (amplifier * 0.5f));
        }
        return original.call(instance);
    }
}
