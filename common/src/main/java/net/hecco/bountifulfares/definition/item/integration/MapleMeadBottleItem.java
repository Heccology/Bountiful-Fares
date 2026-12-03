package net.hecco.bountifulfares.definition.item.integration;

import net.hecco.bountifulfares.definition.item.custom.CleansingItem;
import net.hecco.bountifulfares.definition.platform.Services;
import net.hecco.bountifulfares.registry.content.BFEffects;
import net.minecraft.ChatFormatting;
import net.minecraft.core.Holder;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.alchemy.PotionContents;

import java.util.List;

public class MapleMeadBottleItem extends CleansingItem {
    public MapleMeadBottleItem(Properties settings) {
        super(List.of(MobEffects.HUNGER, MobEffects.WEAKNESS, MobEffects.MOVEMENT_SLOWDOWN), settings);
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag type) {
        super.appendHoverText(stack, context, tooltip, type);
        if (Services.PLATFORM.get().getBoolConfigValue("effectTooltips")) {
            PotionContents.addPotionTooltip(List.of(new MobEffectInstance(BFEffects.EBULLIENCE, 6000, 0, true, true)), tooltip::add, 1.0F, context.tickRate());
            tooltip.add(CommonComponents.EMPTY);
            tooltip.add(Component.translatable("tooltip.bountifulfares.removes").withStyle(ChatFormatting.GRAY));
            for (Holder<MobEffect> effect : effectsToRemove) {
                tooltip.add(Component.translatable(effect.value().getDescriptionId().formatted(effect.value().getCategory().getTooltipFormatting())).withStyle(ChatFormatting.RED));
            }
        }
    }
}