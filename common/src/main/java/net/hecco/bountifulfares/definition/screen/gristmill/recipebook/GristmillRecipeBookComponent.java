package net.hecco.bountifulfares.definition.screen.gristmill.recipebook;

import net.hecco.bountifulfares.BountifulFares;
import net.hecco.bountifulfares.definition.block.entity.GristmillBlockEntity;
import net.hecco.bountifulfares.definition.recipe.MillingRecipe;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.components.WidgetSprites;
import net.minecraft.client.gui.screens.recipebook.RecipeBookComponent;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.CommonColors;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeHolder;

import java.util.List;
import java.util.Locale;

public class GristmillRecipeBookComponent extends RecipeBookComponent {
    private static final Component ONLY_CRAFTABLES_TOOLTIP = Component.translatable("gui.recipebook.toggleRecipes.bountifulfares.gristmill");
    private static final WidgetSprites FILTER_SPRITES = new WidgetSprites(
            ResourceLocation.fromNamespaceAndPath(BountifulFares.MOD_ID, "recipe_book/gristmill_filter_enabled"),
            ResourceLocation.fromNamespaceAndPath(BountifulFares.MOD_ID, "recipe_book/gristmill_filter_disabled"),
            ResourceLocation.fromNamespaceAndPath(BountifulFares.MOD_ID, "recipe_book/gristmill_filter_enabled_highlighted"),
            ResourceLocation.fromNamespaceAndPath(BountifulFares.MOD_ID, "recipe_book/gristmill_filter_disabled_highlighted")
    );

    @Override protected Component getRecipeFilterName() { return ONLY_CRAFTABLES_TOOLTIP; }
    @Override protected void initFilterButtonTextures() { this.filterButton.initTextureValues(FILTER_SPRITES); }

    @Override
    public void setupGhostRecipe(RecipeHolder<?> recipe, List<Slot> slots) {
        if (recipe.value() instanceof MillingRecipe mill && this.ghostRecipe instanceof GristmillGhostRecipe ghost) {
            ItemStack primary = mill.getPrimary();
            ItemStack secondary = mill.getSecondary();
            ghost.setRecipe(recipe);

            ghost.addIngredient(mill.getIngredient(), slots.get(GristmillBlockEntity.INPUT_SLOT).x, slots.get(GristmillBlockEntity.INPUT_SLOT).y);

            ghost.addIngredient(Ingredient.of(primary), slots.get(GristmillBlockEntity.PRIMARY_SLOT).x, slots.get(GristmillBlockEntity.PRIMARY_SLOT).y);
            ghost.addResult(1);

            if (!secondary.isEmpty()) {
                ghost.addIngredient(Ingredient.of(secondary), slots.get(GristmillBlockEntity.SECONDARY_SLOT).x, slots.get(GristmillBlockEntity.SECONDARY_SLOT).y);
                ghost.addResult(2);
            }
        }
        else super.setupGhostRecipe(recipe, slots);
    }

    public static void searchStringUpdateExcl(EditBox box) {
        String apple = box.getValue().toLowerCase(Locale.ROOT);
        if ("blueberrycat".equals(apple)) box.setValue("[REDACTED]");
        if ("appledog".equals(apple)) {
            box.setTextColor(CommonColors.SOFT_RED);
            Minecraft mc = Minecraft.getInstance();
            if (mc.player != null) {
                mc.getSoundManager().play(SimpleSoundInstance.forUI(SoundEvents.WOLF_AMBIENT, mc.player.getRandom().nextFloat() * 0.4F + 0.8F, 0.25F));
            }
        }
    }
}