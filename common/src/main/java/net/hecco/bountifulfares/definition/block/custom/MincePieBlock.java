package net.hecco.bountifulfares.definition.block.custom;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.BooleanOp;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

public class MincePieBlock extends PieBlock {

    public static final VoxelShape[] NORTH_SHAPES = new VoxelShape[] {
            Block.box(2, 0, 2, 14, 7, 14),
            Shapes.join(Block.box(2, 0, 8, 14, 7, 14), Block.box(8, 0, 2, 14, 7, 8), BooleanOp.OR),
            Block.box(2, 0, 8, 14, 7, 14),
            Block.box(2, 0, 8, 8, 7, 14)
    };
    public static final VoxelShape[] EAST_SHAPES = new VoxelShape[] {
            Block.box(2, 0, 2, 14, 7, 14),
            Shapes.join(Block.box(8, 0, 8, 14, 7, 14), Block.box(2, 0, 2, 8, 7, 14), BooleanOp.OR),
            Block.box(2, 0, 2, 8, 7, 14),
            Block.box(2, 0, 2, 8, 7, 8)
    };
    public static final VoxelShape[] SOUTH_SHAPES = new VoxelShape[] {
            Block.box(2, 0, 2, 14, 7, 14),
            Shapes.join(Block.box(2, 0, 8, 8, 7, 14), Block.box(2, 0, 2, 14, 7, 8), BooleanOp.OR),
            Block.box(2, 0, 2, 14, 7, 8),
            Block.box(8, 0, 2, 14, 7, 8)
    };
    public static final VoxelShape[] WEST_SHAPES = new VoxelShape[] {
            Block.box(2, 0, 2, 14, 7, 14),
            Shapes.join(Block.box(2, 0, 2, 8, 7, 8), Block.box(8, 0, 2, 14, 7, 14), BooleanOp.OR),
            Block.box(8, 0, 2, 14, 7, 14),
            Block.box(8, 0, 8, 14, 7, 14)
    };
    
    public MincePieBlock(int nutrition, float saturation, Properties settings) {
        super(nutrition, saturation, settings);
    }
    
    @Override
    public VoxelShape getShape(BlockState state, BlockGetter world, BlockPos pos, CollisionContext context) {
        if (state.getValue(FACING) == Direction.NORTH) {
            return NORTH_SHAPES[state.getValue(BITES)];
        } else if (state.getValue(FACING) == Direction.EAST) {
            return EAST_SHAPES[state.getValue(BITES)];
        } else if (state.getValue(FACING) == Direction.SOUTH) {
            return SOUTH_SHAPES[state.getValue(BITES)];
        } else if (state.getValue(FACING) == Direction.WEST) {
            return WEST_SHAPES[state.getValue(BITES)];
        }
        return NORTH_SHAPES[state.getValue(BITES)];
    }
}
