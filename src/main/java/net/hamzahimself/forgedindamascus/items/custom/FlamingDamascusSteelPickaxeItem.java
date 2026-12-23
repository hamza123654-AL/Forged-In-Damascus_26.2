package net.hamzahimself.forgedindamascus.items.custom;

import net.minecraft.world.item.PickaxeItem;
import net.minecraft.world.item.Tier;
import java.util.List;
import net.minecraft.world.InteractionResultHolder;
import net.hamzahimself.forgedindamascus.Config;
import net.hamzahimself.forgedindamascus.data.ModDataComponents;
import net.hamzahimself.forgedindamascus.sounds.ModSounds;
import net.hamzahimself.forgedindamascus.tags.items.CommonItemTags;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;

public class FlamingDamascusSteelPickaxeItem extends PickaxeItem {

    public FlamingDamascusSteelPickaxeItem(Tier tier, Properties properties) {
        super(tier, properties);
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack itemstack = player.getItemInHand(hand);

        ItemStack offhand = player.getOffhandItem();
        boolean holdingShield = offhand.is(CommonItemTags.SHIELDS) || offhand.is(Items.SHIELD);
        if (holdingShield && !player.isShiftKeyDown()) {
            return InteractionResultHolder.pass(itemstack);
        }

        if (player.getCooldowns().isOnCooldown(this)) {
            return InteractionResultHolder.fail(itemstack);
        }

        if (level.isClientSide()) {
            return InteractionResultHolder.sidedSuccess(itemstack, level.isClientSide());
        }

        boolean nowSmelting = !isSmelting(itemstack);
        if (nowSmelting) {
            itemstack.set(ModDataComponents.FLAMING_PICKAXE_SMELTING.get(), true);
        } else {
            itemstack.remove(ModDataComponents.FLAMING_PICKAXE_SMELTING.get());
        }

        level.playSound(null, player.getX(), player.getY(), player.getZ(),
                ModSounds.FLAMING_SWORD_OVERHEATED.get(), net.minecraft.sounds.SoundSource.PLAYERS, 1.0F, nowSmelting ? 1.0F : 0.8F);

        player.getCooldowns().addCooldown(this, Config.FLAMING_PICKAXE_TOGGLE_COOLDOWN_TICKS.get());

        return InteractionResultHolder.sidedSuccess(itemstack, level.isClientSide());
    }

    public static boolean isSmelting(ItemStack itemstack) {
        return itemstack.has(ModDataComponents.FLAMING_PICKAXE_SMELTING.get());
    }

    @Override
    public void appendHoverText(ItemStack itemStack, TooltipContext context, List<Component> lines, TooltipFlag tooltipFlag) {
        lines.add(Component.translatable(isSmelting(itemStack)
                ? "tooltip.forgedindamascus.flaming_pickaxe.smelting_active"
                : "tooltip.forgedindamascus.flaming_pickaxe.smelting_inactive"));
        super.appendHoverText(itemStack, context, lines, tooltipFlag);
    }

    @Override
    public boolean shouldCauseReequipAnimation(ItemStack oldStack, ItemStack newStack, boolean slotChanged) {
        return slotChanged || !oldStack.is(newStack.getItem());
    }
}
