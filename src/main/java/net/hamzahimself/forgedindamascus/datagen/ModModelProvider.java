package net.hamzahimself.forgedindamascus.datagen;

import net.hamzahimself.forgedindamascus.ForgedInDamascus;
import net.hamzahimself.forgedindamascus.blocks.ModBlocks;
import net.hamzahimself.forgedindamascus.items.Moditems;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.ModelProvider;
import net.minecraft.client.data.models.model.ModelTemplates;
import net.minecraft.data.PackOutput;

public class ModModelProvider extends ModelProvider {
    public ModModelProvider(PackOutput output) {
        super(output, ForgedInDamascus.MOD_ID);
    }
    @Override
    protected void registerModels(BlockModelGenerators blockModels, ItemModelGenerators itemModels) {
        itemModels.generateFlatItem(Moditems.PIGIRONINGOT.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(Moditems.CASTIRONINGOT.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(Moditems.COKECOAL.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(Moditems.DAMASCUSSTEELINGOT.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(Moditems.DAMASCUSSTEELNUGGET.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(Moditems.PIGIRONNUGGET.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(Moditems.CASTIRONNUGGET.get(), ModelTemplates.FLAT_ITEM);



        //Blocks
        blockModels.createTrivialCube(ModBlocks.DAMASCUS_STEEL_BLOCK.get());
        blockModels.createTrivialCube(ModBlocks.COKE_COAL_BLOCK.get());
        blockModels.createTrivialCube(ModBlocks.CAST_IRON_BLOCK.get());
        blockModels.createTrivialCube(ModBlocks.PIG_IRON_BLOCK.get());
    }
}
