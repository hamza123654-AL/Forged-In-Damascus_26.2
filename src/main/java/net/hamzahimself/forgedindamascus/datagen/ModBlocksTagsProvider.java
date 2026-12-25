package net.hamzahimself.forgedindamascus.datagen;

import java.util.concurrent.CompletableFuture;
import net.hamzahimself.forgedindamascus.ForgedInDamascus;
import net.hamzahimself.forgedindamascus.blocks.ModBlocks;
import net.hamzahimself.forgedindamascus.items.ModToolTiers;
import net.hamzahimself.forgedindamascus.tags.blocks.CommonBlockTags;
import net.hamzahimself.forgedindamascus.tags.blocks.ModBlocksTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.block.Blocks;
import net.neoforged.neoforge.common.data.BlockTagsProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

public class ModBlocksTagsProvider extends BlockTagsProvider {

    public ModBlocksTagsProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, ExistingFileHelper helper) {
        super(output, lookupProvider, ForgedInDamascus.MOD_ID, helper);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        tag(BlockTags.MINEABLE_WITH_PICKAXE)
                .add(ModBlocks.COKE_COAL_BLOCK.get())
                .add(ModBlocks.DAMASCUS_STEEL_BLOCK.get())
                .add(ModBlocks.DAMASCUS_STEEL_PRESSURE_PLATE.get())
                .add(ModBlocks.DAMASCUS_STEEL_BUTTON.get())
                .add(ModBlocks.DAMASCUS_STEEL_DOOR.get())
                .add(ModBlocks.DAMASCUS_STEEL_TRAPDOOR.get())
                .add(ModBlocks.CAST_IRON_BLOCK.get())
                .add(ModBlocks.CAST_IRON_PRESSURE_PLATE.get())
                .add(ModBlocks.CAST_IRON_BUTTON.get())
                .add(ModBlocks.CAST_IRON_DOOR.get())
                .add(ModBlocks.CAST_IRON_TRAPDOOR.get())
                .add(ModBlocks.PIG_IRON_BLOCK.get())
                .add(ModBlocks.PIG_IRON_PRESSURE_PLATE.get())
                .add(ModBlocks.PIG_IRON_BUTTON.get())
                .add(ModBlocks.PIG_IRON_DOOR.get())
                .add(ModBlocks.PIG_IRON_TRAPDOOR.get())
                .add(ModBlocks.FORGE_FURNACE.get())
                .add(ModBlocks.COKE_BRICKS.get())
                .add(ModBlocks.COKE_BRICKS_SLAB.get())
                .add(ModBlocks.COKE_BRICKS_WALL.get())
                .add(ModBlocks.COKE_BRICKS_STAIRS.get())
                .add(ModBlocks.PIGGY_BANK.get())
                .add(ModBlocks.COKE_KILN.get())
                .add(ModBlocks.ENGRAVED_LANTERN.get());

        tag(BlockTags.NEEDS_STONE_TOOL)
                .add(ModBlocks.CAST_IRON_BLOCK.get())
                .add(ModBlocks.CAST_IRON_DOOR.get())
                .add(ModBlocks.CAST_IRON_TRAPDOOR.get())
                .add(ModBlocks.PIG_IRON_BLOCK.get())
                .add(ModBlocks.PIG_IRON_DOOR.get())
                .add(ModBlocks.PIG_IRON_TRAPDOOR.get())
                .add(ModBlocks.FORGE_FURNACE.get());


        tag(BlockTags.NEEDS_DIAMOND_TOOL)
                .add(ModBlocks.DAMASCUS_STEEL_BLOCK.get())
                .add(ModBlocks.DAMASCUS_STEEL_DOOR.get())
                .add(ModBlocks.DAMASCUS_STEEL_TRAPDOOR.get());

        tag(BlockTags.INFINIBURN_OVERWORLD).add(ModBlocks.COKE_COAL_BLOCK.get());
        tag(BlockTags.INFINIBURN_END).add(ModBlocks.COKE_COAL_BLOCK.get());
        tag(BlockTags.INFINIBURN_NETHER).add(ModBlocks.COKE_COAL_BLOCK.get());

        tag(BlockTags.BUTTONS)
                .add(ModBlocks.PIG_IRON_BUTTON.get())
                .add(ModBlocks.CAST_IRON_BUTTON.get())
                .add(ModBlocks.DAMASCUS_STEEL_BUTTON.get());

        tag(BlockTags.PRESSURE_PLATES)
                .add(ModBlocks.PIG_IRON_PRESSURE_PLATE.get())
                .add(ModBlocks.CAST_IRON_PRESSURE_PLATE.get())
                .add(ModBlocks.DAMASCUS_STEEL_PRESSURE_PLATE.get());

        tag(BlockTags.DOORS)
                .add(ModBlocks.PIG_IRON_DOOR.get())
                .add(ModBlocks.CAST_IRON_DOOR.get())
                .add(ModBlocks.DAMASCUS_STEEL_DOOR.get());

        tag(BlockTags.TRAPDOORS)
                .add(ModBlocks.PIG_IRON_TRAPDOOR.get())
                .add(ModBlocks.CAST_IRON_TRAPDOOR.get())
                .add(ModBlocks.DAMASCUS_STEEL_TRAPDOOR.get());

        tag(BlockTags.WALLS)
                .add(ModBlocks.COKE_BRICKS_WALL.get());
        tag(BlockTags.STAIRS)
                .add(ModBlocks.COKE_BRICKS_STAIRS.get());
        tag(BlockTags.SLABS)
                .add(ModBlocks.COKE_BRICKS_SLAB.get());

        tag(ModBlocksTags.NEEDS_DAMASCUS_STEEL_TOOL)
                .addTag(BlockTags.NEEDS_DIAMOND_TOOL);

        tag(ModBlocksTags.INCORRECT_DAMASCUS_STEEL_TOOL)
                .addTag(BlockTags.INCORRECT_FOR_NETHERITE_TOOL);

        tag(ModBlocksTags.WORKSTATION_HEAT_SOURCE)
                .addTag(BlockTags.CAMPFIRES)
                .addTag(BlockTags.FIRE)
                .add(Blocks.LAVA)
                .add(Blocks.MAGMA_BLOCK);

        //common tags
        tag(CommonBlockTags.STORAGE_BLOCKS_CAST_IRON).add(ModBlocks.CAST_IRON_BLOCK.get());
        tag(CommonBlockTags.STORAGE_BLOCKS_PIG_IRON).add(ModBlocks.PIG_IRON_BLOCK.get());
        tag(CommonBlockTags.STORAGE_BLOCKS_COKE_COAL).add(ModBlocks.COKE_COAL_BLOCK.get());
        tag(CommonBlockTags.STORAGE_BLOCKS_DAMASCUS_STEEL).add(ModBlocks.DAMASCUS_STEEL_BLOCK.get());


        tag(CommonBlockTags.STORAGE_BLOCKS)
                .add(ModBlocks.DAMASCUS_STEEL_BLOCK.get())
                .add(ModBlocks.COKE_COAL_BLOCK.get())
                .add(ModBlocks.PIG_IRON_BLOCK.get())
                .add(ModBlocks.CAST_IRON_BLOCK.get());

        tag(CommonBlockTags.PLAYER_WORKSTATIONS)
                .add(ModBlocks.COKE_KILN.get())
                .add(ModBlocks.FORGE_FURNACE.get());

        tag(CommonBlockTags.PLAYER_WORKSTATIONS_FORGE_FURNACE)
                .add(ModBlocks.FORGE_FURNACE.get());

        tag(CommonBlockTags.PLAYER_WORKSTATIONS_COKE_KILN)
                .add(ModBlocks.COKE_KILN.get());

         ModToolTiers.TAGS.forEach(t -> tag(t).addTag(ModBlocksTags.INCORRECT_DAMASCUS_STEEL_TOOL));
    }
}
