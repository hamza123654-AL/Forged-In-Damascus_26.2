package net.hamzahimself.forgedindamascus.datagen;

import net.hamzahimself.forgedindamascus.blocks.ModBlocks;
import net.hamzahimself.forgedindamascus.items.Moditems;
import net.hamzahimself.forgedindamascus.tags.items.ModItemTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.*;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.CookingBookCategory;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.block.Blocks;
import net.neoforged.neoforge.common.Tags;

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

        shaped(RecipeCategory.MISC, Moditems.DAMASCUS_STEEL_UPGRADE_TEMPLATE.get(), 2)
                .pattern("DTD")
                .pattern("DBD")
                .pattern("DDD")
                .define('D', Ingredient.of(Moditems.DAMASCUSSTEELNUGGET.get()))
                .define('T', Ingredient.of(Moditems.DAMASCUS_STEEL_UPGRADE_TEMPLATE.get()))
                .define('B', Items.DEEPSLATE)
                .unlockedBy(getHasName(Moditems.DAMASCUS_STEEL_UPGRADE_TEMPLATE.get()),has(Moditems.DAMASCUS_STEEL_UPGRADE_TEMPLATE))
                .group("Damascus Recipes")
                .save(output, "damascus_steel_upgrade_duplication");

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
                .save(output , "cast_iron_block");

        pressurePlateBuilder(RecipeCategory.REDSTONE,ModBlocks.CAST_IRON_PRESSURE_PLATE.get(), Ingredient.of(Moditems.CASTIRONNUGGET.get()))
                .unlockedBy(getHasName(Moditems.CASTIRONNUGGET.get()), has(Moditems.CASTIRONNUGGET))
                .group("Damascus Recipes")
                .save(output , "cast_iron_plate");

        buttonBuilder(ModBlocks.CAST_IRON_BUTTON.get(), Ingredient.of(Moditems.CASTIRONNUGGET.get()))
                .unlockedBy(getHasName(Moditems.CASTIRONNUGGET.get()), has(Moditems.CASTIRONNUGGET))
                .group("Damascus Recipes")
                .save(output , "cast_iron_nugget");

        doorBuilder(ModBlocks.CAST_IRON_DOOR.get(), Ingredient.of(Moditems.CASTIRONINGOT.get()))
                .unlockedBy(getHasName(Moditems.CASTIRONINGOT.get()), has(Moditems.CASTIRONINGOT))
                .group("Damascus Recipes")
                .save(output);
        trapdoorBuilder(ModBlocks.CAST_IRON_TRAPDOOR.get(), Ingredient.of(Moditems.CASTIRONINGOT.get()))
                .unlockedBy(getHasName(Moditems.CASTIRONINGOT.get()), has(Moditems.CASTIRONINGOT))
                .group("Damascus Recipes")
                .save(output , "cast_iron_ingot");

        shaped(RecipeCategory.COMBAT, Moditems.CAST_IRON_SKILLET.get(),1)
                .pattern("CCC")
                .pattern("CCC")
                .pattern(" S ")
                .define('C', Ingredient.of(Moditems.CASTIRONINGOT.get()))
                .define('S', Ingredient.of(Items.STICK))
                .unlockedBy(getHasName(Moditems.CASTIRONINGOT.get()), has(Moditems.CASTIRONINGOT))
                .group("Damascus Recipes")
                .save(output , "cast_iron_skillet");

        shaped(RecipeCategory.MISC, Moditems.FLAMING_CUBE.get(),1)
                .pattern("BPB")
                .pattern("PNP")
                .pattern("BPB")
                .define('B', Ingredient.of(Items.BLAZE_ROD))
                .define('P', Ingredient.of(Items.BLAZE_POWDER))
                .define('N', Ingredient.of(Moditems.COKECOAL.get()))
                .unlockedBy(getHasName(Items.BLAZE_ROD), has(Items.BLAZE_ROD))
                .group("Damascus Recipes")
                .save(output , "flaming_cube");

        shaped(RecipeCategory.MISC, Moditems.MOLOTOV_COCKTAIL.get(),4)
                .pattern(" B ")
                .pattern("BFB")
                .pattern(" B ")
                .define('B', Ingredient.of(Items.GLASS_BOTTLE))
                .define('F', Ingredient.of(Moditems.FLAMING_CUBE.get()))
                .unlockedBy(getHasName(Items.BLAZE_ROD), has(Items.BLAZE_ROD))
                .group("Damascus Recipes")
                .save(output , "molotov_cocktail");

        shaped(RecipeCategory.MISC, Moditems.HIGH_EXPLOSIVE_CUBE.get(),1)
                .pattern("TGT")
                .pattern("GCG")
                .pattern("TGT")
                .define('T', Ingredient.of(Blocks.TNT))
                .define('G', Ingredient.of(Items.GUNPOWDER))
                .define('C', Ingredient.of(Items.END_CRYSTAL))
                .unlockedBy(getHasName(Items.GUNPOWDER), has(Items.GUNPOWDER))
                .group("Damascus Recipes")
                .save(output , "high_explosive_cube");

        shaped(RecipeCategory.MISC, Moditems.DYNAMITE.get(),4)
                .pattern(" P ")
                .pattern("PHP")
                .pattern(" P ")
                .define('P', Ingredient.of(Items.PAPER))
                .define('H', Ingredient.of(Moditems.HIGH_EXPLOSIVE_CUBE.get()))
                .unlockedBy(getHasName(Moditems.HIGH_EXPLOSIVE_CUBE.get()), has(Moditems.HIGH_EXPLOSIVE_CUBE.get()))
                .group("Damascus Recipes")
                .save(output , "dynamite");


        shaped(RecipeCategory.MISC, Moditems.AQUATIC_CUBE.get(),1)
                .pattern("FKF")
                .pattern("KNK")
                .pattern("FKF")
                .define('F', Tags.Items.FOODS_RAW_FISH)
                .define('K', Ingredient.of(Items.KELP))
                .define('N', Ingredient.of(Items.NAUTILUS_SHELL))
                .unlockedBy(getHasName(Items.NAUTILUS_SHELL), has(Items.NAUTILUS_SHELL))
                .group("Damascus Recipes")
                .save(output , "aquatic_cube");

        shapeless(RecipeCategory.MISC, Moditems.SPONGE_BALL.get(), 1)
                .requires(Moditems.AQUATIC_CUBE,1)
                .requires(Items.SPONGE,1)
                .unlockedBy(getHasName(Blocks.SPONGE), has(Blocks.SPONGE))
                .group("Damascus Recipes")
                .save(output , "spongeball");

        SimpleCookingRecipeBuilder.smelting(
                        Ingredient.of(Moditems.WET_SPONGE_BALL.get()),
                        RecipeCategory.MISC,
                        CookingBookCategory.MISC,
                        Moditems.SPONGE_BALL.get(),
                        0.1f,
                        200)
                .unlockedBy(getHasName(Moditems.WET_SPONGE_BALL.get()), has(Moditems.WET_SPONGE_BALL.get()))
                .group("Damascus Recipes")
                .save(output , "spongeball_smelting");

        shaped(RecipeCategory.MISC, Moditems.EARTH_CUBE.get(),1)
                .pattern("TGT")
                .pattern("IAR")
                .pattern("SDS")
                .define('S', Ingredient.of(Blocks.STONE))
                .define('T', Ingredient.of(Blocks.DIRT))
                .define('A', Ingredient.of(Items.EMERALD))
                .define('D', Ingredient.of(Items.DIAMOND))
                .define('G', Ingredient.of(Items.GOLD_INGOT))
                .define('I', Ingredient.of(Items.IRON_INGOT))
                .define('R', Ingredient.of(Items.REDSTONE))
                .unlockedBy(getHasName(Items.EMERALD), has(Items.EMERALD))
                .group("Damascus Recipes")
                .save(output , "earth_cube");

        shaped(RecipeCategory.MISC, Moditems.ENDER_CUBE.get(),1)
                .pattern("SPS")
                .pattern("PEP")
                .pattern("SPS")
                .define('S', Ingredient.of(Blocks.END_STONE))
                .define('P', Ingredient.of(Blocks.PURPUR_BLOCK))
                .define('E', Ingredient.of(Items.ENDER_PEARL))
                .unlockedBy(getHasName(Blocks.END_STONE), has(Blocks.END_STONE))
                .group("Damascus Recipes")
                .save(output , "ender_cube");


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

        //deco
        shapeless(RecipeCategory.MISC, ModBlocks.COKE_BRICKS.get(), 4)
                .requires(Blocks.MUD,1)
                .requires(Items.BRICK,3)
                .unlockedBy(getHasName(Items.BRICK), has(Items.BRICK))
                .group("Damascus Recipes")
                .save(output,"coke_bricks");

        stairBuilder(ModBlocks.COKE_BRICKS_STAIRS.get(), Ingredient.of(ModBlocks.COKE_BRICKS.get()))
                .unlockedBy(getHasName(ModBlocks.COKE_BRICKS), has(ModBlocks.COKE_BRICKS))
                .group("Damascus Recipes")
                .save(output,"coke_bricks_stairs");

        slabBuilder(RecipeCategory.BUILDING_BLOCKS,ModBlocks.COKE_BRICKS_SLAB.get(), Ingredient.of(ModBlocks.COKE_BRICKS.get()))
                .unlockedBy(getHasName(ModBlocks.COKE_BRICKS), has(ModBlocks.COKE_BRICKS))
                .group("Damascus Recipes")
                .save(output,"coke_bricks_slab");

        wallBuilder(RecipeCategory.BUILDING_BLOCKS,ModBlocks.COKE_BRICKS_WALL.get(), Ingredient.of(ModBlocks.COKE_BRICKS.get()))
                .unlockedBy(getHasName(ModBlocks.COKE_BRICKS), has(ModBlocks.COKE_BRICKS))
                .group("Damascus Recipes")
                .save(output,"coke_bricks_wall");

        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS,ModBlocks.COKE_BRICKS_STAIRS,ModBlocks.COKE_BRICKS);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS,ModBlocks.COKE_BRICKS_SLAB,ModBlocks.COKE_BRICKS,2);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS,ModBlocks.COKE_BRICKS_WALL,ModBlocks.COKE_BRICKS);

