package net.hecco.bountifulfares.definition.block.custom;

import net.hecco.bountifulfares.registry.content.BFItems;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.DoubleBlockHalf;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jetbrains.annotations.Nullable;

public class MaizeCropBlock extends CropBlock implements BonemealableBlock {
    public static final int DOUBLE_PLANT_AGE = 4;
    public static final EnumProperty<DoubleBlockHalf> HALF;
    public static final IntegerProperty AGE;
    public static final VoxelShape[] LOWER_SHAPES = new VoxelShape[] {
            Block.box(0, 0, 0, 16, 2, 16),
            Block.box(0, 0, 0, 16, 6, 16),
            Block.box(0, 0, 0, 16, 12, 16),
            Block.box(0, 0, 0, 16, 16, 16)
    };
    public static final VoxelShape[] UPPER_SHAPES = new VoxelShape[] {
            Block.box(0, 0, 0, 16, 4, 16),
            Block.box(0, 0, 0, 16, 8, 16),
            Block.box(0, 0, 0, 16, 16, 16),
    };

    @Override
    public VoxelShape getShape(BlockState state, BlockGetter world, BlockPos pos, CollisionContext context) {
        if (state.getValue(HALF) == DoubleBlockHalf.LOWER) {
            return switch (state.getValue(AGE)) {
                case 0 -> LOWER_SHAPES[0];
                case 1 -> LOWER_SHAPES[1];
                case 2 -> LOWER_SHAPES[2];
                default -> LOWER_SHAPES[3];
            };
        } else if (state.getValue(HALF) == DoubleBlockHalf.UPPER) {
            return switch (state.getValue(AGE)) {
                case 0, 1, 2, 3, 4 -> UPPER_SHAPES[0];
                case 5 -> UPPER_SHAPES[1];
                default -> UPPER_SHAPES[2];
            };
        }
        return LOWER_SHAPES[3];
    }

    public MaizeCropBlock(Properties settings) {
        super(settings);
        this.registerDefaultState(this.getStateDefinition().any().setValue(HALF, DoubleBlockHalf.LOWER).setValue(AGE, 0));
    }

    private boolean isFullyGrown(BlockState state) {
        return state.getValue(AGE) >= this.getMaxAge();
    }

    @Override
    public boolean isRandomlyTicking(BlockState state) {
        return state.getValue(HALF) == DoubleBlockHalf.LOWER && !this.isFullyGrown(state);
    }

    @Nullable
    @Override
    public BlockState getStateForPlacement(BlockPlaceContext ctx) {
        return this.defaultBlockState();
    }

    @Override
    protected boolean mayPlaceOn(BlockState state, BlockGetter world, BlockPos pos) {
        return state.getBlock() instanceof FarmBlock;
    }

    @Override
    public BlockState updateShape(BlockState state, Direction direction, BlockState neighborState, LevelAccessor world, BlockPos pos, BlockPos neighborPos) {
        return !state.canSurvive(world, pos) ? Blocks.AIR.defaultBlockState() : state;
    }

    @Override
    public boolean canSurvive(BlockState state, LevelReader world, BlockPos pos) {
        if (this.isUpperHalf(state)) {
            BlockState below = world.getBlockState(pos.below());
            return this.isLowerHalf(below) && below.getValue(AGE) >= DOUBLE_PLANT_AGE && state.getValue(AGE) >= DOUBLE_PLANT_AGE;
        }
        return super.canSurvive(state, world, pos)
                && (state.getValue(AGE) < DOUBLE_PLANT_AGE || this.isUpperHalf(world.getBlockState(pos.above())));
    }

    @Override
    protected void onPlace(BlockState state, Level level, BlockPos pos, BlockState oldState, boolean movedByPiston) {
        super.onPlace(state, level, pos, oldState, movedByPiston);
        if (level.isClientSide) {
            return;
        }
        int age = state.getValue(AGE);
        if (this.isUpperHalf(oldState)) {
            BlockPos lowerPos = pos.below();
            BlockState lowerState = level.getBlockState(lowerPos);
            if (this.isLowerHalf(lowerState)) {
                if (age < DOUBLE_PLANT_AGE) {
                    level.setBlock(lowerPos, this.defaultBlockState().setValue(AGE, age).setValue(HALF, DoubleBlockHalf.LOWER), Block.UPDATE_CLIENTS | Block.UPDATE_KNOWN_SHAPE);
                    if (!level.getBlockState(pos).isAir()) {
                        level.setBlock(pos, Blocks.AIR.defaultBlockState(), Block.UPDATE_ALL);
                    }
                    level.blockUpdated(lowerPos, this);
                    return;
                }
                if (!this.isUpperHalf(state)) {
                    level.setBlock(pos, state.setValue(HALF, DoubleBlockHalf.UPPER), Block.UPDATE_ALL);
                }
                if (lowerState.getValue(AGE) != age) {
                    level.setBlock(lowerPos, lowerState.setValue(AGE, age), Block.UPDATE_CLIENTS);
                }
                return;
            }
        }
        if (this.isLowerHalf(state)) {
            BlockPos upperPos = pos.above();
            BlockState upperState = level.getBlockState(upperPos);
            if (age < DOUBLE_PLANT_AGE) {
                if (this.isUpperHalf(upperState)) {
                    level.setBlock(upperPos, Blocks.AIR.defaultBlockState(), Block.UPDATE_ALL);
                }
            } else if (this.isUpperHalf(upperState)) {
                if (upperState.getValue(AGE) != age) {
                    level.setBlock(upperPos, upperState.setValue(AGE, age), Block.UPDATE_ALL);
                }
            } else if (upperState.isAir()) {
                level.setBlock(upperPos, withWaterloggedState(level, upperPos, this.defaultBlockState().setValue(AGE, age).setValue(HALF, DoubleBlockHalf.UPPER)), Block.UPDATE_ALL);
            } else if (this.isLowerHalf(oldState) && oldState.getValue(AGE) < DOUBLE_PLANT_AGE) {
                level.setBlock(pos, oldState, Block.UPDATE_CLIENTS);
            }
        }
    }

