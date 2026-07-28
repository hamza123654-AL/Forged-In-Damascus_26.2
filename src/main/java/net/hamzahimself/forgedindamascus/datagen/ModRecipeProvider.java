package net.hamzahimself.forgedindamascus.datagen;

import net.hamzahimself.forgedindamascus.blocks.ModBlocks;
import net.hamzahimself.forgedindamascus.items.Moditems;
import net.hamzahimself.forgedindamascus.tags.items.ModItemTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.recipes.SmithingTransformRecipeBuilder;
import net.minecraft.world.item.Items;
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

        pressurePlateBuilder(RecipeCategory.REDSTONE,ModBlocks.DAMASCUS_STEEL_PRESSURE_PLATE, Ingredient.of(Moditems.DAMASCUSSTEELNUGGET.get()))
                .unlockedBy(getHasName(Moditems.DAMASCUSSTEELNUGGET.get()), has(Moditems.DAMASCUSSTEELNUGGET))
                .group("Damascus Recipes")
                .save(output);

        buttonBuilder(ModBlocks.DAMASCUS_STEEL_BUTTON, Ingredient.of(Moditems.DAMASCUSSTEELNUGGET.get()))
                .unlockedBy(getHasName(Moditems.DAMASCUSSTEELNUGGET.get()), has(Moditems.DAMASCUSSTEELNUGGET))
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

        pressurePlateBuilder(RecipeCategory.REDSTONE,ModBlocks.PIG_IRON_PRESSURE_PLATE.get(), Ingredient.of(Moditems.PIGIRONNUGGET.get()))
                .unlockedBy(getHasName(Moditems.PIGIRONNUGGET.get()), has(Moditems.PIGIRONNUGGET))
                .group("Damascus Recipes")
                .save(output);

      buttonBuilder(ModBlocks.PIG_IRON_BUTTON.get(), Ingredient.of(Moditems.PIGIRONNUGGET.get()))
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

        pressurePlateBuilder(RecipeCategory.REDSTONE,ModBlocks.CAST_IRON_PRESSURE_PLATE.get(), Ingredient.of(Moditems.CASTIRONNUGGET.get()))
                .unlockedBy(getHasName(Moditems.CASTIRONNUGGET.get()), has(Moditems.CASTIRONNUGGET))
                .group("Damascus Recipes")
                .save(output);

        buttonBuilder(ModBlocks.CAST_IRON_BUTTON.get(), Ingredient.of(Moditems.CASTIRONNUGGET.get()))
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
                .save(output);

        //Damascus Smithing

        //sword
        SmithingTransformRecipeBuilder.smithing(
                        Ingredient.of(Moditems.DAMASCUS_STEEL_UPGRADE_TEMPLATE.get()),
                        Ingredient.of(Items.NETHERITE_SWORD),
                        Ingredient.of(Moditems.DAMASCUSSTEELINGOT),
                        RecipeCategory.COMBAT,
                        Moditems.DAMASCUS_STEEL_SWORD.get()
                )
                .unlocks(
                        "has_damascus_steel",
                        this.has(ModItemTags.DAMASCUS_TOOL_MATERIAL)
                )
                .save(this.output, "damascus_sword_smithing");
        //pickaxe
        SmithingTransformRecipeBuilder.smithing(
                        Ingredient.of(Moditems.DAMASCUS_STEEL_UPGRADE_TEMPLATE.get()),
                        Ingredient.of(Items.NETHERITE_PICKAXE),
                        Ingredient.of(Moditems.DAMASCUSSTEELINGOT.get()),
                        RecipeCategory.TOOLS,
                        Moditems.DAMASCUS_STEEL_PICKAXE.get()
                )
                .unlocks(
                        "has_damascus_steel",
                        this.has(ModItemTags.DAMASCUS_TOOL_MATERIAL)
                )
                .save(this.output, "damascus_pickaxe_smithing");


// Axe
        SmithingTransformRecipeBuilder.smithing(
                        Ingredient.of(Moditems.DAMASCUS_STEEL_UPGRADE_TEMPLATE.get()),
                        Ingredient.of(Items.NETHERITE_AXE),
                        Ingredient.of(Moditems.DAMASCUSSTEELINGOT.get()),
                        RecipeCategory.TOOLS,
                        Moditems.DAMASCUS_STEEL_AXE.get()
                )
                .unlocks(
                        "has_damascus_steel",
                        this.has(ModItemTags.DAMASCUS_TOOL_MATERIAL)
                )
                .save(this.output, "damascus_axe_smithing");


// Shovel
        SmithingTransformRecipeBuilder.smithing(
                        Ingredient.of(Moditems.DAMASCUS_STEEL_UPGRADE_TEMPLATE.get()),
                        Ingredient.of(Items.NETHERITE_SHOVEL),
                        Ingredient.of(Moditems.DAMASCUSSTEELINGOT.get()),
                        RecipeCategory.TOOLS,
                        Moditems.DAMASCUS_STEEL_SHOVEL.get()
                )
                .unlocks(
                        "has_damascus_steel",
                        this.has(ModItemTags.DAMASCUS_TOOL_MATERIAL)
                )
                .save(this.output, "damascus_shovel_smithing");


// Hoe
        SmithingTransformRecipeBuilder.smithing(
                        Ingredient.of(Moditems.DAMASCUS_STEEL_UPGRADE_TEMPLATE.get()),
                        Ingredient.of(Items.NETHERITE_HOE),
                        Ingredient.of(Moditems.DAMASCUSSTEELINGOT.get()),
                        RecipeCategory.TOOLS,
                        Moditems.DAMASCUS_STEEL_HOE.get()
                )
                .unlocks(
                        "has_damascus_steel",
                        this.has(ModItemTags.DAMASCUS_TOOL_MATERIAL)
                )
                .save(this.output, "damascus_hoe_smithing");


// Spear
        SmithingTransformRecipeBuilder.smithing(
                        Ingredient.of(Moditems.DAMASCUS_STEEL_UPGRADE_TEMPLATE.get()),
                        Ingredient.of(Items.NETHERITE_SPEAR),
                        Ingredient.of(Moditems.DAMASCUSSTEELINGOT.get()),
                        RecipeCategory.COMBAT,
                        Moditems.DAMASCUS_STEEL_SPEAR.get()
                )
                .unlocks(
                        "has_damascus_steel",
                        this.has(ModItemTags.DAMASCUS_TOOL_MATERIAL)
                )
                .save(this.output, "damascus_spear_smithing");




    }
}

