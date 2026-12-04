package net.hecco.bountifulfares.definition.item.custom;

import net.hecco.bountifulfares.registry.tags.BFEffectTags;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.ItemStack;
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
}
