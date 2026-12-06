package net.hecco.bountifulfares.registry.misc;

import net.hecco.bountifulfares.BountifulFares;
import net.hecco.bountifulfares.BountifulFaresUtil;
import net.hecco.bountifulfares.definition.item.component.TiffinContents;
import net.hecco.bountifulfares.registry.content.BFBlocks;
import net.hecco.bountifulfares.registry.content.BFComponents;
import net.hecco.bountifulfares.registry.content.BFItems;
import net.hecco.bountifulfares.registry.content.BFPotions;
import net.hecco.bountifulfares.registry.integration.*;
import net.hecco.bountifulfares.registry.integration.interfaces.HasWoodTypes;
import net.hecco.nexuslib.lib.compat.ModIntegration;
import net.hecco.nexuslib.platform.NLServices;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.*;
import net.minecraft.world.item.alchemy.PotionContents;
import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.level.ItemLike;

import java.util.ArrayList;
import java.util.function.Supplier;

@SuppressWarnings("unused")
public class BFItemGroups {

    public static final Supplier<CreativeModeTab> BOUNTIFUL_FARES = NLServices.REGISTRY.register(
            BountifulFares.MOD_ID, "bountiful_fares", BuiltInRegistries.CREATIVE_MODE_TAB, () -> CreativeModeTab.builder(CreativeModeTab.Row.TOP, 0)
                    .title(Component.translatable("itemgroup.bountiful_fares"))
                    .icon(() -> new ItemStack(BFItems.PASSION_FRUIT.get()))
                    .displayItems((displayParameters, entries) -> {
                        entries.accept(BFBlocks.APPLE_LOG.get());
                        entries.accept(BFBlocks.APPLE_WOOD.get());
                        entries.accept(BFBlocks.STRIPPED_APPLE_LOG.get());
                        entries.accept(BFBlocks.STRIPPED_APPLE_WOOD.get());
                        entries.accept(BFBlocks.APPLE_LEAVES.get());
                        entries.accept(BFBlocks.FLOWERING_APPLE_LEAVES.get());
                        entries.accept(Items.APPLE);
                        entries.accept(BFBlocks.APPLE_BLOCK.get());
                        entries.accept(BFBlocks.APPLE_SAPLING.get());
                        entries.accept(BFBlocks.ORANGE_LOG.get());
                        entries.accept(BFBlocks.ORANGE_WOOD.get());
                        entries.accept(BFBlocks.STRIPPED_ORANGE_LOG.get());
                        entries.accept(BFBlocks.STRIPPED_ORANGE_WOOD.get());
                        entries.accept(BFBlocks.ORANGE_LEAVES.get());
                        entries.accept(BFBlocks.FLOWERING_ORANGE_LEAVES.get());
                        entries.accept(BFItems.ORANGE.get());
                        entries.accept(BFBlocks.ORANGE_BLOCK.get());
                        entries.accept(BFBlocks.ORANGE_SAPLING.get());
                        entries.accept(BFBlocks.LEMON_LOG.get());
                        entries.accept(BFBlocks.LEMON_WOOD.get());
                        entries.accept(BFBlocks.STRIPPED_LEMON_LOG.get());
                        entries.accept(BFBlocks.STRIPPED_LEMON_WOOD.get());
                        entries.accept(BFBlocks.LEMON_LEAVES.get());
                        entries.accept(BFBlocks.FLOWERING_LEMON_LEAVES.get());
                        entries.accept(BFItems.LEMON.get());
                        entries.accept(BFBlocks.LEMON_BLOCK.get());
                        entries.accept(BFBlocks.LEMON_SAPLING.get());
                        entries.accept(BFBlocks.PLUM_LOG.get());
                        entries.accept(BFBlocks.PLUM_WOOD.get());
                        entries.accept(BFBlocks.STRIPPED_PLUM_LOG.get());
                        entries.accept(BFBlocks.STRIPPED_PLUM_WOOD.get());
                        entries.accept(BFBlocks.PLUM_LEAVES.get());
                        entries.accept(BFBlocks.FLOWERING_PLUM_LEAVES.get());
                        entries.accept(BFItems.PLUM.get());
                        entries.accept(BFBlocks.PLUM_BLOCK.get());
                        entries.accept(BFBlocks.PLUM_SAPLING.get());
                        entries.accept(BFBlocks.GOLDEN_APPLE_LOG.get());
                        entries.accept(BFBlocks.GOLDEN_APPLE_WOOD.get());
                        entries.accept(BFBlocks.GOLDEN_APPLE_LEAVES.get());
                        entries.accept(BFBlocks.FLOWERING_GOLDEN_APPLE_LEAVES.get());
                        entries.accept(Items.GOLDEN_APPLE);
                        entries.accept(BFBlocks.GOLDEN_APPLE_BLOCK.get());
                        entries.accept(BFBlocks.GOLDEN_APPLE_SAPLING.get());
                        entries.accept(BFBlocks.HOARY_LOG.get());
                        entries.accept(BFBlocks.HOARY_WOOD.get());
                        entries.accept(BFBlocks.STRIPPED_HOARY_LOG.get());
                        entries.accept(BFBlocks.STRIPPED_HOARY_WOOD.get());
                        entries.accept(BFBlocks.HOARY_PLANKS.get());
                        entries.accept(BFBlocks.HOARY_STAIRS.get());
//                        entries.accept(ExcessiveBuildingBlocks.HOARY_VERTICAL_STAIRS.get());
                        entries.accept(BFBlocks.HOARY_SLAB.get());
//                        entries.accept(TwigsBlocks.HOARY_TABLE.get());
                        entries.accept(BFBlocks.HOARY_FENCE.get());
                        entries.accept(BFBlocks.HOARY_FENCE_GATE.get());
                        entries.accept(BFBlocks.HOARY_DOOR.get());
                        entries.accept(BFBlocks.HOARY_TRAPDOOR.get());
                        entries.accept(BFBlocks.HOARY_PRESSURE_PLATE.get());
                        entries.accept(BFBlocks.HOARY_BUTTON.get());
                        entries.accept(BFItems.HOARY_SIGN.get());
                        entries.accept(BFItems.HOARY_HANGING_SIGN.get());
                        entries.accept(BFItems.HOARY_BOAT.get());
                        entries.accept(BFItems.HOARY_CHEST_BOAT.get());
//                        entries.accept(ExcessiveBuildingBlocks.CHISELED_HOARY_PLANKS.get());
//                        entries.accept(ExcessiveBuildingBlocks.HOARY_MOSAIC.get());
//                        entries.accept(ExcessiveBuildingBlocks.HOARY_MOSAIC_STAIRS.get());
//                        entries.accept(ExcessiveBuildingBlocks.HOARY_MOSAIC_VERTICAL_STAIRS.get());
//                        entries.accept(ExcessiveBuildingBlocks.HOARY_MOSAIC_SLAB.get());
//                        entries.accept(ExcessiveBuildingBlocks.HOARY_LADDER.get());
                        entries.accept(BFBlocks.HOARY_LEAVES.get());
                        entries.accept(BFItems.HOARY_APPLE.get());
                        entries.accept(BFBlocks.HOARY_APPLE_BLOCK.get());
                        entries.accept(BFBlocks.HOARY_APPLE_SAPLING.get());
                        entries.accept(BFBlocks.WALNUT_LOG.get());
                        entries.accept(BFBlocks.WALNUT_WOOD.get());
                        entries.accept(BFBlocks.STRIPPED_WALNUT_LOG.get());
                        entries.accept(BFBlocks.STRIPPED_WALNUT_WOOD.get());
                        entries.accept(BFBlocks.WALNUT_PLANKS.get());
                        entries.accept(BFBlocks.WALNUT_STAIRS.get());
//                        entries.accept(ExcessiveBuildingBlocks.WALNUT_VERTICAL_STAIRS.get());
                        entries.accept(BFBlocks.WALNUT_SLAB.get());
                        entries.accept(BFBlocks.WALNUT_FENCE.get());
                        entries.accept(BFBlocks.WALNUT_FENCE_GATE.get());
                        entries.accept(BFBlocks.WALNUT_DOOR.get());
                        entries.accept(BFBlocks.WALNUT_TRAPDOOR.get());
                        entries.accept(BFBlocks.WALNUT_PRESSURE_PLATE.get());
                        entries.accept(BFBlocks.WALNUT_BUTTON.get());
                        entries.accept(BFItems.WALNUT_SIGN.get());
                        entries.accept(BFItems.WALNUT_HANGING_SIGN.get());
                        entries.accept(BFItems.WALNUT_BOAT.get());
                        entries.accept(BFItems.WALNUT_CHEST_BOAT.get());
//                        entries.accept(ExcessiveBuildingBlocks.CHISELED_WALNUT_PLANKS.get());
//                        entries.accept(ExcessiveBuildingBlocks.WALNUT_MOSAIC.get());
//                        entries.accept(ExcessiveBuildingBlocks.WALNUT_MOSAIC_STAIRS.get());
//                        entries.accept(ExcessiveBuildingBlocks.WALNUT_MOSAIC_VERTICAL_STAIRS.get());
//                        entries.accept(ExcessiveBuildingBlocks.WALNUT_MOSAIC_SLAB.get());
//                        entries.accept(ExcessiveBuildingBlocks.WALNUT_LADDER.get());
                        entries.accept(BFBlocks.WALNUT_LEAVES.get());
                        entries.accept(BFBlocks.WALNUT_SAPLING.get());
                        entries.accept(BFItems.WALNUT.get());
                        entries.accept(BFBlocks.WALNUT_MULCH.get());
                        entries.accept(BFBlocks.WALNUT_MULCH_BLOCK.get());
//                        entries.accept(ExcessiveBuildingBlocks.WALNUT_MULCH_BRICKS.get());
//                        entries.accept(ExcessiveBuildingBlocks.WALNUT_MULCH_BRICK_STAIRS.get());
//                        entries.accept(ExcessiveBuildingBlocks.WALNUT_MULCH_BRICK_SLAB.get());
//                        entries.accept(ExcessiveBuildingBlocks.WALNUT_MULCH_BRICK_WALL.get());
                        entries.accept(BFBlocks.PALM_LOG.get());
                        entries.accept(BFBlocks.PALM_WOOD.get());
                        entries.accept(BFBlocks.STRIPPED_PALM_LOG.get());
                        entries.accept(BFBlocks.STRIPPED_PALM_WOOD.get());
                        entries.accept(BFBlocks.PALM_CROWN.get());
                        entries.accept(BFItems.PALM_FROND.get());
                        entries.accept(BFItems.COCONUT.get());
                        entries.accept(BFItems.COCONUT_HALF.get());
                        entries.accept(BFBlocks.COCONUT_CANDLE.get());
                        entries.accept(BFItems.COCONUT_COIR.get());
                        entries.accept(BFBlocks.PACKED_COCONUT_COIR.get());
                        entries.accept(BFBlocks.COIR_CARPET.get());
                        entries.accept(BFBlocks.COIR_BRICKS.get());
                        entries.accept(BFBlocks.COIR_BRICK_STAIRS.get());
                        entries.accept(BFBlocks.COIR_BRICK_SLAB.get());
                        entries.accept(BFBlocks.COIR_BRICK_WALL.get());
                        entries.accept(BFBlocks.COIR_BED.get());
                        entries.accept(BFBlocks.PALM_MULCH.get());
                        entries.accept(BFBlocks.PALM_MULCH_BLOCK.get());
//                        entries.accept(ExcessiveBuildingBlocks.PALM_MULCH_BRICKS.get());
//                        entries.accept(ExcessiveBuildingBlocks.PALM_MULCH_BRICK_STAIRS.get());
//                        entries.accept(ExcessiveBuildingBlocks.PALM_MULCH_BRICK_SLAB.get());
//                        entries.accept(ExcessiveBuildingBlocks.PALM_MULCH_BRICK_WALL.get());
                        for (String wood : BountifulFaresUtil.WOOD_TYPES) {
                            entries.accept(BFBlocks.PICKETS.get(wood).get());
                        }

//                        entries.accept(MintBlocks.WINTERGREEN_PICKETS.get());

//                        entries.accept(NaturesSpiritBlocks.REDWOOD_PICKETS.get());
//                        entries.accept(NaturesSpiritBlocks.SUGI_PICKETS.get());
//                        entries.accept(NaturesSpiritBlocks.WISTERIA_PICKETS.get());
//                        entries.accept(NaturesSpiritBlocks.FIR_PICKETS.get());
//                        entries.accept(NaturesSpiritBlocks.WILLOW_PICKETS.get());
//                        entries.accept(NaturesSpiritBlocks.ASPEN_PICKETS.get());
//                        entries.accept(NaturesSpiritBlocks.MAPLE_PICKETS.get());
//                        entries.accept(NaturesSpiritBlocks.CYPRESS_PICKETS.get());
//                        entries.accept(NaturesSpiritBlocks.OLIVE_PICKETS.get());
//                        entries.accept(NaturesSpiritBlocks.JOSHUA_PICKETS.get());
//                        entries.accept(NaturesSpiritBlocks.GHAF_PICKETS.get());
//                        entries.accept(NaturesSpiritBlocks.PALO_VERDE_PICKETS.get());
//                        entries.accept(NaturesSpiritBlocks.COCONUT_PICKETS.get());
//                        entries.accept(NaturesSpiritBlocks.CEDAR_PICKETS.get());
//                        entries.accept(NaturesSpiritBlocks.LARCH_PICKETS.get());
//                        entries.accept(NaturesSpiritBlocks.MAHOGANY_PICKETS.get());
//                        entries.accept(NaturesSpiritBlocks.SAXAUL_PICKETS.get());
//
//                        entries.accept(ExcessiveBuildingBlocks.ANCIENT_PICKETS.get());

//                        entries.accept(SpawnBlocks.ROTTEN_PICKETS.get());

//                        entries.accept(ArtsAndCraftsBlocks.CORK_PICKETS.get());

//                        entries.accept(BFBlocks.HOARY_PICKETS.get());
//                        entries.accept(BFBlocks.CRIMSON_PICKETS.get());
//                        entries.accept(BFBlocks.WARPED_PICKETS.get());
                        entries.accept(BFBlocks.IRON_RAILING.get());
                        entries.accept(BFItems.FELDSPAR.get());
                        entries.accept(BFBlocks.FELDSPAR_BLOCK.get());
                        entries.accept(BFBlocks.CUT_FELDSPAR_BLOCK.get());
                        entries.accept(BFBlocks.FELDSPAR_BRICKS.get());
                        entries.accept(BFBlocks.FELDSPAR_BRICK_STAIRS.get());
//                        entries.accept(ExcessiveBuildingBlocks.FELDSPAR_BRICK_VERTICAL_STAIRS.get());
                        entries.accept(BFBlocks.FELDSPAR_BRICK_SLAB.get());
                        entries.accept(BFBlocks.FELDSPAR_BRICK_WALL.get());
                        entries.accept(BFBlocks.FELDSPAR_LANTERN.get());
//                        entries.accept(TwigsBlocks.FELDSPAR_LAMP.get());
                        entries.accept(BFBlocks.TINGED_GLASS.get());
                        entries.accept(BFItems.CERAMIC_CLAY.get());
                        entries.accept(BFBlocks.CERAMIC_CLAY_BLOCK.get());
                        entries.accept(BFItems.CERAMIC_TILE.get());
                        entries.accept(BFBlocks.CERAMIC_TILES.get());
                        entries.accept(BFBlocks.CERAMIC_TILE_STAIRS.get());
//                        entries.accept(ExcessiveBuildingBlocks.CERAMIC_TILE_VERTICAL_STAIRS.get());
                        entries.accept(BFBlocks.CERAMIC_TILE_SLAB.get());
                        //entries.add(BFBlocks.CERAMIC_TILE_WALL.get());
                        entries.accept(BFBlocks.CRACKED_CERAMIC_TILES.get());
                        entries.accept(BFBlocks.CERAMIC_TILE_PILLAR.get());
                        entries.accept(BFBlocks.CERAMIC_MOSAIC.get());
                        entries.accept(BFBlocks.CERAMIC_MOSAIC_STAIRS.get());
//                        entries.accept(ExcessiveBuildingBlocks.CERAMIC_MOSAIC_VERTICAL_STAIRS.get());
                        entries.accept(BFBlocks.CERAMIC_MOSAIC_SLAB.get());
                        //entries.add(BFBlocks.CERAMIC_MOSAIC_WALL.get());
                        entries.accept(BFBlocks.CERAMIC_DOOR.get());
                        entries.accept(BFBlocks.CERAMIC_TRAPDOOR.get());
                        entries.accept(BFBlocks.CERAMIC_PRESSURE_PLATE.get());
                        entries.accept(BFBlocks.CERAMIC_BUTTON.get());
                        entries.accept(BFBlocks.CERAMIC_LEVER.get());
                        entries.accept(BFBlocks.CERAMIC_DISH.get());
                        entries.accept(BFBlocks.CERAMIC_FLOWER_POT.get());
                        entries.accept(BFBlocks.CERAMIC_CHEST.get());
                        entries.accept(BFItems.ARTISAN_BRUSH.get());
                        entries.accept(BFItems.SUN_HAT.get());

                        entries.accept(BFBlocks.JACK_O_STRAWS.get(DyeColor.WHITE).get());
                        entries.accept(BFBlocks.JACK_O_STRAWS.get(DyeColor.LIGHT_GRAY).get());
                        entries.accept(BFBlocks.JACK_O_STRAWS.get(DyeColor.GRAY).get());
                        entries.accept(BFBlocks.JACK_O_STRAWS.get(DyeColor.BLACK).get());
//                        entries.accept(MintBlocks.ACORN_JACK_O_STRAW.get());
                        entries.accept(BFBlocks.JACK_O_STRAWS.get(DyeColor.BROWN).get());
//                        entries.accept(MintBlocks.MAROON_JACK_O_STRAW.get());
//                        entries.accept(DyeDepotBlocks.MAROON_JACK_O_STRAW.get());
//                        entries.accept(DyeDepotBlocks.ROSE_JACK_O_STRAW.get());
                        entries.accept(BFBlocks.JACK_O_STRAWS.get(DyeColor.RED).get());
//                        entries.accept(MintBlocks.PEACH_JACK_O_STRAW.get());
//                        entries.accept(MintBlocks.VERMILION_JACK_O_STRAW.get());
//                        entries.accept(DyeDepotBlocks.CORAL_JACK_O_STRAW.get());
//                        entries.accept(DyeDepotBlocks.GINGER_JACK_O_STRAW.get());
                        entries.accept(BFBlocks.JACK_O_STRAWS.get(DyeColor.ORANGE).get());
//                        entries.accept(MintBlocks.AMBER_JACK_O_STRAW.get());
//                        entries.accept(DyeDepotBlocks.TAN_JACK_O_STRAW.get());
//                        entries.accept(DyeDepotBlocks.BEIGE_JACK_O_STRAW.get());
                        entries.accept(BFBlocks.JACK_O_STRAWS.get(DyeColor.YELLOW).get());
//                        entries.accept(MintBlocks.BANANA_JACK_O_STRAW.get());
//                        entries.accept(MintBlocks.ARTICHOKE_JACK_O_STRAW.get());
//                        entries.accept(MintBlocks.MOLD_JACK_O_STRAW.get());
//                        entries.accept(DyeDepotBlocks.AMBER_JACK_O_STRAW.get());
//                        entries.accept(DyeDepotBlocks.OLIVE_JACK_O_STRAW.get());
                        entries.accept(BFBlocks.JACK_O_STRAWS.get(DyeColor.LIME).get());
//                        entries.accept(MintBlocks.SAGE_JACK_O_STRAW.get());
//                        entries.accept(MintBlocks.SAP_JACK_O_STRAW.get());
//                        entries.accept(DyeDepotBlocks.FOREST_JACK_O_STRAW.get());
                        entries.accept(BFBlocks.JACK_O_STRAWS.get(DyeColor.GREEN).get());
//                        entries.accept(MintBlocks.SHAMROCK_JACK_O_STRAW.get());
//                        entries.accept(MintBlocks.MINT_JACK_O_STRAW.get());
//                        entries.accept(DyeDepotBlocks.VERDANT_JACK_O_STRAW.get());
//                        entries.accept(DyeDepotBlocks.TEAL_JACK_O_STRAW.get());
                        entries.accept(BFBlocks.JACK_O_STRAWS.get(DyeColor.CYAN).get());
//                        entries.accept(MintBlocks.CERULEAN_JACK_O_STRAW.get());
//                        entries.accept(DyeDepotBlocks.MINT_JACK_O_STRAW.get());
//                        entries.accept(DyeDepotBlocks.AQUA_JACK_O_STRAW.get());
                        entries.accept(BFBlocks.JACK_O_STRAWS.get(DyeColor.LIGHT_BLUE).get());
//                        entries.accept(MintBlocks.NAVY_JACK_O_STRAW.get());
                        entries.accept(BFBlocks.JACK_O_STRAWS.get(DyeColor.BLUE).get());
//                        entries.accept(MintBlocks.PERIWINKLE_JACK_O_STRAW.get());
//                        entries.accept(MintBlocks.GRAPE_JACK_O_STRAW.get());
//                        entries.accept(DyeDepotBlocks.SLATE_JACK_O_STRAW.get());
//                        entries.accept(DyeDepotBlocks.NAVY_JACK_O_STRAW.get());
//                        entries.accept(DyeDepotBlocks.INDIGO_JACK_O_STRAW.get());
                        entries.accept(BFBlocks.JACK_O_STRAWS.get(DyeColor.PURPLE).get());
//                        entries.accept(MintBlocks.INDIGO_JACK_O_STRAW.get());
                        entries.accept(BFBlocks.JACK_O_STRAWS.get(DyeColor.MAGENTA).get());
//                        entries.accept(MintBlocks.MAUVE_JACK_O_STRAW.get());
//                        entries.accept(MintBlocks.VELVET_JACK_O_STRAW.get());
//                        entries.accept(MintBlocks.FUCHSIA_JACK_O_STRAW.get());
                        entries.accept(BFBlocks.JACK_O_STRAWS.get(DyeColor.PINK).get());
                        entries.accept(BFBlocks.GRASSY_DIRT.get());
                        entries.accept(BFBlocks.WILD_WHEAT.get());
                        entries.accept(BFBlocks.WILD_CARROTS.get());
                        entries.accept(BFBlocks.WILD_POTATOES.get());
                        entries.accept(BFBlocks.WILD_BEETROOTS.get());
                        entries.accept(BFBlocks.WILD_MAIZE.get());
                        entries.accept(BFBlocks.WILD_LEEKS.get());
                        entries.accept(BFBlocks.WILD_TURNIP.get());
                        entries.accept(BFBlocks.WILD_PASSION_FRUIT_VINE.get());
                        entries.accept(BFBlocks.WILD_ELDERBERRY_VINE.get());
                        entries.accept(BFBlocks.SPONGEKIN_SPROUT.get());
                        entries.accept(BFItems.GRASS_SEEDS.get());
                        entries.accept(BFItems.SWEET_BERRY_PIPS.get());
                        entries.accept(BFItems.MAIZE_SEEDS.get());
                        entries.accept(BFItems.LEEK_SEEDS.get());
                        entries.accept(BFItems.TURNIP_SEEDS.get());
                        entries.accept(BFItems.SPONGEKIN_SEEDS.get());
                        entries.accept(BFItems.LAPISBERRY_SEEDS.get());
                        entries.accept(BFItems.HOARY_SEEDS.get());
                        entries.accept(BFItems.MAIZE.get());
                        entries.accept(BFItems.LEEK.get());
                        entries.accept(BFItems.TURNIP.get());
                        for (String wood : BountifulFaresUtil.WOOD_TYPES) {
                            entries.accept(BFBlocks.TRELLISES.get(wood).get());
                        }
//                        entries.accept(TrellisUtil.getTrellisFromVariant(MintBlocks.WINTERGREEN).get());
//                        if (BountifulFares.isModLoaded(BountifulFares.NATURES_SPIRIT_MOD_ID)) {
//                            entries.accept(TrellisUtil.getTrellisFromVariant(NaturesSpiritBlocks.REDWOOD).get());
//                            entries.accept(TrellisUtil.getTrellisFromVariant(NaturesSpiritBlocks.SUGI).get());
//                            entries.accept(TrellisUtil.getTrellisFromVariant(NaturesSpiritBlocks.WISTERIA).get());
//                            entries.accept(TrellisUtil.getTrellisFromVariant(NaturesSpiritBlocks.FIR).get());
//                            entries.accept(TrellisUtil.getTrellisFromVariant(NaturesSpiritBlocks.WILLOW).get());
//                            entries.accept(TrellisUtil.getTrellisFromVariant(NaturesSpiritBlocks.ASPEN).get());
//                            entries.accept(TrellisUtil.getTrellisFromVariant(NaturesSpiritBlocks.MAPLE).get());
//                            entries.accept(TrellisUtil.getTrellisFromVariant(NaturesSpiritBlocks.CYPRESS).get());
//                            entries.accept(TrellisUtil.getTrellisFromVariant(NaturesSpiritBlocks.OLIVE).get());
//                            entries.accept(TrellisUtil.getTrellisFromVariant(NaturesSpiritBlocks.JOSHUA).get());
//                            entries.accept(TrellisUtil.getTrellisFromVariant(NaturesSpiritBlocks.GHAF).get());
//                            entries.accept(TrellisUtil.getTrellisFromVariant(NaturesSpiritBlocks.PALO_VERDE).get());
//                            entries.accept(TrellisUtil.getTrellisFromVariant(NaturesSpiritBlocks.COCONUT).get());
//                            entries.accept(TrellisUtil.getTrellisFromVariant(NaturesSpiritBlocks.CEDAR).get());
//                            entries.accept(TrellisUtil.getTrellisFromVariant(NaturesSpiritBlocks.LARCH).get());
//                            entries.accept(TrellisUtil.getTrellisFromVariant(NaturesSpiritBlocks.MAHOGANY).get());
//                            entries.accept(TrellisUtil.getTrellisFromVariant(NaturesSpiritBlocks.SAXAUL).get());
//                        }
//                        entries.accept(TrellisUtil.getTrellisFromVariant(ExcessiveBuildingBlocks.ANCIENT).get());
//                        entries.accept(TrellisUtil.getTrellisFromVariant(SpawnBlocks.ROTTEN).get());
//                        entries.accept(TrellisUtil.getTrellisFromVariant(ArtsAndCraftsBlocks.CORK).get());
//                        if (BountifulFares.isModLoaded(BountifulFares.WILDER_WILD_MOD_ID)) {
//                            entries.add(TrellisUtil.getTrellisFromVariant(BFTrellises.BAOBAB).get());
//                            entries.add(TrellisUtil.getTrellisFromVariant(BFTrellises.WW_CYPRESS).get());
//                            entries.add(TrellisUtil.getTrellisFromVariant(BFTrellises.PALM).get());
//                        }
                        entries.accept(BFItems.PASSION_FRUIT.get());
                        entries.accept(BFItems.ELDERBERRIES.get());
                        entries.accept(BFItems.LAPISBERRIES.get());
                        entries.accept(BFItems.TEA_BERRIES.get());
                        entries.accept(BFItems.TEA_LEAVES.get());
                        entries.accept(BFItems.DRIED_TEA_LEAVES.get());
                        entries.accept(BFBlocks.CHAMOMILE_FLOWERS.get());
                        entries.accept(BFBlocks.HONEYSUCKLE.get());
                        entries.accept(BFBlocks.VIOLET_BELLFLOWER.get());
                        entries.accept(BFBlocks.MISTLETOE.get());
                        entries.accept(BFBlocks.MISTLETOE_LANTERN.get());
                        entries.accept(BFBlocks.SPONGEKIN.get());
                        entries.accept(BFItems.SPONGEKIN_SLICE.get());
                        entries.accept(BFBlocks.PRISMARINE_BLOSSOM.get());
                        entries.accept(BFBlocks.GRISTMILL.get());
                        entries.accept(BFItems.FLOUR.get());
                        entries.accept(BFBlocks.FLOUR_BLOCK.get());
                        entries.accept(BFItems.PLANT_MEAL.get());
                        entries.accept(BFBlocks.PLANT_MEAL_BLOCK.get());
                        entries.accept(BFItems.CUP.get());
                        entries.accept(BFItems.WATER_CUP.get());
                        entries.accept(BFItems.GREEN_TEA_CUP.get());
                        entries.accept(BFItems.BLACK_TEA_CUP.get());
                        entries.accept(BFItems.CHAMOMILE_TEA_CUP.get());
                        entries.accept(BFItems.HONEYSUCKLE_TEA_CUP.get());
                        entries.accept(BFItems.BELLFLOWER_TEA_CUP.get());
                        entries.accept(BFItems.TORCHFLOWER_TEA_CUP.get());
                        entries.accept(BFItems.MISTLETOE_TEA_CUP.get());
                        entries.accept(BFBlocks.GREEN_TEA_CANDLE.get());
                        entries.accept(BFBlocks.BLACK_TEA_CANDLE.get());
                        entries.accept(BFBlocks.CHAMOMILE_CANDLE.get());
                        entries.accept(BFBlocks.HONEYSUCKLE_CANDLE.get());
                        entries.accept(BFBlocks.BELLFLOWER_CANDLE.get());
                        entries.accept(BFBlocks.TORCHFLOWER_CANDLE.get());
                        entries.accept(BFBlocks.MISTLETOE_CANDLE.get());
                        entries.accept(BFBlocks.WALNUT_CANDLE.get());
                        entries.accept(BFBlocks.FERMENTATION_VESSEL.get());
                        entries.accept(BFItems.ELDERBERRY_WINE_BOTTLE.get());
                        entries.accept(BFItems.LAPISBERRY_WINE_BOTTLE.get());
                        entries.accept(BFItems.MEAD_BOTTLE.get());
                        entries.accept(BFItems.COCONUT_MILK_BOTTLE.get());
                        entries.accept(BFItems.APPLE_CIDER_CUP.get());
                        entries.accept(BFItems.PLUM_CIDER_CUP.get());
                        entries.accept(BFItems.HOARY_CIDER_CUP.get());
                        entries.accept(BFItems.APPLE_COMPOTE_CUP.get());
                        entries.accept(BFItems.ORANGE_COMPOTE_CUP.get());
                        entries.accept(BFItems.LEMON_COMPOTE_CUP.get());
                        entries.accept(BFItems.PLUM_COMPOTE_CUP.get());
                        entries.accept(BFItems.HOARY_COMPOTE_CUP.get());
                        entries.accept(BFItems.CITRUS_ESSENCE.get());
                        entries.accept(BFItems.PICKLED_SPONGEKIN.get());
                        entries.accept(BFItems.PICKLED_BEETROOT.get());
                        entries.accept(BFItems.FOUL_FLESH.get());
                        entries.accept(PotionContents.createItemStack(Items.POTION, BFPotions.ACIDIC));
                        entries.accept(PotionContents.createItemStack(Items.POTION, BFPotions.LONG_ACIDIC));
                        entries.accept(PotionContents.createItemStack(Items.POTION, BFPotions.STRONG_ACIDIC));
                        entries.accept(PotionContents.createItemStack(Items.SPLASH_POTION, BFPotions.ACIDIC));
                        entries.accept(PotionContents.createItemStack(Items.SPLASH_POTION, BFPotions.LONG_ACIDIC));
                        entries.accept(PotionContents.createItemStack(Items.SPLASH_POTION, BFPotions.STRONG_ACIDIC));
                        entries.accept(PotionContents.createItemStack(Items.LINGERING_POTION, BFPotions.ACIDIC));
                        entries.accept(PotionContents.createItemStack(Items.LINGERING_POTION, BFPotions.LONG_ACIDIC));
                        entries.accept(PotionContents.createItemStack(Items.LINGERING_POTION, BFPotions.STRONG_ACIDIC));
                        entries.accept(PotionContents.createItemStack(Items.TIPPED_ARROW, BFPotions.ACIDIC));
                        entries.accept(PotionContents.createItemStack(Items.TIPPED_ARROW, BFPotions.LONG_ACIDIC));
                        entries.accept(PotionContents.createItemStack(Items.TIPPED_ARROW, BFPotions.STRONG_ACIDIC));
                        entries.accept(PotionContents.createItemStack(Items.POTION, BFPotions.STUPOR));
                        entries.accept(PotionContents.createItemStack(Items.POTION, BFPotions.LONG_STUPOR));
                        entries.accept(PotionContents.createItemStack(Items.SPLASH_POTION, BFPotions.STUPOR));
                        entries.accept(PotionContents.createItemStack(Items.SPLASH_POTION, BFPotions.LONG_STUPOR));
                        entries.accept(PotionContents.createItemStack(Items.LINGERING_POTION, BFPotions.STUPOR));
                        entries.accept(PotionContents.createItemStack(Items.LINGERING_POTION, BFPotions.LONG_STUPOR));
                        entries.accept(PotionContents.createItemStack(Items.TIPPED_ARROW, BFPotions.STUPOR));
                        entries.accept(PotionContents.createItemStack(Items.TIPPED_ARROW, BFPotions.LONG_STUPOR));
                        addTiffin(null, entries);
                        addTiffin(DyeColor.WHITE, entries);
                        addTiffin(DyeColor.LIGHT_GRAY, entries);
                        addTiffin(DyeColor.GRAY, entries);
                        addTiffin(DyeColor.BLACK, entries);
                        addTiffin(DyeColor.BROWN, entries);
                        addTiffin(DyeColor.RED, entries);
                        addTiffin(DyeColor.ORANGE, entries);
                        addTiffin(DyeColor.YELLOW, entries);
                        addTiffin(DyeColor.LIME, entries);
                        addTiffin(DyeColor.GREEN, entries);
                        addTiffin(DyeColor.CYAN, entries);
                        addTiffin(DyeColor.LIGHT_BLUE, entries);
                        addTiffin(DyeColor.BLUE, entries);
                        addTiffin(DyeColor.PURPLE, entries);
                        addTiffin(DyeColor.MAGENTA, entries);
                        addTiffin(DyeColor.PINK, entries);
                        entries.accept(BFBlocks.ARTISAN_BREAD.get());
                        entries.accept(BFItems.ARTISAN_COOKIE.get());
                        entries.accept(BFBlocks.APPLE_PIE.get());
                        entries.accept(BFBlocks.ORANGE_PIE.get());
                        entries.accept(BFBlocks.LEMON_PIE.get());
                        entries.accept(BFBlocks.PLUM_PIE.get());
                        entries.accept(BFBlocks.HOARY_PIE.get());
                        entries.accept(Items.PUMPKIN_PIE);
                        entries.accept(BFBlocks.MELON_PIE.get());
                        entries.accept(BFBlocks.MINCE_PIE.get());
                        entries.accept(BFBlocks.PASSION_FRUIT_TART.get());
                        entries.accept(BFBlocks.ELDERBERRY_TART.get());
                        entries.accept(BFBlocks.GLOW_BERRY_TART.get());
                        entries.accept(BFBlocks.SWEET_BERRY_TART.get());
                        entries.accept(BFBlocks.LAPISBERRY_TART.get());
                        entries.accept(BFBlocks.COCOA_CAKE.get());
                        entries.accept(BFBlocks.COCONUT_CAKE.get());
                        entries.accept(BFBlocks.SPONGE_CAKE.get());
                        entries.accept(BFItems.WALNUT_COOKIE.get());
                        entries.accept(BFItems.MAIZE_BREAD.get());
                        entries.accept(BFItems.POPPED_MAIZE.get());
                        entries.accept(BFItems.COOKED_EGG.get());
                        entries.accept(BFItems.COOKED_TURNIP.get());
                        entries.accept(BFItems.FOREST_MEDLEY.get());
                        entries.accept(BFItems.ARID_MEDLEY.get());
                        entries.accept(BFItems.MEADOW_MEDLEY.get());
                        entries.accept(BFItems.MIRE_MEDLEY.get());
                        entries.accept(BFItems.COASTAL_MEDLEY.get());
                        entries.accept(BFItems.TROPICAL_MEDLEY.get());
                        entries.accept(BFItems.BOREAL_MEDLEY.get());
                        entries.accept(BFItems.MUSHROOM_STUFFED_POTATO.get());
                        entries.accept(BFItems.BERRY_STUFFED_POTATO.get());
                        entries.accept(BFItems.MAIZE_STUFFED_POTATO.get());
                        entries.accept(BFItems.STUFFED_HOARY_APPLE.get());
                        entries.accept(BFItems.LEEK_STEW.get());
                        entries.accept(BFItems.FISH_STEW.get());
                        entries.accept(BFItems.APPLE_STEW.get());
                        entries.accept(BFItems.COCONUT_STEW.get());
                        entries.accept(BFItems.STONE_STEW.get());
                        entries.accept(BFItems.BOUNTIFUL_STEW.get());
                        entries.accept(BFItems.SEA_SALAD.get());
                        entries.accept(BFItems.PASSION_GLAZED_SALMON.get());
                        entries.accept(BFItems.COCONUT_CRUSTED_COD.get());
                        entries.accept(BFItems.CRUSTED_BEEF.get());
                        entries.accept(BFItems.LEMON_CHICKEN_ROAST.get());
                        entries.accept(BFItems.CRIMSON_CHOW.get());
                        entries.accept(BFItems.WARPED_CHOW.get());
//                        entries.accept(BFItems.CUSTARD.get());
//                        entries.accept(BFItems.PIQUANT_CUSTARD.get());
//                        entries.accept(BFItems.PASSION_CUSTARD.get());
//                        entries.accept(BFItems.COCOA_CUSTARD.get());
//                        entries.accept(BFItems.ANCIENT_CUSTARD.get());
                        entries.accept(BFItems.CANDY.get());
                        entries.accept(BFItems.PIQUANT_CANDY.get());
                        entries.accept(BFItems.SOUR_CANDY.get());
                        entries.accept(BFItems.BITTER_CANDY.get());
                        entries.accept(BFItems.STRANGE_CANDY.get());
                        entries.accept(BFItems.CANDIED_APPLE.get());
                        entries.accept(BFItems.CANDIED_PLUM.get());
                        entries.accept(BFItems.CANDIED_ORANGE.get());
                        entries.accept(BFItems.CANDIED_LEMON.get());
                        entries.accept(BFItems.MUSIC_DISC_CHATEAU.get());

                        addPainting(entries, "bountifulfares:aquaculture");
                        addPainting(entries, "bountifulfares:citrus_dish");
                        addPainting(entries, "bountifulfares:escalade");
                        addPainting(entries, "bountifulfares:hazel_floret");
                        addPainting(entries, "bountifulfares:phylogenesis");
                        addPainting(entries, "bountifulfares:ruminer");
                        addPainting(entries, "bountifulfares:unpleasant_tiles");
                        addPainting(entries, "bountifulfares:violet_floret");
                        addPainting(entries, "bountifulfares:why_blue");

//                        entries.accept(AppledogBlocks.APPLEDOG_BLOCK.get());

                    }).build());


