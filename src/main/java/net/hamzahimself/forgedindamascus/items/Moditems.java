package net.hamzahimself.forgedindamascus.items;

import net.hamzahimself.forgedindamascus.ForgedInDamascus;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.*;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class Moditems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(ForgedInDamascus.MOD_ID);


    //Materials
    public static final DeferredItem<Item> PIGIRONINGOT = ITEMS.registerSimpleItem("pig_iron_ingot");
    public static final DeferredItem<Item> CASTIRONINGOT = ITEMS.registerSimpleItem("cast_iron_ingot");
    public static final DeferredItem<Item> DAMASCUSSTEELINGOT = ITEMS.registerSimpleItem("damascus_steel_ingot");
    public static final DeferredItem<Item> PIGIRONNUGGET = ITEMS.registerSimpleItem("pig_iron_nugget");
    public static final DeferredItem<Item> CASTIRONNUGGET = ITEMS.registerSimpleItem("cast_iron_nugget");
    public static final DeferredItem<Item> DAMASCUSSTEELNUGGET = ITEMS.registerSimpleItem("damascus_steel_nugget");
    public static final DeferredItem<Item> COKECOAL = ITEMS.registerSimpleItem("coke_coal");

    //Weapons/Tools
    public static final DeferredItem<Item> DAMASCUS_STEEL_SWORD
            = ITEMS.registerItem("damascus_sword", properties ->
            new Item(properties.sword(ModToolTiers.DAMASCUS_STEEL, 5.0f, -2.2f).fireResistant().rarity(Rarity.EPIC)));

    public static final DeferredItem<Item> DAMASCUS_STEEL_PICKAXE
            = ITEMS.registerItem("damascus_steel_pickaxe", properties ->
            new Item(properties.pickaxe(ModToolTiers.DAMASCUS_STEEL, 1.0f, -2.8f).fireResistant().rarity(Rarity.EPIC)));

    public static final DeferredItem<Item> DAMASCUS_STEEL_SHOVEL
            = ITEMS.registerItem("damascus_steel_shovel", properties ->
            new ShovelItem(ModToolTiers.DAMASCUS_STEEL, -1.5f, -3.0f,properties.fireResistant().rarity(Rarity.EPIC)));

    public static final DeferredItem<Item> DAMASCUS_STEEL_AXE
            = ITEMS.registerItem("damascus_steel_axe", properties ->
            new AxeItem(ModToolTiers.DAMASCUS_STEEL, 6.0f, -3.0f,properties.fireResistant().rarity(Rarity.EPIC)));

    public static final DeferredItem<Item> DAMASCUS_STEEL_HOE
            = ITEMS.registerItem("damascus_steel_hoe", properties ->
            new HoeItem(ModToolTiers.DAMASCUS_STEEL, 0f, -3.0f,properties.fireResistant().rarity(Rarity.EPIC)));

    public static final DeferredItem<Item> DAMASCUS_STEEL_SPEAR
            = ITEMS.registerItem("damascus_steel_spear", properties ->
            new Item(properties.spear(ModToolTiers.DAMASCUS_STEEL, 1.20F, 1.4F, 0.3F,
                    2.5F, 9.0F, 5.7F, 5.3F,
                    9.0F, 4.9F).fireResistant().rarity(Rarity.EPIC)));



    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }


    public static ResourceKey<Item> getRK(Item item) {
        return BuiltInRegistries.ITEM.getResourceKey(item).get();
    }
}
