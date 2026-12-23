package net.hamzahimself.forgedindamascus.datagen;

import java.util.concurrent.CompletableFuture;
import net.hamzahimself.forgedindamascus.ForgedInDamascus;
import net.hamzahimself.forgedindamascus.items.Moditems;
import net.hamzahimself.forgedindamascus.tags.items.CommonItemTags;
import net.hamzahimself.forgedindamascus.tags.items.ModItemTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.ItemTagsProvider;
import net.minecraft.data.tags.TagsProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

public class ModItemTagsProvider extends ItemTagsProvider {

    public ModItemTagsProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider,
                               CompletableFuture<TagsProvider.TagLookup<Block>> blockTags, ExistingFileHelper helper) {
        super(output, lookupProvider, blockTags, ForgedInDamascus.MOD_ID, helper);
    }

    @Override
    protected void addTags(HolderLookup.Provider registries) {
        tag(ModItemTags.DAMASCUS_TOOL_MATERIAL).add(Moditems.DAMASCUSSTEELINGOT.get());
        tag(ModItemTags.DAMASCUS_STEEL_REPAIRABLE)
                .add(Moditems.DAMASCUSSTEELINGOT.get());

        //common tags
        tag(CommonItemTags.INGOT_DAMASCUS_STEEL).add(Moditems.DAMASCUSSTEELINGOT.get());
        tag(CommonItemTags.INGOT_CAST_IRON).add(Moditems.CASTIRONINGOT.get());
        tag(CommonItemTags.INGOT_PIG_IRON).add(Moditems.PIGIRONINGOT.get());
        tag(CommonItemTags.NUGGETS_PIG_IRON).add(Moditems.PIGIRONNUGGET.get());
        tag(CommonItemTags.NUGGETS_CAST_IRON).add(Moditems.CASTIRONNUGGET.get());
        tag(CommonItemTags.NUGGETS_DAMASCUS_STEEL).add(Moditems.DAMASCUSSTEELNUGGET.get());

        tag(CommonItemTags.INGOTS)
                .add(Moditems.PIGIRONINGOT.get())
                .add(Moditems.CASTIRONINGOT.get())
                .add(Moditems.DAMASCUSSTEELINGOT.get());
        tag(CommonItemTags.NUGGETS)
                .add(Moditems.PIGIRONNUGGET.get())
                .add(Moditems.CASTIRONNUGGET.get())
                .add(Moditems.DAMASCUSSTEELNUGGET.get());

        tag(ItemTags.SWORDS)
                .add(Moditems.FLAMING_DAMASCUS_STEEL_SWORD.get())
                .add(Moditems.DAMASCUS_STEEL_SWORD.get())
                .add(Moditems.STAR_DAMASCUS_STEEL_SWORD.get());

        tag(ItemTags.HOES).add(Moditems.DAMASCUS_STEEL_HOE.get());
        tag(ItemTags.PICKAXES)
                .add(Moditems.DAMASCUS_STEEL_PICKAXE.get())
                .add(Moditems.FLAMING_DAMASCUS_STEEL_PICKAXE.get())
                .add(Moditems.DESTRUCTIVE_DAMASCUS_STEEL_PICKAXE.get());
        tag(ItemTags.AXES)
                .add(Moditems.DAMASCUS_STEEL_AXE.get())
                .add(Moditems.DAMASCUS_STEEL_MATTOCK.get());
        tag(ItemTags.SHOVELS)
                .add(Moditems.DAMASCUS_STEEL_SHOVEL.get())
                .add(Moditems.DAMASCUS_STEEL_MATTOCK.get());
        tag(ItemTags.create(ResourceLocation.withDefaultNamespace("spears")))
                .addOptional(Moditems.DAMASCUS_STEEL_SPEAR.getId())
                .addOptional(Moditems.EXPLOSIVE_DAMASCUS_STEEL_SPEAR.getId())
                .addOptional(Moditems.AQUATIC_DAMASCUS_STEEL_SPEAR.getId());

        tag(ItemTags.DURABILITY_ENCHANTABLE).add(Moditems.CAST_IRON_SKILLET.get());
        tag(ItemTags.FIRE_ASPECT_ENCHANTABLE).add(Moditems.CAST_IRON_SKILLET.get());

        tag(CommonItemTags.MELEE_WEAPONS)
                .add(Moditems.CAST_IRON_SKILLET.get())
                .add(Moditems.DAMASCUS_STEEL_SWORD.get())
                .add(Moditems.STAR_DAMASCUS_STEEL_SWORD.get())
                .add(Moditems.FLAMING_DAMASCUS_STEEL_SWORD.get())
                .addOptional(Moditems.DAMASCUS_STEEL_SPEAR.getId())
                .addOptional(Moditems.EXPLOSIVE_DAMASCUS_STEEL_SPEAR.getId())
                .addOptional(Moditems.AQUATIC_DAMASCUS_STEEL_SPEAR.getId());
        tag(CommonItemTags.MINING_TOOLS)
                .add(Moditems.DAMASCUS_STEEL_HOE.get())
                .add(Moditems.DAMASCUS_STEEL_SHOVEL.get())
                .add(Moditems.DAMASCUS_STEEL_PICKAXE.get())
                .add(Moditems.FLAMING_DAMASCUS_STEEL_PICKAXE.get())
                .add(Moditems.DESTRUCTIVE_DAMASCUS_STEEL_PICKAXE.get())
                .add(Moditems.DAMASCUS_STEEL_AXE.get())
                .add(Moditems.DAMASCUS_STEEL_MATTOCK.get());

        tag(CommonItemTags.TOOLS)
                .add(Moditems.CAST_IRON_SKILLET.get())
                .add(Moditems.DAMASCUS_STEEL_HOE.get())
                .add(Moditems.DAMASCUS_STEEL_SHOVEL.get())
                .add(Moditems.DAMASCUS_STEEL_PICKAXE.get())
                .add(Moditems.FLAMING_DAMASCUS_STEEL_PICKAXE.get())
                .add(Moditems.DESTRUCTIVE_DAMASCUS_STEEL_PICKAXE.get())
                .add(Moditems.DAMASCUS_STEEL_AXE.get())
                .add(Moditems.DAMASCUS_STEEL_MATTOCK.get())
                .add(Moditems.DAMASCUS_STEEL_SWORD.get())
                .add(Moditems.STAR_DAMASCUS_STEEL_SWORD.get());

        tag(ItemTags.HEAD_ARMOR).add(Moditems.DAMASCUS_STEEL_HELMET.get());
        tag(ItemTags.CHEST_ARMOR).add(Moditems.DAMASCUS_STEEL_CHESTPLATE.get());
        tag(ItemTags.LEG_ARMOR).add(Moditems.DAMASCUS_STEEL_LEGGINGS.get());
        tag(ItemTags.FOOT_ARMOR).add(Moditems.DAMASCUS_STEEL_BOOTS.get());

        tag(CommonItemTags.ARMORS)
                .add(Moditems.DAMASCUS_STEEL_HELMET.get())
                .add(Moditems.DAMASCUS_STEEL_CHESTPLATE.get())
                .add(Moditems.DAMASCUS_STEEL_LEGGINGS.get())
                .add(Moditems.DAMASCUS_STEEL_BOOTS.get());

        tag(CommonItemTags.COALS)
                .add(Moditems.COKECOAL.get());
    }
}
