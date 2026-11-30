package net.hecco.bountifulfares.definition.block.custom;

import net.minecraft.core.BlockPos;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.state.BlockState;

public class PumpkinPieBlock extends PieBlock {
    public PumpkinPieBlock(int nutrition, float saturation, Properties settings) {
        super(nutrition, saturation, settings);
    }

    @Override
    public ItemStack getCloneItemStack(LevelReader world, BlockPos pos, BlockState state) {
        return new ItemStack(Items.PUMPKIN_PIE);
    }
}
