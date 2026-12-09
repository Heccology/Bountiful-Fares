package net.hecco.bountifulfares;

import net.hecco.bountifulfares.definition.block.entity.DyeableBlockEntity;
import net.hecco.bountifulfares.definition.item.custom.ArtisanBrushItem;
import net.hecco.bountifulfares.registry.content.BFBlocks;
import net.hecco.bountifulfares.registry.content.BFItems;
import net.hecco.bountifulfares.registry.integration.AppledogIntegration;
import net.hecco.bountifulfares.registry.integration.DelicateDyesIntegration;
import net.hecco.bountifulfares.registry.integration.DungeonsDelightIntegration;
import net.hecco.bountifulfares.registry.util.BFWoodTypes;
import net.hecco.nexuslib.platform.NLServices;
import net.minecraft.client.RecipeBookCategories;
import net.minecraft.client.color.block.BlockColor;
import net.minecraft.client.color.item.ItemColor;
import net.minecraft.client.renderer.BiomeColors;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.Sheets;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.resources.model.Material;
import net.minecraft.core.component.DataComponents;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.FastColor;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.FoliageColor;
import net.minecraft.world.level.GrassColor;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Block;
import oshi.util.tuples.Pair;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Supplier;

public class BountifulFaresClient {

    public static final List<Pair<BlockColor, Block>> blockColors = new ArrayList<>();
    public static final List<Pair<ItemColor, ItemLike>> itemColors = new ArrayList<>();

