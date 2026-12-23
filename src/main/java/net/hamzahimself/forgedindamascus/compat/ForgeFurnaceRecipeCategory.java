package net.hamzahimself.forgedindamascus.compat;

import mezz.jei.api.recipe.RecipeType;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.resources.ResourceLocation;
import net.hamzahimself.forgedindamascus.ForgedInDamascus;
import net.hamzahimself.forgedindamascus.blocks.ModBlocks;
import net.hamzahimself.forgedindamascus.recipe.ForgeFurnaceRecipe;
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

public class ForgeFurnaceRecipeCategory implements IRecipeCategory<RecipeHolder<ForgeFurnaceRecipe>> {
    public static final RecipeType<RecipeHolder<ForgeFurnaceRecipe>> TYPE =
            RecipeType.createRecipeHolderType(ResourceLocation.fromNamespaceAndPath(ForgedInDamascus.MOD_ID, "forge_furnace"));

    private static final int WIDTH = 130;
    private static final int HEIGHT = 70;

    private final IDrawable icon;
    private final Component title;
    private final IDrawableStatic arrow;

    public ForgeFurnaceRecipeCategory(IGuiHelper guiHelper) {
        icon = guiHelper.createDrawableItemStack(new ItemStack(ModBlocks.FORGE_FURNACE.get()));
        title = Component.translatable("jei.forgedindamascus.forge_furnace");
        arrow = guiHelper.getRecipeArrow();
    }

    @Override
    public RecipeType<RecipeHolder<ForgeFurnaceRecipe>> getRecipeType() {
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
    public void draw(RecipeHolder<ForgeFurnaceRecipe> recipe, IRecipeSlotsView slotsView, GuiGraphics gui, double mouseX, double mouseY) {
        arrow.draw(gui, 52, 23);
    }

    @Override
    public void setRecipe(IRecipeLayoutBuilder builder, RecipeHolder<ForgeFurnaceRecipe> recipeHolder, IFocusGroup focuses) {
        ForgeFurnaceRecipe recipe = recipeHolder.value();

        builder.addSlot(RecipeIngredientRole.INPUT, 1, 1)
                .setStandardSlotBackground()
                .addIngredients(recipe.getInput1());

        builder.addSlot(RecipeIngredientRole.INPUT, 1, 23)
                .setStandardSlotBackground()
                .addIngredients(recipe.getInput2());

        builder.addSlot(RecipeIngredientRole.INPUT, 1, 45)
                .setStandardSlotBackground()
                .addIngredients(recipe.getInput3());

        builder.addSlot(RecipeIngredientRole.OUTPUT, 92, 23)
                .setOutputSlotBackground()
                .addItemStack(recipe.getResultItem(Minecraft.getInstance().level.registryAccess()));

        builder.addSlot(RecipeIngredientRole.CATALYST, 110, 54)
                .setStandardSlotBackground()
                .addItemStack(new ItemStack(ModBlocks.FORGE_FURNACE.get()));
    }
}
