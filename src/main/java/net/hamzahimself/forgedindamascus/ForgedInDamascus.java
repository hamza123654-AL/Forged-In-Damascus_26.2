package net.hamzahimself.forgedindamascus;

import net.hamzahimself.forgedindamascus.blocks.ModBlocks;
import net.hamzahimself.forgedindamascus.creativemodetab.ModCreativeModeTabs;
import net.hamzahimself.forgedindamascus.items.ModArmorMaterials;
import net.hamzahimself.forgedindamascus.items.Moditems;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;

@Mod(ForgedInDamascus.MOD_ID)
public class ForgedInDamascus {
    public static final String MOD_ID = "forgedindamascus";

    public ForgedInDamascus(IEventBus modEventBus) {
        ModArmorMaterials.register(modEventBus);
        ModBlocks.register(modEventBus);
        Moditems.register(modEventBus);
        ModCreativeModeTabs.register(modEventBus);
    }
}
