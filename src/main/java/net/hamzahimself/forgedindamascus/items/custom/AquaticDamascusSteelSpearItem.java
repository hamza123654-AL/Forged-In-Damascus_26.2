package net.hamzahimself.forgedindamascus.items.custom;

import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipDisplay;

import java.util.function.Consumer;

public class AquaticDamascusSteelSpearItem extends Item {

    public AquaticDamascusSteelSpearItem(Properties properties) {
        super(properties);
    }

    @Override
    public void appendHoverText(ItemStack itemStack, TooltipContext context, TooltipDisplay display, Consumer<Component> builder, TooltipFlag tooltipFlag) {
        builder.accept(Component.translatable("tooltip.forgedindamascus.aquatic_spear"));
        super.appendHoverText(itemStack, context, display, builder, tooltipFlag);
    }
}
