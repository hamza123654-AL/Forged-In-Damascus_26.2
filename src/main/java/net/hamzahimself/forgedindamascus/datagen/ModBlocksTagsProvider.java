package net.hamzahimself.forgedindamascus.datagen;

import net.hamzahimself.forgedindamascus.ForgedInDamascus;
import net.hamzahimself.forgedindamascus.block.ModBlocks;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.BlockTags;
import net.neoforged.neoforge.common.data.BlockTagsProvider;

import java.util.concurrent.CompletableFuture;

public class ModBlocksTagsProvider extends BlockTagsProvider {
    public ModBlocksTagsProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider){
        super(output, lookupProvider, ForgedInDamascus.MOD_ID);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        tag(BlockTags.MINEABLE_WITH_PICKAXE)
                .add(ModBlocks.getRK(ModBlocks.COKE_COAL_BLOCK.get()))
                .add(ModBlocks.getRK(ModBlocks.DAMASCUS_STEEL_BLOCK.get()))
                .add(ModBlocks.getRK(ModBlocks.CAST_IRON_BLOCK.get()))
                .add(ModBlocks.getRK(ModBlocks.PIG_IRON_BLOCK.get()));

        tag(BlockTags.NEEDS_IRON_TOOL)
                .add(ModBlocks.getRK(ModBlocks.CAST_IRON_BLOCK.get()))
                .add(ModBlocks.getRK(ModBlocks.PIG_IRON_BLOCK.get()));

        tag(BlockTags.NEEDS_DIAMOND_TOOL)
                .add(ModBlocks.getRK(ModBlocks.DAMASCUS_STEEL_BLOCK.get()));

        tag(BlockTags.INFINIBURN_OVERWORLD).add(ModBlocks.getRK(ModBlocks.COKE_COAL_BLOCK.get()));
        tag(BlockTags.INFINIBURN_END).add(ModBlocks.getRK(ModBlocks.COKE_COAL_BLOCK.get()));
        tag(BlockTags.INFINIBURN_NETHER).add(ModBlocks.getRK(ModBlocks.COKE_COAL_BLOCK.get()));
    }
}
