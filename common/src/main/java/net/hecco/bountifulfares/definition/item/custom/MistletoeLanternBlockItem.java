package net.hecco.bountifulfares.definition.item.custom;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.block.Block;

import java.util.List;

public class MistletoeLanternBlockItem extends BlockItem {
    public MistletoeLanternBlockItem(Block block, Properties properties) {
        super(block, properties);
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag tooltipFlag) {
        super.appendHoverText(stack, context, tooltip, tooltipFlag);
        tooltip.add(CommonComponents.EMPTY);
        tooltip.add(Component.translatable("tooltip.bountifulfares.when_animals_nearby").withStyle(ChatFormatting.GRAY));
        tooltip.add(Component.translatable("block.bountifulfares.mistletoe_lantern.tooltip").withStyle(ChatFormatting.BLUE));
    }
}
