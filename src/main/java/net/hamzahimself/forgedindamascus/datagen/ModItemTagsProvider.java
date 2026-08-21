package net.hamzahimself.forgedindamascus.datagen;

import net.hamzahimself.forgedindamascus.ForgedInDamascus;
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
                .add(DAMASCUSSTEELINGOT.get());



        //common tags
        tag(CommonItemTags.INGOT_DAMASCUS_STEEL).add(DAMASCUSSTEELINGOT.get());
        tag(CommonItemTags.INGOT_CAST_IRON).add(CASTIRONINGOT.get());
        tag(CommonItemTags.INGOT_PIG_IRON).add(PIGIRONINGOT.get());
        tag(CommonItemTags.NUGGETS_PIG_IRON).add(PIGIRONNUGGET.get());
        tag(CommonItemTags.NUGGETS_CAST_IRON).add(CASTIRONNUGGET.get());
        tag(CommonItemTags.NUGGETS_DAMASCUS_STEEL).add(DAMASCUSSTEELNUGGET.get());

        tag(CommonItemTags.INGOTS)
                .add(PIGIRONINGOT.get())
                .add(CASTIRONINGOT.get())
                .add(DAMASCUSSTEELINGOT.get());
        tag(CommonItemTags.NUGGETS)
                .add(PIGIRONNUGGET.get())
                .add(CASTIRONNUGGET.get())
                .add(DAMASCUSSTEELNUGGET.get());

        tag(ItemTags.SWORDS)
                .add(FLAMING_DAMASCUS_STEEL_SWORD.get())
                .add(DAMASCUS_STEEL_SWORD.get())
                .add(STAR_DAMASCUS_STEEL_SWORD.get());

        tag(ItemTags.HOES).add(DAMASCUS_STEEL_HOE.get());
        tag(ItemTags.PICKAXES)
                .add(DAMASCUS_STEEL_PICKAXE.get())
                .add(DESTRUCTIVE_DAMASCUS_STEEL_PICKAXE.get())
                .add(FLAMING_DAMASCUS_STEEL_PICKAXE.get());
        tag(ItemTags.AXES)
                .add(DAMASCUS_STEEL_AXE.get())
                .add(DAMASCUS_STEEL_MATTOCK.get());
        tag(ItemTags.SHOVELS)
                .add(DAMASCUS_STEEL_SHOVEL.get())
                .add(DAMASCUS_STEEL_MATTOCK.get());
        tag(ItemTags.SPEARS)
                .add(AQUATIC_DAMASCUS_STEEL_SPEAR.get())
                .add(EXPLOSIVE_DAMASCUS_STEEL_SPEAR.get())
                .add(DAMASCUS_STEEL_SPEAR.get());

        tag(ItemTags.DURABILITY_ENCHANTABLE).add(CASTIRONNUGGET.get());
        tag(ItemTags.FIRE_ASPECT_ENCHANTABLE).add(CASTIRONNUGGET.get());


        tag(CommonItemTags.MELEE_WEAPONS)
                .add(CAST_IRON_SKILLET.get())
                .add(DAMASCUS_STEEL_SWORD.get())
                .add(STAR_DAMASCUS_STEEL_SWORD.get())
                .add(AQUATIC_DAMASCUS_STEEL_SPEAR.get())
                .add(EXPLOSIVE_DAMASCUS_STEEL_SPEAR.get())
                .add(FLAMING_DAMASCUS_STEEL_SWORD.get());
        tag(CommonItemTags.MINING_TOOLS)
                .add(DAMASCUS_STEEL_HOE.get())
                .add(DAMASCUS_STEEL_SHOVEL.get())
                .add(DAMASCUS_STEEL_PICKAXE.get())
                .add(FLAMING_DAMASCUS_STEEL_PICKAXE.get())
                .add(DESTRUCTIVE_DAMASCUS_STEEL_PICKAXE.get())
                .add(DAMASCUS_STEEL_AXE.get())
                .add(DAMASCUS_STEEL_MATTOCK.get());

        tag(CommonItemTags.TOOLS)
                .add(CAST_IRON_SKILLET.get())
                .add(DAMASCUS_STEEL_HOE.get())
                .add(DAMASCUS_STEEL_SHOVEL.get())
                .add(DAMASCUS_STEEL_PICKAXE.get())
                .add(FLAMING_DAMASCUS_STEEL_PICKAXE.get())
                .add(DAMASCUS_STEEL_AXE.get())
                .add(DAMASCUS_STEEL_MATTOCK.get())
                .add(DESTRUCTIVE_DAMASCUS_STEEL_PICKAXE.get())
                .add(DAMASCUS_STEEL_SWORD.get())
                .add(STAR_DAMASCUS_STEEL_SWORD.get());

        tag(ItemTags.HEAD_ARMOR).add(DAMASCUS_STEEL_HELMET.get());
        tag(ItemTags.CHEST_ARMOR).add(DAMASCUS_STEEL_CHESTPLATE.get());
        tag(ItemTags.LEG_ARMOR).add(DAMASCUS_STEEL_LEGGINGS.get());
        tag(ItemTags.FOOT_ARMOR).add(DAMASCUS_STEEL_BOOTS.get());

        tag(CommonItemTags.ARMORS)
                .add(DAMASCUS_STEEL_HELMET.get())
                .add(DAMASCUS_STEEL_CHESTPLATE.get())
                .add(DAMASCUS_STEEL_LEGGINGS.get())
                .add(DAMASCUS_STEEL_LEGGINGS.get());


        tag(CommonItemTags.COALS)
                .add(COKECOAL.get());





    }
}