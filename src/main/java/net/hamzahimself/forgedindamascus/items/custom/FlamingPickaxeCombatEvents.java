package net.hamzahimself.forgedindamascus.items.custom;

import net.hamzahimself.forgedindamascus.Config;
import net.hamzahimself.forgedindamascus.ForgedInDamascus;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.LivingDamageEvent;

@EventBusSubscriber(modid = ForgedInDamascus.MOD_ID)
public class FlamingPickaxeCombatEvents {

    @SubscribeEvent
    public static void onPreDamage(LivingDamageEvent.Pre event) {
        LivingEntity target = event.getEntity();
        if (target.level().isClientSide()) {
            return;
        }

        DamageSource source = event.getContainer().getSource();
        if (!(source.getEntity() instanceof Player player)) {
            return;
        }

        ItemStack weapon = player.getMainHandItem();
        if (!(weapon.getItem() instanceof FlamingDamascusSteelPickaxeItem)) {
            return;
        }

        if (target.fireImmune()) {
            return;
        }

        int igniteTicks = Config.IGNITE_SECONDS.get() * 20;
        if (target.getRemainingFireTicks() >= igniteTicks) {

            event.getContainer().setNewDamage(event.getContainer().getNewDamage() + Config.FIRE_BURST_DAMAGE.get().floatValue());
        } else {

            target.setRemainingFireTicks(igniteTicks);
        }
    }
}