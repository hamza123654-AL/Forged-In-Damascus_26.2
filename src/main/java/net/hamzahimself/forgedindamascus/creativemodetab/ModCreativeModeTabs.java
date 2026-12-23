package net.hamzahimself.forgedindamascus.creativemodetab;

import net.hamzahimself.forgedindamascus.ForgedInDamascus;
import net.hamzahimself.forgedindamascus.blocks.ModBlocks;
import net.hamzahimself.forgedindamascus.items.Moditems;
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
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(Moditems.DAMASCUS_STEEL_SWORD.get()))
                    .title(Component.translatable("creativetab.forged_in_damascus"))
                    .displayItems((itemDisplayParameters, output) -> {
                        //damascus steel
                        output.accept(Moditems.DAMASCUSSTEELINGOT);
                        output.accept(Moditems.DAMASCUSSTEELNUGGET);
                        output.accept(Moditems.DAMASCUS_STEEL_SWORD);
                        output.accept(Moditems.STAR_DAMASCUS_STEEL_SWORD);
                        output.accept(Moditems.FLAMING_DAMASCUS_STEEL_SWORD);
                        if (Moditems.DAMASCUS_STEEL_SPEAR.isBound()) {
                            output.accept(Moditems.DAMASCUS_STEEL_SPEAR);
                        }
                        output.accept(Moditems.DAMASCUS_STEEL_PICKAXE);
                        output.accept(Moditems.DAMASCUS_STEEL_AXE);
                        output.accept(Moditems.DAMASCUS_STEEL_SHOVEL);
                        output.accept(Moditems.DAMASCUS_STEEL_HOE);
                        output.accept(Moditems.DAMASCUS_STEEL_MATTOCK);
                        if (Moditems.EXPLOSIVE_DAMASCUS_STEEL_SPEAR.isBound()) {
                            output.accept(Moditems.EXPLOSIVE_DAMASCUS_STEEL_SPEAR);
                        }
                        if (Moditems.AQUATIC_DAMASCUS_STEEL_SPEAR.isBound()) {
                            output.accept(Moditems.AQUATIC_DAMASCUS_STEEL_SPEAR);
                        }
                        output.accept(Moditems.FLAMING_DAMASCUS_STEEL_PICKAXE);
                        output.accept(Moditems.DESTRUCTIVE_DAMASCUS_STEEL_PICKAXE);
                        output.accept(Moditems.DAMASCUS_STEEL_UPGRADE_TEMPLATE);
                        output.accept(Moditems.DAMASCUS_STEEL_HELMET);
                        output.accept(Moditems.DAMASCUS_STEEL_CHESTPLATE);
                        output.accept(Moditems.DAMASCUS_STEEL_LEGGINGS);
                        output.accept(Moditems.DAMASCUS_STEEL_BOOTS);
                        output.accept(ModBlocks.DAMASCUS_STEEL_BLOCK);
                        output.accept(ModBlocks.DAMASCUS_STEEL_PRESSURE_PLATE);
                        output.accept(ModBlocks.DAMASCUS_STEEL_BUTTON);
                        output.accept(ModBlocks.DAMASCUS_STEEL_DOOR);
                        output.accept(ModBlocks.DAMASCUS_STEEL_TRAPDOOR);
                        //pig iron
                        output.accept(Moditems.PIGIRONINGOT);
                        output.accept(Moditems.PIGIRONNUGGET);
                        output.accept(ModBlocks.PIG_IRON_BLOCK);
                        output.accept(ModBlocks.PIG_IRON_PRESSURE_PLATE);
                        output.accept(ModBlocks.PIG_IRON_BUTTON);
                        output.accept(ModBlocks.PIG_IRON_DOOR);
                        output.accept(ModBlocks.PIG_IRON_TRAPDOOR);
                        //cast iron
                        output.accept(Moditems.CASTIRONINGOT);
                        output.accept(Moditems.CASTIRONNUGGET);
                        output.accept(Moditems.CAST_IRON_SKILLET);
                        output.accept(ModBlocks.CAST_IRON_BLOCK);
                        output.accept(ModBlocks.CAST_IRON_PRESSURE_PLATE);
                        output.accept(ModBlocks.CAST_IRON_BUTTON);
                        output.accept(ModBlocks.CAST_IRON_DOOR);
                        output.accept(ModBlocks.CAST_IRON_TRAPDOOR);
                        //coke coal
                        output.accept(Moditems.COKECOAL);
                        output.accept(ModBlocks.COKE_COAL_BLOCK);
                        output.accept(ModBlocks.COKE_BRICKS);
                        output.accept(ModBlocks.COKE_BRICKS_WALL);
                        output.accept(ModBlocks.COKE_BRICKS_STAIRS);
                        output.accept(ModBlocks.COKE_BRICKS_SLAB);
                        output.accept(ModBlocks.ENGRAVED_LANTERN);
                        //Cubes
                        output.accept(Moditems.FLAMING_CUBE);
                        output.accept(Moditems.MOLOTOV_COCKTAIL);
                        output.accept(Moditems.HIGH_EXPLOSIVE_CUBE);
                        output.accept(Moditems.DYNAMITE);
                        output.accept(Moditems.AQUATIC_CUBE);
                        output.accept(Moditems.SPONGE_BALL);
                        output.accept(Moditems.WET_SPONGE_BALL);
                        output.accept(Moditems.EARTH_CUBE);
                        output.accept(Moditems.ENDER_CUBE);
                        //functional
                        output.accept(ModBlocks.FORGE_FURNACE);
                        output.accept(ModBlocks.PIGGY_BANK);
                        output.accept(ModBlocks.COKE_KILN);
                    })
                    .build());

    public static void register(IEventBus eventBus) {
        CREATIVE_MOD_TABS.register(eventBus);
    }
}
