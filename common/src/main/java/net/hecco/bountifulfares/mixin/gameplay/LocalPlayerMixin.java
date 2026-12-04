package net.hecco.bountifulfares.mixin.gameplay;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.hecco.bountifulfares.definition.item.custom.TiffinItem;
import net.hecco.bountifulfares.registry.content.BFEffects;
import net.minecraft.client.player.Input;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.food.FoodProperties;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(LocalPlayer.class)
public class LocalPlayerMixin {
    @Shadow
    public Input input;

    @Shadow protected int sprintTriggerTime;

    @WrapOperation(method = "aiStep", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/player/LocalPlayer;isUsingItem()Z"))
    private boolean subterrous$removeBulwarkChannelSlow(LocalPlayer instance, Operation<Boolean> original) {
        Boolean call = original.call(instance);
        FoodProperties foodProperties = instance.getUseItem().get(DataComponents.FOOD);
        if (call && (foodProperties != null || instance.getUseItem().getItem() instanceof TiffinItem) && instance.hasEffect(BFEffects.APPETITE)) {
            return false;
        }
        return call;
    }
}
