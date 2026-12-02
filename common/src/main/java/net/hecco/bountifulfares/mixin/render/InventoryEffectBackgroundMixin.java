package net.hecco.bountifulfares.mixin.render;

import com.llamalad7.mixinextras.sugar.Local;
import net.hecco.bountifulfares.BountifulFares;
import net.hecco.bountifulfares.definition.platform.Services;
import net.hecco.bountifulfares.registry.content.BFEffects;
import net.hecco.bountifulfares.registry.tags.BFEffectTags;
import net.minecraft.client.gui.screens.inventory.EffectRenderingInventoryScreen;
import net.minecraft.core.Holder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

import java.util.ArrayList;
import java.util.List;

@Mixin(EffectRenderingInventoryScreen.class)
public abstract class InventoryEffectBackgroundMixin {

    @Shadow private static final ResourceLocation EFFECT_BACKGROUND_LARGE_SPRITE = ResourceLocation.withDefaultNamespace("container/inventory/effect_background_large");
    @Shadow private static final ResourceLocation EFFECT_BACKGROUND_SMALL_SPRITE = ResourceLocation.withDefaultNamespace("container/inventory/effect_background_small");
    @Unique
    private static final ResourceLocation ACIDFIED_EFFECT_BACKGROUND_SMALL_TEXTURE = ResourceLocation.fromNamespaceAndPath(BountifulFares.MOD_ID, "container/inventory/acidified_effect_background_small");
    @Unique
    private static final ResourceLocation ACIDFIED_EFFECT_BACKGROUND_LARGE_TEXTURE = ResourceLocation.fromNamespaceAndPath(BountifulFares.MOD_ID, "container/inventory/acidified_effect_background_large");

    @Unique
    private static final ResourceLocation STUPOROUS_EFFECT_BACKGROUND_SMALL_TEXTURE = ResourceLocation.fromNamespaceAndPath(BountifulFares.MOD_ID, "container/inventory/stuporous_effect_background_small");
    @Unique
    private static final ResourceLocation STUPOROUS_EFFECT_BACKGROUND_LARGE_TEXTURE = ResourceLocation.fromNamespaceAndPath(BountifulFares.MOD_ID, "container/inventory/stuporous_effect_background_large");

    @Unique
    private static final ResourceLocation APERITIF_EFFECT_BACKGROUND_SMALL_TEXTURE = ResourceLocation.fromNamespaceAndPath(BountifulFares.MOD_ID, "container/inventory/aperitif_effect_background_small");
    @Unique
    private static final ResourceLocation APERITIF_EFFECT_BACKGROUND_LARGE_TEXTURE = ResourceLocation.fromNamespaceAndPath(BountifulFares.MOD_ID, "container/inventory/aperitif_effect_background_large");

    @ModifyArg(method = "renderBackgrounds", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/GuiGraphics;blitSprite(Lnet/minecraft/resources/ResourceLocation;IIII)V"), index = 0)
    private ResourceLocation bountifulfares$acidicBackgroundOverlay(ResourceLocation sprite, @Local MobEffectInstance effect, @Local(argsOnly = true) Iterable<MobEffectInstance> effects) {
        if (Services.PLATFORM.get().getBoolConfigValue("acidifiedEffectIconEffects")) {
            List<Holder<MobEffect>> effects2 = new ArrayList<>();
            for (MobEffectInstance instance : effects) {
                effects2.add(instance.getEffect());
            }
            if (effects2.contains(BFEffects.ACIDIC) && effect.getEffect().value() != BFEffects.ACIDIC.value() && !effect.getEffect().is(BFEffectTags.ACIDIC_BLACKLIST)) {
                if (sprite.equals(EFFECT_BACKGROUND_LARGE_SPRITE)) {
                    return ACIDFIED_EFFECT_BACKGROUND_LARGE_TEXTURE;
                }
                if (sprite.equals(EFFECT_BACKGROUND_SMALL_SPRITE)) {
                    return ACIDFIED_EFFECT_BACKGROUND_SMALL_TEXTURE;
                }
            }
        }


        if (effect.getEffect().value() == BFEffects.STUPOR.value()) {
            if (sprite.equals(EFFECT_BACKGROUND_LARGE_SPRITE)) {
                return STUPOROUS_EFFECT_BACKGROUND_LARGE_TEXTURE;
            }
            if (sprite.equals(EFFECT_BACKGROUND_SMALL_SPRITE)) {
                return STUPOROUS_EFFECT_BACKGROUND_SMALL_TEXTURE;
            }
        }
        if (effect.getEffect().is(BFEffectTags.APERITIF_EFFECTS)) {
            if (sprite.equals(EFFECT_BACKGROUND_LARGE_SPRITE)) {
                return APERITIF_EFFECT_BACKGROUND_LARGE_TEXTURE;
            }
            if (sprite.equals(EFFECT_BACKGROUND_SMALL_SPRITE)) {
                return APERITIF_EFFECT_BACKGROUND_LARGE_TEXTURE;
            }
        }

        return sprite;
    }


}