    @Override
    protected ItemLike getBaseSeedId() {
        return BFItems.MAIZE_SEEDS.get();
    }

    @Override
    public ItemStack getCloneItemStack(LevelReader world, BlockPos pos, BlockState state) {
        return new ItemStack(BFItems.MAIZE_SEEDS.get());
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(AGE, HALF);
    }

    @Override
    public BlockState playerWillDestroy(Level world, BlockPos pos, BlockState state, Player player) {
        if (!world.isClientSide) {
            if (player.isCreative()) {
                onBreakInCreative(world, pos, state, player);
            } else {
                if (state.getValue(AGE) < this.getMaxAge()) {
                    popResource(world, pos, BFItems.MAIZE_SEEDS.get().getDefaultInstance());
                }
                dropResources(state, world, pos, null, player, player.getMainHandItem());
            }
        }
        return super.playerWillDestroy(world, pos, state, player);
    }

    protected static void onBreakInCreative(Level world, BlockPos pos, BlockState state, Player player) {
        DoubleBlockHalf doubleBlockHalf = state.getValue(HALF);
        BlockPos otherPos = doubleBlockHalf == DoubleBlockHalf.UPPER ? pos.below() : pos.above();
        BlockState otherState = world.getBlockState(otherPos);
        if (otherState.is(state.getBlock()) && otherState.getValue(HALF) != doubleBlockHalf) {
            BlockState replacement = otherState.getFluidState().is(Fluids.WATER) ? Blocks.WATER.defaultBlockState() : Blocks.AIR.defaultBlockState();
            world.setBlock(otherPos, replacement, Block.UPDATE_ALL | Block.UPDATE_SUPPRESS_DROPS);
            world.levelEvent(player, 2001, otherPos, Block.getId(otherState));
        }
    }

    protected static float getGrowthSpeed(Block block, BlockGetter world, BlockPos pos) {
        float f = 1.0F;
        BlockPos blockPos = pos.below();

        for (int i = -1; i <= 1; ++i) {
            for (int j = -1; j <= 1; ++j) {
                float g = 0.0F;
                BlockState blockState = world.getBlockState(blockPos.offset(i, 0, j));
                if (blockState.getBlock() instanceof FarmBlock) {
                    g = 1.0F;
                    if (blockState.hasProperty(FarmBlock.MOISTURE) && blockState.getValue(FarmBlock.MOISTURE) > 0) {
                        g = 3.0F;
                    }
                }

                if (i != 0 || j != 0) {
                    g /= 4.0F;
                }

                f += g;
            }
        }

        BlockPos blockPos2 = pos.north();
        BlockPos blockPos3 = pos.south();
        BlockPos blockPos4 = pos.west();
        BlockPos blockPos5 = pos.east();
        boolean bl = world.getBlockState(blockPos4).is(block) || world.getBlockState(blockPos5).is(block);
        boolean bl2 = world.getBlockState(blockPos2).is(block) || world.getBlockState(blockPos3).is(block);
        if (bl && bl2) {
            f /= 2.0F;
        } else {
            boolean bl3 = world.getBlockState(blockPos4.north()).is(block) || world.getBlockState(blockPos5.north()).is(block) || world.getBlockState(blockPos5.south()).is(block) || world.getBlockState(blockPos4.south()).is(block);
            if (bl3) {
                f /= 2.0F;
            }
        }

        return f;
    }

    @Override
    public void randomTick(BlockState state, ServerLevel world, BlockPos pos, RandomSource random) {
        if (!this.isLowerHalf(state)) {
            return;
        }
        if (world.getRawBrightness(pos, 0) >= 9) {
            float f = getGrowthSpeed(this, world, pos);
            boolean bl = random.nextInt((int) (25.0F / f) + 1) == 0;
            if (bl) {
                this.tryGrow(world, state, pos, 1);
            }
        }
    }

