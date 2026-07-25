package net.hamzahimself.forgedindamascus.items;

import net.hamzahimself.forgedindamascus.ForgedInDamascus;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;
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


    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }


    public static ResourceKey<Item> getRK(Item item) {
        return BuiltInRegistries.ITEM.getResourceKey(item).get();
    }
}
