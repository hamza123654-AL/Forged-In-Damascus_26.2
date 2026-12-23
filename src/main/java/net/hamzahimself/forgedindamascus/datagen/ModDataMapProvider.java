package net.hamzahimself.forgedindamascus.datagen;

import java.util.concurrent.CompletableFuture;
import net.hamzahimself.forgedindamascus.blocks.ModBlocks;
import net.hamzahimself.forgedindamascus.items.Moditems;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.DataMapProvider;
import net.neoforged.neoforge.registries.datamaps.builtin.FurnaceFuel;
import net.neoforged.neoforge.registries.datamaps.builtin.NeoForgeDataMaps;

public class ModDataMapProvider extends DataMapProvider {

    public ModDataMapProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider) {
        super(output, lookupProvider);
    }

    @Override
    protected void gather(HolderLookup.Provider provider) {
        builder(NeoForgeDataMaps.FURNACE_FUELS)
                .add(Moditems.COKECOAL.getId(), new FurnaceFuel(2400), false)
                .add(Moditems.FLAMING_CUBE.getId(), new FurnaceFuel(16800), false)
                .add(ModBlocks.COKE_COAL_BLOCK.getId(), new FurnaceFuel(21600), false);
    }
}
