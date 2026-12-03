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

public class HoaryAppleBlock extends FruitBlock {
    private static final VoxelShape DEFAULT_SHAPE = Shapes.join(Block.box(4, 16, 4, 12, 20, 12),
            Block.box(0, 0, 0, 16, 16, 16),
            BooleanOp.OR);

    private static final Map<Direction, VoxelShape[]> SHAPES = Map.ofEntries(
            Map.entry(Direction.NORTH, new VoxelShape[]{
                    Stream.of(
                            Block.box(8, 0, 0, 16, 16, 16),
                            Block.box(0, 0, 8, 8, 16, 16),
                            Block.box(4, 16, 8, 12, 20, 12),
                            Block.box(8, 16, 4, 12, 20, 8)
                    ).reduce((v1, v2) -> Shapes.join(v1, v2, BooleanOp.OR)).get(),
                    Shapes.join(Block.box(0, 0, 8, 16, 16, 16), Block.box(4, 16, 8, 12, 20, 12), BooleanOp.OR),
                    Shapes.join(Block.box(0, 0, 8, 8, 16, 16), Block.box(4, 16, 8, 8, 20, 12), BooleanOp.OR)
            }),
            Map.entry(Direction.EAST, new VoxelShape[]{
                    Stream.of(
                            Block.box(0, 0, 8, 16, 16, 16),
                            Block.box(0, 0, 0, 8, 16, 8),
                            Block.box(4, 16, 4, 8, 20, 12),
                            Block.box(8, 16, 8, 12, 20, 12)
                    ).reduce((v1, v2) -> Shapes.join(v1, v2, BooleanOp.OR)).get(),
                    Shapes.join(Block.box(0, 0, 0, 8, 16, 16), Block.box(4, 16, 4, 8, 20, 12), BooleanOp.OR),
                    Shapes.join(Block.box(0, 0, 0, 8, 16, 8), Block.box(4, 16, 4, 8, 20, 8), BooleanOp.OR)
            }),
            Map.entry(Direction.SOUTH, new VoxelShape[]{
                    Stream.of(
                            Block.box(0, 0, 0, 8, 16, 16),
                            Block.box(8, 0, 0, 16, 16, 8),
                            Block.box(4, 16, 4, 12, 20, 8),
                            Block.box(4, 16, 8, 8, 20, 12)
                    ).reduce((v1, v2) -> Shapes.join(v1, v2, BooleanOp.OR)).get(),
                    Shapes.join(Block.box(0, 0, 0, 16, 16, 8), Block.box(4, 16, 4, 12, 20, 8), BooleanOp.OR),
                    Shapes.join(Block.box(8, 0, 0, 16, 16, 8), Block.box(8, 16, 4, 12, 20, 8), BooleanOp.OR)
            }),
            Map.entry(Direction.WEST, new VoxelShape[]{
                    Stream.of(
                            Block.box(0, 0, 0, 16, 16, 8),
                            Block.box(8, 0, 8, 16, 16, 16),
                            Block.box(8, 16, 4, 12, 20, 12),
                            Block.box(4, 16, 4, 8, 20, 8)
                    ).reduce((v1, v2) -> Shapes.join(v1, v2, BooleanOp.OR)).get(),
                    Shapes.join(Block.box(8, 0, 0, 16, 16, 16), Block.box(8, 16, 4, 12, 20, 12), BooleanOp.OR),
                    Shapes.join(Block.box(8, 0, 8, 16, 16, 16), Block.box(8, 16, 8, 12, 20, 12), BooleanOp.OR)
            })
    );

    public HoaryAppleBlock(Supplier<Item> fruitItem, boolean alwaysEat, Properties settings) {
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
