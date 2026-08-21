package net.hamzahimself.forgedindamascus.items.custom;

import net.hamzahimself.forgedindamascus.data.ModDataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.item.component.TooltipDisplay;
import net.minecraft.world.level.Level;

import java.util.function.Consumer;

public class DestructiveDamascusSteelPickaxeItem extends Item {

    public DestructiveDamascusSteelPickaxeItem(ToolMaterial material, float attackDamageBaseline, float attackSpeedBaseline, Properties properties) {
        super(properties.pickaxe(material, attackDamageBaseline, attackSpeedBaseline));
    }

    @Override
    public InteractionResult use(Level level, Player player, InteractionHand hand) {
        ItemStack itemstack = player.getItemInHand(hand);

        if (!player.isShiftKeyDown()) {
            return InteractionResult.PASS;
        }

        if (level.isClientSide()) {
            return InteractionResult.SUCCESS.heldItemTransformedTo(itemstack);
        }

        int nextMode = (DestructivePickaxeUtil.getMode(itemstack) + 1) % DestructivePickaxeUtil.MODE_SIZES.length;
        itemstack.set(ModDataComponents.DESTRUCTIVE_PICKAXE_MODE.get(), nextMode);

        int size = DestructivePickaxeUtil.MODE_SIZES[nextMode];
        Component modeMessage = Component.translatable("forgedindamascus.destructive_pickaxe.mode_message", size + "x" + size);
        player.sendOverlayMessage(modeMessage);

        level.playSound(null, player.getX(), player.getY(), player.getZ(),
                SoundEvents.UI_BUTTON_CLICK, SoundSource.PLAYERS, 1.0F, 1.0F + (nextMode * 0.05F));

        return InteractionResult.SUCCESS.heldItemTransformedTo(itemstack);
    }

    @Override
    public void appendHoverText(ItemStack itemStack, TooltipContext context, TooltipDisplay display, Consumer<Component> builder, TooltipFlag tooltipFlag) {
        int size = DestructivePickaxeUtil.getAreaSize(itemStack);
        builder.accept(Component.translatable("tooltip.forgedindamascus.destructive_pickaxe", size + "x" + size));
        super.appendHoverText(itemStack, context, display, builder, tooltipFlag);
    }
}