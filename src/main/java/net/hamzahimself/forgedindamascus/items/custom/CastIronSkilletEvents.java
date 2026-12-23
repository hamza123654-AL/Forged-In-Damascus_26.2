package net.hamzahimself.forgedindamascus.items.custom;

import net.hamzahimself.forgedindamascus.ForgedInDamascus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.LivingShieldBlockEvent;

@EventBusSubscriber(modid = ForgedInDamascus.MOD_ID)
public class CastIronSkilletEvents {

    @SubscribeEvent
    public static void onBlock(LivingShieldBlockEvent event) {
        if (!(event.getEntity().getUseItem().getItem() instanceof CastIronSkilletItem) || !event.getBlocked()) {
            return;
        }

        // same numbers as the 26.2 skillet: blocks 3 + half the hit
        float damage = event.getOriginalBlockedDamage();
        event.setBlockedDamage(Math.min(damage, 3.0F + damage * 0.5F));
        event.setShieldDamage(damage >= 4.0F ? 1.0F + damage * 0.5F : 0.0F);
    }
}
