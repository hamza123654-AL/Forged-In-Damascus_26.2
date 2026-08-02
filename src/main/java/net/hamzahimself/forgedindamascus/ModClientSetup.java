package net.hamzahimself.forgedindamascus;

import net.hamzahimself.forgedindamascus.ForgedInDamascus;
import net.hamzahimself.forgedindamascus.client.CokeKilnScreen;
import net.hamzahimself.forgedindamascus.menu.ModMenuTypes;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RegisterMenuScreensEvent;


@EventBusSubscriber(modid = ForgedInDamascus.MOD_ID, value = Dist.CLIENT)
public class ModClientSetup {
    @SubscribeEvent
    public static void registerScreens(RegisterMenuScreensEvent event) {
        event.register(ModMenuTypes.FORGE_FURNACE_MENU.get(), net.hamzahimself.forgedindamascus.client.ForgeFurnaceScreen::new);
        event.register(ModMenuTypes.COKE_KILN_MENU.get(), CokeKilnScreen::new);
    }
}
