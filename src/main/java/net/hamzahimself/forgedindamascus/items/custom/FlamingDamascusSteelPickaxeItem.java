package net.hamzahimself.forgedindamascus.items.custom;

import net.hamzahimself.forgedindamascus.Config;
import net.hamzahimself.forgedindamascus.data.ModDataComponents;
import net.hamzahimself.forgedindamascus.sounds.ModSounds;
import net.hamzahimself.forgedindamascus.tags.items.CommonItemTags;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.item.component.TooltipDisplay;
import net.minecraft.world.level.Level;

import java.util.function.Consumer;


public class FlamingDamascusSteelPickaxeItem extends Item {


    public FlamingDamascusSteelPickaxeItem(ToolMaterial material, float attackDamageBaseline, float attackSpeedBaseline, Properties properties) {
        super(properties.pickaxe(material, attackDamageBaseline, attackSpeedBaseline));
    }

    @Override
    public InteractionResult use(Level level, Player player, InteractionHand hand) {
        ItemStack itemstack = player.getItemInHand(hand);

        ItemStack offhand = player.getOffhandItem();
        boolean holdingShield = offhand.is(CommonItemTags.SHIELDS) || offhand.is(Items.SHIELD);
        if (holdingShield && !player.isShiftKeyDown()) {
            return InteractionResult.PASS;
        }

        if (player.getCooldowns().isOnCooldown(itemstack)) {
            return InteractionResult.FAIL;
        }

        if (level.isClientSide()) {
            return InteractionResult.SUCCESS.heldItemTransformedTo(itemstack);
        }

        boolean nowSmelting = !isSmelting(itemstack);
        if (nowSmelting) {
            itemstack.set(ModDataComponents.FLAMING_PICKAXE_SMELTING.get(), true);
        } else {
            itemstack.remove(ModDataComponents.FLAMING_PICKAXE_SMELTING.get());
        }

        level.playSound(null, player.getX(), player.getY(), player.getZ(),
                ModSounds.FLAMING_SWORD_OVERHEATED.get(), net.minecraft.sounds.SoundSource.PLAYERS, 1.0F, nowSmelting ? 1.0F : 0.8F);

        player.getCooldowns().addCooldown(itemstack, Config.FLAMING_PICKAXE_TOGGLE_COOLDOWN_TICKS.get());

        return InteractionResult.SUCCESS.heldItemTransformedTo(itemstack);
    }

    public static boolean isSmelting(ItemStack itemstack) {
        return itemstack.has(ModDataComponents.FLAMING_PICKAXE_SMELTING.get());
    }

    @Override
    public void appendHoverText(ItemStack itemStack, TooltipContext context, TooltipDisplay display, Consumer<Component> builder, TooltipFlag tooltipFlag) {
        builder.accept(Component.translatable(isSmelting(itemStack)
                ? "tooltip.forgedindamascus.flaming_pickaxe.smelting_active"
                : "tooltip.forgedindamascus.flaming_pickaxe.smelting_inactive"));
        super.appendHoverText(itemStack, context, display, builder, tooltipFlag);
    }
}