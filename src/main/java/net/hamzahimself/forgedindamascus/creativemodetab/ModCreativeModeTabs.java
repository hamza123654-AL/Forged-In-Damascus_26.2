package net.hamzahimself.forgedindamascus.creativemodetab;

import net.hamzahimself.forgedindamascus.ForgedInDamascus;
import net.hamzahimself.forgedindamascus.block.Modblocks;
import net.hamzahimself.forgedindamascus.item.Moditems;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModCreativeModeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MOD_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, ForgedInDamascus.MOD_ID);

    public static final Supplier<CreativeModeTab> FORGED_IN_DAMASCUS = CREATIVE_MOD_TABS.register("forged_in_damascus_tab",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(Moditems.DAMASCUSSTEELINGOT.get()))
                    .title(Component.translatable("creativetab.forged_in_damascus"))
                    .displayItems((itemDisplayParameters, output) -> {
                        output.accept(Moditems.DAMASCUSSTEELINGOT);
                        output.accept(Modblocks.DAMASCUS_STEEL_BLOCK);
                        output.accept(Moditems.PIGIRONINGOT);
                        output.accept(Modblocks.PIG_IRON_BLOCK);
                        output.accept(Moditems.CASTIRONINGOT);
                        output.accept(Modblocks.CAST_IRON_BLOCK);
                        output.accept(Moditems.COKECOAL);
                        output.accept(Modblocks.COKE_COAL_BLOCK);
                    })
                    .build());


    public static void register(IEventBus eventBus) {
        CREATIVE_MOD_TABS.register(eventBus);
    }
}
