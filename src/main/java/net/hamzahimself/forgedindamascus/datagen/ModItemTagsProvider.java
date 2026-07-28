package net.hamzahimself.forgedindamascus.datagen;

import net.hamzahimself.forgedindamascus.ForgedInDamascus;
import net.hamzahimself.forgedindamascus.items.Moditems;
import net.hamzahimself.forgedindamascus.tags.items.CommonItemTags;
import net.hamzahimself.forgedindamascus.tags.items.ModItemTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.ItemTags;
import net.neoforged.neoforge.common.data.ItemTagsProvider;

import java.util.concurrent.CompletableFuture;

import static net.hamzahimself.forgedindamascus.items.Moditems.*;

public class ModItemTagsProvider extends ItemTagsProvider
{
    public ModItemTagsProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider) {
        super(output, lookupProvider, ForgedInDamascus.MOD_ID);
    }

    @Override
    protected void addTags(HolderLookup.Provider registries) {


    tag(ModItemTags.DAMASCUS_STEEL_REPAIRABLE)
            .add(Moditems.getRK(DAMASCUSSTEELINGOT.get()));

    tag(ModItemTags.DAMASCUS_STEEL_REPAIRABLE)
            .add(Moditems.getRK(DAMASCUSSTEELINGOT.get()));

    //common tags
        tag(CommonItemTags.INGOT_DAMASCUS_STEEL).add(Moditems.getRK(DAMASCUSSTEELINGOT.get()));
        tag(CommonItemTags.INGOT_CAST_IRON).add(Moditems.getRK(CASTIRONINGOT.get()));
        tag(CommonItemTags.INGOT_PIG_IRON).add(Moditems.getRK(PIGIRONINGOT.get()));
        tag(CommonItemTags.NUGGETS_PIG_IRON).add(Moditems.getRK(PIGIRONNUGGET.get()));
        tag(CommonItemTags.NUGGETS_CAST_IRON).add(Moditems.getRK(CASTIRONNUGGET.get()));
        tag(CommonItemTags.NUGGETS_DAMASCUS_STEEL).add(Moditems.getRK(DAMASCUSSTEELNUGGET.get()));

        tag(CommonItemTags.INGOTS)
                .add(Moditems.getRK(PIGIRONINGOT.get()))
                .add(Moditems.getRK(CASTIRONINGOT.get()))
                .add(Moditems.getRK(DAMASCUSSTEELINGOT.get()));
        tag(CommonItemTags.NUGGETS)
                .add(Moditems.getRK(PIGIRONNUGGET.get()))
                .add(Moditems.getRK(CASTIRONNUGGET.get()))
                .add(Moditems.getRK(DAMASCUSSTEELNUGGET.get()));


        tag(ItemTags.SWORDS).add(Moditems.getRK(DAMASCUS_STEEL_SWORD.get()));
        tag(ItemTags.HOES).add(Moditems.getRK(DAMASCUS_STEEL_HOE.get()));
        tag(ItemTags.PICKAXES).add(Moditems.getRK(DAMASCUS_STEEL_PICKAXE.get()));
        tag(ItemTags.AXES).add(Moditems.getRK(DAMASCUS_STEEL_AXE.get()));
        tag(ItemTags.SHOVELS).add(Moditems.getRK(DAMASCUS_STEEL_SHOVEL.get()));
        tag(ItemTags.SPEARS).add(Moditems.getRK(DAMASCUS_STEEL_SPEAR.get()));


        tag(CommonItemTags.MELEE_WEAPONS).add(Moditems.getRK(DAMASCUS_STEEL_SWORD.get()));
        tag(CommonItemTags.MINING_TOOLS)
                .add(Moditems.getRK(DAMASCUS_STEEL_HOE.get()))
                .add(Moditems.getRK(DAMASCUS_STEEL_SHOVEL.get()))
                .add(Moditems.getRK(DAMASCUS_STEEL_PICKAXE.get()))
                .add(Moditems.getRK(DAMASCUS_STEEL_AXE.get()));






    }
}
