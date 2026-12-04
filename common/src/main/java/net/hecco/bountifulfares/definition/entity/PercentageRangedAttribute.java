package net.hecco.bountifulfares.definition.entity;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.RangedAttribute;
import net.minecraft.world.item.TooltipFlag;
import org.jetbrains.annotations.NotNull;

public class PercentageRangedAttribute extends RangedAttribute {
    private final double scaleFactor;

    public PercentageRangedAttribute(String descriptionId, double defaultValue, double min, double max, double scaleFactor) {
        super(descriptionId, defaultValue, min, max);
        this.scaleFactor = scaleFactor;
    }

    public PercentageRangedAttribute(String descriptionId, double defaultValue, double min, double max) {
        this(descriptionId, defaultValue, min, max, 100.0D);
    }

    public MutableComponent toValueComponent(AttributeModifier.Operation operation, double value, TooltipFlag flag) {
        double percentage = value * (operation == AttributeModifier.Operation.ADD_VALUE ? scaleFactor : 100.0D);
        return Component.literal(String.format("%.0f%%", percentage));
    }
}