    static {
        registerCeramicBlockColor(BFBlocks.CERAMIC_TILES.get());
        registerCeramicBlockColor(BFBlocks.CERAMIC_TILE_STAIRS.get());
        registerCeramicBlockColor(BFBlocks.CERAMIC_TILE_SLAB.get());
        //registerCeramicBlockColor(BFBlocks.CERAMIC_TILE_WALL);
        registerCeramicBlockColor(BFBlocks.CRACKED_CERAMIC_TILES.get());
        registerCeramicBlockColor(BFBlocks.CHECKERED_CERAMIC_TILES.get());
        registerCeramicBlockColor(BFBlocks.CHECKERED_CERAMIC_TILE_STAIRS.get());
        registerCeramicBlockColor(BFBlocks.CHECKERED_CERAMIC_TILE_SLAB.get());
        //registerCeramicBlockColor(BFBlocks.CHECKERED_CERAMIC_TILE_WALL);
        registerCeramicBlockColor(BFBlocks.CRACKED_CHECKERED_CERAMIC_TILES.get());
        registerCeramicBlockColor(BFBlocks.CERAMIC_MOSAIC.get());
        registerCeramicBlockColor(BFBlocks.CERAMIC_MOSAIC_STAIRS.get());
        registerCeramicBlockColor(BFBlocks.CERAMIC_MOSAIC_SLAB.get());
        //registerCeramicBlockColor(BFBlocks.CERAMIC_MOSAIC_WALL);
        registerCeramicBlockColor(BFBlocks.CHECKERED_CERAMIC_MOSAIC.get());
        registerCeramicBlockColor(BFBlocks.CHECKERED_CERAMIC_MOSAIC_STAIRS.get());
        registerCeramicBlockColor(BFBlocks.CHECKERED_CERAMIC_MOSAIC_SLAB.get());
        //registerCeramicBlockColor(BFBlocks.CHECKERED_CERAMIC_MOSAIC_WALL);
        registerCeramicBlockColor(BFBlocks.CERAMIC_TILE_PILLAR.get());
        registerCeramicBlockColor(BFBlocks.CERAMIC_PRESSURE_PLATE.get());
        registerCeramicBlockColor(BFBlocks.CERAMIC_BUTTON.get());
        registerCeramicBlockColor(BFBlocks.CERAMIC_LEVER.get());
        registerCeramicBlockColor(BFBlocks.CERAMIC_DOOR.get());
        registerCeramicBlockColor(BFBlocks.CERAMIC_TRAPDOOR.get());
        registerCeramicBlockColor(BFBlocks.CERAMIC_DISH.get());
        registerCeramicBlockColor(BFBlocks.CERAMIC_FLOWER_POT.get());
        registerCeramicBlockColor(BFBlocks.CERAMIC_CHEST.get());
        registerCeramicBlockColor(BFBlocks.SOLID_CERAMIC.get());
        itemColors.add(new Pair<>((stack, tintIndex) -> {
            if (stack.getComponents().has(DataComponents.DYED_COLOR) && tintIndex == 0) {
                return FastColor.ARGB32.opaque(Objects.requireNonNull(stack.getComponents().get(DataComponents.DYED_COLOR)).rgb());
            }
            return ArtisanBrushItem.DEFAULT_COLOR;
        }, BFItems.ARTISAN_BRUSH.get()));
        blockColors.add(new Pair<>((state, world, pos, tintIndex) -> world != null && pos != null ? BiomeColors.getAverageGrassColor(world, pos) : GrassColor.getDefaultColor(),
                BFBlocks.CHAMOMILE_FLOWERS.get()));

        blockColors.add(new Pair<>((state, world, pos, tintIndex) -> world != null && pos != null ? BiomeColors.getAverageGrassColor(world, pos) : GrassColor.getDefaultColor(),
                BFBlocks.GRASSY_DIRT.get()));

        itemColors.add(new Pair<>((stack, tintIndex) -> GrassColor.getDefaultColor(),
                BFBlocks.GRASSY_DIRT.get()));

        registerBlockItemColor((state, world, pos, tintIndex) -> world != null && pos != null ? BiomeColors.getAverageFoliageColor(world, pos) : FoliageColor.getDefaultColor(),
                (stack, tintIndex) -> FastColor.ARGB32.opaque(FoliageColor.getDefaultColor()), BFBlocks.APPLE_LEAVES.get());
        registerBlockItemColor((state, world, pos, tintIndex) -> world != null && pos != null ? BiomeColors.getAverageFoliageColor(world, pos) : FoliageColor.getDefaultColor(),
                (stack, tintIndex) -> FastColor.ARGB32.opaque(FoliageColor.getDefaultColor()), BFBlocks.FLOWERING_APPLE_LEAVES.get());
        registerBlockItemColor((state, world, pos, tintIndex) -> world != null && pos != null ? BiomeColors.getAverageFoliageColor(world, pos) : FoliageColor.getDefaultColor(),
                (stack, tintIndex) -> FastColor.ARGB32.opaque(FoliageColor.getDefaultColor()), BFBlocks.APPLE_LOG.get());
        registerBlockItemColor((state, world, pos, tintIndex) -> world != null && pos != null ? BiomeColors.getAverageFoliageColor(world, pos) : FoliageColor.getDefaultColor(),
                (stack, tintIndex) -> FastColor.ARGB32.opaque(FoliageColor.getDefaultColor()), BFBlocks.APPLE_WOOD.get());
        registerBlockItemColor((state, world, pos, tintIndex) -> world != null && pos != null ? BiomeColors.getAverageFoliageColor(world, pos) : FoliageColor.getDefaultColor(),
                (stack, tintIndex) -> FastColor.ARGB32.opaque(FoliageColor.getDefaultColor()), BFBlocks.ORANGE_LEAVES.get());
        registerBlockItemColor((state, world, pos, tintIndex) -> world != null && pos != null ? BiomeColors.getAverageFoliageColor(world, pos) : FoliageColor.getDefaultColor(),
                (stack, tintIndex) -> FastColor.ARGB32.opaque(FoliageColor.getDefaultColor()), BFBlocks.FLOWERING_ORANGE_LEAVES.get());
        registerBlockItemColor((state, world, pos, tintIndex) -> world != null && pos != null ? BiomeColors.getAverageFoliageColor(world, pos) : FoliageColor.getDefaultColor(),
                (stack, tintIndex) -> FastColor.ARGB32.opaque(FoliageColor.getDefaultColor()), BFBlocks.ORANGE_LOG.get());
        registerBlockItemColor((state, world, pos, tintIndex) -> world != null && pos != null ? BiomeColors.getAverageFoliageColor(world, pos) : FoliageColor.getDefaultColor(),
                (stack, tintIndex) -> FastColor.ARGB32.opaque(FoliageColor.getDefaultColor()), BFBlocks.ORANGE_WOOD.get());
        registerBlockItemColor((state, world, pos, tintIndex) -> world != null && pos != null ? BiomeColors.getAverageFoliageColor(world, pos) : FoliageColor.getDefaultColor(),
                (stack, tintIndex) -> FastColor.ARGB32.opaque(FoliageColor.getDefaultColor()), BFBlocks.LEMON_LEAVES.get());
        registerBlockItemColor((state, world, pos, tintIndex) -> world != null && pos != null ? BiomeColors.getAverageFoliageColor(world, pos) : FoliageColor.getDefaultColor(),
                (stack, tintIndex) -> FastColor.ARGB32.opaque(FoliageColor.getDefaultColor()), BFBlocks.FLOWERING_LEMON_LEAVES.get());
        registerBlockItemColor((state, world, pos, tintIndex) -> world != null && pos != null ? BiomeColors.getAverageFoliageColor(world, pos) : FoliageColor.getDefaultColor(),
                (stack, tintIndex) -> FastColor.ARGB32.opaque(FoliageColor.getDefaultColor()), BFBlocks.LEMON_LOG.get());
        registerBlockItemColor((state, world, pos, tintIndex) -> world != null && pos != null ? BiomeColors.getAverageFoliageColor(world, pos) : FoliageColor.getDefaultColor(),
                (stack, tintIndex) -> FastColor.ARGB32.opaque(FoliageColor.getDefaultColor()), BFBlocks.LEMON_WOOD.get());
        registerBlockItemColor((state, world, pos, tintIndex) -> world != null && pos != null ? BiomeColors.getAverageFoliageColor(world, pos) : FoliageColor.getDefaultColor(),
                (stack, tintIndex) -> FastColor.ARGB32.opaque(FoliageColor.getDefaultColor()), BFBlocks.PLUM_LEAVES.get());
        registerBlockItemColor((state, world, pos, tintIndex) -> world != null && pos != null ? BiomeColors.getAverageFoliageColor(world, pos) : FoliageColor.getDefaultColor(),
                (stack, tintIndex) -> FastColor.ARGB32.opaque(FoliageColor.getDefaultColor()), BFBlocks.FLOWERING_PLUM_LEAVES.get());
        registerBlockItemColor((state, world, pos, tintIndex) -> world != null && pos != null ? BiomeColors.getAverageFoliageColor(world, pos) : FoliageColor.getDefaultColor(),
                (stack, tintIndex) -> FastColor.ARGB32.opaque(FoliageColor.getDefaultColor()), BFBlocks.PLUM_LOG.get());
        registerBlockItemColor((state, world, pos, tintIndex) -> world != null && pos != null ? BiomeColors.getAverageFoliageColor(world, pos) : FoliageColor.getDefaultColor(),
                (stack, tintIndex) -> FastColor.ARGB32.opaque(FoliageColor.getDefaultColor()), BFBlocks.PLUM_WOOD.get());
        blockColors.add(new Pair<>((state, world, pos, tintIndex) -> world != null && pos != null ? BiomeColors.getAverageFoliageColor(world, pos) : FoliageColor.getDefaultColor(),
                BFBlocks.WALNUT_LEAVES.get()));
        itemColors.add(new Pair<>((stack, tintIndex) -> FastColor.ARGB32.opaque(5809764), BFBlocks.WALNUT_LEAVES.get()));
        blockColors.add(new Pair<>((state, world, pos, tintIndex) -> world != null && pos != null ? BiomeColors.getAverageFoliageColor(world, pos) : FoliageColor.getDefaultColor(),
                BFBlocks.HANGING_WALNUTS.get()));

        blockColors.add(new Pair<>((state, world, pos, tintIndex) -> world != null && pos != null ? BiomeColors.getAverageGrassColor(world, pos) : GrassColor.getDefaultColor(),
                BFBlocks.WILD_CARROTS.get()));
        blockColors.add(new Pair<>((state, world, pos, tintIndex) -> world != null && pos != null ? BiomeColors.getAverageGrassColor(world, pos) : GrassColor.getDefaultColor(),
                BFBlocks.WILD_POTATOES.get()));
        blockColors.add(new Pair<>((state, world, pos, tintIndex) -> world != null && pos != null ? BiomeColors.getAverageGrassColor(world, pos) : GrassColor.getDefaultColor(),
                BFBlocks.WILD_BEETROOTS.get()));
        blockColors.add(new Pair<>((state, world, pos, tintIndex) -> world != null && pos != null ? BiomeColors.getAverageGrassColor(world, pos) : GrassColor.getDefaultColor(),
                BFBlocks.WILD_LEEKS.get()));
        blockColors.add(new Pair<>((state, world, pos, tintIndex) -> world != null && pos != null ? BiomeColors.getAverageGrassColor(world, pos) : GrassColor.getDefaultColor(),
                BFBlocks.WILD_MAIZE.get()));
        blockColors.add(new Pair<>((state, world, pos, tintIndex) -> world != null && pos != null ? BiomeColors.getAverageGrassColor(world, pos) : GrassColor.getDefaultColor(),
                BFBlocks.WILD_TURNIP.get()));
        blockColors.add(new Pair<>((state, world, pos, tintIndex) -> world != null && pos != null ? BiomeColors.getAverageGrassColor(world, pos) : GrassColor.getDefaultColor(),
                BFBlocks.WILD_ELDERBERRY_VINE.get()));
        blockColors.add(new Pair<>((state, world, pos, tintIndex) -> world != null && pos != null ? BiomeColors.getAverageGrassColor(world, pos) : GrassColor.getDefaultColor(),
                BFBlocks.WILD_PASSION_FRUIT_VINE.get()));
    }

