package net.hecco.bountifulfares.definition.block.custom;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.item.FallingBlockEntity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.FallingBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.DirectionProperty;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.BooleanOp;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

import java.util.Map;
import java.util.function.Supplier;

public class FruitBlock extends FallingBlock {
    private static final Map<Direction, VoxelShape[]> SHAPES = Map.ofEntries(
            Map.entry(Direction.NORTH, new VoxelShape[]{
                    Shapes.join(Block.box(8, 0, 0, 16, 16, 16), Block.box(0, 0, 8, 8, 16, 16), BooleanOp.OR),
                    Block.box(0, 0, 8, 16, 16, 16),
                    Block.box(0, 0, 8, 8, 16, 16)
            }),
            Map.entry(Direction.EAST, new VoxelShape[]{
                    Shapes.join(Block.box(0, 0, 8, 16, 16, 16), Block.box(0, 0, 0, 8, 16, 8), BooleanOp.OR),
                    Block.box(0, 0, 0, 8, 16, 16),
                    Block.box(0, 0, 0, 8, 16, 8)
            }),
            Map.entry(Direction.SOUTH, new VoxelShape[]{
                    Shapes.join(Block.box(0, 0, 0, 8, 16, 16), Block.box(8, 0, 0, 16, 16, 8), BooleanOp.OR),
                    Block.box(0, 0, 0, 16, 16, 8),
                    Block.box(8, 0, 0, 16, 16, 8)
            }),
            Map.entry(Direction.WEST, new VoxelShape[]{
                    Shapes.join(Block.box(0, 0, 0, 16, 16, 8), Block.box(8, 0, 8, 16, 16, 16), BooleanOp.OR),
                    Block.box(8, 0, 0, 16, 16, 16),
                    Block.box(8, 0, 8, 16, 16, 16)
            })
    );

    public static final DirectionProperty FACING = BlockStateProperties.HORIZONTAL_FACING;
    public static final IntegerProperty SLICES = IntegerProperty.create("slices", 0, 3);

    private final Supplier<Item> fruitItem;
    private final boolean alwaysEat;

    public FruitBlock(Supplier<Item> fruitItem, boolean alwaysEat, Properties settings) {
        super(settings);
        this.fruitItem = fruitItem;
        this.alwaysEat = alwaysEat;
        this.registerDefaultState(this.getStateDefinition().any().setValue(SLICES, 0).setValue(FACING, Direction.NORTH));
    }

    @Override protected MapCodec<? extends FallingBlock> codec() {
        return null;
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(SLICES, FACING);
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext ctx) {
        return this.defaultBlockState().setValue(FACING, ctx.getHorizontalDirection().getOpposite());
    }

    @Override
    public BlockState updateShape(BlockState state, Direction direction, BlockState neighborState, LevelAccessor world, BlockPos pos, BlockPos neighborPos) {
        if (!world.getBlockState(pos.above()).is(BlockTags.LEAVES)) {
            world.scheduleTick(pos, this, this.getDelayAfterPlace());
        }
        return super.updateShape(state, direction, neighborState, world, pos, neighborPos);
    }

    @Override
    public InteractionResult useWithoutItem(BlockState state, Level world, BlockPos pos, Player player, BlockHitResult hit) {
        if (state.getValue(SLICES) != 3 && player.canEat(this.alwaysEat)) {
            world.setBlock(pos, state.cycle(SLICES), Block.UPDATE_CLIENTS);
            player.getFoodData().eat(4, 0.1f);
            this.onEatBlock(state, world, pos, player);
            world.playSound(null, pos, SoundEvents.GENERIC_EAT, SoundSource.BLOCKS, 1.0f, 1.0f);
            return InteractionResult.SUCCESS;
        } else if (state.getValue(SLICES) == 3 && player.canEat(this.alwaysEat)) {
            world.removeBlock(pos, false);
            player.getFoodData().eat(4, 0.1f);
            this.onEatBlock(state, world, pos, player);
            world.playSound(null, pos, SoundEvents.GENERIC_EAT, SoundSource.BLOCKS, 1.0f, 1.0f);
            return InteractionResult.SUCCESS;
        }
        return InteractionResult.FAIL;
    }

    @Override
    public VoxelShape getShape(BlockState state, BlockGetter world, BlockPos pos, CollisionContext context) {
        if (state.getValue(SLICES) != 0) { return this.getVoxelMap().get(state.getValue(FACING))[state.getValue(SLICES) - 1]; }

        return (this.defaultShape() != null) ? this.defaultShape() : super.getShape(state, world, pos, context);
    }

    @Override
    public void onPlace(BlockState state, Level world, BlockPos pos, BlockState oldState, boolean notify) {
        if (!world.getBlockState(pos.above()).is(BlockTags.LEAVES)) {
            world.scheduleTick(pos, this, this.getDelayAfterPlace());
        }
    }

    @Override
    protected void falling(FallingBlockEntity entity) {
        if (entity.getBlockState().getValue(SLICES) != 0) { entity.dropItem = false; }
        super.falling(entity);
    }

    @Override
    public void onProjectileHit(Level world, BlockState state, BlockHitResult hit, Projectile projectile) {
        if (!world.isClientSide && projectile.mayInteract(world, hit.getBlockPos()) && projectile.mayBreak(world)) {
            world.destroyBlock(hit.getBlockPos(), false);
            world.playSound(null, hit.getBlockPos(), SoundEvents.BAMBOO_WOOD_FALL, SoundSource.BLOCKS, 1.0F, 1.0F);

            int stackCount = switch (state.getValue(SLICES)) {
                case 1 -> 4;
                case 2 -> 2;
                case 3 -> 1;
                default -> 9;
            };

            world.addFreshEntity(new ItemEntity(world, hit.getBlockPos().getX() + 0.5, hit.getBlockPos().getY() + 0.5, hit.getBlockPos().getZ() + 0.5, new ItemStack(this.fruitItem.get(), stackCount)));
        }
    }

    @Override
    public void tick(BlockState state, ServerLevel world, BlockPos pos, RandomSource random) {
        if (isFree(world.getBlockState(pos.below())) && pos.getY() >= world.getMinBuildHeight() && !world.getBlockState(pos.above()).is(BlockTags.LEAVES)) {
            FallingBlockEntity fallingBlockEntity = FallingBlockEntity.fall(world, pos, state);
            this.falling(fallingBlockEntity);
        }
    }

    ////////////////////////////////////////////////////

    protected Map<Direction, VoxelShape[]> getVoxelMap() {
        return SHAPES;
    }

    protected VoxelShape defaultShape() {
        return null;
    }

    protected void onEatBlock(BlockState state, Level world, BlockPos pos, Player player) {
    }
}