    @Override
    public void growCrops(Level level, BlockPos pos, BlockState state) {
        LowerHalfContext lowerHalfContext = this.getLowerHalfContext(level, pos, state);
        if (lowerHalfContext != null) {
            this.tryGrow(level, lowerHalfContext.state(), lowerHalfContext.pos(), this.getBonemealAgeIncrease(level));
        }
    }

    private void tryGrow(Level world, BlockState state, BlockPos pos, int ageIncrement) {
        if (!this.isLowerHalf(state) || this.isFullyGrown(state)) {
            return;
        }
        int currentAge = state.getValue(AGE);
        int targetAge = Math.min(currentAge + ageIncrement, this.getMaxAge());
        if (targetAge >= DOUBLE_PLANT_AGE && !this.canGrowAt(world, pos.above())) {
            targetAge = Math.min(targetAge, DOUBLE_PLANT_AGE - 1);
        }
        if (targetAge <= currentAge) {
            return;
        }
        if (this.canGrow(world, pos, state, targetAge)) {
            world.setBlock(pos, state.setValue(AGE, targetAge), Block.UPDATE_CLIENTS);
            if (targetAge >= DOUBLE_PLANT_AGE) {
                BlockPos upperPos = pos.above();
                BlockState upperState = world.getBlockState(upperPos);
                if (!this.isUpperHalf(upperState) || upperState.getValue(AGE) != targetAge) {
                    world.setBlock(upperPos, withWaterloggedState(world, upperPos, this.defaultBlockState().setValue(AGE, targetAge).setValue(HALF, DoubleBlockHalf.UPPER)), Block.UPDATE_ALL);
                }
            }
        }
    }

    private boolean canGrowAt(LevelReader world, BlockPos pos) {
        BlockState blockState = world.getBlockState(pos);
        return blockState.isAir() || this.isUpperHalf(blockState);
    }

    private static boolean canPlaceAt(LevelReader world, BlockPos pos) {
        return hasSufficientLight(world, pos) || world.canSeeSky(pos);
    }

    private boolean isLowerHalf(BlockState state) {
        return state.is(this) && state.getValue(HALF) == DoubleBlockHalf.LOWER;
    }

    private boolean isUpperHalf(BlockState state) {
        return state.is(this) && state.getValue(HALF) == DoubleBlockHalf.UPPER;
    }

    private boolean canGrow(LevelReader world, BlockPos pos, BlockState state, int age) {
        return !this.isFullyGrown(state) && canPlaceAt(world, pos) && (age < DOUBLE_PLANT_AGE || this.canGrowAt(world, pos.above()));
    }

    @Nullable
    private MaizeCropBlock.LowerHalfContext getLowerHalfContext(LevelReader world, BlockPos pos, BlockState state) {
        if (this.isLowerHalf(state)) {
            return new MaizeCropBlock.LowerHalfContext(pos, state);
        } else {
            BlockPos blockPos = pos.below();
            BlockState blockState = world.getBlockState(blockPos);
            return this.isLowerHalf(blockState) ? new MaizeCropBlock.LowerHalfContext(blockPos, blockState) : null;
        }
    }

    @Override
    public boolean isValidBonemealTarget(LevelReader world, BlockPos pos, BlockState state) {
        MaizeCropBlock.LowerHalfContext lowerHalfContext = this.getLowerHalfContext(world, pos, state);
        return lowerHalfContext != null && this.canGrow(world, lowerHalfContext.pos(), lowerHalfContext.state(), lowerHalfContext.state().getValue(AGE) + 1);
    }

    @Override
    public boolean isBonemealSuccess(Level world, RandomSource random, BlockPos pos, BlockState state) {
        return true;
    }

    @Override
    public void performBonemeal(ServerLevel world, RandomSource random, BlockPos pos, BlockState state) {
        MaizeCropBlock.LowerHalfContext lowerHalfContext = this.getLowerHalfContext(world, pos, state);
        if (lowerHalfContext != null) {
            this.tryGrow(world, lowerHalfContext.state(), lowerHalfContext.pos(), 1);
        }
    }

    public static BlockState withWaterloggedState(LevelReader world, BlockPos pos, BlockState state) {
        return state.hasProperty(BlockStateProperties.WATERLOGGED) ? state.setValue(BlockStateProperties.WATERLOGGED, world.isWaterAt(pos)) : state;
    }

    public void playerDestroy(Level world, Player player, BlockPos pos, BlockState state, @Nullable BlockEntity blockEntity, ItemStack tool) {
        super.playerDestroy(world, player, pos, Blocks.AIR.defaultBlockState(), blockEntity, tool);
    }

    public long getSeed(BlockState state, BlockPos pos) {
        return Mth.getSeed(pos.getX(), pos.below(state.getValue(HALF) == DoubleBlockHalf.LOWER ? 0 : 1).getY(), pos.getZ());
    }

    static {
        AGE = BlockStateProperties.AGE_7;
        HALF = BlockStateProperties.DOUBLE_BLOCK_HALF;
    }

    private record LowerHalfContext(BlockPos pos, BlockState state) {

        public BlockPos pos() {
            return this.pos;
        }

        public BlockState state() {
            return this.state;
        }
    }
}
