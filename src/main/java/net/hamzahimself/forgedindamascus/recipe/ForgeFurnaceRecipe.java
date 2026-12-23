package net.hamzahimself.forgedindamascus.recipe;

import net.minecraft.core.HolderLookup;
import net.minecraft.core.NonNullList;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.level.Level;

public class ForgeFurnaceRecipe implements Recipe<ForgeFurnaceRecipeInput> {
    private final Ingredient input1;
    private final Ingredient input2;
    private final Ingredient input3;
    private final ItemStack result;
    private final int cookingTime;

    private final int copyComponentsFromInput;

    public ForgeFurnaceRecipe(Ingredient input1, Ingredient input2, Ingredient input3, ItemStack result, int cookingTime, int copyComponentsFromInput) {
        this.input1 = input1;
        this.input2 = input2;
        this.input3 = input3;
        this.result = result;
        this.cookingTime = cookingTime;
        this.copyComponentsFromInput = copyComponentsFromInput;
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

    public ItemStack getResult() {
        return result;
    }

    public int getCookingTime() {
        return cookingTime;
    }

    public int getCopyComponentsFromInput() {
        return copyComponentsFromInput;
    }

    @Override
    public boolean matches(ForgeFurnaceRecipeInput input, Level level) {
        ItemStack[] items = {input.item1(), input.item2(), input.item3()};
        Ingredient[] ingredients = {input1, input2, input3};
        boolean[] used = new boolean[3];
        return matchesUnordered(items, ingredients, used, 0, null);
    }

    private boolean matchesUnordered(ItemStack[] items, Ingredient[] ingredients, boolean[] used, int ingredientIndex, int[] assignmentOut) {
        if (ingredientIndex == ingredients.length) {
            return true;
        }
        for (int i = 0; i < items.length; i++) {
            if (!used[i] && ingredients[ingredientIndex].test(items[i])) {
                used[i] = true;
                if (assignmentOut != null) {
                    assignmentOut[ingredientIndex] = i;
                }
                if (matchesUnordered(items, ingredients, used, ingredientIndex + 1, assignmentOut)) {
                    return true;
                }
                used[i] = false;
            }
        }
        return false;
    }

    @Override
    public ItemStack assemble(ForgeFurnaceRecipeInput input, HolderLookup.Provider registries) {
        ItemStack output = result.copy();

        if (copyComponentsFromInput >= 1 && copyComponentsFromInput <= 3) {
            ItemStack[] items = {input.item1(), input.item2(), input.item3()};
            Ingredient[] ingredients = {input1, input2, input3};
            boolean[] used = new boolean[3];
            int[] assignment = new int[3];

            if (matchesUnordered(items, ingredients, used, 0, assignment)) {
                int sourceSlot = assignment[copyComponentsFromInput - 1];
                ItemStack source = items[sourceSlot];
                output.applyComponents(source.getComponentsPatch());
                if (output.isDamageableItem()) {
                    output.setDamageValue(0);
                }
            }
        }

        return output;
    }

    @Override
    public boolean canCraftInDimensions(int width, int height) {
        return true;
    }

    @Override
    public ItemStack getResultItem(HolderLookup.Provider registries) {
        return result;
    }

    @Override
    public NonNullList<Ingredient> getIngredients() {
        return NonNullList.of(Ingredient.EMPTY, input1, input2, input3);
    }

    // keeps it out of the vanilla recipe book
    @Override
    public boolean isSpecial() {
        return true;
    }

    @Override
    public RecipeSerializer<?> getSerializer() {
        return ModRecipes.FORGE_FURNACE_SERIALIZER.get();
    }

    @Override
    public RecipeType<?> getType() {
        return ModRecipes.FORGE_FURNACE_TYPE.get();
    }
}