    public static void onInitializeClient() {

        NLServices.client().setBlockRenderType(AppledogIntegration.APPLEDOG_BLOCK.get(), RenderType.cutout());
        NLServices.client().setBlockRenderType(DungeonsDelightIntegration.STAINED_SCRAP_RAILING.get(), RenderType.cutout());

        NLServices.client().setBlockRenderType(BFBlocks.APPLE_LOG.get(), RenderType.cutout());
        NLServices.client().setBlockRenderType(BFBlocks.APPLE_WOOD.get(), RenderType.cutout());
        NLServices.client().setBlockRenderType(BFBlocks.HANGING_APPLE.get(), RenderType.cutout());
        NLServices.client().setBlockRenderType(BFBlocks.APPLE_SAPLING.get(), RenderType.cutout());
        NLServices.client().setBlockRenderType(BFBlocks.POTTED_APPLE_SAPLING.get(), RenderType.cutout());
        NLServices.client().setBlockRenderType(BFBlocks.ORANGE_LOG.get(), RenderType.cutout());
        NLServices.client().setBlockRenderType(BFBlocks.ORANGE_WOOD.get(), RenderType.cutout());
        NLServices.client().setBlockRenderType(BFBlocks.HANGING_ORANGE.get(), RenderType.cutout());
        NLServices.client().setBlockRenderType(BFBlocks.ORANGE_SAPLING.get(), RenderType.cutout());
        NLServices.client().setBlockRenderType(BFBlocks.POTTED_ORANGE_SAPLING.get(), RenderType.cutout());
        NLServices.client().setBlockRenderType(BFBlocks.LEMON_LOG.get(), RenderType.cutout());
        NLServices.client().setBlockRenderType(BFBlocks.LEMON_WOOD.get(), RenderType.cutout());
        NLServices.client().setBlockRenderType(BFBlocks.HANGING_LEMON.get(), RenderType.cutout());
        NLServices.client().setBlockRenderType(BFBlocks.LEMON_SAPLING.get(), RenderType.cutout());
        NLServices.client().setBlockRenderType(BFBlocks.POTTED_LEMON_SAPLING.get(), RenderType.cutout());
        NLServices.client().setBlockRenderType(BFBlocks.PLUM_LOG.get(), RenderType.cutout());
        NLServices.client().setBlockRenderType(BFBlocks.PLUM_WOOD.get(), RenderType.cutout());
        NLServices.client().setBlockRenderType(BFBlocks.HANGING_PLUM.get(), RenderType.cutout());
        NLServices.client().setBlockRenderType(BFBlocks.PLUM_SAPLING.get(), RenderType.cutout());
        NLServices.client().setBlockRenderType(BFBlocks.POTTED_PLUM_SAPLING.get(), RenderType.cutout());
        NLServices.client().setBlockRenderType(BFBlocks.GOLDEN_APPLE_LOG.get(), RenderType.cutout());
        NLServices.client().setBlockRenderType(BFBlocks.GOLDEN_APPLE_WOOD.get(), RenderType.cutout());
        NLServices.client().setBlockRenderType(BFBlocks.HANGING_GOLDEN_APPLE.get(), RenderType.cutout());
        NLServices.client().setBlockRenderType(BFBlocks.HANGING_WITHERED_GOLDEN_APPLE.get(), RenderType.cutout());
        NLServices.client().setBlockRenderType(BFBlocks.GOLDEN_APPLE_SAPLING.get(), RenderType.cutout());
        NLServices.client().setBlockRenderType(BFBlocks.POTTED_GOLDEN_APPLE_SAPLING.get(), RenderType.cutout());
        NLServices.client().setBlockRenderType(BFBlocks.HOARY_APPLE_SAPLING_CROP.get(), RenderType.cutout());
        NLServices.client().setBlockRenderType(BFBlocks.HOARY_APPLE_SAPLING.get(), RenderType.cutout());
        NLServices.client().setBlockRenderType(BFBlocks.POTTED_WALNUT_SAPLING.get(), RenderType.cutout());
        NLServices.client().setBlockRenderType(BFBlocks.POTTED_HOARY_APPLE_SAPLING.get(), RenderType.cutout());
        NLServices.client().setBlockRenderType(BFBlocks.HANGING_HOARY_APPLE.get(), RenderType.cutout());
        NLServices.client().setBlockRenderType(BFBlocks.MISTLETOE.get(), RenderType.cutout());
        NLServices.client().setBlockRenderType(BFBlocks.WALNUT_SAPLING.get(), RenderType.cutout());
        NLServices.client().setBlockRenderType(BFBlocks.HANGING_WALNUTS.get(), RenderType.cutout());
        NLServices.client().setBlockRenderType(BFBlocks.FALLEN_WALNUTS.get(), RenderType.cutout());
        NLServices.client().setBlockRenderType(BFBlocks.WILD_CARROTS.get(), RenderType.cutout());
        NLServices.client().setBlockRenderType(BFBlocks.WILD_POTATOES.get(), RenderType.cutout());
        NLServices.client().setBlockRenderType(BFBlocks.WILD_WHEAT.get(), RenderType.cutout());
        NLServices.client().setBlockRenderType(BFBlocks.WILD_BEETROOTS.get(), RenderType.cutout());
        NLServices.client().setBlockRenderType(BFBlocks.WILD_LEEKS.get(), RenderType.cutout());
        NLServices.client().setBlockRenderType(BFBlocks.WILD_TURNIP.get(), RenderType.cutout());
        NLServices.client().setBlockRenderType(BFBlocks.WILD_MAIZE.get(), RenderType.cutout());
        NLServices.client().setBlockRenderType(BFBlocks.WILD_PASSION_FRUIT_VINE.get(), RenderType.cutout());
        NLServices.client().setBlockRenderType(BFBlocks.WILD_ELDERBERRY_VINE.get(), RenderType.cutout());
        NLServices.client().setBlockRenderType(BFBlocks.POTTED_WILD_WHEAT.get(), RenderType.cutout());
        NLServices.client().setBlockRenderType(BFBlocks.POTTED_WILD_CARROTS.get(), RenderType.cutout());
        NLServices.client().setBlockRenderType(BFBlocks.POTTED_WILD_POTATOES.get(), RenderType.cutout());
        NLServices.client().setBlockRenderType(BFBlocks.POTTED_WILD_BEETROOTS.get(), RenderType.cutout());
        NLServices.client().setBlockRenderType(BFBlocks.POTTED_WILD_LEEKS.get(), RenderType.cutout());
        NLServices.client().setBlockRenderType(BFBlocks.POTTED_WILD_TURNIP.get(), RenderType.cutout());
        NLServices.client().setBlockRenderType(BFBlocks.FERMENTATION_VESSEL.get(), RenderType.cutout());
        NLServices.client().setBlockRenderType(BFBlocks.FELDSPAR_LANTERN.get(), RenderType.cutout());
        NLServices.client().setBlockRenderType(BFBlocks.TINGED_GLASS.get(), RenderType.translucent());
        NLServices.client().setBlockRenderType(BFBlocks.CERAMIC_FLOWER_POT.get(), RenderType.cutout());
        NLServices.client().setBlockRenderType(BFBlocks.CHECKERED_CERAMIC_TILES.get(), RenderType.cutout());
        NLServices.client().setBlockRenderType(BFBlocks.CHECKERED_CERAMIC_TILE_STAIRS.get(), RenderType.cutout());
        NLServices.client().setBlockRenderType(BFBlocks.CHECKERED_CERAMIC_TILE_SLAB.get(), RenderType.cutout());
        //NLServices.client().setBlockRenderType(BFBlocks.CHECKERED_CERAMIC_TILE_WALL, RenderLayer.getCutout());
        NLServices.client().setBlockRenderType(BFBlocks.CRACKED_CHECKERED_CERAMIC_TILES.get(), RenderType.cutout());
        NLServices.client().setBlockRenderType(BFBlocks.CHECKERED_CERAMIC_MOSAIC.get(), RenderType.cutout());
        NLServices.client().setBlockRenderType(BFBlocks.CHECKERED_CERAMIC_MOSAIC_STAIRS.get(), RenderType.cutout());
        NLServices.client().setBlockRenderType(BFBlocks.CHECKERED_CERAMIC_MOSAIC_SLAB.get(), RenderType.cutout());
        //NLServices.client().setBlockRenderType(BFBlocks.CHECKERED_CERAMIC_MOSAIC_WALL, RenderLayer.getCutout());
        NLServices.client().setBlockRenderType(BFBlocks.CERAMIC_DOOR.get(), RenderType.cutout());
        NLServices.client().setBlockRenderType(BFBlocks.APPLE_BLOCK.get(), RenderType.cutout());
        NLServices.client().setBlockRenderType(BFBlocks.GOLDEN_APPLE_BLOCK.get(), RenderType.cutout());
        NLServices.client().setBlockRenderType(BFBlocks.ORANGE_BLOCK.get(), RenderType.cutout());
        NLServices.client().setBlockRenderType(BFBlocks.LEMON_BLOCK.get(), RenderType.cutout());
        NLServices.client().setBlockRenderType(BFBlocks.PLUM_BLOCK.get(), RenderType.cutout());
        NLServices.client().setBlockRenderType(BFBlocks.HOARY_APPLE_BLOCK.get(), RenderType.cutout());
        NLServices.client().setBlockRenderType(BFBlocks.WALNUT_DOOR.get(), RenderType.cutout());
        NLServices.client().setBlockRenderType(BFBlocks.TEA_SHRUB.get(), RenderType.cutout());
        NLServices.client().setBlockRenderType(BFBlocks.CHAMOMILE_FLOWERS.get(), RenderType.cutout());
        NLServices.client().setBlockRenderType(BFBlocks.HONEYSUCKLE.get(), RenderType.cutout());
        NLServices.client().setBlockRenderType(BFBlocks.POTTED_HONEYSUCKLE.get(), RenderType.cutout());
        NLServices.client().setBlockRenderType(BFBlocks.VIOLET_BELLFLOWER.get(), RenderType.cutout());
        NLServices.client().setBlockRenderType(BFBlocks.POTTED_VIOLET_BELLFLOWER.get(), RenderType.cutout());

        for (Supplier<Block> jacko : BFBlocks.JACK_O_STRAWS.values()) {
            NLServices.client().setBlockRenderType(jacko.get(), RenderType.cutout());
        }
        for (Supplier<Block> jacko : DelicateDyesIntegration.JACK_O_STRAWS.values()) {
            NLServices.client().setBlockRenderType(jacko.get(), RenderType.cutout());
        }

        NLServices.client().setBlockRenderType(BFBlocks.GREEN_TEA_CANDLE.get(), RenderType.cutout());
        NLServices.client().setBlockRenderType(BFBlocks.BLACK_TEA_CANDLE.get(), RenderType.cutout());
        NLServices.client().setBlockRenderType(BFBlocks.CHAMOMILE_CANDLE.get(), RenderType.cutout());
        NLServices.client().setBlockRenderType(BFBlocks.HONEYSUCKLE_CANDLE.get(), RenderType.cutout());
        NLServices.client().setBlockRenderType(BFBlocks.BELLFLOWER_CANDLE.get(), RenderType.cutout());
        NLServices.client().setBlockRenderType(BFBlocks.TORCHFLOWER_CANDLE.get(), RenderType.cutout());
        NLServices.client().setBlockRenderType(BFBlocks.MISTLETOE_CANDLE.get(), RenderType.cutout());
        NLServices.client().setBlockRenderType(BFBlocks.WALNUT_CANDLE.get(), RenderType.cutout());
        NLServices.client().setBlockRenderType(BFBlocks.MISTLETOE_LANTERN.get(), RenderType.cutout());
        NLServices.client().setBlockRenderType(BFBlocks.LEEKS.get(), RenderType.cutout());
        NLServices.client().setBlockRenderType(BFBlocks.TURNIP.get(), RenderType.cutout());
        NLServices.client().setBlockRenderType(BFBlocks.MAIZE_CROP.get(), RenderType.cutout());
        NLServices.client().setBlockRenderType(BFBlocks.SPONGEKIN_STEM.get(), RenderType.cutout());
        NLServices.client().setBlockRenderType(BFBlocks.SPONGEKIN_SPROUT.get(), RenderType.cutout());
        NLServices.client().setBlockRenderType(BFBlocks.SPONGE_CAKE.get(), RenderType.cutout());
        NLServices.client().setBlockRenderType(BFBlocks.COCONUT_CAKE.get(), RenderType.cutout());
        NLServices.client().setBlockRenderType(BFBlocks.PRISMARINE_BLOSSOM.get(), RenderType.cutout());
        NLServices.client().setBlockRenderType(BFBlocks.SCORCHKIN_STEM.get(), RenderType.cutout());
        for (Supplier<Block> block : BFBlocks.PICKETS.values()) {
            NLServices.client().setBlockRenderType(block.get(), RenderType.cutout());
        }
        NLServices.client().setBlockRenderType(BFBlocks.IRON_RAILING.get(), RenderType.cutout());
        NLServices.client().setBlockRenderType(BFBlocks.GRASSY_DIRT.get(), RenderType.cutout());
        NLServices.client().setBlockRenderType(BFBlocks.PALM_FROND.get(), RenderType.cutout());
        NLServices.client().setBlockRenderType(BFBlocks.WALL_PALM_FROND.get(), RenderType.cutout());
        NLServices.client().setBlockRenderType(BFBlocks.POTTED_PALM_FROND.get(), RenderType.cutout());
        NLServices.client().setBlockRenderType(BFBlocks.COCONUT.get(), RenderType.cutout());
        NLServices.client().setBlockRenderType(BFBlocks.PALM_SAPLING.get(), RenderType.cutout());
        for (Block block : BFBlocks.TRELLISES.values().stream().map(Supplier::get).toList()) {
            NLServices.client().setBlockRenderType(block, RenderType.cutout());
        }


//        TerraformBoatClientHelper.registerModelLayers(BFBoats.HOARY_BOAT_ID, false);
//        TerraformBoatClientHelper.registerModelLayers(BFBoats.WALNUT_BOAT_ID, false);

        NLServices.client().registerItemModelPredicate(
                BFItems.ARTISAN_BRUSH.get(),
                ResourceLocation.fromNamespaceAndPath(BountifulFares.MOD_ID, "dyed"),
                (itemStack, clientWorld, livingEntity, seed) ->
                        itemStack.getComponents().get(DataComponents.DYED_COLOR) != null ? 1.0F : 0.0F);

        Sheets.SIGN_MATERIALS.put(BFWoodTypes.WALNUT,
                new Material(Sheets.SIGN_SHEET,
                        ResourceLocation.withDefaultNamespace("entity/signs/walnut")));

        Sheets.HANGING_SIGN_MATERIALS.put(BFWoodTypes.WALNUT,
                new Material(Sheets.SIGN_SHEET,
                        ResourceLocation.withDefaultNamespace("entity/signs/hanging/walnut")));

        Sheets.SIGN_MATERIALS.put(BFWoodTypes.HOARY,
                new Material(Sheets.SIGN_SHEET,
                        ResourceLocation.withDefaultNamespace("entity/signs/hoary")));

        Sheets.HANGING_SIGN_MATERIALS.put(BFWoodTypes.HOARY,
                new Material(Sheets.SIGN_SHEET,
                        ResourceLocation.withDefaultNamespace("entity/signs/hanging/hoary")));

    }

    private static void registerBlockItemColor(BlockColor color, ItemColor itemColor, Block block) {
        itemColors.add(new Pair<>(itemColor, block));
        blockColors.add(new Pair<>(color, block));
    }

    private static void registerCeramicBlockColor(Block block) {
        registerCeramicItemColor(block.asItem());
        blockColors.add(new Pair<>((state, world, pos, tintIndex) -> FastColor.ARGB32.opaque(DyeableBlockEntity.getColor(world, pos)), block));
    }

    private static void registerCeramicItemColor(Item item) {
        itemColors.add(new Pair<>((stack, tintIndex) -> {
            if (stack.getComponents().get(DataComponents.DYED_COLOR) != null && tintIndex == 0) {
                return FastColor.ARGB32.opaque(stack.getComponents().get(DataComponents.DYED_COLOR).rgb());
            }
            return DyeableBlockEntity.DEFAULT_COLOR;
        }, item));
    }
}
