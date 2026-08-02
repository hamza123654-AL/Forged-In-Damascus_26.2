package net.hamzahimself.forgedindamascus.setup;

import net.hamzahimself.forgedindamascus.ForgedInDamascus;
import net.hamzahimself.forgedindamascus.datagen.ModBlockEntities;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;
import net.neoforged.neoforge.transfer.item.WorldlyContainerWrapper;

@EventBusSubscriber(modid = ForgedInDamascus.MOD_ID)
public class ModCapabilities {
    @SubscribeEvent
    public static void registerCapabilities(RegisterCapabilitiesEvent event) {
        event.registerBlockEntity(Capabilities.Item.BLOCK, ModBlockEntities.FORGE_FURNACE.get(),
                (blockEntity, side) -> new WorldlyContainerWrapper(blockEntity, side));

        event.registerBlockEntity(Capabilities.Item.BLOCK, ModBlockEntities.COKE_KILN.get(),
                (blockEntity, side) -> new WorldlyContainerWrapper(blockEntity, side));

        event.registerBlockEntity(Capabilities.Item.BLOCK, ModBlockEntities.PIGGY_BANK.get(),
                (blockEntity, side) -> new WorldlyContainerWrapper(blockEntity, side));
    }
}