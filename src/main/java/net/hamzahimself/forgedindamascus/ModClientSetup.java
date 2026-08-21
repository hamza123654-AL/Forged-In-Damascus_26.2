package net.hamzahimself.forgedindamascus;

import net.hamzahimself.forgedindamascus.ForgedInDamascus;
import net.hamzahimself.forgedindamascus.client.CokeKilnScreen;
import net.hamzahimself.forgedindamascus.client.entityrenders.StarProjectileRenderer;
import net.hamzahimself.forgedindamascus.entities.ModEntityTypes;
import net.hamzahimself.forgedindamascus.menu.ModMenuTypes;
import net.minecraft.client.renderer.entity.ThrownItemRenderer;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.client.event.RegisterMenuScreensEvent;


@EventBusSubscriber(modid = ForgedInDamascus.MOD_ID, value = Dist.CLIENT)
public class ModClientSetup {
    @SubscribeEvent
    public static void registerScreens(RegisterMenuScreensEvent event) {
        event.register(ModMenuTypes.FORGE_FURNACE_MENU.get(), net.hamzahimself.forgedindamascus.client.ForgeFurnaceScreen::new);
        event.register(ModMenuTypes.COKE_KILN_MENU.get(), CokeKilnScreen::new);
    }
    @SubscribeEvent
    public static void onRegisterRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(ModEntityTypes.STAR_PROJECTILE.get(), StarProjectileRenderer::new);

        event.registerEntityRenderer(ModEntityTypes.MOLOTOV_COCKTAIL.get(), ThrownItemRenderer::new);

        event.registerEntityRenderer(ModEntityTypes.DYNAMITE.get(), ThrownItemRenderer::new);

        event.registerEntityRenderer(ModEntityTypes.SPONGE_BALL.get(), ThrownItemRenderer::new);
    }
}