    public static final Supplier<CreativeModeTab> COMPATIBILITY = NLServices.REGISTRY.register(
            BountifulFares.MOD_ID, "bountiful_fares_compatibility", BuiltInRegistries.CREATIVE_MODE_TAB, () -> CreativeModeTab.builder(CreativeModeTab.Row.TOP, 0)
                    .title(Component.translatable("itemgroup.bountiful_fares_compatibility"))
                    .icon(() -> new ItemStack(BFItems.LEEK.get()))
                    .displayItems((displayParameters, entries) -> {
                        getCompatItemList().forEach(entries::accept);
                    }).build());

    public static void registerItemGroups() {

    }


    public static void addTiffin(DyeColor color, CreativeModeTab.Output entries) {
        ItemStack stack = BFItems.TIFFINS.get(color).get().getDefaultInstance();
        stack.set(BFComponents.TIFFIN_CONTENTS.get(), new TiffinContents());
        entries.accept(stack);
    }

    private static void addPainting(CreativeModeTab.Output entries, String id) {
        CustomData nbtComponent = CustomData.EMPTY.update((nbt) -> nbt.putString("id", "minecraft:painting")).update((nbt) -> nbt.putString("variant", id));
        ItemStack itemStack = new ItemStack(Items.PAINTING);
        itemStack.set(DataComponents.ENTITY_DATA, nbtComponent);
        entries.accept(itemStack);
    }

