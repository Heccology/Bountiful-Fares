package net.hecco.bountifulfares.definition.compat.jei.category;

import mezz.jei.api.constants.VanillaTypes;
import mezz.jei.api.gui.builder.IRecipeLayoutBuilder;
import mezz.jei.api.gui.drawable.IDrawable;
import mezz.jei.api.helpers.IGuiHelper;
import mezz.jei.api.recipe.IFocusGroup;
import mezz.jei.api.recipe.RecipeIngredientRole;
import mezz.jei.api.recipe.RecipeType;
import mezz.jei.api.recipe.category.IRecipeCategory;
import net.hecco.bountifulfares.BountifulFares;
import net.hecco.bountifulfares.definition.compat.jei.BFRecipeTypes;
import net.hecco.bountifulfares.definition.recipe.MillingRecipe;
import net.hecco.bountifulfares.registry.content.BFBlocks;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import org.jetbrains.annotations.Nullable;

@SuppressWarnings("removal")
public class MillingRecipeCategory implements IRecipeCategory<MillingRecipe> {
    private final IDrawable icon;
    private final IDrawable background;

    public MillingRecipeCategory(IGuiHelper helper) {
        icon = helper.createDrawableIngredient(VanillaTypes.ITEM_STACK, new ItemStack(BFBlocks.GRISTMILL.get().asItem()));
        ResourceLocation backgroundImage = ResourceLocation.fromNamespaceAndPath(BountifulFares.MOD_ID, "textures/gui/jei/milling.png");
        background = helper.createDrawable(backgroundImage, 0, 0, 131, 36);
    }

    @Override
    public RecipeType<MillingRecipe> getRecipeType() {
        return BFRecipeTypes.MILLING;
    }

    @Override
    public void setRecipe(IRecipeLayoutBuilder builder, MillingRecipe recipe, IFocusGroup focusGroup) {
        Ingredient recipeIngredients = recipe.getIngredient();
        ItemStack resultStack = recipe.getPrimary();

        builder.addSlot(RecipeIngredientRole.INPUT, 7, 10).addItemStack(recipeIngredients.getItems()[0]);
        builder.addSlot(RecipeIngredientRole.OUTPUT, 79, 10).addItemStack(resultStack);
        builder.addSlot(RecipeIngredientRole.OUTPUT, 105, 10).addItemStack(recipe.getSecondary());
    }

    @Override
    public Component getTitle() {
        return Component.translatable("bountifulfares.milling");
    }

    @Override
    public IDrawable getBackground() {
        return background;
    }

    @Override
    public @Nullable IDrawable getIcon() {
        return icon;
    }
}
