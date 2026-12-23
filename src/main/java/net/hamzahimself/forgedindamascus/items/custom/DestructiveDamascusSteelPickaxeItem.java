package net.hamzahimself.forgedindamascus.items.custom;

import net.minecraft.world.item.PickaxeItem;
import net.minecraft.world.item.Tier;
import java.util.List;
import net.minecraft.world.InteractionResultHolder;
import net.hamzahimself.forgedindamascus.data.ModDataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;

public class DestructiveDamascusSteelPickaxeItem extends PickaxeItem {

    public DestructiveDamascusSteelPickaxeItem(Tier tier, Properties properties) {
        super(tier, properties);
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack itemstack = player.getItemInHand(hand);

        if (!player.isShiftKeyDown()) {
            return InteractionResultHolder.pass(itemstack);
        }

        if (level.isClientSide()) {
            return InteractionResultHolder.sidedSuccess(itemstack, level.isClientSide());
        }

        int nextMode = (DestructivePickaxeUtil.getMode(itemstack) + 1) % DestructivePickaxeUtil.MODE_SIZES.length;
        itemstack.set(ModDataComponents.DESTRUCTIVE_PICKAXE_MODE.get(), nextMode);

        int size = DestructivePickaxeUtil.MODE_SIZES[nextMode];
        Component modeMessage = Component.translatable("forgedindamascus.destructive_pickaxe.mode_message", size + "x" + size);
        player.displayClientMessage(modeMessage, true);

        level.playSound(null, player.getX(), player.getY(), player.getZ(),
                SoundEvents.UI_BUTTON_CLICK, SoundSource.PLAYERS, 1.0F, 1.0F + (nextMode * 0.05F));

        return InteractionResultHolder.sidedSuccess(itemstack, level.isClientSide());
    }

    @Override
    public void appendHoverText(ItemStack itemStack, TooltipContext context, List<Component> lines, TooltipFlag tooltipFlag) {
        int size = DestructivePickaxeUtil.getAreaSize(itemStack);
        lines.add(Component.translatable("tooltip.forgedindamascus.destructive_pickaxe", size + "x" + size));
        super.appendHoverText(itemStack, context, lines, tooltipFlag);
    }
}