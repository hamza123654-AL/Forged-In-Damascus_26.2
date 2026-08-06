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
        add(ModBlocks.PIG_IRON_DOOR.get(), this::createDoorTable);
        dropSelf(ModBlocks.PIG_IRON_TRAPDOOR.get());
        dropSelf(ModBlocks.CAST_IRON_BLOCK.get());
        dropSelf(ModBlocks.CAST_IRON_BUTTON.get());
        dropSelf(ModBlocks.CAST_IRON_PRESSURE_PLATE.get());
        add(ModBlocks.CAST_IRON_DOOR.get(), this::createDoorTable);
        dropSelf(ModBlocks.CAST_IRON_TRAPDOOR.get());
        dropSelf(ModBlocks.DAMASCUS_STEEL_BLOCK.get());
        dropSelf(ModBlocks.DAMASCUS_STEEL_PRESSURE_PLATE.get());
        dropSelf(ModBlocks.DAMASCUS_STEEL_BUTTON.get());
        dropSelf(ModBlocks.DAMASCUS_STEEL_TRAPDOOR.get());
        add(ModBlocks.DAMASCUS_STEEL_DOOR.get(), this::createDoorTable);
        dropSelf(ModBlocks.COKE_COAL_BLOCK.get());
        dropSelf(ModBlocks.FORGE_FURNACE.get());
        dropSelf(ModBlocks.COKE_BRICKS.get());
        dropSelf(ModBlocks.COKE_BRICKS_STAIRS.get());
        dropSelf(ModBlocks.COKE_BRICKS_WALL.get());
        add(ModBlocks.COKE_BRICKS_SLAB.get(), this::createSlabItemTable);
        dropSelf(ModBlocks.PIGGY_BANK.get());
        dropSelf(ModBlocks.COKE_KILN.get());
        dropSelf(ModBlocks.ENGRAVED_LANTERN.get());
    }

    @Override
    protected Iterable<Block> getKnownBlocks() {
        return ModBlocks.BLOCKS.getEntries().stream().map(Holder::value)::iterator;
    }
}
