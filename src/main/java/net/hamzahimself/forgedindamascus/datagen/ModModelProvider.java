package net.hamzahimself.forgedindamascus.datagen;

import net.hamzahimself.forgedindamascus.ForgedInDamascus;
import net.hamzahimself.forgedindamascus.block.Modblocks;
import net.hamzahimself.forgedindamascus.item.Moditems;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.ModelProvider;
import net.minecraft.client.data.models.model.ModelTemplate;
import net.minecraft.client.data.models.model.ModelTemplates;
import net.minecraft.data.PackOutput;
import net.minecraft.world.item.Rarity;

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



        //Blocks
        blockModels.createTrivialCube(Modblocks.DAMASCUS_STEEL_BLOCK.get());
        blockModels.createTrivialCube(Modblocks.COKE_COAL_BLOCK.get());
        blockModels.createTrivialCube(Modblocks.CAST_IRON_BLOCK.get());
        blockModels.createTrivialCube(Modblocks.PIG_IRON_BLOCK.get());
    }
}
