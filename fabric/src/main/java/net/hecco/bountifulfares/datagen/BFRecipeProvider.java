package net.hecco.bountifulfares.datagen;

import com.google.common.collect.ImmutableList;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.hecco.bountifulfares.BountifulFares;
import net.hecco.bountifulfares.BountifulFaresUtil;
import net.hecco.bountifulfares.definition.recipe.datagen.FermentingRecipeBuilder;
import net.hecco.bountifulfares.definition.recipe.datagen.GristmillBookCategory;
import net.hecco.bountifulfares.definition.recipe.datagen.MillingRecipeBuilder;
import net.hecco.bountifulfares.registry.content.BFBlocks;
import net.hecco.bountifulfares.registry.content.BFItems;
import net.hecco.bountifulfares.registry.tags.BFItemTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.BlockFamily;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.ShapedRecipeBuilder;
import net.minecraft.data.recipes.ShapelessRecipeBuilder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.flag.FeatureFlagSet;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.CampfireCookingRecipe;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.SmokingRecipe;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;

import java.util.List;
import java.util.concurrent.CompletableFuture;

import static net.minecraft.data.BlockFamilies.familyBuilder;
import static net.minecraft.data.recipes.RecipeBuilder.getDefaultRecipeId;

public class BFRecipeProvider extends FabricRecipeProvider {

