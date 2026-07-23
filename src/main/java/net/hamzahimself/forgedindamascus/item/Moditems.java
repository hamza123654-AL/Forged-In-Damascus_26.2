package net.hamzahimself.forgedindamascus.item;

import net.hamzahimself.forgedindamascus.ForgedInDamascus;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class Moditems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(ForgedInDamascus.MOD_ID);

    public static final DeferredItem<Item> PIGIRONINGOT = ITEMS.registerSimpleItem("pig_iron_ingot");
    public static final DeferredItem<Item> CASTIRONINGOT = ITEMS.registerSimpleItem("cast_iron_ingot");


    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
