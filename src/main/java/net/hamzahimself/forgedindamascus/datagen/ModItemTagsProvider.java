package net.hamzahimself.forgedindamascus.datagen;

import net.hamzahimself.forgedindamascus.ForgedInDamascus;
import net.hamzahimself.forgedindamascus.item.Moditems;
import net.hamzahimself.forgedindamascus.tags.items.CommonItemTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.ItemTags;
import net.neoforged.neoforge.common.data.ItemTagsProvider;

import java.util.concurrent.CompletableFuture;

import static net.hamzahimself.forgedindamascus.item.Moditems.*;

public class ModItemTagsProvider extends ItemTagsProvider
{
    public ModItemTagsProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider) {
        super(output, lookupProvider, ForgedInDamascus.MOD_ID);
    }

    @Override
    protected void addTags(HolderLookup.Provider registries) {

    //common tags
        tag(CommonItemTags.INGOT_DAMASCUS_STEEL).add(Moditems.getRK(DAMASCUSSTEELINGOT.get()));
        tag(CommonItemTags.INGOT_CAST_IRON).add(Moditems.getRK(CASTIRONINGOT.get()));
        tag(CommonItemTags.INGOT_PIG_IRON).add(Moditems.getRK(PIGIRONINGOT.get()));

        tag(CommonItemTags.INGOTS)
                .add(Moditems.getRK(PIGIRONINGOT.get()))
                .add(Moditems.getRK(CASTIRONINGOT.get()))
                .add(Moditems.getRK(DAMASCUSSTEELINGOT.get()));


    }
}
