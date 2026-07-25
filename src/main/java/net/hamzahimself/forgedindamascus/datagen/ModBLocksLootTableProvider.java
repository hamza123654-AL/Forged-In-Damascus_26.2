package net.hamzahimself.forgedindamascus.datagen;


import net.hamzahimself.forgedindamascus.blocks.ModBlocks;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.level.block.Block;

import java.util.Set;

public class ModBLocksLootTableProvider extends BlockLootSubProvider {
    public ModBLocksLootTableProvider(HolderLookup.Provider regestries) {
        super(Set.of(), FeatureFlags.REGISTRY.allFlags(), regestries);

    }

    @Override
    protected void generate() {
        dropSelf(ModBlocks.PIG_IRON_BLOCK.get());
        dropSelf(ModBlocks.PIG_IRON_PRESSURE_PLATE.get());
        dropSelf(ModBlocks.PIG_IRON_BUTTON.get());
        dropSelf(ModBlocks.CAST_IRON_BLOCK.get());
        dropSelf(ModBlocks.CAST_IRON_BUTTON.get());
        dropSelf(ModBlocks.CAST_IRON_PRESSURE_PLATE.get());
        dropSelf(ModBlocks.DAMASCUS_STEEL_BLOCK.get());
        dropSelf(ModBlocks.DAMASCUS_STEEL_PRESSURE_PLATE.get());
        dropSelf(ModBlocks.DAMASCUS_STEEL_BUTTON.get());
        dropSelf(ModBlocks.COKE_COAL_BLOCK.get());
    }

    @Override
    protected Iterable<Block> getKnownBlocks() {
        return ModBlocks.BLOCKS.getEntries().stream().map(Holder::value)::iterator;
    }
}
