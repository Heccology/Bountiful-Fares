package net.hecco.bountifulfares.mixin.misc;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.hecco.bountifulfares.registry.misc.BFAttributes;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.food.FoodData;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(Player.class)
public class PlayerMixin {

    @WrapOperation(method = "causeFoodExhaustion", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/food/FoodData;addExhaustion(F)V"))
    private void bountifulfares$satedNegation(FoodData instance, float exhaustion, Operation<Void> original) {
        AttributeInstance negation = ((Player) (Object) this).getAttribute(BFAttributes.EXHAUSTION_NEGATION);
        if (negation != null && negation.getValue() != 0) {
            original.call(instance, (float) (exhaustion * (1-negation.getValue())));
        } else {
            original.call(instance, exhaustion);
        }
    }
}
