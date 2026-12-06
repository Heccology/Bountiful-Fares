package net.hecco.bountifulfares.definition.world.leaves_growth;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.configurations.FeatureConfiguration;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;

public class LeavesGrowthFeatureConfig implements FeatureConfiguration {
    protected final BlockStateProvider block;
    protected final int patchSize;
    public static final Codec<LeavesGrowthFeatureConfig> CODEC = RecordCodecBuilder.create((instance) ->
            instance.group(
                    BlockStateProvider.CODEC
                            .fieldOf("to_place")
                            .forGetter((placer) -> placer.block),
                    Codec.intRange(1, 16)
                            .fieldOf("patch_size")
                            .forGetter((placer) -> placer.patchSize)
            ).apply(instance, LeavesGrowthFeatureConfig::new)

    );

    public LeavesGrowthFeatureConfig(BlockStateProvider block, int patchSize) {
        this.block = block;
        this.patchSize = patchSize;
    }
}
