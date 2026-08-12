package net.hamzahimself.forgedindamascus.datagen;

import net.hamzahimself.forgedindamascus.ForgedInDamascus;
import net.hamzahimself.forgedindamascus.blocks.ModBlocks;
import net.hamzahimself.forgedindamascus.tags.blocks.CommonBlockTags;
import net.hamzahimself.forgedindamascus.tags.blocks.ModBlocksTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.neoforged.neoforge.common.data.BlockTagsProvider;

import java.util.concurrent.CompletableFuture;

public class ModBlocksTagsProvider extends BlockTagsProvider {
    public ModBlocksTagsProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider){
        super(output, lookupProvider, ForgedInDamascus.MOD_ID);
    }
    private static ResourceKey<Block> vanilla(Block block) {
        return BuiltInRegistries.BLOCK.getResourceKey(block).get();
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        tag(BlockTags.MINEABLE_WITH_PICKAXE)
                .add(ModBlocks.getRK(ModBlocks.COKE_COAL_BLOCK.get()))
                .add(ModBlocks.getRK(ModBlocks.DAMASCUS_STEEL_BLOCK.get()))
                .add(ModBlocks.getRK(ModBlocks.DAMASCUS_STEEL_PRESSURE_PLATE.get()))
                .add(ModBlocks.getRK(ModBlocks.DAMASCUS_STEEL_BUTTON.get()))
                .add(ModBlocks.getRK(ModBlocks.DAMASCUS_STEEL_DOOR.get()))
                .add(ModBlocks.getRK(ModBlocks.DAMASCUS_STEEL_TRAPDOOR.get()))
                .add(ModBlocks.getRK(ModBlocks.CAST_IRON_BLOCK.get()))
                .add(ModBlocks.getRK(ModBlocks.CAST_IRON_PRESSURE_PLATE.get()))
                .add(ModBlocks.getRK(ModBlocks.CAST_IRON_BUTTON.get()))
                .add(ModBlocks.getRK(ModBlocks.CAST_IRON_DOOR.get()))
                .add(ModBlocks.getRK(ModBlocks.CAST_IRON_TRAPDOOR.get()))
                .add(ModBlocks.getRK(ModBlocks.PIG_IRON_BLOCK.get()))
                .add(ModBlocks.getRK(ModBlocks.PIG_IRON_PRESSURE_PLATE.get()))
                .add(ModBlocks.getRK(ModBlocks.PIG_IRON_BUTTON.get()))
                .add(ModBlocks.getRK(ModBlocks.PIG_IRON_DOOR.get()))
                .add(ModBlocks.getRK(ModBlocks.PIG_IRON_TRAPDOOR.get()))
                .add(ModBlocks.getRK(ModBlocks.FORGE_FURNACE.get()))
                .add(ModBlocks.getRK(ModBlocks.COKE_BRICKS.get()))
                .add(ModBlocks.getRK(ModBlocks.COKE_BRICKS_SLAB.get()))
                .add(ModBlocks.getRK(ModBlocks.COKE_BRICKS_WALL.get()))
                .add(ModBlocks.getRK(ModBlocks.COKE_BRICKS_STAIRS.get()))
                .add(ModBlocks.getRK(ModBlocks.PIGGY_BANK.get()))
                .add(ModBlocks.getRK(ModBlocks.COKE_KILN.get()))
                .add(ModBlocks.getRK(ModBlocks.ENGRAVED_LANTERN.get()));

        tag(BlockTags.NEEDS_STONE_TOOL)
                .add(ModBlocks.getRK(ModBlocks.CAST_IRON_BLOCK.get()))
                .add(ModBlocks.getRK(ModBlocks.CAST_IRON_DOOR.get()))
                .add(ModBlocks.getRK(ModBlocks.CAST_IRON_TRAPDOOR.get()))
                .add(ModBlocks.getRK(ModBlocks.PIG_IRON_BLOCK.get()))
                .add(ModBlocks.getRK(ModBlocks.PIG_IRON_DOOR.get()))
                .add(ModBlocks.getRK(ModBlocks.PIG_IRON_TRAPDOOR.get()))
                .add(ModBlocks.getRK(ModBlocks.FORGE_FURNACE.get()));


        tag(BlockTags.NEEDS_DIAMOND_TOOL)
                .add(ModBlocks.getRK(ModBlocks.DAMASCUS_STEEL_BLOCK.get()))
                .add(ModBlocks.getRK(ModBlocks.DAMASCUS_STEEL_DOOR.get()))
                .add(ModBlocks.getRK(ModBlocks.DAMASCUS_STEEL_TRAPDOOR.get()));

        tag(BlockTags.INFINIBURN_OVERWORLD).add(ModBlocks.getRK(ModBlocks.COKE_COAL_BLOCK.get()));
        tag(BlockTags.INFINIBURN_END).add(ModBlocks.getRK(ModBlocks.COKE_COAL_BLOCK.get()));
        tag(BlockTags.INFINIBURN_NETHER).add(ModBlocks.getRK(ModBlocks.COKE_COAL_BLOCK.get()));

        tag(BlockTags.BUTTONS)
                .add(ModBlocks.getRK(ModBlocks.PIG_IRON_BUTTON.get()))
                .add(ModBlocks.getRK(ModBlocks.CAST_IRON_BUTTON.get()))
                .add(ModBlocks.getRK(ModBlocks.DAMASCUS_STEEL_BUTTON.get()));

        tag(BlockTags.PRESSURE_PLATES)
                .add(ModBlocks.getRK(ModBlocks.PIG_IRON_PRESSURE_PLATE.get()))
                .add(ModBlocks.getRK(ModBlocks.CAST_IRON_PRESSURE_PLATE.get()))
                .add(ModBlocks.getRK(ModBlocks.DAMASCUS_STEEL_PRESSURE_PLATE.get()));

        tag(BlockTags.DOORS)
                .add(ModBlocks.getRK(ModBlocks.PIG_IRON_DOOR.get()))
                .add(ModBlocks.getRK(ModBlocks.CAST_IRON_DOOR.get()))
                .add(ModBlocks.getRK(ModBlocks.DAMASCUS_STEEL_DOOR.get()));

        tag(BlockTags.TRAPDOORS)
                .add(ModBlocks.getRK(ModBlocks.PIG_IRON_TRAPDOOR.get()))
                .add(ModBlocks.getRK(ModBlocks.CAST_IRON_TRAPDOOR.get()))
                .add(ModBlocks.getRK(ModBlocks.DAMASCUS_STEEL_TRAPDOOR.get()));

        tag(BlockTags.WALLS)
                .add(ModBlocks.getRK(ModBlocks.COKE_BRICKS_WALL.get()));
        tag(BlockTags.STAIRS)
                .add(ModBlocks.getRK(ModBlocks.COKE_BRICKS_STAIRS.get()));
        tag(BlockTags.SLABS)
                .add(ModBlocks.getRK(ModBlocks.COKE_BRICKS_SLAB.get()));

        tag(ModBlocksTags.NEEDS_DAMASCUS_STEEL_TOOL)
                .addTag(BlockTags.NEEDS_DIAMOND_TOOL);

        tag(ModBlocksTags.INCORRECT_DAMASCUS_STEEL_TOOL)
                .addTag(BlockTags.INCORRECT_FOR_NETHERITE_TOOL);

        tag(ModBlocksTags.WORKSTATION_HEAT_SOURCE)
                .addTag(BlockTags.CAMPFIRES)
                .addTag(BlockTags.FIRE)
                .add(vanilla(Blocks.LAVA))
                .add(vanilla(Blocks.MAGMA_BLOCK));

        //common tags
        tag(CommonBlockTags.STORAGE_BLOCKS_CAST_IRON).add(ModBlocks.getRK(ModBlocks.CAST_IRON_BLOCK.get()));
        tag(CommonBlockTags.STORAGE_BLOCKS_PIG_IRON).add(ModBlocks.getRK(ModBlocks.PIG_IRON_BLOCK.get()));
        tag(CommonBlockTags.STORAGE_BLOCKS_COKE_COAL).add(ModBlocks.getRK(ModBlocks.COKE_COAL_BLOCK.get()));
        tag(CommonBlockTags.STORAGE_BLOCKS_DAMASCUS_STEEL).add(ModBlocks.getRK(ModBlocks.DAMASCUS_STEEL_BLOCK.get()));


        tag(CommonBlockTags.STORAGE_BLOCKS)
                .add(ModBlocks.getRK(ModBlocks.DAMASCUS_STEEL_BLOCK.get()))
                .add(ModBlocks.getRK(ModBlocks.COKE_COAL_BLOCK.get()))
                .add(ModBlocks.getRK(ModBlocks.PIG_IRON_BLOCK.get()))
                .add(ModBlocks.getRK(ModBlocks.CAST_IRON_BLOCK.get()));

        tag(CommonBlockTags.PLAYER_WORKSTATIONS)
                .add(ModBlocks.getRK(ModBlocks.COKE_KILN.get()))
                .add(ModBlocks.getRK(ModBlocks.FORGE_FURNACE.get()));

        tag(CommonBlockTags.PLAYER_WORKSTATIONS_FORGE_FURNACE)
                .add(ModBlocks.getRK(ModBlocks.FORGE_FURNACE.get()));

        tag(CommonBlockTags.PLAYER_WORKSTATIONS_COKE_KILN)
                .add(ModBlocks.getRK(ModBlocks.COKE_KILN.get()));
    }
}