    public BFRecipeProvider(FabricDataOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    public void buildRecipes(RecipeOutput exporter) {
        crafting(exporter);
        craftingShapeless(exporter);
        smelting(exporter);
        foodCooking(exporter);
        fermenting(exporter);
        gristmill(exporter);
        stonecutting(exporter);
        ceramicCrafting(exporter);
    }

    ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////

    private void crafting(RecipeOutput exporter) {
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, BFBlocks.GRISTMILL.get())
                .pattern("IP")
                .pattern("BB")
                .define('I', Items.IRON_INGOT)
                .define('P', ItemTags.PLANKS)
                .define('B', Items.BRICK)
                .unlockedBy("has_plank", has(ItemTags.PLANKS))
                .unlockedBy(getHasName(Items.BRICK), has(Items.BRICK))
                .save(exporter);

        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, BFItems.SUN_HAT.get())
                .pattern("###")
                .pattern("# #")
                .define('#', Items.WHEAT)
                .unlockedBy(getHasName(Items.WHEAT), has(Items.WHEAT))
                .save(exporter);

        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, BFItems.ARTISAN_BRUSH.get())
                .pattern("FFF")
                .pattern(" G ")
                .pattern(" S ")
                .define('F', Items.STRING)
                .define('G', Items.GOLD_INGOT)
                .define('S', Items.STICK)
                .unlockedBy(getHasName(BFBlocks.CERAMIC_TILES.get()), has(BFItemTags.DYEABLE_CERAMIC_BLOCKS))
                .unlockedBy(getHasName(Items.GOLD_INGOT), has(Items.GOLD_INGOT))
                .unlockedBy(getHasName(Items.STRING), has(Items.STRING))
                .save(exporter);

        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, Items.DIORITE)
                .pattern("CF")
                .pattern("FC")
                .define('C', Items.COBBLESTONE)
                .define('F', BFItems.FELDSPAR.get())
                .unlockedBy(getHasName(BFItems.FELDSPAR.get()), has(BFItems.FELDSPAR.get()))
                .save(exporter);

        ShapedRecipeBuilder.shaped(RecipeCategory.DECORATIONS, BFBlocks.FELDSPAR_LANTERN.get())
                .pattern("III")
                .pattern("FTF")
                .pattern("III")
                .define('I', Items.IRON_NUGGET)
                .define('F', BFItems.FELDSPAR.get())
                .define('T', Items.TORCH)
                .unlockedBy(getHasName(Items.IRON_INGOT), has(Items.IRON_INGOT))
                .unlockedBy(getHasName(Items.IRON_NUGGET), has(Items.IRON_NUGGET))
                .unlockedBy(getHasName(BFItems.FELDSPAR.get()), has(BFItems.FELDSPAR.get()))
                .save(exporter);

        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, BFBlocks.TINGED_GLASS.get())
                .pattern(" F ")
                .pattern("FGF")
                .pattern(" F ")
                .define('F', BFItems.FELDSPAR.get())
                .define('G', Items.GLASS)
                .unlockedBy(getHasName(BFItems.FELDSPAR.get()), has(BFItems.FELDSPAR.get()))
                .save(exporter);

        ShapedRecipeBuilder.shaped(RecipeCategory.DECORATIONS, BFBlocks.MISTLETOE_LANTERN.get())
                .pattern(" S ")
                .pattern("MTM")
                .pattern(" M ")
                .define('M', BFBlocks.MISTLETOE.get())
                .define('S', Items.STRING)
                .define('T', Items.TORCH)
                .unlockedBy(getHasName(BFBlocks.MISTLETOE.get()), has(BFBlocks.MISTLETOE.get()))
                .unlockedBy(getHasName(Items.TORCH), has(Items.TORCH))
                .save(exporter);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, BFItems.CERAMIC_CLAY.get(), 4)
                .requires(Items.CLAY_BALL, 3)
                .requires(BFItems.FELDSPAR.get())
                .unlockedBy(getHasName(Items.CLAY_BALL), has(Items.CLAY_BALL))
                .unlockedBy(getHasName(BFItems.FELDSPAR.get()), has(BFItems.FELDSPAR.get()))
                .group("ceramic_clay")
                .save(exporter);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.REDSTONE, BFBlocks.CERAMIC_BUTTON.get())
                .requires(BFItems.CERAMIC_TILE.get(), 1)
                .unlockedBy(getHasName(BFItems.CERAMIC_TILE.get()), has(BFItems.CERAMIC_TILE.get()))
                .save(exporter);

        ShapedRecipeBuilder.shaped(RecipeCategory.REDSTONE, BFBlocks.CERAMIC_PRESSURE_PLATE.get())
                .pattern("##")
                .define('#', BFItems.CERAMIC_TILE.get())
                .unlockedBy(getHasName(BFItems.CERAMIC_TILE.get()), has(BFItems.CERAMIC_TILE.get()))
                .save(exporter);

        ShapedRecipeBuilder.shaped(RecipeCategory.DECORATIONS, BFBlocks.CERAMIC_DISH.get())
                .pattern("###")
                .define('#', BFItems.CERAMIC_TILE.get())
                .unlockedBy(getHasName(BFItems.CERAMIC_TILE.get()), has(BFItems.CERAMIC_TILE.get()))
                .save(exporter);

        ShapedRecipeBuilder.shaped(RecipeCategory.DECORATIONS, BFBlocks.CERAMIC_FLOWER_POT.get())
                .pattern("# #")
                .pattern(" # ")
                .define('#', BFItems.CERAMIC_TILE.get())
                .unlockedBy(getHasName(BFItems.CERAMIC_TILE.get()), has(BFItems.CERAMIC_TILE.get()))
                .save(exporter);

        ShapedRecipeBuilder.shaped(RecipeCategory.REDSTONE, BFBlocks.CERAMIC_LEVER.get())
                .pattern(" S ")
                .pattern("###")
                .define('S', Items.STICK)
                .define('#', BFItems.CERAMIC_TILE.get())
                .unlockedBy(getHasName(BFItems.CERAMIC_TILE.get()), has(BFItems.CERAMIC_TILE.get()))
                .save(exporter);

        ShapedRecipeBuilder.shaped(RecipeCategory.FOOD, BFItems.CUP.get(), 3)
                .pattern("# #")
                .pattern(" # ")
                .define('#', BFItems.CERAMIC_CLAY.get())
                .unlockedBy(getHasName(BFItems.CERAMIC_CLAY.get()), has(BFItems.CERAMIC_CLAY.get()))
                .save(exporter);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, BFBlocks.FERMENTATION_VESSEL.get())
                .pattern(" # ")
                .pattern("# #")
                .pattern("###")
                .define('#', BFItems.CERAMIC_CLAY.get())
                .unlockedBy(getHasName(BFItems.CERAMIC_CLAY.get()), has(BFItems.CERAMIC_CLAY.get()))
                .save(exporter);

        // Trellis
        for (String wood : BountifulFaresUtil.WOOD_TYPES) {
            List<Block> WOOD_PLANKS = List.of(Blocks.OAK_PLANKS, Blocks.SPRUCE_PLANKS, Blocks.BIRCH_PLANKS, Blocks.JUNGLE_PLANKS, Blocks.ACACIA_PLANKS, Blocks.DARK_OAK_PLANKS, Blocks.MANGROVE_PLANKS, Blocks.CHERRY_PLANKS, Blocks.BAMBOO_PLANKS, BFBlocks.WALNUT_PLANKS.get(), BFBlocks.HOARY_PLANKS.get(), Blocks.CRIMSON_PLANKS, Blocks.WARPED_PLANKS);
            ShapedRecipeBuilder.shaped(RecipeCategory.DECORATIONS, BFBlocks.TRELLISES.get(wood).get())
                    .pattern("# #")
                    .pattern(" P ")
                    .pattern("# #")
                    .define('#', Items.STICK)
                    .define('P', WOOD_PLANKS.get(BountifulFaresUtil.WOOD_TYPES.indexOf(wood)))
                    .unlockedBy(getHasName(Items.STICK), has(Items.STICK))
                    .unlockedBy(getHasName(WOOD_PLANKS.get(BountifulFaresUtil.WOOD_TYPES.indexOf(wood))), has(WOOD_PLANKS.get(BountifulFaresUtil.WOOD_TYPES.indexOf(wood))))
                    .group("trellis")
                    .save(exporter);
        }

        // Hoary
        BlockFamily hoaryFamily = familyBuilder(BFBlocks.HOARY_PLANKS.get())
                .button(BFBlocks.HOARY_BUTTON.get())
                .fence(BFBlocks.HOARY_FENCE.get())
                .fenceGate(BFBlocks.HOARY_FENCE_GATE.get())
                .pressurePlate(BFBlocks.HOARY_PRESSURE_PLATE.get())
                .sign(BFBlocks.HOARY_SIGN.get(), BFBlocks.HOARY_WALL_SIGN.get())
                .slab(BFBlocks.HOARY_SLAB.get())
                .stairs(BFBlocks.HOARY_STAIRS.get())
                .door(BFBlocks.HOARY_DOOR.get())
                .trapdoor(BFBlocks.HOARY_TRAPDOOR.get())
                .recipeGroupPrefix("wooden")
                .recipeUnlockedBy("has_planks")
                .getFamily();
        generateRecipes(exporter, hoaryFamily, FeatureFlagSet.of(FeatureFlags.VANILLA));
        planksFromLogs(exporter, BFBlocks.HOARY_PLANKS.get(), BFItemTags.HOARY_LOGS, 4);
        hangingSign(exporter, BFItems.HOARY_HANGING_SIGN.get(), BFBlocks.STRIPPED_HOARY_LOG.get());

        // Walnut
        BlockFamily walnutFamily = familyBuilder(BFBlocks.WALNUT_PLANKS.get())
                .button(BFBlocks.WALNUT_BUTTON.get())
                .fence(BFBlocks.WALNUT_FENCE.get())
                .fenceGate(BFBlocks.WALNUT_FENCE_GATE.get())
                .pressurePlate(BFBlocks.WALNUT_PRESSURE_PLATE.get())
                .sign(BFBlocks.WALNUT_SIGN.get(), BFBlocks.WALNUT_WALL_SIGN.get())
                .slab(BFBlocks.WALNUT_SLAB.get())
                .stairs(BFBlocks.WALNUT_STAIRS.get())
                .door(BFBlocks.WALNUT_DOOR.get())
                .trapdoor(BFBlocks.WALNUT_TRAPDOOR.get())
                .recipeGroupPrefix("wooden")
                .recipeUnlockedBy("has_planks")
                .getFamily();
        generateRecipes(exporter, walnutFamily, FeatureFlagSet.of(FeatureFlags.VANILLA));
        planksFromLogs(exporter, BFBlocks.WALNUT_PLANKS.get(), BFItemTags.WALNUT_LOGS, 4);
        hangingSign(exporter, BFItems.WALNUT_HANGING_SIGN.get(), BFBlocks.STRIPPED_WALNUT_LOG.get());

        // Ceramics
        BlockFamily ceramicFamily = familyBuilder(BFBlocks.CERAMIC_TILES.get())
                .slab(BFBlocks.CERAMIC_TILE_SLAB.get())
                .stairs(BFBlocks.CERAMIC_TILE_STAIRS.get())
                .recipeGroupPrefix("ceramic_tiles")
                .recipeUnlockedBy("has_ceramic_tiles")
                .getFamily();
        generateRecipes(exporter, ceramicFamily, FeatureFlagSet.of(FeatureFlags.VANILLA));

        // Ceramic Mosaics
        BlockFamily ceramicMosaicFamily = familyBuilder(BFBlocks.CERAMIC_MOSAIC.get())
                .slab(BFBlocks.CERAMIC_MOSAIC_SLAB.get())
                .stairs(BFBlocks.CERAMIC_MOSAIC_STAIRS.get())
                /*.wall(BFBlocks.CERAMIC_MOSAIC_WALL)*/
                .recipeGroupPrefix("ceramic_mosaic")
                .recipeUnlockedBy("has_ceramic_mosaic")
                .getFamily();
        generateRecipes(exporter, ceramicMosaicFamily, FeatureFlagSet.of(FeatureFlags.VANILLA));

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, BFBlocks.CERAMIC_DOOR.get())
                .pattern("##")
                .pattern("##")
                .pattern("##")
                .define('#', BFItems.CERAMIC_TILE.get())
                .unlockedBy(getHasName(BFItems.CERAMIC_TILE.get()), has(BFItems.CERAMIC_TILE.get()))
                .save(exporter);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, BFBlocks.CERAMIC_TRAPDOOR.get())
                .pattern("###")
                .pattern("###")
                .define('#', BFItems.CERAMIC_TILE.get())
                .unlockedBy(getHasName(BFItems.CERAMIC_TILE.get()), has(BFItems.CERAMIC_TILE.get()))
                .save(exporter);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, BFBlocks.CERAMIC_CHEST.get())
                .pattern("###")
                .pattern("# #")
                .pattern("###")
                .define('#', BFItems.CERAMIC_TILE.get())
                .unlockedBy(getHasName(BFItems.CERAMIC_TILE.get()), has(BFItems.CERAMIC_TILE.get()))
                .save(exporter);

        ShapedRecipeBuilder.shaped(RecipeCategory.FOOD, BFBlocks.COCOA_CAKE.get())
                .pattern("MMM")
                .pattern("CEC")
                .pattern("FFF")
                .define('M', BFItemTags.C_MILKS)
                .define('E', Items.EGG)
                .define('F', BFItemTags.C_FLOUR)
                .define('C', Items.COCOA_BEANS)
                .unlockedBy(getHasName(Items.EGG), has(Items.EGG))
                .unlockedBy(getHasName(BFItems.FLOUR.get()), has(BFItemTags.C_FLOUR))
                .unlockedBy(getHasName(Items.COCOA_BEANS), has(Items.COCOA_BEANS))
                .save(exporter);

        ShapedRecipeBuilder.shaped(RecipeCategory.FOOD, BFBlocks.COCONUT_CAKE.get())
                .pattern("CCC")
                .pattern("SES")
                .pattern("FFF")
                .define('C', BFItemTags.C_COCONUT_HALVES)
                .define('E', Items.EGG)
                .define('F', BFItemTags.C_FLOUR)
                .define('S', Items.SUGAR)
                .unlockedBy(getHasName(Items.EGG), has(Items.EGG))
                .unlockedBy(getHasName(BFItems.FLOUR.get()), has(BFItemTags.C_FLOUR))
                .unlockedBy(getHasName(BFItems.COCONUT_HALF.get()), has(BFItemTags.C_COCONUT_HALVES))
                .save(exporter);

        ShapedRecipeBuilder.shaped(RecipeCategory.FOOD, BFBlocks.SPONGE_CAKE.get())
                .pattern("PPP")
                .pattern("SES")
                .pattern("###")
                .define('P', Items.WATER_BUCKET)
                .define('E', Items.EGG)
                .define('#', BFBlocks.SPONGEKIN.get())
                .define('S', Items.SUGAR)
                .unlockedBy(getHasName(Items.EGG), has(Items.EGG))
                .unlockedBy(getHasName(Items.SPONGE), has(Items.SPONGE))
                .unlockedBy(getHasName(BFBlocks.SPONGEKIN.get()), has(BFBlocks.SPONGEKIN.get()))
                .save(exporter);

        ShapedRecipeBuilder.shaped(RecipeCategory.FOOD, BFItems.MAIZE_BREAD.get())
                .pattern("###")
                .define('#', BFItemTags.C_CORN)
                .unlockedBy(getHasName(BFItems.MAIZE.get()), has(BFItemTags.C_CORN))
                .save(exporter);

        ShapedRecipeBuilder.shaped(RecipeCategory.FOOD, BFItems.WALNUT_COOKIE.get(), 4)
                .pattern("#W#")
                .define('#', BFItemTags.C_FLOUR)
                .define('W', BFItemTags.C_WALNUTS)
                .unlockedBy(getHasName(BFItems.FLOUR.get()), has(BFItemTags.C_FLOUR))
                .unlockedBy(getHasName(BFItems.WALNUT.get()), has(BFItemTags.C_WALNUTS))
                .save(exporter);

        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, BFBlocks.CERAMIC_TILE_PILLAR.get(), 2)
                .pattern("#")
                .pattern("#")
                .define('#', BFBlocks.CERAMIC_TILES.get())
                .unlockedBy(getHasName(BFBlocks.CERAMIC_TILES.get()), has(BFBlocks.CERAMIC_TILES.get()))
                .save(exporter);
        twoByTwoPacker(exporter, RecipeCategory.BUILDING_BLOCKS, BFBlocks.CERAMIC_MOSAIC.get(), BFBlocks.CERAMIC_TILES.get());

        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, BFItems.TIFFINS.get(null).get())
                .pattern("S")
                .pattern("B")
                .pattern("S")
                .define('S', Items.SHULKER_SHELL)
                .define('B', Items.BOWL)
                .unlockedBy(getHasName(Items.SHULKER_SHELL), has(Items.SHULKER_SHELL))
                .save(exporter);

        nineBlockStorageRecipesRecipesWithCustomUnpacking(exporter, RecipeCategory.MISC, BFItems.PLANT_MEAL.get(), RecipeCategory.BUILDING_BLOCKS, BFBlocks.PLANT_MEAL_BLOCK.get(), "plant_meal_from_block", "plant_meal");

        ShapelessRecipeBuilder.shapeless(RecipeCategory.DECORATIONS, Items.BROWN_DYE)
                .group("brown_dye")
                .requires(BFBlocks.WALNUT_MULCH.get())
                .unlockedBy("has_mulch", has(BFBlocks.WALNUT_MULCH.get()))
                .save(exporter);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.DECORATIONS, BFBlocks.WALNUT_MULCH.get(), 4)
                .group("walnut_mulch")
                .requires(BFBlocks.WALNUT_MULCH_BLOCK.get())
                .unlockedBy("has_mulch", has(BFBlocks.WALNUT_MULCH_BLOCK.get()))
                .save(exporter);
        twoByTwoPacker(exporter, RecipeCategory.BUILDING_BLOCKS, BFBlocks.WALNUT_MULCH_BLOCK.get(), BFBlocks.WALNUT_MULCH.get());

        ShapelessRecipeBuilder.shapeless(RecipeCategory.DECORATIONS, BFBlocks.PALM_MULCH.get(), 4)
                .group("palm_mulch")
                .requires(BFBlocks.PALM_MULCH_BLOCK.get())
                .unlockedBy("has_mulch", has(BFBlocks.PALM_MULCH_BLOCK.get()))
                .save(exporter);
        twoByTwoPacker(exporter, RecipeCategory.BUILDING_BLOCKS, BFBlocks.PALM_MULCH_BLOCK.get(), BFBlocks.PALM_MULCH.get());

        oneToOneConversionRecipe(exporter, BFItems.COCONUT_HALF.get(), BFItems.COCONUT.get(), "coconut_half", 2);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, Items.PAPER, 2)
                .pattern("##")
                .define('#', BFItems.PALM_FROND.get())
                .unlockedBy(getHasName(BFItems.PALM_FROND.get()), has(BFItems.PALM_FROND.get()))
                .save(exporter);

        twoByTwoPacker(exporter, RecipeCategory.BUILDING_BLOCKS, BFBlocks.PACKED_COCONUT_COIR.get(), BFItems.COCONUT_COIR.get());
        polished(exporter, RecipeCategory.BUILDING_BLOCKS, BFBlocks.COIR_BRICKS.get(), BFBlocks.PACKED_COCONUT_COIR.get());
        BlockFamily coirBricksFamily = familyBuilder(BFBlocks.COIR_BRICKS.get())
                .stairs(BFBlocks.COIR_BRICK_STAIRS.get())
                .slab(BFBlocks.COIR_BRICK_SLAB.get())
                .wall(BFBlocks.COIR_BRICK_WALL.get())
                .recipeUnlockedBy("has_coir_bricks")
                .getFamily();
        generateRecipes(exporter, coirBricksFamily, FeatureFlagSet.of(FeatureFlags.VANILLA));
        carpet(exporter, BFBlocks.COIR_CARPET.get(), BFBlocks.PACKED_COCONUT_COIR.get());

        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, BFBlocks.COIR_BED.get())
                .pattern("###")
                .pattern("PPP")
                .define('#', BFItems.COCONUT_COIR.get())
                .define('P', ItemTags.PLANKS)
                .unlockedBy(getHasName(BFItems.COCONUT_COIR.get()), has(BFItems.COCONUT_COIR.get()))
                .save(exporter);

        ShapedRecipeBuilder.shaped(RecipeCategory.DECORATIONS, BFBlocks.COCONUT_CANDLE.get(), 1)
                .define('S', Items.STRING)
                .define('H', Items.HONEYCOMB)
                .define('#', BFItemTags.C_COCONUT_HALVES)
                .pattern("S")
                .pattern("H")
                .pattern("#")
                .unlockedBy(getHasName(Items.HONEYCOMB), has(Items.HONEYCOMB))
                .unlockedBy("has_coconut", has(BFItemTags.C_COCONUT_HALVES))
                .save(exporter);

        nineBlockStorageRecipes(exporter, RecipeCategory.FOOD, Items.GOLDEN_APPLE, RecipeCategory.FOOD, BFBlocks.GOLDEN_APPLE_BLOCK.get());
        nineBlockStorageRecipes(exporter, RecipeCategory.FOOD, Items.APPLE, RecipeCategory.FOOD, BFBlocks.APPLE_BLOCK.get());
        nineBlockStorageRecipes(exporter, RecipeCategory.FOOD, BFItems.ORANGE.get(), RecipeCategory.FOOD, BFBlocks.ORANGE_BLOCK.get());
        nineBlockStorageRecipes(exporter, RecipeCategory.FOOD, BFItems.LEMON.get(), RecipeCategory.FOOD, BFBlocks.LEMON_BLOCK.get());
        nineBlockStorageRecipes(exporter, RecipeCategory.FOOD, BFItems.PLUM.get(), RecipeCategory.FOOD, BFBlocks.PLUM_BLOCK.get());
        nineBlockStorageRecipes(exporter, RecipeCategory.FOOD, BFItems.HOARY_APPLE.get(), RecipeCategory.FOOD, BFBlocks.HOARY_APPLE_BLOCK.get());

        ShapedRecipeBuilder.shaped(RecipeCategory.DECORATIONS, BFBlocks.WALNUT_CANDLE.get(), 1)
                .define('S', Items.STRING)
                .define('H', Items.HONEYCOMB)
                .define('#', BFItemTags.C_WALNUTS)
                .pattern("S")
                .pattern("H")
                .pattern("#")
                .unlockedBy(getHasName(Items.HONEYCOMB), has(Items.HONEYCOMB))
                .unlockedBy(getHasName(BFItems.WALNUT.get()), has(BFItemTags.C_WALNUTS))
                .save(exporter);
        threeByThreePacker(exporter, RecipeCategory.BUILDING_BLOCKS, BFBlocks.SPONGEKIN.get(), BFItems.SPONGEKIN_SLICE.get());

        ShapelessRecipeBuilder.shapeless(RecipeCategory.FOOD, BFBlocks.MINCE_PIE.get())
                .requires(BFItemTags.COOKED_MEAT_INGREDIENTS)
                .requires(BFItemTags.C_FLOUR)
                .requires(Items.EGG)
                .requires(BFItemTags.C_WALNUTS)
                .unlockedBy(getHasName(BFItems.FLOUR.get()), has(BFItemTags.C_FLOUR))
                .unlockedBy(getHasName(Items.EGG), has(Items.EGG))
                .unlockedBy("has_meat", has(BFItemTags.COOKED_MEAT_INGREDIENTS))
                .save(exporter);

        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, BFBlocks.FELDSPAR_BLOCK.get())
                .pattern("##")
                .pattern("##")
                .define('#', BFItems.FELDSPAR.get())
                .unlockedBy(getHasName(BFItems.FELDSPAR.get()), has(BFItems.FELDSPAR.get()))
                .save(exporter);
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, BFItems.FELDSPAR.get(), 4)
                .requires(BFBlocks.FELDSPAR_BLOCK.get())
                .unlockedBy(getHasName(BFBlocks.FELDSPAR_BLOCK.get()), has(BFBlocks.FELDSPAR_BLOCK.get()))
                .save(exporter);
        nineBlockStorageRecipes(exporter, RecipeCategory.MISC, BFItems.CERAMIC_CLAY.get(), RecipeCategory.BUILDING_BLOCKS, BFBlocks.CERAMIC_CLAY_BLOCK.get(), "ceramic_clay_block", null, "ceramic_clay_from_block", "ceramic_clay");
        nineBlockStorageRecipes(exporter, RecipeCategory.MISC, BFItems.FLOUR.get(), RecipeCategory.MISC, BFBlocks.FLOUR_BLOCK.get(), "flour_block", null, "flour_from_block", "flour");
        twoByTwoPacker(exporter, RecipeCategory.BUILDING_BLOCKS, BFBlocks.CERAMIC_TILES.get(), BFItems.CERAMIC_TILE.get());

        woodenBoat(exporter, BFItems.HOARY_BOAT.get(), BFBlocks.HOARY_PLANKS.get());
        woodenBoat(exporter, BFItems.WALNUT_BOAT.get(), BFBlocks.WALNUT_PLANKS.get());
        chestBoat(exporter, BFItems.HOARY_CHEST_BOAT.get(), BFItems.HOARY_BOAT.get());
        chestBoat(exporter, BFItems.WALNUT_CHEST_BOAT.get(), BFItems.WALNUT_BOAT.get());

        offerPicketsRecipe(exporter, BFBlocks.PICKETS.get("oak").get(), Items.OAK_PLANKS);
        offerPicketsRecipe(exporter, BFBlocks.PICKETS.get("spruce").get(), Items.SPRUCE_PLANKS);
        offerPicketsRecipe(exporter, BFBlocks.PICKETS.get("birch").get(), Items.BIRCH_PLANKS);
        offerPicketsRecipe(exporter, BFBlocks.PICKETS.get("jungle").get(), Items.JUNGLE_PLANKS);
        offerPicketsRecipe(exporter, BFBlocks.PICKETS.get("acacia").get(), Items.ACACIA_PLANKS);
        offerPicketsRecipe(exporter, BFBlocks.PICKETS.get("dark_oak").get(), Items.DARK_OAK_PLANKS);
        offerPicketsRecipe(exporter, BFBlocks.PICKETS.get("mangrove").get(), Items.MANGROVE_PLANKS);
        offerPicketsRecipe(exporter, BFBlocks.PICKETS.get("cherry").get(), Items.CHERRY_PLANKS);
        offerPicketsRecipe(exporter, BFBlocks.PICKETS.get("bamboo").get(), Items.BAMBOO_PLANKS);
        offerPicketsRecipe(exporter, BFBlocks.PICKETS.get("walnut").get(), BFBlocks.WALNUT_PLANKS.get());
        offerPicketsRecipe(exporter, BFBlocks.PICKETS.get("hoary").get(), BFBlocks.HOARY_PLANKS.get());
        offerPicketsRecipe(exporter, BFBlocks.PICKETS.get("crimson").get(), Items.CRIMSON_PLANKS);
        offerPicketsRecipe(exporter, BFBlocks.PICKETS.get("warped").get(), Items.WARPED_PLANKS);
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, BFBlocks.IRON_RAILING.get(), 8)
                .define('#', Items.IRON_INGOT)
                .define('S', Items.IRON_NUGGET)
                .pattern("#S#")
                .unlockedBy("has_iron", has(Items.IRON_INGOT)).save(exporter);

        offerJackOStrawRecipes(exporter, BFBlocks.JACK_O_STRAWS.get(DyeColor.WHITE).get(), Items.WHITE_WOOL);
        offerJackOStrawRecipes(exporter, BFBlocks.JACK_O_STRAWS.get(DyeColor.LIGHT_GRAY).get(), Items.LIGHT_GRAY_WOOL);
        offerJackOStrawRecipes(exporter, BFBlocks.JACK_O_STRAWS.get(DyeColor.GRAY).get(), Items.GRAY_WOOL);
        offerJackOStrawRecipes(exporter, BFBlocks.JACK_O_STRAWS.get(DyeColor.BLACK).get(), Items.BLACK_WOOL);
        offerJackOStrawRecipes(exporter, BFBlocks.JACK_O_STRAWS.get(DyeColor.BROWN).get(), Items.BROWN_WOOL);
        offerJackOStrawRecipes(exporter, BFBlocks.JACK_O_STRAWS.get(DyeColor.RED).get(), Items.RED_WOOL);
        offerJackOStrawRecipes(exporter, BFBlocks.JACK_O_STRAWS.get(DyeColor.ORANGE).get(), Items.ORANGE_WOOL);
        offerJackOStrawRecipes(exporter, BFBlocks.JACK_O_STRAWS.get(DyeColor.YELLOW).get(), Items.YELLOW_WOOL);
        offerJackOStrawRecipes(exporter, BFBlocks.JACK_O_STRAWS.get(DyeColor.LIME).get(), Items.LIME_WOOL);
        offerJackOStrawRecipes(exporter, BFBlocks.JACK_O_STRAWS.get(DyeColor.GREEN).get(), Items.GREEN_WOOL);
        offerJackOStrawRecipes(exporter, BFBlocks.JACK_O_STRAWS.get(DyeColor.CYAN).get(), Items.CYAN_WOOL);
        offerJackOStrawRecipes(exporter, BFBlocks.JACK_O_STRAWS.get(DyeColor.LIGHT_BLUE).get(), Items.LIGHT_BLUE_WOOL);
        offerJackOStrawRecipes(exporter, BFBlocks.JACK_O_STRAWS.get(DyeColor.BLUE).get(), Items.BLUE_WOOL);
        offerJackOStrawRecipes(exporter, BFBlocks.JACK_O_STRAWS.get(DyeColor.PURPLE).get(), Items.PURPLE_WOOL);
        offerJackOStrawRecipes(exporter, BFBlocks.JACK_O_STRAWS.get(DyeColor.MAGENTA).get(), Items.MAGENTA_WOOL);
        offerJackOStrawRecipes(exporter, BFBlocks.JACK_O_STRAWS.get(DyeColor.PINK).get(), Items.PINK_WOOL);

        polished(exporter, RecipeCategory.BUILDING_BLOCKS, BFBlocks.CUT_FELDSPAR_BLOCK.get(), BFBlocks.FELDSPAR_BLOCK.get());
        polished(exporter, RecipeCategory.BUILDING_BLOCKS, BFBlocks.FELDSPAR_BRICKS.get(), BFBlocks.CUT_FELDSPAR_BLOCK.get());
        BlockFamily feldsparBricksFamily = familyBuilder(BFBlocks.FELDSPAR_BRICKS.get())
                .stairs(BFBlocks.FELDSPAR_BRICK_STAIRS.get())
                .slab(BFBlocks.FELDSPAR_BRICK_SLAB.get())
                .wall(BFBlocks.FELDSPAR_BRICK_WALL.get())
                .recipeUnlockedBy("has_feldspar_bricks")
                .getFamily();
        generateRecipes(exporter, feldsparBricksFamily, FeatureFlagSet.of(FeatureFlags.VANILLA));

        woodFromLogs(exporter, BFBlocks.APPLE_WOOD.get(), BFBlocks.APPLE_LOG.get());
        woodFromLogs(exporter, BFBlocks.STRIPPED_APPLE_WOOD.get(), BFBlocks.STRIPPED_APPLE_LOG.get());
        woodFromLogs(exporter, BFBlocks.GOLDEN_APPLE_WOOD.get(), BFBlocks.GOLDEN_APPLE_LOG.get());
        woodFromLogs(exporter, BFBlocks.ORANGE_WOOD.get(), BFBlocks.ORANGE_LOG.get());
        woodFromLogs(exporter, BFBlocks.STRIPPED_ORANGE_WOOD.get(), BFBlocks.STRIPPED_ORANGE_LOG.get());
        woodFromLogs(exporter, BFBlocks.LEMON_WOOD.get(), BFBlocks.LEMON_LOG.get());
        woodFromLogs(exporter, BFBlocks.STRIPPED_LEMON_WOOD.get(), BFBlocks.STRIPPED_LEMON_LOG.get());
        woodFromLogs(exporter, BFBlocks.PLUM_WOOD.get(), BFBlocks.PLUM_LOG.get());
        woodFromLogs(exporter, BFBlocks.STRIPPED_PLUM_WOOD.get(), BFBlocks.STRIPPED_PLUM_LOG.get());
        woodFromLogs(exporter, BFBlocks.PALM_WOOD.get(), BFBlocks.PALM_LOG.get());
        woodFromLogs(exporter, BFBlocks.STRIPPED_PALM_WOOD.get(), BFBlocks.STRIPPED_PALM_LOG.get());

        woodFromLogs(exporter, BFBlocks.HOARY_WOOD.get(), BFBlocks.HOARY_LOG.get());
        woodFromLogs(exporter, BFBlocks.STRIPPED_HOARY_WOOD.get(), BFBlocks.STRIPPED_HOARY_LOG.get());
        woodFromLogs(exporter, BFBlocks.WALNUT_WOOD.get(), BFBlocks.WALNUT_LOG.get());
        woodFromLogs(exporter, BFBlocks.STRIPPED_WALNUT_WOOD.get(), BFBlocks.STRIPPED_WALNUT_LOG.get());

        offerTeaRecipes(exporter, BFItems.GREEN_TEA_CUP.get(), BFBlocks.GREEN_TEA_CANDLE.get(), BFItems.TEA_LEAVES.get());
        offerTeaRecipes(exporter, BFItems.BLACK_TEA_CUP.get(), BFBlocks.BLACK_TEA_CANDLE.get(), BFItems.DRIED_TEA_LEAVES.get());
        offerTeaRecipes(exporter, BFItems.CHAMOMILE_TEA_CUP.get(), BFBlocks.CHAMOMILE_CANDLE.get(), BFBlocks.CHAMOMILE_FLOWERS.get());
        offerTeaRecipes(exporter, BFItems.HONEYSUCKLE_TEA_CUP.get(), BFBlocks.HONEYSUCKLE_CANDLE.get(), BFBlocks.HONEYSUCKLE.get());
        offerTeaRecipes(exporter, BFItems.BELLFLOWER_TEA_CUP.get(), BFBlocks.BELLFLOWER_CANDLE.get(), BFBlocks.VIOLET_BELLFLOWER.get());
        offerTeaRecipes(exporter, BFItems.TORCHFLOWER_TEA_CUP.get(), BFBlocks.TORCHFLOWER_CANDLE.get(), Items.TORCHFLOWER);
        offerTeaRecipes(exporter, BFItems.MISTLETOE_TEA_CUP.get(), BFBlocks.MISTLETOE_CANDLE.get(), BFBlocks.MISTLETOE.get().asItem());

        offerCompoteCupRecipe(exporter, BFItems.APPLE_COMPOTE_CUP.get(), Items.APPLE);
        offerCompoteCupRecipe(exporter, BFItems.ORANGE_COMPOTE_CUP.get(), BFItemTags.C_ORANGES, BFItems.ORANGE.get());
        offerCompoteCupRecipe(exporter, BFItems.LEMON_COMPOTE_CUP.get(), BFItemTags.C_LEMONS, BFItems.LEMON.get());
        offerCompoteCupRecipe(exporter, BFItems.PLUM_COMPOTE_CUP.get(), BFItemTags.C_PLUMS, BFItems.PLUM.get());
        offerCompoteCupRecipe(exporter, BFItems.HOARY_COMPOTE_CUP.get(), BFItems.HOARY_APPLE.get());

        offerCandyRecipe(exporter, BFItems.CANDY.get(), Items.HONEY_BOTTLE);
        offerCandyRecipe(exporter, BFItems.PIQUANT_CANDY.get(), Items.SWEET_BERRIES);
        offerCandyRecipe(exporter, BFItems.SOUR_CANDY.get(), BFItems.CITRUS_ESSENCE.get());
        offerCandyRecipe(exporter, BFItems.BITTER_CANDY.get(), BFItemTags.C_ELDERBERRIES, BFItems.ELDERBERRIES.get());
        offerCandyRecipe(exporter, BFItems.STRANGE_CANDY.get(), BFItems.LAPISBERRIES.get());

        offerTartAndPieRecipe(exporter, BFBlocks.PASSION_FRUIT_TART.get(), BFItemTags.C_PASSION_FRUIT, BFItems.PASSION_FRUIT.get());
        offerTartAndPieRecipe(exporter, BFBlocks.ELDERBERRY_TART.get(), BFItemTags.C_ELDERBERRIES, BFItems.ELDERBERRIES.get());
        offerTartAndPieRecipe(exporter, BFBlocks.GLOW_BERRY_TART.get(), Items.GLOW_BERRIES);
        offerTartAndPieRecipe(exporter, BFBlocks.LAPISBERRY_TART.get(), BFItems.LAPISBERRIES.get());
        offerTartAndPieRecipe(exporter, BFBlocks.SWEET_BERRY_TART.get(), Items.SWEET_BERRIES);
        offerTartAndPieRecipe(exporter, BFBlocks.APPLE_PIE.get(), Items.APPLE);
        offerTartAndPieRecipe(exporter, BFBlocks.ORANGE_PIE.get(), BFItemTags.C_ORANGES, BFItems.ORANGE.get());
        offerTartAndPieRecipe(exporter, BFBlocks.LEMON_PIE.get(), BFItemTags.C_LEMONS, BFItems.LEMON.get());
        offerTartAndPieRecipe(exporter, BFBlocks.PLUM_PIE.get(), BFItemTags.C_PLUMS, BFItems.PLUM.get());
        offerTartAndPieRecipe(exporter, BFBlocks.HOARY_PIE.get(), BFItems.HOARY_APPLE.get());
        offerTartAndPieRecipe(exporter, BFBlocks.MELON_PIE.get(), Items.MELON_SLICE);

        oreSmelting(exporter, ImmutableList.of(BFItems.CERAMIC_CLAY.get()), RecipeCategory.MISC, BFItems.CERAMIC_TILE.get(), 0.3f, 200, "ceramic_tile");
        oreSmelting(exporter, ImmutableList.of(BFItems.TEA_LEAVES.get()), RecipeCategory.FOOD, BFItems.DRIED_TEA_LEAVES.get(), 0.3f, 200, "dried_tea_leaves");
        oreCooking(exporter, RecipeSerializer.SMOKING_RECIPE, SmokingRecipe::new, ImmutableList.of(BFItems.TEA_LEAVES.get()), RecipeCategory.FOOD, BFItems.DRIED_TEA_LEAVES.get(), 0.2f, 100, "dried_tea_leaves", "_from_smoking");
        oreCooking(exporter, RecipeSerializer.CAMPFIRE_COOKING_RECIPE, CampfireCookingRecipe::new, ImmutableList.of(BFItems.TEA_LEAVES.get()), RecipeCategory.FOOD, BFItems.DRIED_TEA_LEAVES.get(), 0.2f, 600, "dried_tea_leaves", "_from_campfire_cooking");
        oreSmelting(exporter, ImmutableList.of(BFBlocks.CERAMIC_TILES.get()), RecipeCategory.FOOD, BFBlocks.CRACKED_CERAMIC_TILES.get(), 0.3f, 200, "cracked_ceramic_tiles");
    }

    private void craftingShapeless(RecipeOutput exporter) {
        ShapelessRecipeBuilder.shapeless(RecipeCategory.DECORATIONS, BFBlocks.GRASSY_DIRT.get())
                .requires(BFItems.GRASS_SEEDS.get())
                .requires(BFItemTags.GRASS_SEEDS_PLANTABLE_ON)
                .unlockedBy(getHasName(BFItems.GRASS_SEEDS.get()), has(BFItems.GRASS_SEEDS.get()))
                .save(exporter);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.BUILDING_BLOCKS, Items.GRANITE)
                .requires(Items.DIORITE)
                .requires(BFItems.FELDSPAR.get())
                .unlockedBy(getHasName(BFItems.FELDSPAR.get()), has(BFItems.FELDSPAR.get()))
                .save(exporter);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.FOOD, BFBlocks.ARTISAN_BREAD.get())
                .requires(BFItemTags.C_FLOUR)
                .requires(BFItemTags.C_FLOUR)
                .requires(BFItemTags.C_FLOUR)
                .requires(Items.EGG)
                .unlockedBy(getHasName(Items.EGG), has(Items.EGG))
                .unlockedBy(getHasName(BFItems.FLOUR.get()), has(BFItemTags.C_FLOUR))
                .save(exporter);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.FOOD, BFItems.ARTISAN_COOKIE.get(), 4)
                .requires(BFItemTags.C_FLOUR)
                .requires(BFItemTags.C_ELDERBERRIES)
                .requires(Items.SUGAR)
                .unlockedBy(getHasName(BFItems.ELDERBERRIES.get()), has(BFItemTags.C_ELDERBERRIES))
                .unlockedBy(getHasName(BFItems.FLOUR.get()), has(BFItemTags.C_FLOUR))
                .save(exporter);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.FOOD, BFItems.CRUSTED_BEEF.get())
                .requires(Items.COOKED_BEEF)
                .requires(BFItemTags.C_WALNUTS)
                .requires(BFItemTags.C_WALNUTS)
                .requires(Items.POTATO)
                .requires(BFItemTags.C_ELDERBERRIES)
                .requires(Items.BOWL)
                .unlockedBy(getHasName(Items.BEEF), has(Items.BEEF))
                .unlockedBy(getHasName(Items.COOKED_BEEF), has(Items.COOKED_BEEF))
                .unlockedBy(getHasName(Items.POTATO), has(Items.POTATO))
                .unlockedBy(getHasName(BFItems.WALNUT.get()), has(BFItemTags.C_WALNUTS))
                .unlockedBy(getHasName(BFItems.ELDERBERRIES.get()), has(BFItemTags.C_ELDERBERRIES))
                .save(exporter);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.FOOD, BFItems.LEMON_CHICKEN_ROAST.get())
                .requires(Items.COOKED_CHICKEN)
                .requires(BFItemTags.BEETROOT_INGREDIENTS)
                .requires(BFItems.LEMON.get())
                .requires(BFItems.COOKED_TURNIP.get())
                .requires(Items.BOWL)
                .unlockedBy(getHasName(Items.CHICKEN), has(Items.CHICKEN))
                .unlockedBy(getHasName(Items.COOKED_CHICKEN), has(Items.COOKED_CHICKEN))
                .unlockedBy("has_beetroot", has(BFItemTags.BEETROOT_INGREDIENTS))
                .unlockedBy(getHasName(BFItems.LEMON.get()), has(BFItems.LEMON.get()))
                .unlockedBy(getHasName(BFItems.COOKED_TURNIP.get()), has(BFItems.COOKED_TURNIP.get()))
                .save(exporter);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.FOOD, BFItems.CRIMSON_CHOW.get())
                .requires(Items.COOKED_PORKCHOP)
                .requires(Items.CRIMSON_FUNGUS, 2)
                .requires(Items.CRIMSON_ROOTS)
                .requires(Items.BOWL)
                .unlockedBy(getHasName(Items.CRIMSON_FUNGUS), has(Items.CRIMSON_FUNGUS))
                .unlockedBy(getHasName(Items.CRIMSON_ROOTS), has(Items.CRIMSON_ROOTS))
                .save(exporter);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.FOOD, BFItems.WARPED_CHOW.get())
                .requires(Items.WARPED_FUNGUS, 2)
                .requires(Items.WARPED_ROOTS)
                .requires(Items.NETHER_SPROUTS)
                .requires(Items.BOWL)
                .unlockedBy(getHasName(Items.WARPED_FUNGUS), has(Items.WARPED_FUNGUS))
                .unlockedBy(getHasName(Items.WARPED_ROOTS), has(Items.WARPED_ROOTS))
                .save(exporter);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, Items.STICK, 8)
                .group("stick")
                .requires(BFItemTags.FRUIT_LOGS)
                .unlockedBy("has_fruit_log", has(BFItemTags.FRUIT_LOGS))
                .save(exporter);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, Items.RED_DYE)
                .group("red_dye")
                .requires(BFItems.TEA_BERRIES.get())
                .unlockedBy(getHasName(BFItems.TEA_BERRIES.get()), has(BFItems.TEA_BERRIES.get()))
                .save(exporter);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.BUILDING_BLOCKS, Items.DIRT, 2)
                .requires(Items.DIRT)
                .requires(BFItems.PLANT_MEAL.get(), 2)
                .unlockedBy(getHasName(BFItems.PLANT_MEAL.get()), has(BFItems.PLANT_MEAL.get()))
                .save(exporter, "dirt_from_plant_meal");
        ;

        ShapelessRecipeBuilder.shapeless(RecipeCategory.FOOD, BFItems.FOREST_MEDLEY.get())
                .requires(Items.COOKED_PORKCHOP)
                .requires(Items.CARROT)
                .requires(Items.SWEET_BERRIES)
                .requires(Items.BREAD)
                .unlockedBy(getHasName(Items.COOKED_PORKCHOP), has(Items.COOKED_PORKCHOP))
                .unlockedBy(getHasName(Items.CARROT), has(Items.CARROT))
                .unlockedBy(getHasName(Items.SWEET_BERRIES), has(Items.SWEET_BERRIES))
                .unlockedBy(getHasName(Items.BREAD), has(Items.BREAD))
                .save(exporter);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.FOOD, BFItems.ARID_MEDLEY.get())
                .requires(Items.CACTUS)
                .requires(Items.POTATO)
                .requires(BFItemTags.C_CORN)
                .requires(Items.BREAD)
                .unlockedBy(getHasName(Items.CACTUS), has(Items.CACTUS))
                .unlockedBy(getHasName(Items.POTATO), has(Items.POTATO))
                .unlockedBy(getHasName(BFItems.MAIZE.get()), has(BFItemTags.C_CORN))
                .unlockedBy(getHasName(Items.BREAD), has(Items.BREAD))
                .save(exporter);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.FOOD, BFItems.MEADOW_MEDLEY.get())
                .requires(Items.COOKED_MUTTON)
                .requires(BFItemTags.BEETROOT_INGREDIENTS)
                .requires(BFBlocks.VIOLET_BELLFLOWER.get())
                .requires(BFItems.LEEK.get())
                .unlockedBy(getHasName(Items.COOKED_MUTTON), has(Items.COOKED_MUTTON))
                .unlockedBy(getHasName(Items.BEETROOT), has(BFItemTags.BEETROOT_INGREDIENTS))
                .unlockedBy(getHasName(BFBlocks.VIOLET_BELLFLOWER.get()), has(BFBlocks.VIOLET_BELLFLOWER.get()))
                .unlockedBy(getHasName(BFItems.LEEK.get()), has(BFItems.LEEK.get()))
                .save(exporter);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.FOOD, BFItems.MIRE_MEDLEY.get())
                .requires(BFItemTags.C_ELDERBERRIES)
                .requires(BFItemTags.C_CORN)
                .requires(BFBlocks.CHAMOMILE_FLOWERS.get())
                .requires(Items.CARROT)
                .unlockedBy(getHasName(BFItems.ELDERBERRIES.get()), has(BFItemTags.C_ELDERBERRIES))
                .unlockedBy(getHasName(BFItems.MAIZE.get()), has(BFItemTags.C_CORN))
                .unlockedBy(getHasName(BFBlocks.CHAMOMILE_FLOWERS.get()), has(BFBlocks.CHAMOMILE_FLOWERS.get()))
                .unlockedBy(getHasName(Items.CARROT), has(Items.CARROT))
                .save(exporter);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.FOOD, BFItems.COASTAL_MEDLEY.get())
                .requires(BFItemTags.SPONGEKIN_INGREDIENTS)
                .requires(Items.DRIED_KELP, 2)
                .requires(BFItemTags.COOKED_FISHES)
                .unlockedBy(getHasName(BFItems.SPONGEKIN_SLICE.get()), has(BFItemTags.SPONGEKIN_INGREDIENTS))
                .unlockedBy(getHasName(Items.DRIED_KELP), has(Items.DRIED_KELP))
                .unlockedBy("has_fish", has(BFItemTags.COOKED_FISHES))
                .save(exporter);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.FOOD, BFItems.TROPICAL_MEDLEY.get())
                .requires(BFItemTags.C_ORANGES)
                .requires(Items.COCOA_BEANS)
                .requires(BFItemTags.C_PASSION_FRUIT)
                .requires(BFItems.COCONUT_HALF.get())
                .unlockedBy(getHasName(BFItems.ORANGE.get()), has(BFItemTags.C_ORANGES))
                .unlockedBy(getHasName(Items.COCOA_BEANS), has(Items.COCOA_BEANS))
                .unlockedBy(getHasName(BFItems.PASSION_FRUIT.get()), has(BFItemTags.C_PASSION_FRUIT))
                .unlockedBy(getHasName(BFItems.COCONUT_HALF.get()), has(BFItems.COCONUT_HALF.get()))
                .save(exporter);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.FOOD, BFItems.BOREAL_MEDLEY.get())
                .requires(BFItems.COOKED_TURNIP.get())
                .requires(BFItems.WALNUT.get(), 2)
                .requires(Items.SWEET_BERRIES)
                .unlockedBy(getHasName(BFItems.TURNIP.get()), has(BFItems.TURNIP.get()))
                .unlockedBy(getHasName(BFItems.WALNUT.get()), has(BFItems.WALNUT.get()))
                .unlockedBy(getHasName(Items.SWEET_BERRIES), has(Items.SWEET_BERRIES))
                .save(exporter);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.FOOD, BFItems.STUFFED_HOARY_APPLE.get())
                .requires(BFItems.HOARY_APPLE.get())
                .requires(BFItems.LAPISBERRIES.get(), 2)
                .unlockedBy(getHasName(BFItems.HOARY_APPLE.get()), has(BFItems.HOARY_APPLE.get()))
                .unlockedBy(getHasName(BFItems.LAPISBERRIES.get()), has(BFItems.LAPISBERRIES.get()))
                .save(exporter);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.FOOD, BFItems.SEA_SALAD.get())
                .requires(Items.KELP, 2)
                .requires(BFItems.LEEK.get())
                .requires(BFItems.CITRUS_ESSENCE.get())
                .requires(Items.BOWL)
                .unlockedBy(getHasName(Items.KELP), has(Items.KELP))
                .unlockedBy(getHasName(BFItems.LEEK.get()), has(BFItems.LEEK.get()))
                .save(exporter);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.FOOD, BFItems.MUSHROOM_STUFFED_POTATO.get())
                .requires(Items.BAKED_POTATO)
                .requires(Items.RED_MUSHROOM)
                .requires(Items.BROWN_MUSHROOM)
                .unlockedBy(getHasName(Items.BAKED_POTATO), has(Items.BAKED_POTATO))
                .unlockedBy(getHasName(Items.RED_MUSHROOM), has(Items.RED_MUSHROOM))
                .unlockedBy(getHasName(Items.BROWN_MUSHROOM), has(Items.BROWN_MUSHROOM))
                .save(exporter);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.FOOD, BFItems.BERRY_STUFFED_POTATO.get())
                .requires(Items.BAKED_POTATO)
                .requires(Items.SWEET_BERRIES)
                .requires(Items.GLOW_BERRIES)
                .unlockedBy(getHasName(Items.BAKED_POTATO), has(Items.BAKED_POTATO))
                .unlockedBy(getHasName(Items.SWEET_BERRIES), has(Items.SWEET_BERRIES))
                .unlockedBy(getHasName(Items.GLOW_BERRIES), has(Items.GLOW_BERRIES))
                .save(exporter);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.FOOD, BFItems.MAIZE_STUFFED_POTATO.get())
                .requires(Items.BAKED_POTATO)
                .requires(BFItemTags.C_CORN)
                .unlockedBy(getHasName(Items.BAKED_POTATO), has(Items.BAKED_POTATO))
                .unlockedBy(getHasName(BFItems.MAIZE.get()), has(BFItemTags.C_CORN))
                .save(exporter);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.FOOD, BFItems.PASSION_GLAZED_SALMON.get())
                .requires(BFItemTags.C_PASSION_FRUIT)
                .requires(BFItemTags.C_PASSION_FRUIT)
                .requires(Items.COOKED_SALMON)
                .requires(Items.BOWL)
                .unlockedBy(getHasName(BFItems.PASSION_FRUIT.get()), has(BFItemTags.C_PASSION_FRUIT))
                .unlockedBy(getHasName(Items.COOKED_SALMON), has(Items.COOKED_SALMON))
                .save(exporter);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.FOOD, BFItems.COCONUT_CRUSTED_COD.get())
                .requires(BFItemTags.C_COCONUT_HALVES)
                .requires(BFItemTags.C_COCONUT_HALVES)
                .requires(Items.COOKED_COD)
                .requires(Items.BOWL)
                .unlockedBy(getHasName(BFItems.COCONUT_HALF.get()), has(BFItemTags.C_COCONUT_HALVES))
                .unlockedBy(getHasName(Items.COOKED_COD), has(Items.COOKED_COD))
                .save(exporter);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.FOOD, BFItems.BOUNTIFUL_STEW.get())
                .requires(Items.COOKED_PORKCHOP)
                .requires(Items.CARROT)
                .requires(BFItemTags.C_CORN)
                .requires(Items.BOWL)
                .unlockedBy(getHasName(Items.COOKED_PORKCHOP), has(Items.COOKED_PORKCHOP))
                .unlockedBy(getHasName(Items.CARROT), has(Items.CARROT))
                .unlockedBy(getHasName(BFItems.MAIZE.get()), has(BFItemTags.C_CORN))
                .save(exporter);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.FOOD, BFItems.LEEK_STEW.get())
                .requires(BFItems.LEEK.get(), 3)
                .requires(Items.BOWL)
                .unlockedBy(getHasName(BFItems.LEEK.get()), has(BFItems.LEEK.get()))
                .save(exporter);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.FOOD, BFItems.APPLE_STEW.get())
                .requires(Items.APPLE, 2)
                .requires(BFItemTags.C_ELDERBERRIES)
                .requires(BFItemTags.C_ELDERBERRIES)
                .requires(Items.BOWL)
                .unlockedBy(getHasName(Items.APPLE), has(Items.APPLE))
                .unlockedBy(getHasName(BFItems.ELDERBERRIES.get()), has(BFItemTags.C_ELDERBERRIES))
                .save(exporter);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.FOOD, BFItems.COCONUT_STEW.get())
                .requires(BFItemTags.C_COCONUT_HALVES)
                .requires(BFItemTags.C_COCONUT_HALVES)
                .requires(BFItems.LEEK.get(), 1)
                .requires(Items.BOWL)
                .unlockedBy(getHasName(BFItems.COCONUT_HALF.get()), has(BFItemTags.C_COCONUT_HALVES))
                .unlockedBy(getHasName(BFItems.LEEK.get()), has(BFItems.LEEK.get()))
                .save(exporter);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.FOOD, BFItems.STONE_STEW.get())
                .requires(Items.STONE_PICKAXE)
                .requires(Items.COBBLESTONE, 2)
                .requires(Items.ROTTEN_FLESH, 1)
                .requires(Items.BOWL)
                .unlockedBy(getHasName(Items.STONE_PICKAXE), has(Items.STONE_PICKAXE))
                .unlockedBy(getHasName(Items.ROTTEN_FLESH), has(Items.ROTTEN_FLESH))
                .save(exporter);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.FOOD, BFItems.FISH_STEW.get())
                .group("fish_stew")
                .requires(Ingredient.of(BFItemTags.COOKED_FISHES), 2)
                .requires(Items.DRIED_KELP, 2)
                .requires(Items.BOWL)
                .unlockedBy("has_cooked_fish", has(BFItemTags.COOKED_FISHES))
                .unlockedBy(getHasName(Items.DRIED_KELP), has(Items.DRIED_KELP))
                .save(exporter);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.BUILDING_BLOCKS, Items.PACKED_MUD)
                .requires(Items.MUD)
                .requires(BFItems.COCONUT_COIR.get())
                .group("packed_mud")
                .unlockedBy(getHasName(Items.MUD), has(Items.MUD))
                .save(exporter);

        offerCandiedFruitRecipe(exporter, Items.APPLE, BFItems.CANDIED_APPLE.get(), 1);
        offerCandiedFruitRecipe(exporter, BFItems.PLUM.get(), BFItemTags.C_PLUMS, BFItems.CANDIED_PLUM.get(), 1);
        offerCandiedFruitRecipe(exporter, BFItems.ORANGE.get(), BFItemTags.C_ORANGES, BFItems.CANDIED_ORANGE.get(), 4);
        offerCandiedFruitRecipe(exporter, BFItems.LEMON.get(), BFItemTags.C_LEMONS, BFItems.CANDIED_LEMON.get(), 4);

        oneToOneConversionRecipe(exporter, BFItems.SWEET_BERRY_PIPS.get(), Items.SWEET_BERRIES, "sweet_berry_seeds");
        oneToOneConversionRecipe(exporter, BFItems.MAIZE_SEEDS.get(), BFItems.MAIZE.get(), null, 2);
        oneToOneConversionRecipe(exporter, BFItems.SPONGEKIN_SEEDS.get(), BFItems.SPONGEKIN_SLICE.get(), null, 1);
        oneToOneConversionRecipe(exporter, Items.BLUE_DYE, BFItems.LAPISBERRIES.get(), "blue_dye", 1);
        oneToOneConversionRecipe(exporter, Items.GREEN_DYE, BFItems.TEA_LEAVES.get(), "green_dye", 1);
        oneToOneConversionRecipe(exporter, Items.BLACK_DYE, BFItems.DRIED_TEA_LEAVES.get(), "black_dye", 1);
        oneToOneConversionRecipe(exporter, Items.LIGHT_GRAY_DYE, BFBlocks.CHAMOMILE_FLOWERS.get(), "light_gray_dye", 1);
        oneToOneConversionRecipe(exporter, Items.YELLOW_DYE, BFBlocks.HONEYSUCKLE.get(), "yellow_dye", 1);
        oneToOneConversionRecipe(exporter, Items.PURPLE_DYE, BFBlocks.VIOLET_BELLFLOWER.get(), "purple_dye", 1);
    }

    private void smelting(RecipeOutput exporter) {

    }

    private void foodCooking(RecipeOutput exporter) {
        oreSmelting(exporter, ImmutableList.of(BFItems.MAIZE_SEEDS.get()), RecipeCategory.FOOD, BFItems.POPPED_MAIZE.get(), 0.1f, 100, "popped_maize");
        oreCooking(exporter, RecipeSerializer.SMOKING_RECIPE, SmokingRecipe::new, ImmutableList.of(BFItems.MAIZE_SEEDS.get()), RecipeCategory.FOOD, BFItems.POPPED_MAIZE.get(), 0.1f, 50, "popped_maize", "_from_smoking");
        oreCooking(exporter, RecipeSerializer.CAMPFIRE_COOKING_RECIPE, CampfireCookingRecipe::new, ImmutableList.of(BFItems.MAIZE_SEEDS.get()), RecipeCategory.FOOD, BFItems.POPPED_MAIZE.get(), 0.1f, 300, "popped_maize", "_from_campfire_cooking");

        oreSmelting(exporter, ImmutableList.of(Items.EGG), RecipeCategory.FOOD, BFItems.COOKED_EGG.get(), 0.1f, 100, "cooked_egg");
        oreCooking(exporter, RecipeSerializer.SMOKING_RECIPE, SmokingRecipe::new, ImmutableList.of(Items.EGG), RecipeCategory.FOOD, BFItems.COOKED_EGG.get(), 0.1f, 50, "cooked_egg", "_from_smoking");
        oreCooking(exporter, RecipeSerializer.CAMPFIRE_COOKING_RECIPE, CampfireCookingRecipe::new, ImmutableList.of(Items.EGG), RecipeCategory.FOOD, BFItems.COOKED_EGG.get(), 0.1f, 300, "cooked_egg", "_from_campfire_cooking");

        oreSmelting(exporter, ImmutableList.of(BFItems.TURNIP.get()), RecipeCategory.FOOD, BFItems.COOKED_TURNIP.get(), 0.1f, 100, "cooked_turnip");
        oreCooking(exporter, RecipeSerializer.SMOKING_RECIPE, SmokingRecipe::new, ImmutableList.of(BFItems.TURNIP.get()), RecipeCategory.FOOD, BFItems.COOKED_TURNIP.get(), 0.1f, 50, "cooked_turnip", "_from_smoking");
        oreCooking(exporter, RecipeSerializer.CAMPFIRE_COOKING_RECIPE, CampfireCookingRecipe::new, ImmutableList.of(BFItems.TURNIP.get()), RecipeCategory.FOOD, BFItems.COOKED_TURNIP.get(), 0.1f, 300, "cooked_turnip", "_from_campfire_cooking");
    }

    private void fermenting(RecipeOutput exporter) {
        offerFermentingRecipe(exporter, Items.APPLE, BFItems.APPLE_CIDER_CUP.get(), 1, 16771237);
        offerFermentingRecipe(exporter, BFItemTags.C_ORANGES, BFItems.CITRUS_ESSENCE.get(), 2, 15200149, "citrus_essence_from_orange_fermenting");
        offerFermentingRecipe(exporter, BFItemTags.C_LEMONS, BFItems.CITRUS_ESSENCE.get(), 2, 15200149, "citrus_essence_from_lemon_fermenting");
        offerFermentingRecipe(exporter, BFItems.ELDERBERRIES.get(), BFItems.ELDERBERRY_WINE_BOTTLE.get(), 1, 13803457);
        offerFermentingRecipe(exporter, Items.SPIDER_EYE, Items.FERMENTED_SPIDER_EYE, 1, 10250865);
        offerFermentingRecipe(exporter, BFItems.HOARY_APPLE.get(), BFItems.HOARY_CIDER_CUP.get(), 1, 15714738);
        offerFermentingRecipe(exporter, BFItems.LAPISBERRIES.get(), BFItems.LAPISBERRY_WINE_BOTTLE.get(), 1, 6449890);
        offerFermentingRecipe(exporter, Items.HONEY_BOTTLE, BFItems.MEAD_BOTTLE.get(), 1, 16774088);
        offerFermentingRecipe(exporter, BFItems.SPONGEKIN_SLICE.get(), BFItems.PICKLED_SPONGEKIN.get(), 2, 3916203);
        offerFermentingRecipe(exporter, BFItemTags.C_PLUMS, BFItems.PLUM_CIDER_CUP.get(), 1, 14532546, "plum_cider_cup_from_plums_fermenting");
        offerFermentingRecipe(exporter, BFItemTags.C_COCONUT_HALVES, BFItems.COCONUT_MILK_BOTTLE.get(), 1, 13747902);
        offerFermentingRecipe(exporter, Items.BEETROOT, BFItems.PICKLED_BEETROOT.get(), 2, 12135488);
        offerFermentingRecipe(exporter, Items.ROTTEN_FLESH, BFItems.FOUL_FLESH.get(), 1, 4270367);
    }

    private void gristmill(RecipeOutput exporter) {
        // Milling recipes 1 item
        String plantMeal = "plant_meal";
        MillingRecipeBuilder.create(Items.CARROT, BFItems.PLANT_MEAL.get(), 1, GristmillBookCategory.MATERIALS)
                .group(plantMeal)
                .unlockedBy(getHasName(Items.CARROT), has(Items.CARROT))
                .save(exporter);
        MillingRecipeBuilder.create(Items.POTATO, BFItems.PLANT_MEAL.get(), 1, GristmillBookCategory.MATERIALS)
                .group(plantMeal)
                .unlockedBy(getHasName(Items.POTATO), has(Items.POTATO))
                .save(exporter);
        MillingRecipeBuilder.create(Items.APPLE, BFItems.PLANT_MEAL.get(), 1, GristmillBookCategory.MATERIALS)
                .group(plantMeal)
                .unlockedBy(getHasName(Items.APPLE), has(Items.APPLE))
                .save(exporter);
        MillingRecipeBuilder.create(BFItems.ORANGE.get(), BFItems.PLANT_MEAL.get(), 1, GristmillBookCategory.MATERIALS)
                .group(plantMeal)
                .unlockedBy(getHasName(BFItems.ORANGE.get()), has(BFItems.ORANGE.get()))
                .save(exporter);
        MillingRecipeBuilder.create(BFItems.LEMON.get(), BFItems.PLANT_MEAL.get(), 1, GristmillBookCategory.MATERIALS)
                .group(plantMeal)
                .unlockedBy(getHasName(BFItems.LEMON.get()), has(BFItems.LEMON.get()))
                .save(exporter);
        MillingRecipeBuilder.create(BFItems.PLUM.get(), BFItems.PLANT_MEAL.get(), 1, GristmillBookCategory.MATERIALS)
                .group(plantMeal)
                .unlockedBy(getHasName(BFItems.PLUM.get()), has(BFItems.PLUM.get()))
                .save(exporter);
        MillingRecipeBuilder.create(BFItems.HOARY_APPLE.get(), BFItems.PLANT_MEAL.get(), 1, GristmillBookCategory.MATERIALS)
                .group(plantMeal)
                .unlockedBy(getHasName(BFItems.HOARY_APPLE.get()), has(BFItems.HOARY_APPLE.get()))
                .save(exporter);
        MillingRecipeBuilder.create(BFItems.PASSION_FRUIT.get(), BFItems.PLANT_MEAL.get(), 1, GristmillBookCategory.MATERIALS)
                .group(plantMeal)
                .unlockedBy(getHasName(BFItems.PASSION_FRUIT.get()), has(BFItems.PASSION_FRUIT.get()))
                .save(exporter);
        MillingRecipeBuilder.create(BFItems.ELDERBERRIES.get(), BFItems.PLANT_MEAL.get(), 1, GristmillBookCategory.MATERIALS)
                .group(plantMeal)
                .unlockedBy(getHasName(BFItems.ELDERBERRIES.get()), has(BFItems.ELDERBERRIES.get()))
                .save(exporter);
        MillingRecipeBuilder.create(BFItems.COCONUT_HALF.get(), BFItems.PLANT_MEAL.get(), 1, GristmillBookCategory.MATERIALS)
                .group(plantMeal)
                .unlockedBy(getHasName(BFItems.COCONUT_HALF.get()), has(BFItems.COCONUT_HALF.get()))
                .save(exporter);
        MillingRecipeBuilder.create(BFItems.LEEK.get(), BFItems.PLANT_MEAL.get(), 1, GristmillBookCategory.MATERIALS)
                .group(plantMeal)
                .unlockedBy(getHasName(BFItems.LEEK.get()), has(BFItems.LEEK.get()))
                .save(exporter);
        MillingRecipeBuilder.create(Items.GLOW_BERRIES, BFItems.PLANT_MEAL.get(), 1, GristmillBookCategory.MATERIALS)
                .group(plantMeal)
                .unlockedBy(getHasName(Items.GLOW_BERRIES), has(Items.GLOW_BERRIES))
                .save(exporter);
        MillingRecipeBuilder.create(BFBlocks.MISTLETOE.get().asItem(), BFItems.PLANT_MEAL.get(), 1, GristmillBookCategory.MATERIALS)
                .group(plantMeal)
                .unlockedBy(getHasName(BFBlocks.MISTLETOE.get().asItem()), has(BFBlocks.MISTLETOE.get().asItem()))
                .save(exporter);
        MillingRecipeBuilder.create(BFItems.WALNUT.get(), BFBlocks.WALNUT_MULCH.get(), 1, GristmillBookCategory.MATERIALS)
                .group("walnut_mulch")
                .unlockedBy(getHasName(BFItems.WALNUT.get()), has(BFItems.WALNUT.get()))
                .save(exporter);
        MillingRecipeBuilder.create(BFItems.PALM_FROND.get(), BFBlocks.PALM_MULCH.get(), 1, GristmillBookCategory.MATERIALS)
                .group("palm_mulch")
                .unlockedBy(getHasName(BFItems.PALM_FROND.get()), has(BFItems.PALM_FROND.get()))
                .save(exporter);
        MillingRecipeBuilder.create(Items.COBBLESTONE, Items.GRAVEL, 1, GristmillBookCategory.MINERALS)
                .group("gravel")
                .unlockedBy(getHasName(Items.COBBLESTONE), has(Items.COBBLESTONE))
                .save(exporter);

        // Milling recipes 2 items
        MillingRecipeBuilder.create(Items.SWEET_BERRIES, BFItems.SWEET_BERRY_PIPS.get(), 1, GristmillBookCategory.MATERIALS)
                .group("sweet_berry_pips")
                .secondaryResult(BFItems.PLANT_MEAL.get(), 1, GristmillBookCategory.MATERIALS)
                .secondaryGroup(plantMeal)
                .unlockedBy(getHasName(Items.SWEET_BERRIES), has(Items.SWEET_BERRIES))
                .save(exporter);
        MillingRecipeBuilder.create(BFItems.TURNIP.get(), BFItems.TURNIP_SEEDS.get(), 1, GristmillBookCategory.MATERIALS)
                .group("turnip_seeds")
                .secondaryResult(BFItems.PLANT_MEAL.get(), 1, GristmillBookCategory.MATERIALS)
                .secondaryGroup(plantMeal)
                .unlockedBy(getHasName(BFItems.TURNIP.get()), has(BFItems.TURNIP.get()))
                .save(exporter);
        MillingRecipeBuilder.create(Items.MELON_SLICE, Items.MELON_SEEDS, 1, GristmillBookCategory.MATERIALS)
                .group("melon_seeds")
                .secondaryResult(BFItems.PLANT_MEAL.get(), 1, GristmillBookCategory.MATERIALS)
                .secondaryGroup(plantMeal)
                .unlockedBy(getHasName(Items.MELON_SLICE), has(Items.MELON_SLICE))
                .save(exporter);
        MillingRecipeBuilder.create(Items.PUMPKIN, Items.PUMPKIN_SEEDS, 4, GristmillBookCategory.MATERIALS)
                .group("pumpkin_seeds")
                .secondaryResult(BFItems.PLANT_MEAL.get(), 2, GristmillBookCategory.MATERIALS)
                .secondaryGroup(plantMeal)
                .unlockedBy(getHasName(Items.PUMPKIN), has(Items.PUMPKIN))
                .save(exporter);
        MillingRecipeBuilder.create(BFItems.SPONGEKIN_SLICE.get(), BFItems.SPONGEKIN_SEEDS.get(), 1, GristmillBookCategory.MINERALS)
                .group("spongekin_seeds")
                .copyPrimaryToSecondary()
                .unlockedBy(getHasName(BFItems.SPONGEKIN_SLICE.get()), has(BFItems.SPONGEKIN_SLICE.get()))
                .save(exporter);
        MillingRecipeBuilder.create(Items.WHEAT, BFItems.FLOUR.get(), 2, GristmillBookCategory.MATERIALS)
                .group("flour")
                .secondaryResult(BFItems.PLANT_MEAL.get(), 1, GristmillBookCategory.MATERIALS)
                .secondaryGroup(plantMeal)
                .unlockedBy(getHasName(Items.WHEAT), has(Items.WHEAT))
                .save(exporter);
        MillingRecipeBuilder.create(BFItems.MAIZE.get(), BFItems.FLOUR.get(), 2, GristmillBookCategory.MATERIALS)
                .group("flour")
                .secondaryResult(BFItems.PLANT_MEAL.get(), 1, GristmillBookCategory.MATERIALS)
                .secondaryGroup(plantMeal)
                .unlockedBy(getHasName(BFItems.MAIZE.get()), has(BFItems.MAIZE.get()))
                .save(exporter);
        MillingRecipeBuilder.create(Items.GRANITE, BFItems.FELDSPAR.get(), 1, GristmillBookCategory.MINERALS)
                .group("feldspar")
                .copyPrimaryToSecondary()
                .unlockedBy(getHasName(Items.GRANITE), has(Items.GRANITE))
                .save(exporter);
        MillingRecipeBuilder.create(Items.ANDESITE, BFItems.FELDSPAR.get(), 1, GristmillBookCategory.MINERALS)
                .group("feldspar")
                .copyPrimaryToSecondary()
                .unlockedBy(getHasName(Items.ANDESITE), has(Items.ANDESITE))
                .save(exporter);
        MillingRecipeBuilder.create(Items.DIORITE, BFItems.FELDSPAR.get(), 1, GristmillBookCategory.MINERALS)
                .group("feldspar")
                .copyPrimaryToSecondary()
                .unlockedBy(getHasName(Items.DIORITE), has(Items.DIORITE))
                .save(exporter);
        MillingRecipeBuilder.create(Items.TUFF, BFItems.FELDSPAR.get(), 1, GristmillBookCategory.MINERALS)
                .group("feldspar")
                .copyPrimaryToSecondary()
                .unlockedBy(getHasName(Items.TUFF), has(Items.TUFF))
                .save(exporter);
        MillingRecipeBuilder.create(Items.GLOWSTONE, Items.GLOWSTONE_DUST, 2, GristmillBookCategory.MINERALS)
                .group("glowstone")
                .copyPrimaryToSecondary()
                .unlockedBy(getHasName(Items.GLOWSTONE), has(Items.GLOWSTONE))
                .save(exporter);
        MillingRecipeBuilder.create(BFItems.COCONUT.get(), BFItems.COCONUT_COIR.get(), 2, GristmillBookCategory.MATERIALS)
                .group("coconut_coir")
                .secondaryResult(BFItems.PLANT_MEAL.get(), 1, GristmillBookCategory.MATERIALS)
                .secondaryGroup(plantMeal)
                .unlockedBy(getHasName(BFItems.COCONUT.get()), has(BFItems.COCONUT.get()))
                .save(exporter);
        MillingRecipeBuilder.create(Items.BONE, Items.BONE_MEAL, 2, GristmillBookCategory.MATERIALS)
                .group("bone_meal")
                .copyPrimaryToSecondary()
                .unlockedBy(getHasName(Items.BONE), has(Items.BONE))
                .save(exporter);
        MillingRecipeBuilder.create(Items.SUGAR_CANE, Items.SUGAR, 2, GristmillBookCategory.MATERIALS)
                .group("sugar")
                .secondaryResult(BFItems.PLANT_MEAL.get(), 1, GristmillBookCategory.MATERIALS)
                .secondaryGroup(plantMeal)
                .unlockedBy(getHasName(Items.SUGAR_CANE), has(Items.SUGAR_CANE))
                .save(exporter);
        MillingRecipeBuilder.create(Items.AMETHYST_BLOCK, Items.AMETHYST_SHARD, 1, GristmillBookCategory.MINERALS)
                .group("amethyst_shard")
                .copyPrimaryToSecondary()
                .unlockedBy(getHasName(Items.AMETHYST_BLOCK), has(Items.AMETHYST_BLOCK))
                .save(exporter);
        MillingRecipeBuilder.create(Items.COAL_ORE, Items.COAL, 1, GristmillBookCategory.MINERALS)
                .group("coal")
                .copyPrimaryToSecondary()
                .unlockedBy(getHasName(Items.COAL_ORE), has(Items.COAL_ORE))
                .save(exporter);
        MillingRecipeBuilder.create(Items.DEEPSLATE_COAL_ORE, Items.COAL, 1, GristmillBookCategory.MINERALS)
                .group("coal")
                .copyPrimaryToSecondary()
                .unlockedBy(getHasName(Items.DEEPSLATE_COAL_ORE), has(Items.DEEPSLATE_COAL_ORE))
                .save(exporter);
        MillingRecipeBuilder.create(Items.IRON_ORE, Items.RAW_IRON, 1, GristmillBookCategory.MINERALS)
                .group("iron")
                .copyPrimaryToSecondary()
                .unlockedBy(getHasName(Items.IRON_ORE), has(Items.IRON_ORE))
                .save(exporter);
        MillingRecipeBuilder.create(Items.DEEPSLATE_IRON_ORE, Items.RAW_IRON, 1, GristmillBookCategory.MINERALS)
                .group("iron")
                .copyPrimaryToSecondary()
                .unlockedBy(getHasName(Items.DEEPSLATE_IRON_ORE), has(Items.DEEPSLATE_IRON_ORE))
                .save(exporter);
        MillingRecipeBuilder.create(Items.COPPER_ORE, Items.RAW_COPPER, 3, GristmillBookCategory.MINERALS)
                .group("copper")
                .copyPrimaryToSecondary()
                .unlockedBy(getHasName(Items.COPPER_ORE), has(Items.COPPER_ORE))
                .save(exporter);
        MillingRecipeBuilder.create(Items.DEEPSLATE_COPPER_ORE, Items.RAW_COPPER, 3, GristmillBookCategory.MINERALS)
                .group("copper")
                .copyPrimaryToSecondary()
                .unlockedBy(getHasName(Items.DEEPSLATE_COPPER_ORE), has(Items.DEEPSLATE_COPPER_ORE))
                .save(exporter);
        MillingRecipeBuilder.create(Items.REDSTONE_ORE, Items.REDSTONE, 3, GristmillBookCategory.MINERALS)
                .group("redstone")
                .copyPrimaryToSecondary()
                .unlockedBy(getHasName(Items.REDSTONE_ORE), has(Items.REDSTONE_ORE))
                .save(exporter);
        MillingRecipeBuilder.create(Items.DEEPSLATE_REDSTONE_ORE, Items.REDSTONE, 3, GristmillBookCategory.MINERALS)
                .group("redstone")
                .copyPrimaryToSecondary()
                .unlockedBy(getHasName(Items.DEEPSLATE_REDSTONE_ORE), has(Items.DEEPSLATE_REDSTONE_ORE))
                .save(exporter);
        MillingRecipeBuilder.create(Items.LAPIS_ORE, Items.LAPIS_LAZULI, 3, GristmillBookCategory.MINERALS)
                .group("lapis")
                .copyPrimaryToSecondary()
                .unlockedBy(getHasName(Items.LAPIS_ORE), has(Items.LAPIS_ORE))
                .save(exporter);
        MillingRecipeBuilder.create(Items.DEEPSLATE_LAPIS_ORE, Items.LAPIS_LAZULI, 3, GristmillBookCategory.MINERALS)
                .group("lapis")
                .copyPrimaryToSecondary()
                .unlockedBy(getHasName(Items.DEEPSLATE_LAPIS_ORE), has(Items.DEEPSLATE_LAPIS_ORE))
                .save(exporter);
        MillingRecipeBuilder.create(Items.GOLD_ORE, Items.RAW_GOLD, 1, GristmillBookCategory.MINERALS)
                .group("gold")
                .copyPrimaryToSecondary()
                .unlockedBy(getHasName(Items.GOLD_ORE), has(Items.GOLD_ORE))
                .save(exporter);
        MillingRecipeBuilder.create(Items.DEEPSLATE_GOLD_ORE, Items.RAW_GOLD, 1, GristmillBookCategory.MINERALS)
                .group("gold")
                .copyPrimaryToSecondary()
                .unlockedBy(getHasName(Items.DEEPSLATE_GOLD_ORE), has(Items.DEEPSLATE_GOLD_ORE))
                .save(exporter);
        MillingRecipeBuilder.create(Items.DIAMOND_ORE, Items.DIAMOND, 1, GristmillBookCategory.MINERALS)
                .group("diamond")
                .copyPrimaryToSecondary()
                .unlockedBy(getHasName(Items.DIAMOND_ORE), has(Items.DIAMOND_ORE))
                .save(exporter);
        MillingRecipeBuilder.create(Items.DEEPSLATE_DIAMOND_ORE, Items.DIAMOND, 1, GristmillBookCategory.MINERALS)
                .group("diamond")
                .copyPrimaryToSecondary()
                .unlockedBy(getHasName(Items.DEEPSLATE_DIAMOND_ORE), has(Items.DEEPSLATE_DIAMOND_ORE))
                .save(exporter);
        MillingRecipeBuilder.create(Items.EMERALD_ORE, Items.EMERALD, 2, GristmillBookCategory.MINERALS)
                .group("emerald")
                .copyPrimaryToSecondary()
                .unlockedBy(getHasName(Items.EMERALD_ORE), has(Items.EMERALD_ORE))
                .save(exporter);
        MillingRecipeBuilder.create(Items.DEEPSLATE_EMERALD_ORE, Items.EMERALD, 2, GristmillBookCategory.MINERALS)
                .group("emerald")
                .copyPrimaryToSecondary()
                .unlockedBy(getHasName(Items.DEEPSLATE_EMERALD_ORE), has(Items.DEEPSLATE_EMERALD_ORE))
                .save(exporter);
        MillingRecipeBuilder.create(Items.NETHER_QUARTZ_ORE, Items.QUARTZ, 2, GristmillBookCategory.MINERALS)
                .group("nether_quartz")
                .copyPrimaryToSecondary()
                .unlockedBy(getHasName(Items.NETHER_QUARTZ_ORE), has(Items.NETHER_QUARTZ_ORE))
                .save(exporter);
        MillingRecipeBuilder.create(Items.NETHER_GOLD_ORE, Items.GOLD_NUGGET, 4, GristmillBookCategory.MINERALS)
                .group("gold_nugget")
                .copyPrimaryToSecondary()
                .unlockedBy(getHasName(Items.NETHER_GOLD_ORE), has(Items.NETHER_GOLD_ORE))
                .save(exporter);
        MillingRecipeBuilder.create(Items.SANDSTONE, Items.SAND, 2, GristmillBookCategory.MINERALS)
                .group("sand")
                .copyPrimaryToSecondary()
                .unlockedBy(getHasName(Items.SANDSTONE), has(Items.SANDSTONE))
                .save(exporter);
        MillingRecipeBuilder.create(Items.RED_SANDSTONE, Items.RED_SAND, 2, GristmillBookCategory.MINERALS)
                .group("red_sand")
                .copyPrimaryToSecondary()
                .unlockedBy(getHasName(Items.RED_SANDSTONE), has(Items.RED_SANDSTONE))
                .save(exporter);
        MillingRecipeBuilder.create(Items.SHORT_GRASS, BFItems.GRASS_SEEDS.get(), 1, GristmillBookCategory.MATERIALS)
                .group("grass_seeds")
                .copyPrimaryToSecondary()
                .unlockedBy(getHasName(Items.SHORT_GRASS), has(Items.SHORT_GRASS))
                .save(exporter);
        MillingRecipeBuilder.create(Items.ICE, Items.SNOWBALL, 2, GristmillBookCategory.MINERALS)
                .group("snow")
                .copyPrimaryToSecondary()
                .unlockedBy(getHasName(Items.ICE), has(Items.ICE))
                .save(exporter);
        MillingRecipeBuilder.create(Items.PACKED_ICE, Items.SNOWBALL, 4, GristmillBookCategory.MINERALS)
                .group("snow")
                .copyPrimaryToSecondary()
                .unlockedBy(getHasName(Items.PACKED_ICE), has(Items.PACKED_ICE))
                .save(exporter);
        MillingRecipeBuilder.create(Items.BLUE_ICE, Items.SNOWBALL, 4, GristmillBookCategory.MINERALS)
                .group("snow")
                .copyPrimaryToSecondary()
                .unlockedBy(getHasName(Items.BLUE_ICE), has(Items.BLUE_ICE))
                .save(exporter);
        MillingRecipeBuilder.create(BFBlocks.PRISMARINE_BLOSSOM.get().asItem(), Items.PRISMARINE_SHARD, 4, GristmillBookCategory.MINERALS)
                .group("prismarine_shard")
                .secondaryResult(Items.PRISMARINE_CRYSTALS, 4, GristmillBookCategory.MINERALS)
                .secondaryGroup("prismarine_crystals")
                .unlockedBy(getHasName(BFBlocks.PRISMARINE_BLOSSOM.get()), has(BFBlocks.PRISMARINE_BLOSSOM.get()))
                .save(exporter);

        // Milling recipes dyes items
        // Yellow
        MillingRecipeBuilder.create(Items.DANDELION, Items.YELLOW_DYE, 1, GristmillBookCategory.MATERIALS)
                .group("yellow_dye")
                .copyPrimaryToSecondary()
                .unlockedBy(getHasName(Items.DANDELION), has(Items.DANDELION))
                .save(exporter);
        MillingRecipeBuilder.create(Items.SUNFLOWER, Items.YELLOW_DYE, 2, GristmillBookCategory.MATERIALS)
                .group("yellow_dye")
                .copyPrimaryToSecondary()
                .unlockedBy(getHasName(Items.SUNFLOWER), has(Items.SUNFLOWER))
                .save(exporter);
        MillingRecipeBuilder.create(BFBlocks.HONEYSUCKLE.get().asItem(), Items.YELLOW_DYE, 1, GristmillBookCategory.MATERIALS)
                .group("yellow_dye")
                .copyPrimaryToSecondary()
                .unlockedBy(getHasName(BFBlocks.HONEYSUCKLE.get()), has(BFBlocks.HONEYSUCKLE.get()))
                .save(exporter);
        // Red
        MillingRecipeBuilder.create(BFItems.TEA_BERRIES.get().asItem(), Items.RED_DYE, 1, GristmillBookCategory.MATERIALS)
                .group("red_dye")
                .copyPrimaryToSecondary()
                .unlockedBy(getHasName(BFItems.TEA_BERRIES.get()), has(BFItems.TEA_BERRIES.get()))
                .save(exporter);
        MillingRecipeBuilder.create(Items.BEETROOT, Items.RED_DYE, 1, GristmillBookCategory.MATERIALS)
                .group("red_dye")
                .secondaryResult(BFItems.PLANT_MEAL.get(), 1, GristmillBookCategory.MATERIALS)
                .secondaryGroup(plantMeal)
                .unlockedBy(getHasName(Items.BEETROOT), has(Items.BEETROOT))
                .save(exporter);
        MillingRecipeBuilder.create(Items.POPPY, Items.RED_DYE, 1, GristmillBookCategory.MATERIALS)
                .group("red_dye")
                .copyPrimaryToSecondary()
                .unlockedBy(getHasName(Items.POPPY), has(Items.POPPY))
                .save(exporter);
        MillingRecipeBuilder.create(Items.ROSE_BUSH, Items.RED_DYE, 2, GristmillBookCategory.MATERIALS)
                .group("red_dye")
                .copyPrimaryToSecondary()
                .unlockedBy(getHasName(Items.ROSE_BUSH), has(Items.ROSE_BUSH))
                .save(exporter);
        MillingRecipeBuilder.create(Items.RED_TULIP, Items.RED_DYE, 1, GristmillBookCategory.MATERIALS)
                .group("red_dye")
                .copyPrimaryToSecondary()
                .unlockedBy(getHasName(Items.RED_TULIP), has(Items.RED_TULIP))
                .save(exporter);
        // Cyan
        MillingRecipeBuilder.create(Items.PITCHER_PLANT, Items.CYAN_DYE, 2, GristmillBookCategory.MATERIALS)
                .group("cyan_dye")
                .copyPrimaryToSecondary()
                .unlockedBy(getHasName(Items.PITCHER_PLANT), has(Items.PITCHER_PLANT))
                .save(exporter);
        // Magenta
        MillingRecipeBuilder.create(Items.ALLIUM, Items.MAGENTA_DYE, 1, GristmillBookCategory.MATERIALS)
                .group("magenta_dye")
                .copyPrimaryToSecondary()
                .unlockedBy(getHasName(Items.ALLIUM), has(Items.ALLIUM))
                .save(exporter);
        MillingRecipeBuilder.create(Items.LILAC, Items.MAGENTA_DYE, 2, GristmillBookCategory.MATERIALS)
                .group("magenta_dye")
                .copyPrimaryToSecondary()
                .unlockedBy(getHasName(Items.LILAC), has(Items.LILAC))
                .save(exporter);
        // White
        MillingRecipeBuilder.create(Items.LILY_OF_THE_VALLEY, Items.WHITE_DYE, 1, GristmillBookCategory.MATERIALS)
                .group("white_dye")
                .copyPrimaryToSecondary()
                .unlockedBy(getHasName(Items.LILY_OF_THE_VALLEY), has(Items.LILY_OF_THE_VALLEY))
                .save(exporter);
        // Orange
        MillingRecipeBuilder.create(Items.TORCHFLOWER, Items.ORANGE_DYE, 1, GristmillBookCategory.MATERIALS)
                .group("orange_dye")
                .copyPrimaryToSecondary()
                .unlockedBy(getHasName(Items.TORCHFLOWER), has(Items.TORCHFLOWER))
                .save(exporter);
        MillingRecipeBuilder.create(Items.ORANGE_TULIP, Items.ORANGE_DYE, 1, GristmillBookCategory.MATERIALS)
                .group("orange_dye")
                .copyPrimaryToSecondary()
                .unlockedBy(getHasName(Items.ORANGE_TULIP), has(Items.ORANGE_TULIP))
                .save(exporter);
        // Light Gray
        MillingRecipeBuilder.create(BFBlocks.CHAMOMILE_FLOWERS.get().asItem(), Items.LIGHT_GRAY_DYE, 1, GristmillBookCategory.MATERIALS)
                .group("light_gray_dye")
                .copyPrimaryToSecondary()
                .unlockedBy(getHasName(BFBlocks.CHAMOMILE_FLOWERS.get()), has(BFBlocks.CHAMOMILE_FLOWERS.get()))
                .save(exporter);
        MillingRecipeBuilder.create(Items.OXEYE_DAISY, Items.LIGHT_GRAY_DYE, 1, GristmillBookCategory.MATERIALS)
                .group("light_gray_dye")
                .copyPrimaryToSecondary()
                .unlockedBy(getHasName(Items.OXEYE_DAISY), has(Items.OXEYE_DAISY))
                .save(exporter);
        MillingRecipeBuilder.create(Items.AZURE_BLUET, Items.LIGHT_GRAY_DYE, 1, GristmillBookCategory.MATERIALS)
                .group("light_gray_dye")
                .copyPrimaryToSecondary()
                .unlockedBy(getHasName(Items.AZURE_BLUET), has(Items.AZURE_BLUET))
                .save(exporter);
        MillingRecipeBuilder.create(Items.WHITE_TULIP, Items.LIGHT_GRAY_DYE, 1, GristmillBookCategory.MATERIALS)
                .group("light_gray_dye")
                .copyPrimaryToSecondary()
                .unlockedBy(getHasName(Items.WHITE_TULIP), has(Items.WHITE_TULIP))
                .save(exporter);
        // Blue
        MillingRecipeBuilder.create(BFItems.LAPISBERRIES.get(), Items.BLUE_DYE, 1, GristmillBookCategory.MATERIALS)
                .group("blue_dye")
                .secondaryResult(BFItems.PLANT_MEAL.get(), 1, GristmillBookCategory.MATERIALS)
                .secondaryGroup(plantMeal)
                .unlockedBy(getHasName(BFItems.LAPISBERRIES.get()), has(BFItems.LAPISBERRIES.get()))
                .save(exporter);
        MillingRecipeBuilder.create(Items.CORNFLOWER, Items.BLUE_DYE, 1, GristmillBookCategory.MATERIALS)
                .group("blue_dye")
                .copyPrimaryToSecondary()
                .unlockedBy(getHasName(Items.CORNFLOWER), has(Items.CORNFLOWER))
                .save(exporter);
        // Pink
        MillingRecipeBuilder.create(Items.PINK_PETALS, Items.PINK_DYE, 1, GristmillBookCategory.MATERIALS)
                .group("pink_dye")
                .copyPrimaryToSecondary()
                .unlockedBy(getHasName(Items.PINK_PETALS), has(Items.PINK_PETALS))
                .save(exporter);
        MillingRecipeBuilder.create(Items.PINK_TULIP, Items.PINK_DYE, 1, GristmillBookCategory.MATERIALS)
                .group("pink_dye")
                .copyPrimaryToSecondary()
                .unlockedBy(getHasName(Items.PINK_TULIP), has(Items.PINK_TULIP))
                .save(exporter);
        MillingRecipeBuilder.create(Items.PEONY, Items.PINK_DYE, 2, GristmillBookCategory.MATERIALS)
                .group("pink_dye")
                .copyPrimaryToSecondary()
                .unlockedBy(getHasName(Items.PEONY), has(Items.PEONY))
                .save(exporter);
        // Light Blue
        MillingRecipeBuilder.create(Items.BLUE_ORCHID, Items.LIGHT_BLUE_DYE, 1, GristmillBookCategory.MATERIALS)
                .group("light_blue_dye")
                .copyPrimaryToSecondary()
                .unlockedBy(getHasName(Items.BLUE_ORCHID), has(Items.BLUE_ORCHID))
                .save(exporter);
        // Purple
        MillingRecipeBuilder.create(BFBlocks.VIOLET_BELLFLOWER.get().asItem(), Items.PURPLE_DYE, 1, GristmillBookCategory.MATERIALS)
                .group("purple_dye")
                .copyPrimaryToSecondary()
                .unlockedBy(getHasName(BFBlocks.VIOLET_BELLFLOWER.get()), has(BFBlocks.VIOLET_BELLFLOWER.get()))
                .save(exporter);
        // Brown
        MillingRecipeBuilder.create(Items.COCOA_BEANS, Items.BROWN_DYE, 1, GristmillBookCategory.MATERIALS)
                .group("brown_dye")
                .copyPrimaryToSecondary()
                .unlockedBy(getHasName(Items.COCOA_BEANS), has(Items.COCOA_BEANS))
                .save(exporter);
        // Green
        MillingRecipeBuilder.create(BFItems.TEA_LEAVES.get(), Items.GREEN_DYE, 1, GristmillBookCategory.MATERIALS)
                .group("green_dye")
                .copyPrimaryToSecondary()
                .unlockedBy(getHasName(BFItems.TEA_LEAVES.get()), has(BFItems.TEA_LEAVES.get()))
                .save(exporter);
        // Black
        MillingRecipeBuilder.create(BFItems.DRIED_TEA_LEAVES.get(), Items.BLACK_DYE, 1, GristmillBookCategory.MATERIALS)
                .group("black_dye")
                .copyPrimaryToSecondary()
                .unlockedBy(getHasName(BFItems.DRIED_TEA_LEAVES.get()), has(BFItems.DRIED_TEA_LEAVES.get()))
                .save(exporter);
        MillingRecipeBuilder.create(Items.WITHER_ROSE, Items.BLACK_DYE, 1, GristmillBookCategory.MATERIALS)
                .group("black_dye")
                .copyPrimaryToSecondary()
                .unlockedBy(getHasName(Items.WITHER_ROSE), has(Items.WITHER_ROSE))
                .save(exporter);
    }

    private void stonecutting(RecipeOutput exporter) {
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, BFBlocks.CUT_FELDSPAR_BLOCK.get(), BFBlocks.FELDSPAR_BLOCK.get(), 1);
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, BFBlocks.FELDSPAR_BRICKS.get(), BFBlocks.FELDSPAR_BLOCK.get(), 1);
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, BFBlocks.FELDSPAR_BRICK_STAIRS.get(), BFBlocks.FELDSPAR_BLOCK.get(), 1);
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, BFBlocks.FELDSPAR_BRICK_SLAB.get(), BFBlocks.FELDSPAR_BLOCK.get(), 2);
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, BFBlocks.FELDSPAR_BRICK_WALL.get(), BFBlocks.FELDSPAR_BLOCK.get(), 1);
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, BFBlocks.FELDSPAR_BRICKS.get(), BFBlocks.CUT_FELDSPAR_BLOCK.get(), 1);
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, BFBlocks.FELDSPAR_BRICK_STAIRS.get(), BFBlocks.CUT_FELDSPAR_BLOCK.get(), 1);
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, BFBlocks.FELDSPAR_BRICK_SLAB.get(), BFBlocks.CUT_FELDSPAR_BLOCK.get(), 2);
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, BFBlocks.FELDSPAR_BRICK_WALL.get(), BFBlocks.CUT_FELDSPAR_BLOCK.get(), 1);
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, BFBlocks.FELDSPAR_BRICK_STAIRS.get(), BFBlocks.FELDSPAR_BRICKS.get(), 1);
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, BFBlocks.FELDSPAR_BRICK_SLAB.get(), BFBlocks.FELDSPAR_BRICKS.get(), 2);
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, BFBlocks.FELDSPAR_BRICK_WALL.get(), BFBlocks.FELDSPAR_BRICKS.get(), 1);

        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, BFBlocks.CERAMIC_TILE_STAIRS.get(), BFBlocks.CERAMIC_TILES.get(), 1);
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, BFBlocks.CERAMIC_TILE_SLAB.get(), BFBlocks.CERAMIC_TILES.get(), 2);
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, BFBlocks.CHECKERED_CERAMIC_TILE_STAIRS.get(), BFBlocks.CHECKERED_CERAMIC_TILES.get(), 1);
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, BFBlocks.CHECKERED_CERAMIC_TILE_SLAB.get(), BFBlocks.CHECKERED_CERAMIC_TILES.get(), 2);
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, BFBlocks.CERAMIC_TILE_PILLAR.get(), BFBlocks.CERAMIC_TILES.get(), 1);

        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, BFBlocks.CERAMIC_MOSAIC.get(), BFBlocks.CERAMIC_TILES.get(), 1);
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, BFBlocks.CERAMIC_MOSAIC_STAIRS.get(), BFBlocks.CERAMIC_TILES.get(), 1);
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, BFBlocks.CERAMIC_MOSAIC_SLAB.get(), BFBlocks.CERAMIC_TILES.get(), 2);
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, BFBlocks.CERAMIC_MOSAIC_STAIRS.get(), BFBlocks.CERAMIC_MOSAIC.get(), 1);
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, BFBlocks.CERAMIC_MOSAIC_SLAB.get(), BFBlocks.CERAMIC_MOSAIC.get(), 2);
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, BFBlocks.CHECKERED_CERAMIC_MOSAIC.get(), BFBlocks.CHECKERED_CERAMIC_TILES.get(), 1);
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, BFBlocks.CHECKERED_CERAMIC_MOSAIC_STAIRS.get(), BFBlocks.CHECKERED_CERAMIC_TILES.get(), 1);
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, BFBlocks.CHECKERED_CERAMIC_MOSAIC_SLAB.get(), BFBlocks.CHECKERED_CERAMIC_TILES.get(), 2);
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, BFBlocks.CHECKERED_CERAMIC_MOSAIC_STAIRS.get(), BFBlocks.CHECKERED_CERAMIC_MOSAIC.get(), 1);
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, BFBlocks.CHECKERED_CERAMIC_MOSAIC_SLAB.get(), BFBlocks.CHECKERED_CERAMIC_MOSAIC.get(), 2);
    }

    private void ceramicCrafting(RecipeOutput exporter) {
        offerCeramicUndyingRecipe(exporter, BFBlocks.CERAMIC_TILES.get());
        offerCeramicUndyingRecipe(exporter, BFBlocks.CERAMIC_TILE_STAIRS.get());
        offerCeramicUndyingRecipe(exporter, BFBlocks.CERAMIC_TILE_SLAB.get());
        offerCeramicUndyingRecipe(exporter, BFBlocks.CRACKED_CERAMIC_TILES.get());
        offerCeramicUndyingRecipe(exporter, BFBlocks.CHECKERED_CERAMIC_TILES.get(), BFBlocks.CERAMIC_TILES.get());
        offerCeramicUndyingRecipe(exporter, BFBlocks.CHECKERED_CERAMIC_TILE_STAIRS.get(), BFBlocks.CERAMIC_TILE_STAIRS.get());
        offerCeramicUndyingRecipe(exporter, BFBlocks.CHECKERED_CERAMIC_TILE_SLAB.get(), BFBlocks.CERAMIC_TILE_SLAB.get());
        offerCeramicUndyingRecipe(exporter, BFBlocks.CRACKED_CHECKERED_CERAMIC_TILES.get(), BFBlocks.CRACKED_CERAMIC_TILES.get());
        offerCeramicUndyingRecipe(exporter, BFBlocks.CERAMIC_TILE_PILLAR.get());
        offerCeramicUndyingRecipe(exporter, BFBlocks.CERAMIC_MOSAIC.get());
        offerCeramicUndyingRecipe(exporter, BFBlocks.CERAMIC_MOSAIC_STAIRS.get());
        offerCeramicUndyingRecipe(exporter, BFBlocks.CERAMIC_MOSAIC_SLAB.get());
        offerCeramicUndyingRecipe(exporter, BFBlocks.CHECKERED_CERAMIC_MOSAIC.get(), BFBlocks.CERAMIC_MOSAIC.get());
        offerCeramicUndyingRecipe(exporter, BFBlocks.CHECKERED_CERAMIC_MOSAIC_STAIRS.get(), BFBlocks.CERAMIC_MOSAIC_STAIRS.get());
        offerCeramicUndyingRecipe(exporter, BFBlocks.CHECKERED_CERAMIC_MOSAIC_SLAB.get(), BFBlocks.CERAMIC_MOSAIC_SLAB.get());
        offerCeramicUndyingRecipe(exporter, BFBlocks.CERAMIC_PRESSURE_PLATE.get());
        offerCeramicUndyingRecipe(exporter, BFBlocks.CERAMIC_BUTTON.get());
        offerCeramicUndyingRecipe(exporter, BFBlocks.CERAMIC_DISH.get());
        offerCeramicUndyingRecipe(exporter, BFBlocks.CERAMIC_FLOWER_POT.get());
        offerCeramicUndyingRecipe(exporter, BFBlocks.CERAMIC_DOOR.get());
        offerCeramicUndyingRecipe(exporter, BFBlocks.CERAMIC_TRAPDOOR.get());
        offerCeramicUndyingRecipe(exporter, BFBlocks.CERAMIC_LEVER.get());
        offerCeramicUndyingRecipe(exporter, BFBlocks.CERAMIC_CHEST.get());
        offerCeramicUndyingRecipe(exporter, BFItems.ARTISAN_BRUSH.get());
    }

    ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////

    public static void offerCandiedFruitRecipe(RecipeOutput exporter, ItemLike input, ItemLike output, int count) {
        ShapelessRecipeBuilder.shapeless(RecipeCategory.FOOD, output, count)
                .requires(input)
                .requires(BFItemTags.SUGAR_INGREDIENTS)
                .unlockedBy(getHasName(input), has(input))
                .save(exporter);
    }

    public static void offerCandiedFruitRecipe(RecipeOutput exporter, ItemLike input, TagKey<Item> tag, ItemLike output, int count) {
        ShapelessRecipeBuilder.shapeless(RecipeCategory.FOOD, output, count)
                .requires(tag)
                .requires(BFItemTags.SUGAR_INGREDIENTS)
                .unlockedBy(getHasName(input), has(tag))
                .save(exporter);
    }

    public static void offerCeramicUndyingRecipe(RecipeOutput exporter, ItemLike item) {
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, item, 1).requires(item)
                .unlockedBy("has_item", has(item)).save(exporter, getDefaultRecipeId(item) + "_undying");
    }

    public static void offerCeramicUndyingRecipe(RecipeOutput exporter, ItemLike input, ItemLike output) {
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, output, 1).requires(input)
                .unlockedBy("has_item", has(input)).save(exporter, getDefaultRecipeId(input) + "_undying");
    }

    public static void offerPicketsRecipe(RecipeOutput exporter, ItemLike output, ItemLike input) {
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, output, 4).define('#', input).define('S', Items.STICK)
                .pattern("#S#").unlockedBy("has_planks", has(input)).save(exporter);
    }

    public static void offerPicketsRecipe(RecipeOutput exporter, ItemLike output, ResourceLocation input) {
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, output, 4).define('#', BuiltInRegistries.ITEM.get(input)).define('S', Items.STICK)
                .pattern("#S#").unlockedBy("has_planks", has(BuiltInRegistries.ITEM.get(input))).save(exporter);
    }
    public static void offerTeaRecipes(RecipeOutput exporter, ItemLike teaBottle, ItemLike teaCandle, ItemLike teaBlendItem) {
        ShapelessRecipeBuilder.shapeless(RecipeCategory.FOOD, teaBottle)
                .requires(teaBlendItem, 1)
                .requires(BFItems.WATER_CUP.get())
                .unlockedBy(getHasName(teaBlendItem), has(teaBlendItem))
                .save(exporter);
        ShapedRecipeBuilder.shaped(RecipeCategory.DECORATIONS, teaCandle, 1)
                .define('S', Items.STRING)
                .define('H', Items.HONEYCOMB)
                .define('#', teaBlendItem)
                .pattern("S")
                .pattern("H")
                .pattern("#")
                .unlockedBy(getHasName(Items.HONEYCOMB), has(Items.HONEYCOMB))
                .unlockedBy("has_tea_blend", has(teaBlendItem))
                .save(exporter);
    }
    public static void offerCompoteCupRecipe(RecipeOutput exporter, ItemLike output, ItemLike input) {
        ShapelessRecipeBuilder.shapeless(RecipeCategory.FOOD, output)
                .requires(input, 2)
                .requires(BFItems.CITRUS_ESSENCE.get())
                .requires(BFItems.CUP.get())
                .unlockedBy(getHasName(BFItems.CUP.get()), has(BFItems.CUP.get()))
                .unlockedBy(getHasName(input), has(input))
                .save(exporter);
    }
    public static void offerCompoteCupRecipe(RecipeOutput exporter, ItemLike output, TagKey<Item> tag, ItemLike input) {
        ShapelessRecipeBuilder.shapeless(RecipeCategory.FOOD, output)
                .requires(tag)
                .requires(tag)
                .requires(BFItems.CITRUS_ESSENCE.get())
                .requires(BFItems.CUP.get())
                .unlockedBy(getHasName(BFItems.CUP.get()), has(BFItems.CUP.get()))
                .unlockedBy(getHasName(input), has(tag))
                .save(exporter);
    }
    public static void offerCandyRecipe(RecipeOutput exporter, ItemLike output, ItemLike input) {
        ShapelessRecipeBuilder.shapeless(RecipeCategory.FOOD, output)
                .requires(input)
                .requires(Items.SUGAR)
                .unlockedBy(getHasName(Items.SUGAR), has(Items.SUGAR))
                .unlockedBy(getHasName(input), has(input))
                .save(exporter);
    }
    public static void offerCandyRecipe(RecipeOutput exporter, ItemLike output, TagKey<Item> tag, ItemLike input) {
        ShapelessRecipeBuilder.shapeless(RecipeCategory.FOOD, output)
                .requires(tag)
                .requires(Items.SUGAR)
                .unlockedBy(getHasName(Items.SUGAR), has(Items.SUGAR))
                .unlockedBy(getHasName(input), has(tag))
                .save(exporter);
    }
    public static void offerJackOStrawRecipes(RecipeOutput exporter, ItemLike output, ItemLike wool) {
        ShapelessRecipeBuilder.shapeless(RecipeCategory.DECORATIONS, output)
                .requires(BFItems.SUN_HAT.get())
                .requires(Items.CARVED_PUMPKIN)
                .requires(wool)
                .requires(Items.STICK)
                .unlockedBy(getHasName(wool), has(wool))
                .unlockedBy(getHasName(Items.CARVED_PUMPKIN), has(Items.CARVED_PUMPKIN))
                .unlockedBy(getHasName(BFItems.SUN_HAT.get()), has(BFItems.SUN_HAT.get()))
                .save(exporter, getDefaultRecipeId(output) + "_with_carved_pumpkin");
        ShapelessRecipeBuilder.shapeless(RecipeCategory.DECORATIONS, output)
                .requires(BFItems.SUN_HAT.get())
                .requires(Items.PUMPKIN)
                .requires(wool)
                .requires(Items.STICK)
                .unlockedBy(getHasName(wool), has(wool))
                .unlockedBy(getHasName(Items.PUMPKIN), has(Items.PUMPKIN))
                .unlockedBy(getHasName(BFItems.SUN_HAT.get()), has(BFItems.SUN_HAT.get()))
                .save(exporter, getDefaultRecipeId(output) + "_with_pumpkin");
    }

    public static void offerTartAndPieRecipe(RecipeOutput exporter, ItemLike output, ItemLike input) {
        ShapelessRecipeBuilder.shapeless(RecipeCategory.FOOD, output)
                .requires(input)
                .requires(BFItemTags.C_FLOUR)
                .requires(Items.EGG)
                .requires(Items.SUGAR)
                .unlockedBy(getHasName(BFItems.FLOUR.get()), has(BFItemTags.C_FLOUR))
                .unlockedBy(getHasName(Items.EGG), has(Items.EGG))
                .unlockedBy(getHasName(input), has(input))
                .save(exporter);
    }

    public static void offerTartAndPieRecipe(RecipeOutput exporter, ItemLike output, TagKey<Item> tag, ItemLike input) {
        ShapelessRecipeBuilder.shapeless(RecipeCategory.FOOD, output)
                .requires(tag)
                .requires(BFItemTags.C_FLOUR)
                .requires(Items.EGG)
                .requires(Items.SUGAR)
                .unlockedBy(getHasName(BFItems.FLOUR.get()), has(BFItemTags.C_FLOUR))
                .unlockedBy(getHasName(Items.EGG), has(Items.EGG))
                .unlockedBy(getHasName(input), has(tag))
                .save(exporter);
    }

    public static void offerFermentingRecipe(RecipeOutput exporter, ItemLike input, ItemLike output, int count, int particleColor) {
        FermentingRecipeBuilder.create(Ingredient.of(input.asItem()), output, count, particleColor)
                .unlockedBy(getHasName(input), has(input))
                .save(exporter, ResourceLocation.fromNamespaceAndPath(BountifulFares.MOD_ID, BuiltInRegistries.ITEM.getKey(output.asItem()).getPath() + "_from_fermenting_" + BuiltInRegistries.ITEM.getKey(input.asItem()).getPath()));
    }

    public static void offerFermentingRecipe(RecipeOutput exporter, TagKey<Item> input, ItemLike output, int count, int particleColor) {
        FermentingRecipeBuilder.create(Ingredient.of(input), output, count, particleColor)
                .unlockedBy("has_ingredient", has(input))
                .save(exporter, ResourceLocation.fromNamespaceAndPath(BountifulFares.MOD_ID, BuiltInRegistries.ITEM.getKey(output.asItem()).getPath() + "_from_fermenting_" + input.location().getPath()));
    }

    public static void offerFermentingRecipe(RecipeOutput exporter, TagKey<Item> input, ItemLike output, int count, int particleColor, String id) {
        FermentingRecipeBuilder.create(Ingredient.of(input), output, count, particleColor)
                .unlockedBy("has_ingredient", has(input))
                .save(exporter, id);
    }
}
