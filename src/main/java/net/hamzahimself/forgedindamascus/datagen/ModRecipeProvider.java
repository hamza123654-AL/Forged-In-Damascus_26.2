package net.hamzahimself.forgedindamascus.datagen;

import net.hamzahimself.forgedindamascus.block.ModBlocks;
import net.hamzahimself.forgedindamascus.item.Moditems;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;

import java.util.concurrent.CompletableFuture;

public class ModRecipeProvider extends RecipeProvider {


    public ModRecipeProvider(HolderLookup.Provider registries, RecipeOutput output) {
        super(registries, output);
    }


    public static class runner extends RecipeProvider.Runner {
        public runner(PackOutput packOutput, CompletableFuture<HolderLookup.Provider> registries) {
            super(packOutput, registries);
        }

        @Override
        protected RecipeProvider createRecipeProvider(HolderLookup.Provider registries, RecipeOutput output) {
            return new ModRecipeProvider(registries, output);
        }

        @Override
        public String getName() {
            return "Damascus Recipes";
        }
    }

    @Override
    protected void buildRecipes() {
        shapeless(RecipeCategory.MISC, Moditems.DAMASCUSSTEELINGOT.get(), 9)
                .requires(ModBlocks.DAMASCUS_STEEL_BLOCK)
                .unlockedBy(getHasName(ModBlocks.DAMASCUS_STEEL_BLOCK.get()), has(ModBlocks.DAMASCUS_STEEL_BLOCK))
                .group("Damascus Recipes")
                .save(output);


        shapeless(RecipeCategory.MISC, Moditems.COKECOAL.get(), 9)
                .requires(ModBlocks.COKE_COAL_BLOCK)
                .unlockedBy(getHasName(ModBlocks.COKE_COAL_BLOCK.get()), has(ModBlocks.COKE_COAL_BLOCK))
                .group("Damascus Recipes")
                .save(output);

        shapeless(RecipeCategory.MISC, Moditems.PIGIRONINGOT.get(), 9)
                .requires(ModBlocks.PIG_IRON_BLOCK)
                .unlockedBy(getHasName(ModBlocks.PIG_IRON_BLOCK.get()), has(ModBlocks.PIG_IRON_BLOCK))
                .group("Damascus Recipes")
                .save(output);

        shapeless(RecipeCategory.MISC, Moditems.CASTIRONINGOT.get(), 9)
                .requires(ModBlocks.CAST_IRON_BLOCK)
                .unlockedBy(getHasName(ModBlocks.CAST_IRON_BLOCK.get()), has(ModBlocks.CAST_IRON_BLOCK))
                .group("Damascus Recipes")
                .save(output);

        shapeless(RecipeCategory.BUILDING_BLOCKS, ModBlocks.DAMASCUS_STEEL_BLOCK.get(), 1)
                .requires(Moditems.DAMASCUSSTEELINGOT,9)
                .unlockedBy(getHasName(Moditems.DAMASCUSSTEELINGOT.get()), has(Moditems.DAMASCUSSTEELINGOT))
                .group("Damascus Recipes")
                .save(output);

        shapeless(RecipeCategory.BUILDING_BLOCKS, ModBlocks.COKE_COAL_BLOCK.get(), 1)
                .requires(Moditems.COKECOAL,9)
                .unlockedBy(getHasName(Moditems.COKECOAL.get()), has(Moditems.COKECOAL))
                .group("Damascus Recipes")
                .save(output);

        shapeless(RecipeCategory.BUILDING_BLOCKS, ModBlocks.PIG_IRON_BLOCK.get(), 1)
                .requires(Moditems.PIGIRONINGOT,9)
                .unlockedBy(getHasName(Moditems.PIGIRONINGOT.get()), has(Moditems.PIGIRONINGOT))
                .group("Damascus Recipes")
                .save(output);

        shapeless(RecipeCategory.BUILDING_BLOCKS, ModBlocks.CAST_IRON_BLOCK.get(), 1)
                .requires(Moditems.CASTIRONINGOT,9)
                .unlockedBy(getHasName(Moditems.CASTIRONINGOT.get()), has(Moditems.CASTIRONINGOT))
                .group("Damascus Recipes")
                .save(output);
                //to add another recipe with the same output put , after output and give it a string name

    }
}

