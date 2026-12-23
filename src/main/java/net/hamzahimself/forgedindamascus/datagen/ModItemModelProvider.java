package net.hamzahimself.forgedindamascus.datagen;

import java.util.List;
import net.hamzahimself.forgedindamascus.ForgedInDamascus;
import net.hamzahimself.forgedindamascus.items.Moditems;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.client.model.generators.ItemModelProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.registries.DeferredItem;

// skillet and spear models are handmade, see src/main/resources
public class ModItemModelProvider extends ItemModelProvider {

    public ModItemModelProvider(PackOutput output, ExistingFileHelper helper) {
        super(output, ForgedInDamascus.MOD_ID, helper);
    }

    @Override
    protected void registerModels() {
        List.of(Moditems.PIGIRONINGOT, Moditems.CASTIRONINGOT, Moditems.DAMASCUSSTEELINGOT, Moditems.PIGIRONNUGGET, Moditems.CASTIRONNUGGET, Moditems.DAMASCUSSTEELNUGGET, Moditems.COKECOAL, Moditems.FLAMING_CUBE, Moditems.HIGH_EXPLOSIVE_CUBE, Moditems.AQUATIC_CUBE, Moditems.EARTH_CUBE, Moditems.ENDER_CUBE, Moditems.WET_SPONGE_BALL, Moditems.SPONGE_BALL, Moditems.DYNAMITE, Moditems.MOLOTOV_COCKTAIL, Moditems.DAMASCUS_STEEL_UPGRADE_TEMPLATE, Moditems.DAMASCUS_STEEL_HELMET, Moditems.DAMASCUS_STEEL_CHESTPLATE, Moditems.DAMASCUS_STEEL_LEGGINGS, Moditems.DAMASCUS_STEEL_BOOTS)
                .forEach(item -> basicItem(item.get()));

        List.of(Moditems.DAMASCUS_STEEL_SWORD, Moditems.STAR_DAMASCUS_STEEL_SWORD, Moditems.DAMASCUS_STEEL_PICKAXE, Moditems.DESTRUCTIVE_DAMASCUS_STEEL_PICKAXE, Moditems.DAMASCUS_STEEL_SHOVEL, Moditems.DAMASCUS_STEEL_AXE, Moditems.DAMASCUS_STEEL_HOE, Moditems.DAMASCUS_STEEL_MATTOCK)
                .forEach(this::handheld);

        toggled(Moditems.FLAMING_DAMASCUS_STEEL_SWORD, "_overheated");
        toggled(Moditems.FLAMING_DAMASCUS_STEEL_PICKAXE, "_smelting");
    }

    private void handheld(DeferredItem<? extends Item> item) {
        String name = item.getId().getPath();
        withExistingParent(name, mcLoc("item/handheld")).texture("layer0", modLoc("item/" + name));
    }

    private void toggled(DeferredItem<? extends Item> item, String suffix) {
        String name = item.getId().getPath();
        var on = withExistingParent(name + suffix, mcLoc("item/handheld")).texture("layer0", modLoc("item/" + name + suffix));
        withExistingParent(name, mcLoc("item/handheld")).texture("layer0", modLoc("item/" + name))
                .override()
                .predicate(ResourceLocation.fromNamespaceAndPath(ForgedInDamascus.MOD_ID, "active"), 1)
                .model(on)
                .end();
    }
}
