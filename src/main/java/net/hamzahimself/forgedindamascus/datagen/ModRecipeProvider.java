package net.hamzahimself.forgedindamascus.datagen;

import net.hamzahimself.forgedindamascus.blocks.ModBlocks;
import net.hamzahimself.forgedindamascus.items.Moditems;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.world.item.crafting.Ingredient;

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
                .save(output,"damascus_steel_block_to_ingot");

        shapeless(RecipeCategory.MISC, Moditems.DAMASCUSSTEELNUGGET.get(), 9)
                .requires(Moditems.DAMASCUSSTEELINGOT)
                .unlockedBy(getHasName(Moditems.DAMASCUSSTEELINGOT.get()), has(Moditems.DAMASCUSSTEELINGOT))
                .group("Damascus Recipes")
                .save(output);

        shapeless(RecipeCategory.MISC, Moditems.DAMASCUSSTEELINGOT.get(), 1)
                .requires(Moditems.DAMASCUSSTEELNUGGET,9)
                .unlockedBy(getHasName(Moditems.DAMASCUSSTEELNUGGET.get()), has(Moditems.DAMASCUSSTEELNUGGET))
                .group("Damascus Recipes")
                .save(output,"damascus_steel_nugget_to_ingot");

        shapeless(RecipeCategory.BUILDING_BLOCKS, ModBlocks.DAMASCUS_STEEL_BLOCK.get(), 1)
                .requires(Moditems.DAMASCUSSTEELINGOT,9)
                .unlockedBy(getHasName(Moditems.DAMASCUSSTEELINGOT.get()), has(Moditems.DAMASCUSSTEELINGOT))
                .group("Damascus Recipes")
                .save(output);

        shaped(RecipeCategory.REDSTONE, ModBlocks.DAMASCUS_STEEL_PRESSURE_PLATE.get(), 1)
                .pattern("$$")
                .define('$',Moditems.DAMASCUSSTEELNUGGET.get())
                .unlockedBy(getHasName(Moditems.DAMASCUSSTEELNUGGET.get()), has(Moditems.DAMASCUSSTEELNUGGET))
                .group("Damascus Recipes")
                .save(output);

        shaped(RecipeCategory.REDSTONE, ModBlocks.DAMASCUS_STEEL_BUTTON.get(), 1)
                .pattern("$")
                .define('$',Moditems.DAMASCUSSTEELNUGGET.get())
                .unlockedBy(getHasName(Moditems.DAMASCUSSTEELINGOT.get()), has(Moditems.DAMASCUSSTEELINGOT))
                .group("Damascus Recipes")
                .save(output);

        doorBuilder(ModBlocks.DAMASCUS_STEEL_DOOR.get(), Ingredient.of(Moditems.DAMASCUSSTEELNUGGET.get()))
                .unlockedBy(getHasName(Moditems.DAMASCUSSTEELNUGGET.get()), has(Moditems.DAMASCUSSTEELNUGGET))
                .group("Damascus Recipes")
                .save(output);
        trapdoorBuilder(ModBlocks.DAMASCUS_STEEL_TRAPDOOR.get(), Ingredient.of(Moditems.DAMASCUSSTEELNUGGET.get()))
                .unlockedBy(getHasName(Moditems.DAMASCUSSTEELNUGGET.get()), has(Moditems.DAMASCUSSTEELNUGGET))
                .group("Damascus Recipes")
                .save(output);

        //coke coal
        shapeless(RecipeCategory.MISC, Moditems.COKECOAL.get(), 9)
                .requires(ModBlocks.COKE_COAL_BLOCK)
                .unlockedBy(getHasName(ModBlocks.COKE_COAL_BLOCK.get()), has(ModBlocks.COKE_COAL_BLOCK))
                .group("Damascus Recipes")
                .save(output);

        shapeless(RecipeCategory.BUILDING_BLOCKS, ModBlocks.COKE_COAL_BLOCK.get(), 1)
                .requires(Moditems.COKECOAL,9)
                .unlockedBy(getHasName(Moditems.COKECOAL.get()), has(Moditems.COKECOAL))
                .group("Damascus Recipes")
                .save(output);

        //pig iron
        shapeless(RecipeCategory.MISC, Moditems.PIGIRONINGOT.get(), 9)
                .requires(ModBlocks.PIG_IRON_BLOCK)
                .unlockedBy(getHasName(ModBlocks.PIG_IRON_BLOCK.get()), has(ModBlocks.PIG_IRON_BLOCK))
                .group("Damascus Recipes")
                .save(output, "pig_iron_block_to_ingot");

        shapeless(RecipeCategory.MISC, Moditems.PIGIRONNUGGET.get(), 9)
                .requires(Moditems.PIGIRONINGOT)
                .unlockedBy(getHasName(Moditems.PIGIRONINGOT.get()), has(Moditems.PIGIRONINGOT))
                .group("Damascus Recipes")
                .save(output);

        shapeless(RecipeCategory.MISC, Moditems.PIGIRONINGOT.get(), 1)
                .requires(Moditems.PIGIRONNUGGET,9)
                .unlockedBy(getHasName(Moditems.PIGIRONNUGGET.get()), has(Moditems.PIGIRONNUGGET))
                .group("Damascus Recipes")
                .save(output,"pig_iron_nugget_to_ingot");

        shapeless(RecipeCategory.BUILDING_BLOCKS, ModBlocks.PIG_IRON_BLOCK.get(), 1)
                .requires(Moditems.PIGIRONINGOT,9)
                .unlockedBy(getHasName(Moditems.PIGIRONINGOT.get()), has(Moditems.PIGIRONINGOT))
                .group("Damascus Recipes")
                .save(output);

        shaped(RecipeCategory.REDSTONE, ModBlocks.PIG_IRON_PRESSURE_PLATE.get(), 1)
                .pattern("$$")
                .define('$',Moditems.PIGIRONNUGGET.get())
                .unlockedBy(getHasName(Moditems.PIGIRONNUGGET.get()), has(Moditems.PIGIRONNUGGET))
                .group("Damascus Recipes")
                .save(output);

        shaped(RecipeCategory.REDSTONE, ModBlocks.PIG_IRON_BUTTON.get(), 1)
                .pattern("$")
                .define('$',Moditems.PIGIRONNUGGET.get())
                .unlockedBy(getHasName(Moditems.PIGIRONNUGGET.get()), has(Moditems.PIGIRONNUGGET))
                .group("Damascus Recipes")
                .save(output);

        doorBuilder(ModBlocks.PIG_IRON_DOOR.get(), Ingredient.of(Moditems.PIGIRONINGOT.get()))
                .unlockedBy(getHasName(Moditems.PIGIRONINGOT.get()), has(Moditems.PIGIRONINGOT))
                .group("Damascus Recipes")
                .save(output);
        trapdoorBuilder(ModBlocks.PIG_IRON_TRAPDOOR.get(), Ingredient.of(Moditems.PIGIRONINGOT.get()))
                .unlockedBy(getHasName(Moditems.PIGIRONINGOT.get()), has(Moditems.PIGIRONINGOT))
                .group("Damascus Recipes")
                .save(output);

        // cast iron
        shapeless(RecipeCategory.MISC, Moditems.CASTIRONINGOT.get(), 9)
                .requires(ModBlocks.CAST_IRON_BLOCK)
                .unlockedBy(getHasName(ModBlocks.CAST_IRON_BLOCK.get()), has(ModBlocks.CAST_IRON_BLOCK))
                .group("Damascus Recipes")
                .save(output, "cast_iron_block_to_ingot");

        shapeless(RecipeCategory.MISC, Moditems.CASTIRONNUGGET.get(), 9)
                .requires(Moditems.CASTIRONINGOT)
                .unlockedBy(getHasName(Moditems.CASTIRONINGOT.get()), has(Moditems.CASTIRONINGOT))
                .group("Damascus Recipes")
                .save(output);

        shapeless(RecipeCategory.MISC, Moditems.CASTIRONINGOT.get(), 1)
                .requires(Moditems.CASTIRONNUGGET,9)
                .unlockedBy(getHasName(Moditems.CASTIRONNUGGET.get()), has(Moditems.CASTIRONNUGGET))
                .group("Damascus Recipes")
                .save(output,"cast_iron_nugget_to_ingot");


        shapeless(RecipeCategory.BUILDING_BLOCKS, ModBlocks.CAST_IRON_BLOCK.get(), 1)
                .requires(Moditems.CASTIRONINGOT,9)
                .unlockedBy(getHasName(Moditems.CASTIRONINGOT.get()), has(Moditems.CASTIRONINGOT))
                .group("Damascus Recipes")
                .save(output);

        shaped(RecipeCategory.REDSTONE, ModBlocks.CAST_IRON_PRESSURE_PLATE.get(), 1)
                .pattern("$$")
                .define('$',Moditems.CASTIRONNUGGET.get())
                .unlockedBy(getHasName(Moditems.CASTIRONNUGGET.get()), has(Moditems.CASTIRONNUGGET))
                .group("Damascus Recipes")
                .save(output);

        shaped(RecipeCategory.REDSTONE, ModBlocks.CAST_IRON_BUTTON.get(), 1)
                .pattern("$")
                .define('$',Moditems.CASTIRONNUGGET.get())
                .unlockedBy(getHasName(Moditems.CASTIRONNUGGET.get()), has(Moditems.CASTIRONNUGGET))
                .group("Damascus Recipes")
                .save(output);

        doorBuilder(ModBlocks.CAST_IRON_DOOR.get(), Ingredient.of(Moditems.CASTIRONINGOT.get()))
                .unlockedBy(getHasName(Moditems.CASTIRONINGOT.get()), has(Moditems.CASTIRONINGOT))
                .group("Damascus Recipes")
                .save(output);
        trapdoorBuilder(ModBlocks.CAST_IRON_TRAPDOOR.get(), Ingredient.of(Moditems.CASTIRONINGOT.get()))
                .unlockedBy(getHasName(Moditems.CASTIRONINGOT.get()), has(Moditems.CASTIRONINGOT))
                .group("Damascus Recipes")
                .save(output);;

    }
}

