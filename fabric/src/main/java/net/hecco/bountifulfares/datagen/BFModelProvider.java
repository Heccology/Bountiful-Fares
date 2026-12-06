package net.hecco.bountifulfares.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricModelProvider;
import net.hecco.bountifulfares.BountifulFares;
import net.hecco.bountifulfares.registry.content.BFBlocks;
import net.hecco.bountifulfares.registry.content.BFItems;
import net.hecco.bountifulfares.registry.integration.DelicateDyesIntegration;
import net.hecco.bountifulfares.registry.integration.NoMansLandIntegration;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.models.BlockModelGenerators;
import net.minecraft.data.models.ItemModelGenerators;
import net.minecraft.data.models.model.*;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;

import java.util.Map;
import java.util.function.Supplier;

import static net.hecco.bountifulfares.datagen.BFTemplateModels.*;

public class BFModelProvider extends FabricModelProvider {
    public BFModelProvider(FabricDataOutput output) {
        super(output);
    }

    @Override
    public void generateBlockStateModels(BlockModelGenerators blockStateModelGenerator) {
        // Fruit Trees
        registerFruitLogModels(blockStateModelGenerator, BFBlocks.APPLE_LOG.get(), BFBlocks.APPLE_WOOD.get(), BFBlocks.APPLE_LEAVES.get());
        registerFruitLogModels(blockStateModelGenerator, BFBlocks.STRIPPED_APPLE_LOG.get(), BFBlocks.STRIPPED_APPLE_WOOD.get());
        registerFruitLogModels(blockStateModelGenerator, BFBlocks.ORANGE_LOG.get(), BFBlocks.ORANGE_WOOD.get(), BFBlocks.ORANGE_LEAVES.get());
        registerFruitLogModels(blockStateModelGenerator, BFBlocks.STRIPPED_ORANGE_LOG.get(), BFBlocks.STRIPPED_ORANGE_WOOD.get());
        registerFruitLogModels(blockStateModelGenerator, BFBlocks.LEMON_LOG.get(), BFBlocks.LEMON_WOOD.get(), BFBlocks.LEMON_LEAVES.get());
        registerFruitLogModels(blockStateModelGenerator, BFBlocks.STRIPPED_LEMON_LOG.get(), BFBlocks.STRIPPED_LEMON_WOOD.get());
        registerFruitLogModels(blockStateModelGenerator, BFBlocks.PLUM_LOG.get(), BFBlocks.PLUM_WOOD.get(), BFBlocks.PLUM_LEAVES.get());
        registerFruitLogModels(blockStateModelGenerator, BFBlocks.STRIPPED_PLUM_LOG.get(), BFBlocks.STRIPPED_PLUM_WOOD.get());
        registerFruitLogModels(blockStateModelGenerator, BFBlocks.PALM_LOG.get(), BFBlocks.PALM_WOOD.get());
        registerFruitLogModels(blockStateModelGenerator, BFBlocks.STRIPPED_PALM_LOG.get(), BFBlocks.STRIPPED_PALM_WOOD.get());
        registerFruitLogModels(blockStateModelGenerator, BFBlocks.GOLDEN_APPLE_LOG.get(), BFBlocks.GOLDEN_APPLE_WOOD.get(), BFBlocks.GOLDEN_APPLE_LEAVES.get());

        // Walnut
        BlockModelGenerators.BlockFamilyProvider walnutTexturePool = blockStateModelGenerator.family(BFBlocks.WALNUT_PLANKS.get());
        walnutTexturePool.stairs(BFBlocks.WALNUT_STAIRS.get());
        walnutTexturePool.slab(BFBlocks.WALNUT_SLAB.get());
        walnutTexturePool.fence(BFBlocks.WALNUT_FENCE.get());
        walnutTexturePool.fenceGate(BFBlocks.WALNUT_FENCE_GATE.get());
        walnutTexturePool.pressurePlate(BFBlocks.WALNUT_PRESSURE_PLATE.get());
        walnutTexturePool.button(BFBlocks.WALNUT_BUTTON.get());

        blockStateModelGenerator.createDoor(BFBlocks.WALNUT_DOOR.get());
        blockStateModelGenerator.createOrientableTrapdoor(BFBlocks.WALNUT_TRAPDOOR.get());
        blockStateModelGenerator.createHangingSign(BFBlocks.STRIPPED_WALNUT_LOG.get(), BFBlocks.WALNUT_HANGING_SIGN.get(), BFBlocks.WALNUT_WALL_HANGING_SIGN.get());
        blockStateModelGenerator.woodProvider(BFBlocks.WALNUT_LOG.get()).logWithHorizontal(BFBlocks.WALNUT_LOG.get()).wood(BFBlocks.WALNUT_WOOD.get());
        blockStateModelGenerator.woodProvider(BFBlocks.STRIPPED_WALNUT_LOG.get()).logWithHorizontal(BFBlocks.STRIPPED_WALNUT_LOG.get()).wood(BFBlocks.STRIPPED_WALNUT_WOOD.get());
        blockStateModelGenerator.createTrivialBlock(BFBlocks.WALNUT_LEAVES.get(), TexturedModel.LEAVES);

        // Hoary
        BlockModelGenerators.BlockFamilyProvider hoaryTexturePool = blockStateModelGenerator.family(BFBlocks.HOARY_PLANKS.get());
        hoaryTexturePool.stairs(BFBlocks.HOARY_STAIRS.get());
        hoaryTexturePool.slab(BFBlocks.HOARY_SLAB.get());
        hoaryTexturePool.fence(BFBlocks.HOARY_FENCE.get());
        hoaryTexturePool.fenceGate(BFBlocks.HOARY_FENCE_GATE.get());
        hoaryTexturePool.pressurePlate(BFBlocks.HOARY_PRESSURE_PLATE.get());
        hoaryTexturePool.button(BFBlocks.HOARY_BUTTON.get());

        blockStateModelGenerator.createDoor(BFBlocks.HOARY_DOOR.get());
        blockStateModelGenerator.createOrientableTrapdoor(BFBlocks.HOARY_TRAPDOOR.get());
        blockStateModelGenerator.createHangingSign(BFBlocks.STRIPPED_HOARY_LOG.get(), BFBlocks.HOARY_HANGING_SIGN.get(), BFBlocks.HOARY_WALL_HANGING_SIGN.get());
        blockStateModelGenerator.woodProvider(BFBlocks.HOARY_LOG.get()).logWithHorizontal(BFBlocks.HOARY_LOG.get()).wood(BFBlocks.HOARY_WOOD.get());
        blockStateModelGenerator.woodProvider(BFBlocks.STRIPPED_HOARY_LOG.get()).logWithHorizontal(BFBlocks.STRIPPED_HOARY_LOG.get()).wood(BFBlocks.STRIPPED_HOARY_WOOD.get());
        blockStateModelGenerator.createTrivialBlock(BFBlocks.HOARY_LEAVES.get(), TexturedModel.LEAVES);

        // Golden Apple Tree
        blockStateModelGenerator.createTrivialBlock(BFBlocks.GOLDEN_APPLE_LEAVES.get(), TexturedModel.LEAVES);
        blockStateModelGenerator.createTrivialBlock(BFBlocks.FLOWERING_GOLDEN_APPLE_LEAVES.get(), TexturedModel.LEAVES);

        // Feldspar
        blockStateModelGenerator.createTrivialCube(BFBlocks.CUT_FELDSPAR_BLOCK.get());
        BlockModelGenerators.BlockFamilyProvider feldsparTexturePool = blockStateModelGenerator.family(BFBlocks.FELDSPAR_BRICKS.get());
        feldsparTexturePool.stairs(BFBlocks.FELDSPAR_BRICK_STAIRS.get());
        feldsparTexturePool.slab(BFBlocks.FELDSPAR_BRICK_SLAB.get());
        feldsparTexturePool.wall(BFBlocks.FELDSPAR_BRICK_WALL.get());

        // Coir
        BlockModelGenerators.BlockFamilyProvider coirBrickTexturePool = blockStateModelGenerator.family(BFBlocks.COIR_BRICKS.get());
        coirBrickTexturePool.stairs(BFBlocks.COIR_BRICK_STAIRS.get());
        coirBrickTexturePool.slab(BFBlocks.COIR_BRICK_SLAB.get());
        coirBrickTexturePool.wall(BFBlocks.COIR_BRICK_WALL.get());
        blockStateModelGenerator.createFullAndCarpetBlocks(BFBlocks.PACKED_COCONUT_COIR.get(), BFBlocks.COIR_CARPET.get());

        // Saplings
        blockStateModelGenerator.createPlant(BFBlocks.APPLE_SAPLING.get(), BFBlocks.POTTED_APPLE_SAPLING.get(), BlockModelGenerators.TintState.NOT_TINTED);
        blockStateModelGenerator.createPlant(BFBlocks.PLUM_SAPLING.get(), BFBlocks.POTTED_PLUM_SAPLING.get(), BlockModelGenerators.TintState.NOT_TINTED);
        blockStateModelGenerator.createPlant(BFBlocks.LEMON_SAPLING.get(), BFBlocks.POTTED_LEMON_SAPLING.get(), BlockModelGenerators.TintState.NOT_TINTED);
        blockStateModelGenerator.createPlant(BFBlocks.ORANGE_SAPLING.get(), BFBlocks.POTTED_ORANGE_SAPLING.get(), BlockModelGenerators.TintState.NOT_TINTED);
        blockStateModelGenerator.createPlant(BFBlocks.WALNUT_SAPLING.get(), BFBlocks.POTTED_WALNUT_SAPLING.get(), BlockModelGenerators.TintState.NOT_TINTED);
        blockStateModelGenerator.createPlant(BFBlocks.HOARY_APPLE_SAPLING.get(), BFBlocks.POTTED_HOARY_APPLE_SAPLING.get(), BlockModelGenerators.TintState.NOT_TINTED);
        blockStateModelGenerator.createPlant(BFBlocks.GOLDEN_APPLE_SAPLING.get(), BFBlocks.POTTED_GOLDEN_APPLE_SAPLING.get(), BlockModelGenerators.TintState.NOT_TINTED);

        // Unique Flower Pots + Cross Models
        createUniqueCrossPot(blockStateModelGenerator, BFBlocks.WILD_WHEAT.get(), BFBlocks.POTTED_WILD_WHEAT.get(), true);
        createUniqueCrossPot(blockStateModelGenerator, BFBlocks.WILD_CARROTS.get(), BFBlocks.POTTED_WILD_CARROTS.get(), false);
        createUniqueCrossPot(blockStateModelGenerator, BFBlocks.WILD_POTATOES.get(), BFBlocks.POTTED_WILD_POTATOES.get(), false);
        createUniqueCrossPot(blockStateModelGenerator, BFBlocks.WILD_BEETROOTS.get(), BFBlocks.POTTED_WILD_BEETROOTS.get(), false);
        createUniqueCrossPot(blockStateModelGenerator, BFBlocks.WILD_LEEKS.get(), BFBlocks.POTTED_WILD_LEEKS.get(), false);
        createUniqueCrossPot(blockStateModelGenerator, BFBlocks.WILD_TURNIP.get(), BFBlocks.POTTED_WILD_TURNIP.get(), false);

        // Pickets
        for (Supplier<Block> block : BFBlocks.PICKETS.values()) {
            registerPicketsModels(blockStateModelGenerator, block.get());
        }
        registerPicketsModels(blockStateModelGenerator, BFBlocks.IRON_RAILING.get());

        // Trellises
        for (Map.Entry<String, Supplier<Block>> entry : BFBlocks.TRELLISES.entrySet()) {
            BFTemplateModels.registerTrellis(blockStateModelGenerator, entry.getValue().get());
        }

        // Jack o' Straws
        Block brownJOS = BFBlocks.JACK_O_STRAWS.get(DyeColor.BROWN).get();
        for (Supplier<Block> block : BFBlocks.JACK_O_STRAWS.values()) {
            if (brownJOS.equals(block.get())) registerUnlitableJackOStrawModels(blockStateModelGenerator, block.get());
            else registerJackOStrawModels(blockStateModelGenerator, block.get());
        }

        // Mulch
        blockStateModelGenerator.createTrivialBlock(BFBlocks.WALNUT_MULCH_BLOCK.get(), TextureMapping.cube(BFBlocks.WALNUT_MULCH.get()), ModelTemplates.CUBE_ALL);
        blockStateModelGenerator.createTrivialBlock(BFBlocks.PALM_MULCH_BLOCK.get(), TextureMapping.cube(BFBlocks.PALM_MULCH.get()), ModelTemplates.CUBE_ALL);

        // Misc Trivial Blocks
        blockStateModelGenerator.createTrivialCube(BFBlocks.PLANT_MEAL_BLOCK.get());
        blockStateModelGenerator.createTrivialCube(BFBlocks.FLOUR_BLOCK.get());
        blockStateModelGenerator.createTrivialCube(BFBlocks.TINGED_GLASS.get());

        // COMPAT
        registerJackOStrawModels(blockStateModelGenerator, DelicateDyesIntegration.JACK_O_STRAWS.get("coral").get());
        registerJackOStrawModels(blockStateModelGenerator, DelicateDyesIntegration.JACK_O_STRAWS.get("umber").get());
        registerJackOStrawModels(blockStateModelGenerator, DelicateDyesIntegration.JACK_O_STRAWS.get("canary").get());
        registerJackOStrawModels(blockStateModelGenerator, DelicateDyesIntegration.JACK_O_STRAWS.get("wasabi").get());
        registerJackOStrawModels(blockStateModelGenerator, DelicateDyesIntegration.JACK_O_STRAWS.get("sacramento").get());
        registerJackOStrawModels(blockStateModelGenerator, DelicateDyesIntegration.JACK_O_STRAWS.get("sky").get());
        registerJackOStrawModels(blockStateModelGenerator, DelicateDyesIntegration.JACK_O_STRAWS.get("blurple").get());
        registerJackOStrawModels(blockStateModelGenerator, DelicateDyesIntegration.JACK_O_STRAWS.get("lavender").get());
        registerJackOStrawModels(blockStateModelGenerator, DelicateDyesIntegration.JACK_O_STRAWS.get("sangria").get());
        registerJackOStrawModels(blockStateModelGenerator, DelicateDyesIntegration.JACK_O_STRAWS.get("rose").get());

        // UNUSED
        // registerPicketsModels(blockStateModelGenerator, NaturesSpiritBlocks.ASPEN_PICKETS);
        // registerPicketsModels(blockStateModelGenerator, NaturesSpiritBlocks.CEDAR_PICKETS);
        // registerPicketsModels(blockStateModelGenerator, NaturesSpiritBlocks.COCONUT_PICKETS);
        // registerPicketsModels(blockStateModelGenerator, NaturesSpiritBlocks.CYPRESS_PICKETS);
        // registerPicketsModels(blockStateModelGenerator, NaturesSpiritBlocks.FIR_PICKETS);
        // registerPicketsModels(blockStateModelGenerator, NaturesSpiritBlocks.GHAF_PICKETS);
        // registerPicketsModels(blockStateModelGenerator, NaturesSpiritBlocks.JOSHUA_PICKETS);
        // registerPicketsModels(blockStateModelGenerator, NaturesSpiritBlocks.LARCH_PICKETS);
        // registerPicketsModels(blockStateModelGenerator, NaturesSpiritBlocks.MAHOGANY_PICKETS);
        // registerPicketsModels(blockStateModelGenerator, NaturesSpiritBlocks.MAPLE_PICKETS);
        // registerPicketsModels(blockStateModelGenerator, NaturesSpiritBlocks.OLIVE_PICKETS);
        // registerPicketsModels(blockStateModelGenerator, NaturesSpiritBlocks.PALO_VERDE_PICKETS);
        // registerPicketsModels(blockStateModelGenerator, NaturesSpiritBlocks.REDWOOD_PICKETS);
        // registerPicketsModels(blockStateModelGenerator, NaturesSpiritBlocks.SAXAUL_PICKETS);
        // registerPicketsModels(blockStateModelGenerator, NaturesSpiritBlocks.SUGI_PICKETS);
        // registerPicketsModels(blockStateModelGenerator, NaturesSpiritBlocks.WILLOW_PICKETS);
        // registerPicketsModels(blockStateModelGenerator, NaturesSpiritBlocks.WISTERIA_PICKETS);
        // registerPicketsModels(blockStateModelGenerator, SpawnBlocks.ROTTEN_PICKETS);
        // registerPicketsModels(blockStateModelGenerator, ArtsAndCraftsBlocks.CORK_PICKETS);
        // registerPicketsModels(blockStateModelGenerator, DungeonsDelightBlocks.WORMWOOD_PICKETS);

        // for (TrellisVariant trellis : TrellisVariants.TrellisVariants) {
        //     if (Objects.equals(trellis.getId(), BountifulFares.MOD_ID)) {
        //         ModTemplateModels.registerTrellis(blockStateModelGenerator, TrellisUtil.getTrellisFromVariant(trellis));
        //         for (VineCrop crop : TrellisVariants.VineCrops) {
        //             ModTemplateModels.registerCropTrellis(blockStateModelGenerator,
        //                     TrellisUtil.getCropTrellisFromVariant(trellis, crop),
        //                     trellis.getTrellisName(),
        //                     crop.getName() + "_trellis_vines",
        //                     crop.getName() + "_trellis_foliage",
        //                     trellis.getId());
        //         }
        //         for (DecorativeVine vine : TrellisVariants.DecorativeVines) {
        //             if (vine != ModTrellises.TWISTING) {
        //                 ModTemplateModels.registerDecorTrellis(blockStateModelGenerator,
        //                         TrellisUtil.getDecorTrellisFromVariant(trellis, vine),
        //                         trellis.getTrellisName(),
        //                         vine.getName() + "_trellis_vines",
        //                         vine.getName() + "_trellis_foliage",
        //                         trellis.getId());
        //             } else {
        //                 ModTemplateModels.registerUpsideDownDecorTrellis(blockStateModelGenerator,
        //                         TrellisUtil.getDecorTrellisFromVariant(trellis, vine),
        //                         trellis.getTrellisName(),
        //                         vine.getName() + "_trellis_vines",
        //                         vine.getName() + "_trellis_foliage",
        //                         trellis.getId());
        //             }
        //         }
        //     }
        // }
        // TrellisUtil.registerTrellisModels(blockStateModelGenerator, BFTrellises.OAK);
        // TrellisUtil.registerTrellisModels(blockStateModelGenerator, BFTrellises.SPRUCE);
        // TrellisUtil.registerTrellisModels(blockStateModelGenerator, BFTrellises.BIRCH);
        // TrellisUtil.registerTrellisModels(blockStateModelGenerator, BFTrellises.JUNGLE);
        // TrellisUtil.registerTrellisModels(blockStateModelGenerator, BFTrellises.ACACIA);
        // TrellisUtil.registerTrellisModels(blockStateModelGenerator, BFTrellises.DARK_OAK);
        // TrellisUtil.registerTrellisModels(blockStateModelGenerator, BFTrellises.MANGROVE);
        // TrellisUtil.registerTrellisModels(blockStateModelGenerator, BFTrellises.CHERRY);
        // TrellisUtil.registerTrellisModels(blockStateModelGenerator, BFTrellises.BAMBOO);
        // TrellisUtil.registerTrellisModels(blockStateModelGenerator, BFTrellises.WALNUT);
        // TrellisUtil.registerTrellisModels(blockStateModelGenerator, BFTrellises.HOARY);
        // TrellisUtil.registerTrellisModels(blockStateModelGenerator, BFTrellises.CRIMSON);
        // TrellisUtil.registerTrellisModels(blockStateModelGenerator, BFTrellises.WARPED);

        // TrellisUtil.registerTrellisModels(blockStateModelGenerator, BFTrellises.BAOBAB);
        // TrellisUtil.registerTrellisModels(blockStateModelGenerator, BFTrellises.WW_CYPRESS);
        // TrellisUtil.registerTrellisModels(blockStateModelGenerator, BFTrellises.PALM);

        // TrellisUtil.registerTrellisModels(blockStateModelGenerator, ExcessiveBuildingBlocks.ANCIENT);
        // BlockModelGenerators.BlockFamilyProvider walnutMulchBrickPool = blockStateModelGenerator.family(ExcessiveBuildingBlocks.WALNUT_MULCH_BRICKS);
        // walnutMulchBrickPool.stairs(ExcessiveBuildingBlocks.WALNUT_MULCH_BRICK_STAIRS);
        // walnutMulchBrickPool.slab(ExcessiveBuildingBlocks.WALNUT_MULCH_BRICK_SLAB);
        // walnutMulchBrickPool.wall(ExcessiveBuildingBlocks.WALNUT_MULCH_BRICK_WALL);
        // blockStateModelGenerator.delegateItemModel(ExcessiveBuildingBlocks.WALNUT_MULCH_BRICKS, ResourceLocation.fromNamespaceAndPath(BountifulFares.EXCESSIVE_BUILDING_MOD_ID, "block/walnut_mulch_bricks"));
        // BlockModelGenerators.BlockFamilyProvider palmMulchBrickPool = blockStateModelGenerator.family(ExcessiveBuildingBlocks.PALM_MULCH_BRICKS);
        // palmMulchBrickPool.stairs(ExcessiveBuildingBlocks.PALM_MULCH_BRICK_STAIRS);
        // palmMulchBrickPool.slab(ExcessiveBuildingBlocks.PALM_MULCH_BRICK_SLAB);
        // palmMulchBrickPool.wall(ExcessiveBuildingBlocks.PALM_MULCH_BRICK_WALL);
        // blockStateModelGenerator.delegateItemModel(ExcessiveBuildingBlocks.PALM_MULCH_BRICKS, ResourceLocation.fromNamespaceAndPath(BountifulFares.EXCESSIVE_BUILDING_MOD_ID, "block/palm_mulch_bricks"));

        // TrellisUtil.registerTrellisModels(blockStateModelGenerator, MintBlocks.WINTERGREEN);
        //
        // TrellisUtil.registerTrellisModels(blockStateModelGenerator, SpawnBlocks.ROTTEN);

        // TrellisUtil.registerTrellisModels(blockStateModelGenerator, NaturesSpiritBlocks.ASPEN);
        // TrellisUtil.registerTrellisModels(blockStateModelGenerator, NaturesSpiritBlocks.CEDAR);
        // TrellisUtil.registerTrellisModels(blockStateModelGenerator, NaturesSpiritBlocks.COCONUT);
        // TrellisUtil.registerTrellisModels(blockStateModelGenerator, NaturesSpiritBlocks.CYPRESS);
        // TrellisUtil.registerTrellisModels(blockStateModelGenerator, NaturesSpiritBlocks.FIR);
        // TrellisUtil.registerTrellisModels(blockStateModelGenerator, NaturesSpiritBlocks.GHAF);
        // TrellisUtil.registerTrellisModels(blockStateModelGenerator, NaturesSpiritBlocks.JOSHUA);
        // TrellisUtil.registerTrellisModels(blockStateModelGenerator, NaturesSpiritBlocks.LARCH);
        // TrellisUtil.registerTrellisModels(blockStateModelGenerator, NaturesSpiritBlocks.MAHOGANY);
        // TrellisUtil.registerTrellisModels(blockStateModelGenerator, NaturesSpiritBlocks.MAPLE);
        // TrellisUtil.registerTrellisModels(blockStateModelGenerator, NaturesSpiritBlocks.OLIVE);
        // TrellisUtil.registerTrellisModels(blockStateModelGenerator, NaturesSpiritBlocks.PALO_VERDE);
        // TrellisUtil.registerTrellisModels(blockStateModelGenerator, NaturesSpiritBlocks.REDWOOD);
        // TrellisUtil.registerTrellisModels(blockStateModelGenerator, NaturesSpiritBlocks.SAXAUL);
        // TrellisUtil.registerTrellisModels(blockStateModelGenerator, NaturesSpiritBlocks.SUGI);
        // TrellisUtil.registerTrellisModels(blockStateModelGenerator, NaturesSpiritBlocks.WILLOW);
        // TrellisUtil.registerTrellisModels(blockStateModelGenerator, NaturesSpiritBlocks.WISTERIA);
        //
        // TrellisUtil.registerTrellisModels(blockStateModelGenerator, ArtsAndCraftsBlocks.CORK);
        //
        // TrellisUtil.registerTrellisModels(blockStateModelGenerator, DungeonsDelightBlocks.WORMWOOD);
    }

