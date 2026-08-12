package net.hamzahimself.forgedindamascus.items.custom;

import net.hamzahimself.forgedindamascus.Config;
import net.hamzahimself.forgedindamascus.data.ModDataComponents;
import net.hamzahimself.forgedindamascus.items.ModSwordItem;
import net.hamzahimself.forgedindamascus.sounds.ModSounds;
import net.hamzahimself.forgedindamascus.tags.items.CommonItemTags;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.minecraft.world.item.component.TooltipDisplay;
import net.minecraft.world.level.Level;

import org.jetbrains.annotations.Nullable;

import java.util.function.Consumer;

public class FlamingDamascusSwordItem extends ModSwordItem {


    private static final Identifier OVERHEAT_DAMAGE_ID =
            Identifier.fromNamespaceAndPath("forgedindamascus", "flaming_sword_overheat_damage");
    private static final Identifier OVERHEAT_SPEED_ID =
            Identifier.fromNamespaceAndPath("forgedindamascus", "flaming_sword_overheat_speed");

    public FlamingDamascusSwordItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult use(Level level, Player player, InteractionHand hand) {
        ItemStack itemstack = player.getItemInHand(hand);

        ItemStack offhand = player.getOffhandItem();
        boolean holdingShield = offhand.is(CommonItemTags.SHIELDS) || offhand.is(Items.SHIELD);
        if (holdingShield && !player.isShiftKeyDown()) {
            return InteractionResult.PASS;
        }

        if (isOverheated(itemstack) || player.getCooldowns().isOnCooldown(itemstack)) {
            return InteractionResult.FAIL;
        }

        if (level.isClientSide()) {
            return InteractionResult.SUCCESS.heldItemTransformedTo(itemstack);
        }

        level.playSound(null, player.getX(), player.getY(), player.getZ(),
                ModSounds.FLAMING_SWORD_OVERHEATED.get(), SoundSource.PLAYERS, 1.0F, 1.0F);

        activateOverheat(itemstack);

        return InteractionResult.SUCCESS.heldItemTransformedTo(itemstack);
    }

    @Override
    public void inventoryTick(ItemStack itemstack, ServerLevel level, Entity entity, @Nullable EquipmentSlot slot) {
        int ticksLeft = itemstack.getOrDefault(ModDataComponents.FLAMING_SWORD_OVERHEAT_TICKS.get(), 0);
        if (ticksLeft <= 0) {
            return;
        }

        ticksLeft--;
        if (ticksLeft <= 0) {
            deactivateOverheat(itemstack);
            if (entity instanceof Player player) {
                player.getCooldowns().addCooldown(itemstack, Config.FLAMING_SWORD_COOLDOWN_TICKS.get());
            }
        } else {
            itemstack.set(ModDataComponents.FLAMING_SWORD_OVERHEAT_TICKS.get(), ticksLeft);
        }
    }

    @Override
    public boolean shouldCauseReequipAnimation(ItemStack oldStack, ItemStack newStack, boolean slotChanged) {
        if (oldStack.is(newStack.getItem())) {
            return false;
        }
        return super.shouldCauseReequipAnimation(oldStack, newStack, slotChanged);
    }

    public static boolean isOverheated(ItemStack itemstack) {
        return itemstack.getOrDefault(ModDataComponents.FLAMING_SWORD_OVERHEAT_TICKS.get(), 0) > 0;
    }

    private static void activateOverheat(ItemStack itemstack) {
        itemstack.set(ModDataComponents.FLAMING_SWORD_OVERHEAT_TICKS.get(), Config.FLAMING_SWORD_OVERHEAT_DURATION_TICKS.get());

        AttributeModifier damageBonus = new AttributeModifier(
                OVERHEAT_DAMAGE_ID, Config.FLAMING_SWORD_OVERHEAT_DAMAGE_BONUS.get(), AttributeModifier.Operation.ADD_VALUE);
        AttributeModifier speedBonus = new AttributeModifier(
                OVERHEAT_SPEED_ID, Config.FLAMING_SWORD_OVERHEAT_SPEED_BONUS.get(), AttributeModifier.Operation.ADD_VALUE);

        ItemAttributeModifiers current = itemstack.getOrDefault(DataComponents.ATTRIBUTE_MODIFIERS, ItemAttributeModifiers.EMPTY);
        ItemAttributeModifiers overheated = current
                .withModifierAdded(Attributes.ATTACK_DAMAGE, damageBonus, EquipmentSlotGroup.MAINHAND)
                .withModifierAdded(Attributes.ATTACK_SPEED, speedBonus, EquipmentSlotGroup.MAINHAND);
        itemstack.set(DataComponents.ATTRIBUTE_MODIFIERS, overheated);
    }

    private static void deactivateOverheat(ItemStack itemstack) {
        itemstack.remove(ModDataComponents.FLAMING_SWORD_OVERHEAT_TICKS.get());


        ItemAttributeModifiers current = itemstack.getOrDefault(DataComponents.ATTRIBUTE_MODIFIERS, ItemAttributeModifiers.EMPTY);
        ItemAttributeModifiers.Builder builder = ItemAttributeModifiers.builder();
        for (ItemAttributeModifiers.Entry entry : current.modifiers()) {
            Identifier modifierId = entry.modifier().id();
            if (modifierId.equals(OVERHEAT_DAMAGE_ID) || modifierId.equals(OVERHEAT_SPEED_ID)) {
                continue;
            }
            builder.add(entry.attribute(), entry.modifier(), entry.slot());
        }
        itemstack.set(DataComponents.ATTRIBUTE_MODIFIERS, builder.build());
    }

    @Override
    public void appendHoverText(ItemStack itemStack, TooltipContext context, TooltipDisplay display, Consumer<Component> builder, TooltipFlag tooltipFlag) {
        builder.accept(Component.translatable("tooltip.forgedindamascus.flaming_sword"));
        super.appendHoverText(itemStack, context, display, builder, tooltipFlag);
    }
}