    /*
    Previously we looped through every wood-type twice, now this
    removes the need to do so while still keeping
    the order of trellises, then pickets correct
    This method is mainly so we can do whatever we want with an arraylist before feeding it to entries,
    so you are free to reorganize it or smth, less restrictive than .accept we had
    */
    private static ArrayList<ItemLike> getCompatItemList() {
        /*
        NOTE: 64 here is a fitting power of 2 for the amount of added stuff, but if it exceeds 64 at one point,
        don't hesitate to put 128 here (just so Java doesn't have to reallocate this, which is costly)
         */
        ArrayList<ItemLike> items = new ArrayList<>(128);
        //Appledog
            items.add(AppledogIntegration.APPLEDOG_BLOCK.get());
        //Nature's Spirit
            populateWoodCompatItems(items, new NaturesSpiritIntegration());
        //Arts and Crafts
            populateWoodCompatItems(items, new ArtsAndCraftsIntegration());
        //No Man's Land
            populateWoodCompatItems(items, new NoMansLandIntegration());
            items.add(NoMansLandIntegration.CANDIED_PEAR.get());
            items.add(NoMansLandIntegration.MAPLE_MEAD_BOTTLE.get());
        //Jadens Nether Expansion
            populateWoodCompatItems(items, new NetherExpIntegration());
        //Frontiers
            //populateWoodCompatItems(items, new FrontiersIntegration());
        //Farmer's Delight
            items.add(FarmersDelightIntegration.WALNUT_CABINET.get());
            items.add(FarmersDelightIntegration.HOARY_CABINET.get());
        //Dungeon's Delight
            populateWoodCompatItems(items, new DungeonsDelightIntegration());
            items.add(DungeonsDelightIntegration.STAINED_SCRAP_RAILING.get());
        //Delicate Dyes
            items.add(DelicateDyesIntegration.JACK_O_STRAWS.get("coral").get());
            items.add(DelicateDyesIntegration.JACK_O_STRAWS.get("umber").get());
            items.add(DelicateDyesIntegration.JACK_O_STRAWS.get("canary").get());
            items.add(DelicateDyesIntegration.JACK_O_STRAWS.get("wasabi").get());
            items.add(DelicateDyesIntegration.JACK_O_STRAWS.get("sacramento").get());
            items.add(DelicateDyesIntegration.JACK_O_STRAWS.get("sky").get());
            items.add(DelicateDyesIntegration.JACK_O_STRAWS.get("blurple").get());
            items.add(DelicateDyesIntegration.JACK_O_STRAWS.get("lavender").get());
            items.add(DelicateDyesIntegration.JACK_O_STRAWS.get("sangria").get());
            items.add(DelicateDyesIntegration.JACK_O_STRAWS.get("rose").get());

            items.add(DelicateDyesIntegration.TIFFINS.get("coral").get());
            items.add(DelicateDyesIntegration.TIFFINS.get("umber").get());
            items.add(DelicateDyesIntegration.TIFFINS.get("canary").get());
            items.add(DelicateDyesIntegration.TIFFINS.get("wasabi").get());
            items.add(DelicateDyesIntegration.TIFFINS.get("sacramento").get());
            items.add(DelicateDyesIntegration.TIFFINS.get("sky").get());
            items.add(DelicateDyesIntegration.TIFFINS.get("blurple").get());
            items.add(DelicateDyesIntegration.TIFFINS.get("lavender").get());
            items.add(DelicateDyesIntegration.TIFFINS.get("sangria").get());
            items.add(DelicateDyesIntegration.TIFFINS.get("rose").get());
        return items;
    }

    /*
    A method for ModIntegrations that are also HasWoodTypes to add pickets and trellises
    Known downside: uses first modId in modIds, when in reality you might want a diff one
    */
    private static <T extends ModIntegration & HasWoodTypes> void populateWoodCompatItems(ArrayList<ItemLike> items, T modIntegration) {
        String modId = modIntegration.modIds().getFirst();
        ArrayList<ItemLike> trellises = new ArrayList<>(16); //same as with 64 above, usually a mod adds no more than 16 wood types
        ArrayList<ItemLike> pickets = new ArrayList<>(16);
        for (String wood : modIntegration.getWoodTypes()) {
            trellises.add(BFBlocks.TRELLISES.get(modId + "_" + wood).get());
            pickets.add(BFBlocks.PICKETS.get(modId + "_" + wood).get());
        }
        items.addAll(trellises);
        items.addAll(pickets);
    }
}
