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


public class ForgeFurnaceRecipe implements Recipe<ForgeFurnaceRecipeInput> {
    private final Ingredient input1;
    private final Ingredient input2;
    private final Ingredient input3;
    private final ItemStackTemplate result;

    private PlacementInfo placementInfo;

    public ForgeFurnaceRecipe(Ingredient input1, Ingredient input2, Ingredient input3, ItemStackTemplate result) {
        this.input1 = input1;
        this.input2 = input2;
        this.input3 = input3;
        this.result = result;
    }

    public Ingredient getInput1() {
        return input1;
    }

    public Ingredient getInput2() {
        return input2;
    }

    public Ingredient getInput3() {
        return input3;
    }

    public ItemStackTemplate getResult() {
        return result;
    }

    @Override
    public boolean matches(ForgeFurnaceRecipeInput input, Level level) {
        ItemStack[] items = {input.item1(), input.item2(), input.item3()};
        Ingredient[] ingredients = {input1, input2, input3};
        boolean[] used = new boolean[3];
        return matchesUnordered(items, ingredients, used, 0);
    }


    private boolean matchesUnordered(ItemStack[] items, Ingredient[] ingredients, boolean[] used, int ingredientIndex) {
        if (ingredientIndex == ingredients.length) {
            return true;
        }
        for (int i = 0; i < items.length; i++) {
            if (!used[i] && ingredients[ingredientIndex].test(items[i])) {
                used[i] = true;
                if (matchesUnordered(items, ingredients, used, ingredientIndex + 1)) {
                    return true;
                }
                used[i] = false;
            }
        }
        return false;
    }

    @Override
    public ItemStack assemble(ForgeFurnaceRecipeInput input) {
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
    public RecipeSerializer<? extends Recipe<ForgeFurnaceRecipeInput>> getSerializer() {
        return ModRecipes.FORGE_FURNACE_SERIALIZER.get();
    }

    @Override
    public RecipeType<? extends Recipe<ForgeFurnaceRecipeInput>> getType() {
        return ModRecipes.FORGE_FURNACE_TYPE.get();
    }

    @Override
    public PlacementInfo placementInfo() {
        if (this.placementInfo == null) {
            this.placementInfo = PlacementInfo.create(List.of(input1, input2, input3));
        }
        return this.placementInfo;
    }

    @Override
    public RecipeBookCategory recipeBookCategory() {
        return ModRecipes.FORGE_FURNACE_CATEGORY.get();
    }

    @Override
    public List<RecipeDisplay> display() {

        return List.of();
    }
}