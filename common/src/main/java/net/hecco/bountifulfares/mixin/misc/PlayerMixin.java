package net.hecco.bountifulfares.mixin.misc;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.hecco.bountifulfares.registry.content.BFEffects;
import net.hecco.bountifulfares.registry.misc.BFAttributes;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.food.FoodData;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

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


    @ModifyReturnValue(at = @At("RETURN"), method = "createAttributes")
    private static AttributeSupplier.Builder bountifulfares$createPlayerAttributes(AttributeSupplier.Builder original) {
        return original
                .add(BFAttributes.EXHAUSTION_NEGATION)
                .add(BFAttributes.EATING_SPEED)
                ;
    }
}
