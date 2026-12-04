package net.hecco.bountifulfares.mixin.gameplay;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import net.hecco.bountifulfares.registry.content.BFEffects;
import net.hecco.bountifulfares.registry.misc.BFAttributes;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(Item.class)
public class AperitifItemMixin {
    @WrapOperation(method = "getUseDuration", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/food/FoodProperties;eatDurationTicks()I"))
    private int bountifulfares$appetiteUseModifier(FoodProperties instance, Operation<Integer> original, @Local(argsOnly = true)LivingEntity entity) {
        if (entity instanceof Player player) {
            AttributeInstance attribute = player.getAttribute(BFAttributes.EATING_SPEED);
            if (attribute != null && attribute.getValue() != 0) {
                float amplifier = (float) (1 - (attribute.getValue()));
                return (int) (original.call(instance) * Math.max(amplifier, 0));
            }
        }
        return original.call(instance);
    }
}
