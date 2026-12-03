package net.hecco.bountifulfares.definition.block.custom;

import net.hecco.bountifulfares.registry.content.BFItems;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.BooleanOp;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

import java.util.Map;
import java.util.function.Supplier;
import java.util.stream.Stream;

public class LemonBlock extends FruitBlock {
    private static final VoxelShape DEFAULT_SHAPE = Shapes.join(Block.box(0, 0, 0, 16, 16, 16),
            Block.box(4, -3, 4, 12, 19, 12),
            BooleanOp.OR);

    private static final Map<Direction, VoxelShape[]> SHAPES = Map.ofEntries(
            Map.entry(Direction.NORTH, new VoxelShape[]{
                    Stream.of(
                            Block.box(8, 0, 0, 16, 16, 16),
                            Block.box(0, 0, 8, 8, 16, 16),
                            Block.box(8, -3, 4, 12, 19, 12),
                            Block.box(4, -3, 8, 8, 19, 12)
                    ).reduce((v1, v2) -> Shapes.join(v1, v2, BooleanOp.OR)).get(),
                    Shapes.join(Block.box(0, 0, 8, 16, 16, 16), Block.box(4, -3, 8, 12, 19, 12), BooleanOp.OR),
                    Shapes.join(Block.box(0, 0, 8, 8, 16, 16), Block.box(4, -3, 8, 8, 19, 12), BooleanOp.OR)
            }),
            Map.entry(Direction.EAST, new VoxelShape[]{
                    Stream.of(
                            Block.box(0, 0, 8, 16, 16, 16),
                            Block.box(0, 0, 0, 8, 16, 8),
                            Block.box(4, -3, 8, 12, 19, 12),
                            Block.box(4, -3, 4, 8, 19, 8)
                    ).reduce((v1, v2) -> Shapes.join(v1, v2, BooleanOp.OR)).get(),
                    Shapes.join(Block.box(0, 0, 0, 8, 16, 16), Block.box(4, -3, 4, 8, 19, 12), BooleanOp.OR),
                    Shapes.join(Block.box(0, 0, 0, 8, 16, 8), Block.box(4, -3, 4, 8, 19, 8), BooleanOp.OR)
            }),
            Map.entry(Direction.SOUTH, new VoxelShape[]{
                    Stream.of(
                            Block.box(0, 0, 0, 8, 16, 16),
                            Block.box(8, 0, 0, 16, 16, 8),
                            Block.box(4, -3, 4, 8, 19, 12),
                            Block.box(8, -3, 4, 12, 19, 8)
                    ).reduce((v1, v2) -> Shapes.join(v1, v2, BooleanOp.OR)).get(),
                    Shapes.join(Block.box(0, 0, 0, 16, 16, 8), Block.box(4, -3, 4, 12, 19, 8), BooleanOp.OR),
                    Shapes.join(Block.box(8, 0, 0, 16, 16, 8), Block.box(8, -3, 4, 12, 19, 8), BooleanOp.OR)
            }),
            Map.entry(Direction.WEST, new VoxelShape[]{
                    Stream.of(
                            Block.box(0, 0, 0, 16, 16, 8),
                            Block.box(8, 0, 8, 16, 16, 16),
                            Block.box(4, -3, 4, 12, 19, 8),
                            Block.box(8, -3, 8, 12, 19, 12)
                    ).reduce((v1, v2) -> Shapes.join(v1, v2, BooleanOp.OR)).get(),
                    Shapes.join(Block.box(8, 0, 0, 16, 16, 16), Block.box(8, -3, 4, 12, 19, 12), BooleanOp.OR),
                    Shapes.join(Block.box(8, 0, 8, 16, 16, 16), Block.box(8, -3, 8, 12, 19, 12), BooleanOp.OR)
            })
    );

    public LemonBlock(Supplier<Item> fruitItem, boolean alwaysEat, Properties settings) {
        super(fruitItem, alwaysEat, settings);
    }

    @Override
    protected Map<Direction, VoxelShape[]> getVoxelMap() {
        return SHAPES;
    }

    @Override
    protected VoxelShape defaultShape() {
        return DEFAULT_SHAPE;
    }
}
