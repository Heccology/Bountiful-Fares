package net.hecco.bountifulfares.mixin.render;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import net.hecco.bountifulfares.BountifulFares;
import net.hecco.bountifulfares.definition.effect.RestorationMaxHealthAccessor;
import net.hecco.bountifulfares.registry.content.BFEffects;
import net.hecco.bountifulfares.registry.util.BFHeartTypes;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(Gui.class)
public class HudMixin {

    @Unique
    private static final ResourceLocation bountifulfares$FOOD_HALF_SATED_SPRITE = BountifulFares.id("hud/food_half_sated");
    @Unique
    private static final ResourceLocation bountifulfares$FOOD_FULL_SATED_SPRITE = BountifulFares.id("hud/food_full_sated");

    @WrapOperation(method = "renderHearts", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/Gui;renderHeart(Lnet/minecraft/client/gui/GuiGraphics;Lnet/minecraft/client/gui/Gui$HeartType;IIZZZ)V", ordinal = 1))
    private void bountifulfares$renderRestorationHeart(Gui instance, GuiGraphics guiGraphics, Gui.HeartType heartType, int x, int y, boolean hardcore, boolean halfHeart, boolean blinking, Operation<Void> original, @Local(argsOnly = true)Player player, @Local(ordinal = 15) int i1) {
        if (player.hasEffect(BFEffects.RESTORATION) && player instanceof RestorationMaxHealthAccessor accessor && i1 < accessor.bountifulfares$getMaxHealth()) {
            original.call(instance, guiGraphics, BFHeartTypes.BF_RESTORATION, x, y, hardcore, halfHeart, blinking);
        } else {
            original.call(instance, guiGraphics, heartType, x, y, hardcore, halfHeart, blinking);
        }
    }

    @WrapOperation(method = "renderHearts", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/Gui;renderHeart(Lnet/minecraft/client/gui/GuiGraphics;Lnet/minecraft/client/gui/Gui$HeartType;IIZZZ)V", ordinal = 2))
    private void bountifulfares$renderRestorationHeart2(Gui instance, GuiGraphics guiGraphics, Gui.HeartType heartType, int x, int y, boolean hardcore, boolean halfHeart, boolean blinking, Operation<Void> original, @Local(argsOnly = true)Player player, @Local(ordinal = 15) int i1) {
        if (player.hasEffect(BFEffects.RESTORATION) && player instanceof RestorationMaxHealthAccessor accessor && i1 - 0.5f < accessor.bountifulfares$getMaxHealth() && i1 <= accessor.bountifulfares$getMaxHealth()) {
            original.call(instance, guiGraphics, BFHeartTypes.BF_RESTORATION, x, y, hardcore, halfHeart, blinking);
        } else {
            original.call(instance, guiGraphics, heartType, x, y, hardcore, halfHeart, blinking);
        }
    }

    @WrapOperation(method = "renderHearts", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/Gui;renderHeart(Lnet/minecraft/client/gui/GuiGraphics;Lnet/minecraft/client/gui/Gui$HeartType;IIZZZ)V", ordinal = 3))
    private void bountifulfares$renderRestorationHeart3(Gui instance, GuiGraphics guiGraphics, Gui.HeartType heartType, int x, int y, boolean hardcore, boolean halfHeart, boolean blinking, Operation<Void> original, @Local(argsOnly = true)Player player, @Local(ordinal = 15) int i1) {
        if (player.hasEffect(BFEffects.RESTORATION) && player instanceof RestorationMaxHealthAccessor accessor && i1 < Math.ceil(accessor.bountifulfares$getMaxHealth())) {
            original.call(instance, guiGraphics, BFHeartTypes.BF_RESTORATION, x, y, hardcore, halfHeart, blinking);
        } else {
            original.call(instance, guiGraphics, heartType, x, y, hardcore, halfHeart, blinking);
        }
    }

    @WrapOperation(method = "renderFood", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/GuiGraphics;blitSprite(Lnet/minecraft/resources/ResourceLocation;IIII)V", ordinal = 1))
    private void bountifulfares$renderSatedHunger(GuiGraphics instance, ResourceLocation sprite, int x, int y, int width, int height, Operation<Void> original, @Local(argsOnly = true)Player player) {
        if (player.hasEffect(BFEffects.SATED)) {
            original.call(instance, bountifulfares$FOOD_FULL_SATED_SPRITE, x, y, width, height);
        } else {
            original.call(instance, sprite, x, y, width, height);
        }
    }

    @WrapOperation(method = "renderFood", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/GuiGraphics;blitSprite(Lnet/minecraft/resources/ResourceLocation;IIII)V", ordinal = 2))
    private void bountifulfares$renderSatedHunger2(GuiGraphics instance, ResourceLocation sprite, int x, int y, int width, int height, Operation<Void> original, @Local(argsOnly = true)Player player) {
        if (player.hasEffect(BFEffects.SATED)) {
            original.call(instance, bountifulfares$FOOD_HALF_SATED_SPRITE, x, y, width, height);
        } else {
            original.call(instance, sprite, x, y, width, height);
        }
    }

}
