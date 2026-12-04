package net.hecco.bountifulfares.definition.item.custom;

import net.hecco.bountifulfares.definition.platform.Services;
import net.hecco.bountifulfares.registry.content.BFEffects;
import net.hecco.bountifulfares.registry.tags.BFEffectTags;
import net.minecraft.ChatFormatting;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.alchemy.PotionContents;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.NotNull;

import java.util.Collection;
import java.util.List;

public class TeaCupItem extends CleansingItem {
    public TeaCupItem(List<Holder<MobEffect>> removedEffects, Properties settings) {
        super(removedEffects, settings);
    }

    @Override
    public @NotNull ItemStack finishUsingItem(ItemStack stack, Level world, LivingEntity user) {
        FoodProperties foodproperties = stack.get(DataComponents.FOOD);
        if (foodproperties != null) {
            List<MobEffectInstance> effects = List.copyOf(user.getActiveEffects());
            for (MobEffectInstance instance : effects) {
                if (instance.getEffect().is(BFEffectTags.APERITIF_EFFECTS)) {
                    user.removeEffect(instance.getEffect());
                }
            }
        }
        return super.finishUsingItem(stack, world, user);
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag type) {
        if (Services.PLATFORM.get().getBoolConfigValue("effectTooltips")) {
            FoodProperties food = stack.getComponents().get(DataComponents.FOOD);
            if (food != null && !food.effects().isEmpty()) {
                for (FoodProperties.PossibleEffect fx : food.effects()) {
                    PotionContents.addPotionTooltip(List.of(fx.effect()), tooltip::add, 1.0F, context.tickRate());
                }

                if (food.effects().stream().anyMatch(possible -> possible.effect().is(BFEffects.SUSTENTATION))) {
                    if (food.effects().size() == 1) {
                        tooltip.add(CommonComponents.EMPTY);
                        tooltip.add(Component.translatable("potion.whenDrank").withStyle(ChatFormatting.DARK_PURPLE));
                    }
                    tooltip.add(Component.translatable("effect.bountifulfares.sustentation.effect_desc").withStyle(ChatFormatting.BLUE));
                }

                tooltip.add(CommonComponents.EMPTY);
            }

            tooltip.add(Component.translatable("tooltip.bountifulfares.removes").withStyle(ChatFormatting.GRAY));
            for (Holder<MobEffect> effect : effectsToRemove) {
                tooltip.add(Component.translatable(effect.value().getDescriptionId().formatted(effect.value().getCategory().getTooltipFormatting())).withStyle(ChatFormatting.RED));
            }
        }
    }
}