    @Override
    public void generateItemModels(ItemModelGenerators itemModelGenerator) {
        // Misc Materials
        itemModelGenerator.generateFlatItem(BFItems.PALM_FROND.get(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(BFItems.COCONUT_COIR.get(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(BFItems.CITRUS_ESSENCE.get(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(BFItems.DRIED_TEA_LEAVES.get(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(BFItems.FLOUR.get(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(BFItems.PLANT_MEAL.get(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(BFItems.CUP.get(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(BFItems.FELDSPAR.get(), ModelTemplates.FLAT_ITEM);          // Add the old texture back, Hecco. Trust.

        // Ceramics
        itemModelGenerator.generateFlatItem(BFItems.CERAMIC_CLAY.get(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(BFItems.CERAMIC_TILE.get(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(BFBlocks.CERAMIC_DISH.get().asItem(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(BFBlocks.CERAMIC_FLOWER_POT.get().asItem(), ModelTemplates.FLAT_ITEM);

        // Blocks w/ Unique Item Tex
        itemModelGenerator.generateFlatItem(BFBlocks.WILD_MAIZE.get().asItem(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(BFBlocks.FELDSPAR_LANTERN.get().asItem(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(BFBlocks.WALNUT_MULCH.get().asItem(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(BFBlocks.PALM_MULCH.get().asItem(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(BFBlocks.MISTLETOE_LANTERN.get().asItem(), ModelTemplates.FLAT_ITEM);

        // Using Block Tex
        generateFlatItemFromBlock(itemModelGenerator, BFBlocks.VIOLET_BELLFLOWER.get(), ModelTemplates.FLAT_ITEM);

        // Seeds
        itemModelGenerator.generateFlatItem(BFItems.GRASS_SEEDS.get(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(BFItems.LEEK_SEEDS.get(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(BFItems.TURNIP_SEEDS.get(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(BFItems.MAIZE_SEEDS.get(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(BFItems.SWEET_BERRY_PIPS.get(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(BFItems.HOARY_SEEDS.get(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(BFItems.TEA_BERRIES.get(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(BFItems.SPONGEKIN_SEEDS.get(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(BFItems.LAPISBERRY_SEEDS.get(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(BFItems.SCORCHKIN_SEEDS.get(), ModelTemplates.FLAT_ITEM);   // Scorchkin? What's that? Never heard of it.

        // Hoary Woodset
        itemModelGenerator.generateFlatItem(BFBlocks.HOARY_SIGN.get().asItem(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(BFItems.HOARY_CHEST_BOAT.get(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(BFItems.HOARY_BOAT.get(), ModelTemplates.FLAT_ITEM);

        // Walnut Woodset
        itemModelGenerator.generateFlatItem(BFBlocks.WALNUT_SIGN.get().asItem(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(BFItems.WALNUT_BOAT.get(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(BFItems.WALNUT_CHEST_BOAT.get(), ModelTemplates.FLAT_ITEM);

        // Wilds
        itemModelGenerator.generateFlatItem(BFBlocks.WILD_PASSION_FRUIT_VINE.get().asItem(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(BFBlocks.WILD_ELDERBERRY_VINE.get().asItem(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(BFBlocks.MISTLETOE.get().asItem(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(BFBlocks.CHAMOMILE_FLOWERS.get().asItem(), ModelTemplates.FLAT_ITEM);

        // Food Materials
        itemModelGenerator.generateFlatItem(BFItems.ELDERBERRIES.get(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(BFItems.LAPISBERRIES.get(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(BFItems.HOARY_APPLE.get(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(BFItems.ORANGE.get(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(BFItems.LEMON.get(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(BFItems.PLUM.get(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(BFItems.PASSION_FRUIT.get(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(BFItems.COCONUT.get(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(BFItems.COCONUT_HALF.get(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(BFItems.TURNIP.get(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(BFItems.LEEK.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModelGenerator.generateFlatItem(BFItems.WALNUT.get(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(BFItems.MAIZE.get(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(BFItems.TEA_LEAVES.get(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(BFItems.SPONGEKIN_SLICE.get(), ModelTemplates.FLAT_ITEM);

        // Stews
        itemModelGenerator.generateFlatItem(BFItems.FISH_STEW.get(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(BFItems.APPLE_STEW.get(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(BFItems.STONE_STEW.get(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(BFItems.LEEK_STEW.get(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(BFItems.BOUNTIFUL_STEW.get(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(BFItems.COCONUT_STEW.get(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(BFItems.DIRT_STEW.get(), ModelTemplates.FLAT_ITEM);

        // Medleys
        itemModelGenerator.generateFlatItem(BFItems.TROPICAL_MEDLEY.get(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(BFItems.BOREAL_MEDLEY.get(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(BFItems.MIRE_MEDLEY.get(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(BFItems.FOREST_MEDLEY.get(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(BFItems.ARID_MEDLEY.get(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(BFItems.MEADOW_MEDLEY.get(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(BFItems.COASTAL_MEDLEY.get(), ModelTemplates.FLAT_ITEM);

        // Cakes, Pies, Tarts
        itemModelGenerator.generateFlatItem(BFBlocks.COCOA_CAKE.get().asItem(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(BFBlocks.COCONUT_CAKE.get().asItem(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(BFBlocks.SPONGE_CAKE.get().asItem(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(BFBlocks.APPLE_PIE.get().asItem(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(BFBlocks.HOARY_PIE.get().asItem(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(BFBlocks.LEMON_PIE.get().asItem(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(BFBlocks.MELON_PIE.get().asItem(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(BFBlocks.ORANGE_PIE.get().asItem(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(BFBlocks.PLUM_PIE.get().asItem(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(BFBlocks.MINCE_PIE.get().asItem(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(BFBlocks.ELDERBERRY_TART.get().asItem(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(BFBlocks.GLOW_BERRY_TART.get().asItem(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(BFBlocks.SWEET_BERRY_TART.get().asItem(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(BFBlocks.LAPISBERRY_TART.get().asItem(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(BFBlocks.PASSION_FRUIT_TART.get().asItem(), ModelTemplates.FLAT_ITEM);

        // Misc Foodstuffs
        itemModelGenerator.generateFlatItem(BFItems.BERRY_STUFFED_POTATO.get(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(BFItems.MAIZE_STUFFED_POTATO.get(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(BFItems.MUSHROOM_STUFFED_POTATO.get(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(BFItems.STUFFED_HOARY_APPLE.get(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(BFItems.COOKED_TURNIP.get(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(BFItems.PICKLED_SPONGEKIN.get(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(BFItems.POPPED_MAIZE.get(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(BFItems.COOKED_EGG.get(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(BFItems.PICKLED_BEETROOT.get(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(BFItems.FOUL_FLESH.get(), ModelTemplates.FLAT_ITEM);

        // Misc Meals
        itemModelGenerator.generateFlatItem(BFItems.CRUSTED_BEEF.get(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(BFItems.LEMON_CHICKEN_ROAST.get(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(BFItems.SEA_SALAD.get(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(BFItems.CRIMSON_CHOW.get(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(BFItems.WARPED_CHOW.get(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(BFItems.COCONUT_CRUSTED_COD.get(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(BFItems.PASSION_GLAZED_SALMON.get(), ModelTemplates.FLAT_ITEM);

        // Misc Baked Goods
        itemModelGenerator.generateFlatItem(BFBlocks.ARTISAN_BREAD.get().asItem(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(BFBlocks.ARTISAN_COOKIE.get().asItem(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(BFItems.MAIZE_BREAD.get(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(BFItems.WALNUT_COOKIE.get(), ModelTemplates.FLAT_ITEM);

        // Booze + Bottled Drinks
        itemModelGenerator.generateFlatItem(BFItems.ELDERBERRY_WINE_BOTTLE.get(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(BFItems.LAPISBERRY_WINE_BOTTLE.get(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(BFItems.MEAD_BOTTLE.get(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(BFItems.COCONUT_MILK_BOTTLE.get(), ModelTemplates.FLAT_ITEM);

        // Candies
        itemModelGenerator.generateFlatItem(BFItems.CANDIED_APPLE.get(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(BFItems.CANDIED_PLUM.get(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(BFItems.CANDIED_LEMON.get(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(BFItems.CANDIED_ORANGE.get(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(BFItems.CANDY.get(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(BFItems.BITTER_CANDY.get(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(BFItems.STRANGE_CANDY.get(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(BFItems.SOUR_CANDY.get(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(BFItems.PIQUANT_CANDY.get(), ModelTemplates.FLAT_ITEM);

        // Ciders & Compotes
        itemModelGenerator.generateFlatItem(BFItems.APPLE_CIDER_CUP.get(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(BFItems.APPLE_COMPOTE_CUP.get(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(BFItems.HOARY_CIDER_CUP.get(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(BFItems.HOARY_COMPOTE_CUP.get(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(BFItems.PLUM_CIDER_CUP.get(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(BFItems.PLUM_COMPOTE_CUP.get(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(BFItems.ORANGE_COMPOTE_CUP.get(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(BFItems.LEMON_COMPOTE_CUP.get(), ModelTemplates.FLAT_ITEM);

        // Candles
        itemModelGenerator.generateFlatItem(BFBlocks.BELLFLOWER_CANDLE.get().asItem(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(BFBlocks.BLACK_TEA_CANDLE.get().asItem(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(BFBlocks.CHAMOMILE_CANDLE.get().asItem(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(BFBlocks.GREEN_TEA_CANDLE.get().asItem(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(BFBlocks.COCONUT_CANDLE.get().asItem(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(BFBlocks.TORCHFLOWER_CANDLE.get().asItem(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(BFBlocks.MISTLETOE_CANDLE.get().asItem(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(BFBlocks.HONEYSUCKLE_CANDLE.get().asItem(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(BFBlocks.WALNUT_CANDLE.get().asItem(), ModelTemplates.FLAT_ITEM);

        // Teas
        itemModelGenerator.generateFlatItem(BFItems.WATER_CUP.get(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(BFItems.BELLFLOWER_TEA_CUP.get(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(BFItems.BLACK_TEA_CUP.get(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(BFItems.CHAMOMILE_TEA_CUP.get(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(BFItems.GREEN_TEA_CUP.get(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(BFItems.TORCHFLOWER_TEA_CUP.get(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(BFItems.HONEYSUCKLE_TEA_CUP.get(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(BFItems.MISTLETOE_TEA_CUP.get(), ModelTemplates.FLAT_ITEM);

        // Misc Items
        itemModelGenerator.generateFlatItem(BFItems.MUSIC_DISC_CHATEAU.get(), ModelTemplates.FLAT_ITEM);

        // Tiffins
        for (Supplier<Item> item : BFItems.TIFFINS.values()) {
            itemModelGenerator.generateFlatItem(item.get(), ModelTemplates.FLAT_ITEM);
        }
        for (DyeColor color : DyeColor.values()) {
            itemModelGenerator.generateFlatItem(BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath(BountifulFares.MOD_ID, color.getName() + "_shulker_tiffin_back")), ModelTemplates.FLAT_ITEM);
            itemModelGenerator.generateFlatItem(BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath(BountifulFares.MOD_ID, color.getName() + "_shulker_tiffin_front")), ModelTemplates.FLAT_ITEM);
        }
        for (String stringer : DelicateDyesIntegration.TIFFINS.keySet()) {
            itemModelGenerator.generateFlatItem(DelicateDyesIntegration.TIFFINS.get(stringer).get(), ModelTemplates.FLAT_ITEM);
            itemModelGenerator.generateFlatItem(BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath(BountifulFares.DELICATE_DYES_MOD_ID, stringer + "_shulker_tiffin_back")), ModelTemplates.FLAT_ITEM);
            itemModelGenerator.generateFlatItem(BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath(BountifulFares.DELICATE_DYES_MOD_ID, stringer + "_shulker_tiffin_front")), ModelTemplates.FLAT_ITEM);
        }

        // Compat
        itemModelGenerator.generateFlatItem(NoMansLandIntegration.CANDIED_PEAR.get(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(NoMansLandIntegration.MAPLE_MEAD_BOTTLE.get(), ModelTemplates.FLAT_ITEM);

        //UNUSED
        // itemModelGenerator.generateFlatItem(BFItems.CUSTARD.get(), ModelTemplates.FLAT_ITEM);
        // itemModelGenerator.generateFlatItem(BFItems.PIQUANT_CUSTARD.get(), ModelTemplates.FLAT_ITEM);
        // itemModelGenerator.generateFlatItem(BFItems.PASSION_CUSTARD.get(), ModelTemplates.FLAT_ITEM);
        // itemModelGenerator.generateFlatItem(BFItems.COCOA_CUSTARD.get(), ModelTemplates.FLAT_ITEM);
        // itemModelGenerator.generateFlatItem(BFItems.ANCIENT_CUSTARD.get(), ModelTemplates.FLAT_ITEM);
    }

    private static void generateFlatItemFromBlock(ItemModelGenerators generator, Block block, ModelTemplate template) {
        template.create(ModelLocationUtils.getModelLocation(block.asItem()), TextureMapping.layer0(TextureMapping.getBlockTexture(block)), generator.output);
    }

    private static void createUniqueCrossPot(BlockModelGenerators blockStateModelGenerator, Block plantBlock, Block pottedPlantBlock, boolean itemUsesBlockTex) {
        TextureMapping textureMapping = TextureMapping.plant(TextureMapping.getBlockTexture(plantBlock, "_potted"));
        ResourceLocation resourceLocation = BlockModelGenerators.TintState.NOT_TINTED.getCrossPot().create(pottedPlantBlock, textureMapping, blockStateModelGenerator.modelOutput);
        blockStateModelGenerator.blockStateOutput.accept(BlockModelGenerators.createSimpleBlock(pottedPlantBlock, resourceLocation));

        // Generates the item based on whether or not it uses a block tex
        Item item1 = plantBlock.asItem();
        ModelTemplates.FLAT_ITEM.create(ModelLocationUtils.getModelLocation(item1), (itemUsesBlockTex) ? TextureMapping.layer0(plantBlock) : TextureMapping.layer0(item1), blockStateModelGenerator.modelOutput);
    }
}
