package net.hecco.bountifulfares.definition.world.leaves_growth;

import com.mojang.serialization.Codec;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;

import java.util.Collection;

public class LeavesGrowthFeature extends Feature<LeavesGrowthFeatureConfig> {
    public LeavesGrowthFeature(Codec<LeavesGrowthFeatureConfig> configCodec) {
        super(configCodec);
    }

    @Override
    public boolean place(FeaturePlaceContext<LeavesGrowthFeatureConfig> context) {
        RandomSource random = context.random();
        WorldGenLevel world = context.level();
        BlockPos startPos = context.origin();
        int patchSize = context.config().patchSize;

        for (int i = -patchSize; i <= patchSize; i++) {
            for (int j = -patchSize; j <= patchSize; j++) {
                for (int k = -patchSize; k <= patchSize; k++) {
                    if (random.nextFloat() < 0.25f) {
                        placePlant(random, world, startPos.offset(i, j, k), context);
                    }
                }
            }
        }
        return true;
    }

    private void placePlant(RandomSource random, WorldGenLevel world, BlockPos pos, FeaturePlaceContext<LeavesGrowthFeatureConfig> context) {

        Direction direction = Direction.DOWN;
        if (world.getLevel().structureManager().getAllStructuresAt(pos).isEmpty() && (world.isEmptyBlock(pos) || world.getBlockState(pos).is(Blocks.VINE))) {
            if (world.getBlockState(pos.relative(direction.getOpposite())).is(BlockTags.LEAVES)) {
                world.setBlock(pos, context.config().block.getState(random, pos), 2);
            }
        }
    }
}
