package net.hamzahimself.forgedindamascus.entities;

import net.minecraft.world.item.Items;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

import javax.annotation.Nullable;

public class StarProjectile extends AbstractArrow {

    private static final int MAX_LIFE_TICKS = 600;

    public StarProjectile(EntityType<? extends StarProjectile> type, Level level) {
        super(type, level);
        this.setNoGravity(true);
    }

    public StarProjectile(Level level, LivingEntity owner, @Nullable ItemStack firedFromWeapon) {
        // 1.21.1 can't save an empty pickup stack
        super(ModEntityTypes.STAR_PROJECTILE.get(), owner, level, new ItemStack(Items.ARROW), firedFromWeapon);
        this.pickup = Pickup.DISALLOWED;
        this.setNoGravity(true);
    }

    @Override
    public void tick() {
        if (!this.level().isClientSide() && this.tickCount >= MAX_LIFE_TICKS) {
            this.discard();
            return;
        }
        super.tick();
    }

    @Override
    protected ItemStack getDefaultPickupItem() {
        return new ItemStack(Items.ARROW);
    }
}