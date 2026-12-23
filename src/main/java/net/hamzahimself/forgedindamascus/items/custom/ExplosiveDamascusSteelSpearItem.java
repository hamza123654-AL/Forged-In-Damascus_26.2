package net.hamzahimself.forgedindamascus.items.custom;

import com.blackgear.vanillabackport.common.level.items.spear.SpearItem;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.TooltipFlag;

import java.util.List;

// only load this when vanillabackport is present
public class ExplosiveDamascusSteelSpearItem extends SpearItem {

    public ExplosiveDamascusSteelSpearItem(Tier tier, float attackDuration, float damageMultiplier, float delay,
            float dismountTime, float dismountThreshold, float knockbackTime, float knockbackThreshold,
            float damageTime, float damageThreshold, Properties properties) {
        super(tier, attackDuration, damageMultiplier, delay, dismountTime, dismountThreshold,
                knockbackTime, knockbackThreshold, damageTime, damageThreshold, properties);
    }

    @Override
    public void appendHoverText(ItemStack itemStack, TooltipContext context, List<Component> lines, TooltipFlag tooltipFlag) {
        lines.add(Component.translatable("tooltip.forgedindamascus.explosive_spear"));
        super.appendHoverText(itemStack, context, lines, tooltipFlag);
    }
}
