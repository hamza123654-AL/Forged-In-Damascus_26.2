package net.hamzahimself.forgedindamascus;

import net.hamzahimself.forgedindamascus.loot.ModLootTableModifiers;
import net.hamzahimself.forgedindamascus.data.ModDataComponents;
import net.hamzahimself.forgedindamascus.entities.ModEntityTypes;
import net.hamzahimself.forgedindamascus.sounds.ModSounds;
import net.neoforged.fml.ModContainer;
import net.hamzahimself.forgedindamascus.datagen.ModBlockEntities;
import net.hamzahimself.forgedindamascus.menu.ModMenuTypes;
import net.hamzahimself.forgedindamascus.recipe.ModRecipes;
import net.hamzahimself.forgedindamascus.blocks.ModBlocks;
import net.hamzahimself.forgedindamascus.creativemodetab.ModCreativeModeTabs;
import net.hamzahimself.forgedindamascus.items.ModArmorMaterials;
import net.hamzahimself.forgedindamascus.items.Moditems;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;

@Mod(ForgedInDamascus.MOD_ID)
public class ForgedInDamascus {
    public static final String MOD_ID = "forgedindamascus";

    public ForgedInDamascus(IEventBus modEventBus, ModContainer modContainer) {
        ModArmorMaterials.register(modEventBus);
        ModBlocks.register(modEventBus);
        Moditems.register(modEventBus);
        ModCreativeModeTabs.register(modEventBus);
        ModBlockEntities.register(modEventBus);
        ModRecipes.register(modEventBus);
        ModMenuTypes.register(modEventBus);
        ModEntityTypes.register(modEventBus);
        ModSounds.register(modEventBus);
        ModDataComponents.register(modEventBus);
        ModLootTableModifiers.register(modEventBus);
        Config.register(modContainer);
    }
}
