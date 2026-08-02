package net.hamzahimself.forgedindamascus.menu;

import net.hamzahimself.forgedindamascus.ForgedInDamascus;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.inventory.MenuType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.common.extensions.IMenuTypeExtension;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModMenuTypes {
    public static final DeferredRegister<MenuType<?>> MENU_TYPES =
            DeferredRegister.create(Registries.MENU, ForgedInDamascus.MOD_ID);

    public static final DeferredHolder<MenuType<?>, MenuType<ForgeFurnaceMenu>> FORGE_FURNACE_MENU =
            MENU_TYPES.register("forge_furnace", () -> IMenuTypeExtension.create(ForgeFurnaceMenu::new));

    public static final DeferredHolder<MenuType<?>, MenuType<CokeKilnMenu>> COKE_KILN_MENU =
            MENU_TYPES.register("coke_kiln", () -> IMenuTypeExtension.create(CokeKilnMenu::new));

    public static void register(IEventBus eventBus) {
        MENU_TYPES.register(eventBus);
    }
}
