package net.hamzahimself.forgedindamascus.recipe;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeInput;

/**
 * The 3 item stacks currently sitting in the forge furnace's input slots.
 */
public record ForgeFurnaceRecipeInput(ItemStack item1, ItemStack item2, ItemStack item3) implements RecipeInput {
    @Override
    public ItemStack getItem(int index) {
        return switch (index) {
            case 0 -> item1;
            case 1 -> item2;
            case 2 -> item3;
            default -> throw new IllegalArgumentException("No input slot: " + index);
        };
    }

    @Override
    public int size() {
        return 3;
    }
}
