package net.hamzahimself.forgedindamascus.compat;

import mezz.jei.api.recipe.RecipeType;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.resources.ResourceLocation;
import net.hamzahimself.forgedindamascus.ForgedInDamascus;
import net.hamzahimself.forgedindamascus.blocks.ModBlocks;
import net.hamzahimself.forgedindamascus.recipe.CokeKilnRecipe;
import net.hamzahimself.forgedindamascus.recipe.ModRecipes;
import mezz.jei.api.gui.builder.IRecipeLayoutBuilder;
import mezz.jei.api.gui.drawable.IDrawable;
import mezz.jei.api.gui.drawable.IDrawableStatic;
import mezz.jei.api.gui.ingredient.IRecipeSlotsView;
import mezz.jei.api.helpers.IGuiHelper;
import mezz.jei.api.recipe.IFocusGroup;
import mezz.jei.api.recipe.RecipeIngredientRole;
import mezz.jei.api.recipe.category.IRecipeCategory;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeHolder;

public class CokeKilnRecipeCategory implements IRecipeCategory<RecipeHolder<CokeKilnRecipe>> {
    public static final RecipeType<RecipeHolder<CokeKilnRecipe>> TYPE =
            RecipeType.createRecipeHolderType(ResourceLocation.fromNamespaceAndPath(ForgedInDamascus.MOD_ID, "coke_kiln"));

    private static final int WIDTH = 100;
    private static final int HEIGHT = 60;

    private final IDrawable icon;
    private final Component title;
    private final IDrawableStatic arrow;

    public CokeKilnRecipeCategory(IGuiHelper guiHelper) {
        icon = guiHelper.createDrawableItemStack(new ItemStack(ModBlocks.COKE_KILN.get()));
        title = Component.translatable("jei.forgedindamascus.coke_kiln");
        arrow = guiHelper.getRecipeArrow();
    }

    @Override
    public RecipeType<RecipeHolder<CokeKilnRecipe>> getRecipeType() {
        return TYPE;
    }

    @Override
    public Component getTitle() {
        return title;
    }

    @Override
    public int getWidth() {
        return WIDTH;
    }

    @Override
    public int getHeight() {
        return HEIGHT;
    }

    @Override
    public IDrawable getIcon() {
        return icon;
    }

    @Override
    public void draw(RecipeHolder<CokeKilnRecipe> recipe, IRecipeSlotsView slotsView, GuiGraphics gui, double mouseX, double mouseY) {
        arrow.draw(gui, 32, 12);
    }

    @Override
    public void setRecipe(IRecipeLayoutBuilder builder, RecipeHolder<CokeKilnRecipe> recipeHolder, IFocusGroup focuses) {
        CokeKilnRecipe recipe = recipeHolder.value();

        builder.addSlot(RecipeIngredientRole.INPUT, 1, 1)
                .setStandardSlotBackground()
                .addIngredients(recipe.getInput());

        builder.addSlot(RecipeIngredientRole.OUTPUT, 62, 12)
                .setOutputSlotBackground()
                .addItemStack(recipe.getResultItem(Minecraft.getInstance().level.registryAccess()));

        builder.addSlot(RecipeIngredientRole.CATALYST, 1, 35)
                .setStandardSlotBackground()
                .addItemStack(new ItemStack(ModBlocks.COKE_KILN.get()));
    }
}
