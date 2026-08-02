package net.hamzahimself.forgedindamascus.compat;

import net.hamzahimself.forgedindamascus.ForgedInDamascus;
import net.hamzahimself.forgedindamascus.blocks.ModBlocks;
import net.hamzahimself.forgedindamascus.recipe.CokeKilnRecipe;
import net.hamzahimself.forgedindamascus.recipe.ForgeFurnaceRecipe;
import net.hamzahimself.forgedindamascus.recipe.ModRecipes;
import mezz.jei.api.IModPlugin;
import mezz.jei.api.JeiPlugin;
import mezz.jei.api.helpers.IGuiHelper;
import mezz.jei.api.registration.IRecipeCatalystRegistration;
import mezz.jei.api.registration.IRecipeCategoryRegistration;
import mezz.jei.api.registration.IRecipeRegistration;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeHolder;

import javax.annotation.Nonnull;
import java.util.Collection;
import java.util.List;

@JeiPlugin
public class JEIForgedInDamascusPlugin implements IModPlugin {
    @Nonnull
    @Override
    public Identifier getPluginUid() {
        return Identifier.fromNamespaceAndPath(ForgedInDamascus.MOD_ID, "jei_plugin");
    }

    @Override
    public void registerCategories(IRecipeCategoryRegistration registration) {
        IGuiHelper guiHelper = registration.getJeiHelpers().getGuiHelper();
        registration.addRecipeCategories(
                new ForgeFurnaceRecipeCategory(guiHelper),
                new CokeKilnRecipeCategory(guiHelper)
        );
    }

    @Override
    public void registerRecipes(IRecipeRegistration registration) {
        Collection<RecipeHolder<ForgeFurnaceRecipe>> forgeFurnaceRecipes =
                JEIRecipeSync.byType(ModRecipes.FORGE_FURNACE_TYPE.get());
        registration.addRecipes(ForgeFurnaceRecipeCategory.TYPE, List.copyOf(forgeFurnaceRecipes));

        Collection<RecipeHolder<CokeKilnRecipe>> cokeKilnRecipes =
                JEIRecipeSync.byType(ModRecipes.COKE_KILN_TYPE.get());
        registration.addRecipes(CokeKilnRecipeCategory.TYPE, List.copyOf(cokeKilnRecipes));
    }

    @Override
    public void registerRecipeCatalysts(IRecipeCatalystRegistration registration) {
        registration.addCraftingStation(ForgeFurnaceRecipeCategory.TYPE, new ItemStack(ModBlocks.FORGE_FURNACE.get()));
        registration.addCraftingStation(CokeKilnRecipeCategory.TYPE, new ItemStack(ModBlocks.COKE_KILN.get()));
    }
}