//armor

        shaped(RecipeCategory.COMBAT, Items.CHAINMAIL_HELMET,1)
                .pattern("CCC")
                .pattern("C C")
                .define('C', Ingredient.of(Items.IRON_CHAIN))
                .unlockedBy(getHasName(Items.IRON_CHAIN), has(Items.IRON_CHAIN))
                .group("Damascus Recipes")
                .save(output,"chain_helmet");

        shaped(RecipeCategory.COMBAT, Items.CHAINMAIL_CHESTPLATE,1)
                .pattern("C C")
                .pattern("CCC")
                .pattern("CCC")
                .define('C', Ingredient.of(Items.IRON_CHAIN))
                .unlockedBy(getHasName(Items.IRON_CHAIN), has(Items.IRON_CHAIN))
                .group("Damascus Recipes")
                .save(output,"chain_chestplate");

        shaped(RecipeCategory.COMBAT, Items.CHAINMAIL_LEGGINGS,1)
                .pattern("CCC")
                .pattern("C C")
                .pattern("C C")
                .define('C', Ingredient.of(Items.IRON_CHAIN))
                .unlockedBy(getHasName(Items.IRON_CHAIN), has(Items.IRON_CHAIN))
                .group("Damascus Recipes")
                .save(output,"chain_leggings");

        shaped(RecipeCategory.COMBAT, Items.CHAINMAIL_BOOTS,1)
                .pattern("C C")
                .pattern("C C")
                .define('C', Ingredient.of(Items.IRON_CHAIN))
                .unlockedBy(getHasName(Items.IRON_CHAIN), has(Items.IRON_CHAIN))
                .group("Damascus Recipes")
                .save(output,"chain_boots");

        //functional
        shaped(RecipeCategory.DECORATIONS, ModBlocks.FORGE_FURNACE,1)
                .pattern("BNB")
                .pattern("NRN")
                .pattern("BTB")
                .define('B', Ingredient.of(Items.BLAZE_ROD))
                .define('N', Ingredient.of(Blocks.NETHER_BRICKS))
                .define('R', Ingredient.of(Blocks.NETHERITE_BLOCK))
                .define('T', Ingredient.of(Blocks.TINTED_GLASS))
                .unlockedBy(getHasName(Items.NETHERITE_INGOT), has(Items.NETHERITE_INGOT))
                .group("Damascus Recipes")
                .save(output,"forge_furnace");

        shaped(RecipeCategory.DECORATIONS, ModBlocks.PIGGY_BANK,1)
                .pattern("P P")
                .pattern("PCP")
                .pattern("PPP")
                .define('P', Ingredient.of(Moditems.PIGIRONINGOT.get()))
                .define('C', Ingredient.of(Blocks.CHEST))
                .unlockedBy(getHasName(Moditems.PIGIRONINGOT.get()), has(Moditems.PIGIRONINGOT.get()))
                .group("Damascus Recipes")
                .save(output,"piggy_bank");

        shaped(RecipeCategory.DECORATIONS, ModBlocks.ENGRAVED_LANTERN,4)
                .pattern("SGS")
                .pattern("GCG")
                .pattern("SGS")
                .define('S', Ingredient.of(Items.STICK))
                .define('G', Ingredient.of(Items.GOLD_NUGGET))
                .define('C', Ingredient.of(Moditems.COKECOAL.get()))
                .unlockedBy(getHasName(Moditems.COKECOAL.get()), has(Moditems.COKECOAL.get()))
                .group("Damascus Recipes")
                .save(output,"engraved_lantern");

        shaped(RecipeCategory.DECORATIONS, ModBlocks.COKE_KILN,1)
                .pattern("BBB")
                .pattern("BFB")
                .pattern("BBB")
                .define('F', Ingredient.of(Blocks.FURNACE))
                .define('B', Ingredient.of(ModBlocks.COKE_BRICKS.get()))
                .unlockedBy(getHasName(ModBlocks.COKE_BRICKS.get()), has(ModBlocks.COKE_BRICKS.get()))
                .group("Damascus Recipes")
                .save(output,"coke_kiln");




        SmithingTransformRecipeBuilder.smithing(
                        Ingredient.of(Moditems.DAMASCUS_STEEL_UPGRADE_TEMPLATE.get()),
                        Ingredient.of(Items.CHAINMAIL_HELMET),
                        Ingredient.of(ModBlocks.DAMASCUS_STEEL_BLOCK.get()),
                        RecipeCategory.COMBAT,
                        Moditems.DAMASCUS_STEEL_HELMET.get()
                )
                .unlocks(
                        "has_damascus_steel",
                        this.has(ModItemTags.DAMASCUS_STEEL_REPAIRABLE)
                )
                .save(this.output, "damascus_helmet_smithing");

        SmithingTransformRecipeBuilder.smithing(
                        Ingredient.of(Moditems.DAMASCUS_STEEL_UPGRADE_TEMPLATE.get()),
                        Ingredient.of(Items.CHAINMAIL_CHESTPLATE),
                        Ingredient.of(ModBlocks.DAMASCUS_STEEL_BLOCK.get()),
                        RecipeCategory.COMBAT,
                        Moditems.DAMASCUS_STEEL_CHESTPLATE.get()
                )
                .unlocks(
                        "has_damascus_steel",
                        this.has(ModItemTags.DAMASCUS_STEEL_REPAIRABLE)
                )
                .save(this.output, "damascus_chestplate_smithing");

        SmithingTransformRecipeBuilder.smithing(
                        Ingredient.of(Moditems.DAMASCUS_STEEL_UPGRADE_TEMPLATE.get()),
                        Ingredient.of(Items.CHAINMAIL_LEGGINGS),
                        Ingredient.of(ModBlocks.DAMASCUS_STEEL_BLOCK.get()),
                        RecipeCategory.COMBAT,
                        Moditems.DAMASCUS_STEEL_LEGGINGS.get()
                )
                .unlocks(
                        "has_damascus_steel",
                        this.has(ModItemTags.DAMASCUS_STEEL_REPAIRABLE)
                )
                .save(this.output, "damascus_leggings_smithing");



        SmithingTransformRecipeBuilder.smithing(
                        Ingredient.of(Moditems.DAMASCUS_STEEL_UPGRADE_TEMPLATE.get()),
                        Ingredient.of(Items.CHAINMAIL_BOOTS),
                        Ingredient.of(ModBlocks.DAMASCUS_STEEL_BLOCK.get()),
                        RecipeCategory.COMBAT,
                        Moditems.DAMASCUS_STEEL_BOOTS.get()
                )
                .unlocks(
                        "has_damascus_steel",
                        this.has(ModItemTags.DAMASCUS_STEEL_REPAIRABLE)
                )
                .save(this.output, "damascus_boots_smithing");





    }
}

