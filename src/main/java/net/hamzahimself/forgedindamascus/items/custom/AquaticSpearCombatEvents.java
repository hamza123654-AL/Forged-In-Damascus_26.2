package net.hamzahimself.forgedindamascus.items.custom;

import net.hamzahimself.forgedindamascus.Config;
import net.hamzahimself.forgedindamascus.ForgedInDamascus;
import net.hamzahimself.forgedindamascus.items.Moditems;
import net.minecraft.network.protocol.game.ClientboundSetEntityMotionPacket;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.Vec3;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.LivingDamageEvent;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;

import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

@EventBusSubscriber(modid = ForgedInDamascus.MOD_ID)
public class AquaticSpearCombatEvents {

    private static final Set<UUID> HAS_HIT_THIS_CHARGE = ConcurrentHashMap.newKeySet();

    @SubscribeEvent
    public static void onAquaticSpearDamage(LivingDamageEvent.Pre event) {
        DamageSource source = event.getSource();

        if (!(source.getEntity() instanceof Player player)) {
            return;
        }
        if (!isChargingAquaticSpear(player)) {
            return;
        }
        if (!player.isUnderWater()) {
            return;
        }

        double bonusRatio = Config.AQUATIC_SPEAR_UNDERWATER_DAMAGE_BONUS_PERCENT.get() / 100.0;
        float currentDamage = event.getContainer().getNewDamage();
        event.getContainer().setNewDamage(currentDamage + (currentDamage * (float) bonusRatio));

        HAS_HIT_THIS_CHARGE.add(player.getUUID());
    }

    @SubscribeEvent
    public static void onPlayerTick(PlayerTickEvent.Post event) {
        Player player = event.getEntity();

        if (player.level().isClientSide()) {
            return;
        }
        if (!(player instanceof ServerPlayer serverPlayer)) {
            return;
        }
        if (!isChargingAquaticSpear(player)) {
            HAS_HIT_THIS_CHARGE.remove(player.getUUID());
            return;
        }
        if (!player.isUnderWater()) {
            return;
        }
        if (HAS_HIT_THIS_CHARGE.contains(player.getUUID())) {
            return;
        }

        player.setAirSupply(player.getMaxAirSupply());

        ItemStack spear = player.getItemInHand(player.getUsedItemHand());

        Vec3 look = player.getLookAngle();
        double accel = Config.AQUATIC_SPEAR_ACCELERATION.get();
        player.setDeltaMovement(player.getDeltaMovement().add(look.x * accel, look.y * accel, look.z * accel));

        serverPlayer.connection.send(new ClientboundSetEntityMotionPacket(serverPlayer));

        int elapsedTicks = spear.getUseDuration(player) - player.getUseItemRemainingTicks();
        int costPerSecond = Config.AQUATIC_SPEAR_DURABILITY_COST_PER_SECOND.get();
        if (costPerSecond > 0 && elapsedTicks > 0 && elapsedTicks % 20 == 0) {
            spear.hurtAndBreak(costPerSecond, player, EquipmentSlot.MAINHAND);
        }
    }

    private static boolean isChargingAquaticSpear(Player player) {
        if (!player.isUsingItem()) {
            return false;
        }
        ItemStack usedItem = player.getItemInHand(player.getUsedItemHand());
        var spear = Moditems.AQUATIC_DAMASCUS_STEEL_SPEAR;
        return spear.isBound() && usedItem.getItem() == spear.get();
    }
}