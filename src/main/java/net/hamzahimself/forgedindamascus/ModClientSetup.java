package net.hamzahimself.forgedindamascus;

import net.minecraft.client.renderer.entity.ThrownItemRenderer;
import net.hamzahimself.forgedindamascus.client.entityrenders.StarProjectileRenderer;
import net.hamzahimself.forgedindamascus.entities.ModEntityTypes;
import net.hamzahimself.forgedindamascus.items.Moditems;
import net.hamzahimself.forgedindamascus.items.custom.FlamingDamascusSwordItem;
import net.hamzahimself.forgedindamascus.items.custom.FlamingDamascusSteelPickaxeItem;
import net.minecraft.client.renderer.item.ItemProperties;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.hamzahimself.forgedindamascus.client.CokeKilnScreen;
import net.hamzahimself.forgedindamascus.client.ForgeFurnaceScreen;
import net.hamzahimself.forgedindamascus.menu.ModMenuTypes;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RegisterMenuScreensEvent;

@EventBusSubscriber(modid = ForgedInDamascus.MOD_ID, value = Dist.CLIENT)
public class ModClientSetup {
    private static final ResourceLocation ACTIVE =
            ResourceLocation.fromNamespaceAndPath(ForgedInDamascus.MOD_ID, "active");

    @SubscribeEvent
    public static void registerRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(ModEntityTypes.STAR_PROJECTILE.get(), StarProjectileRenderer::new);
        event.registerEntityRenderer(ModEntityTypes.MOLOTOV_COCKTAIL.get(), ThrownItemRenderer::new);
        event.registerEntityRenderer(ModEntityTypes.DYNAMITE.get(), ThrownItemRenderer::new);
        event.registerEntityRenderer(ModEntityTypes.SPONGE_BALL.get(), ThrownItemRenderer::new);
    }

    // swaps the item texture, see the overrides in models/item
    @SubscribeEvent
    public static void registerItemProperties(FMLClientSetupEvent event) {
        event.enqueueWork(() -> {
            ItemProperties.register(Moditems.CAST_IRON_SKILLET.get(), ACTIVE,
                    (stack, level, entity, seed) -> entity != null && entity.isUsingItem() && entity.getUseItem() == stack ? 1 : 0);
            ItemProperties.register(Moditems.FLAMING_DAMASCUS_STEEL_SWORD.get(), ACTIVE,
                    (stack, level, entity, seed) -> FlamingDamascusSwordItem.isOverheated(stack) ? 1 : 0);
            ItemProperties.register(Moditems.FLAMING_DAMASCUS_STEEL_PICKAXE.get(), ACTIVE,
                    (stack, level, entity, seed) -> FlamingDamascusSteelPickaxeItem.isSmelting(stack) ? 1 : 0);
        });
    }

    @SubscribeEvent
    public static void registerScreens(RegisterMenuScreensEvent event) {
        event.register(ModMenuTypes.FORGE_FURNACE_MENU.get(), ForgeFurnaceScreen::new);
        event.register(ModMenuTypes.COKE_KILN_MENU.get(), CokeKilnScreen::new);
    }
}
