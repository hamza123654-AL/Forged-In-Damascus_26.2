package net.hamzahimself.forgedindamascus.recipe;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.PlacementInfo;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeBookCategory;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.item.crafting.display.RecipeDisplay;
import net.minecraft.world.level.Level;

import java.util.List;

public class CokeKilnRecipe implements Recipe<CokeKilnRecipeInput> {
    private final Ingredient input;
    private final ItemStackTemplate result;

    private PlacementInfo placementInfo;

    public CokeKilnRecipe(Ingredient input, ItemStackTemplate result) {
        this.input = input;
        this.result = result;
    }

    public Ingredient getInput() {
        return input;
    }

    public ItemStackTemplate getResult() {
        return result;
    }

    @Override
    public boolean matches(CokeKilnRecipeInput recipeInput, Level level) {
        return input.test(recipeInput.item());
    }

    @Override
    public ItemStack assemble(CokeKilnRecipeInput recipeInput) {
        return result.create();
    }

    @Override
    public boolean showNotification() {
        return true;
    }

    @Override
    public String group() {
        return "";
    }

    @Override
    public RecipeSerializer<? extends Recipe<CokeKilnRecipeInput>> getSerializer() {
        return ModRecipes.COKE_KILN_SERIALIZER.get();
    }

    @Override
    public RecipeType<? extends Recipe<CokeKilnRecipeInput>> getType() {
        return ModRecipes.COKE_KILN_TYPE.get();
    }

    @Override
    public PlacementInfo placementInfo() {
        if (this.placementInfo == null) {
            this.placementInfo = PlacementInfo.create(List.of(input));
        }
        return this.placementInfo;
    }

    @Override
    public RecipeBookCategory recipeBookCategory() {
        return ModRecipes.COKE_KILN_CATEGORY.get();
    }

    @Override
    public List<RecipeDisplay> display() {
        return List.of();
    }
}
