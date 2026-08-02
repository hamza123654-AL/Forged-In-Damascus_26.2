package net.hamzahimself.forgedindamascus.recipe;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeInput;

public record CokeKilnRecipeInput(ItemStack item) implements RecipeInput {
    @Override
    public ItemStack getItem(int index) {
        if (index == 0) {
            return item;
        }
        throw new IllegalArgumentException("No input slot: " + index);
    }

    @Override
    public int size() {
        return 1;
    }
}
