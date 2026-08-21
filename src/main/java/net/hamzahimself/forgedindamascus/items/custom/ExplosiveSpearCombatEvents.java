package net.hamzahimself.forgedindamascus.items.custom;

import net.hamzahimself.forgedindamascus.Config;
import net.hamzahimself.forgedindamascus.ForgedInDamascus;
import net.hamzahimself.forgedindamascus.items.Moditems;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.LivingDamageEvent;


@EventBusSubscriber(modid = ForgedInDamascus.MOD_ID)
public class ExplosiveSpearCombatEvents {

    @SubscribeEvent
    public static void onSpearHit(LivingDamageEvent.Post event) {
        DamageSource source = event.getSource();


        if (source.is(DamageTypes.EXPLOSION) || source.is(DamageTypes.PLAYER_EXPLOSION)) {
            return;
        }

        if (!(source.getEntity() instanceof Player player)) {
            return;
        }

        if (!player.isUsingItem()) {
            return;
        }

        ItemStack usedItem = player.getItemInHand(player.getUsedItemHand());
        if (!(usedItem.getItem() == Moditems.EXPLOSIVE_DAMASCUS_STEEL_SPEAR.get())) {
            return;
        }

        if (!(player.level() instanceof ServerLevel serverLevel)) {
            return;
        }

        LivingEntity target = event.getEntity();
        float chargeDamage = event.getInflictedDamage();

        float explosionPower = (float) Mth.clamp(
                Config.EXPLOSIVE_SPEAR_BASE_EXPLOSION_POWER.get() + chargeDamage * Config.EXPLOSIVE_SPEAR_DAMAGE_TO_POWER_RATIO.get(),
                0.0,
                Config.EXPLOSIVE_SPEAR_MAX_EXPLOSION_POWER.get()
        );

        explode(serverLevel, target.getX(), target.getY(), target.getZ(), explosionPower, player);
    }

    private static void explode(ServerLevel level, double x, double y, double z, float power, Player attacker) {
        level.playSound(null, x, y, z, SoundEvents.GENERIC_EXPLODE, SoundSource.PLAYERS,
                4.0F, (1.0F + (level.getRandom().nextFloat() - level.getRandom().nextFloat()) * 0.2F) * 0.7F);
        level.sendParticles(ParticleTypes.EXPLOSION, x, y, z, 3, 0.5, 0.5, 0.5, 0.0);

        if (power <= 0.0F) {
            return;
        }

        DamageSource explosionDamage = level.damageSources().explosion(null, attacker);
        AABB blastArea = new AABB(x - power, y - power, z - power, x + power, y + power, z + power);

        for (LivingEntity entity : level.getEntitiesOfClass(LivingEntity.class, blastArea)) {
            if (entity == attacker) {
                continue; // never damage the wielder
            }

            double distance = entity.position().distanceTo(new Vec3(x, y, z));
            if (distance >= power) {
                continue;
            }

            float falloff = 1.0F - (float) (distance / power);
            float damage = power * 2.0F * falloff;
            if (damage <= 0.0F) {
                continue;
            }

            entity.hurtServer(level, explosionDamage, damage);

            double dx = x - entity.getX();
            double dz = z - entity.getZ();
            entity.knockback(falloff * Config.EXPLOSIVE_SPEAR_KNOCKBACK_STRENGTH.get(), dx, dz, null, 0);
        }
    }
}