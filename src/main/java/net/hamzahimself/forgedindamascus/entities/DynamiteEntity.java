package net.hamzahimself.forgedindamascus.entities;

import net.hamzahimself.forgedindamascus.Config;
import net.hamzahimself.forgedindamascus.items.Moditems;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.throwableitemprojectile.ThrowableItemProjectile;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.HitResult;


public class DynamiteEntity extends ThrowableItemProjectile {

    public DynamiteEntity(EntityType<? extends ThrowableItemProjectile> type, Level level) {
        super(type, level);
    }

    public DynamiteEntity(Level level, LivingEntity shooter, ItemStack itemStack) {
        super(ModEntityTypes.DYNAMITE.get(), shooter, level, itemStack);
    }

    @Override
    protected Item getDefaultItem() {
        return Moditems.DYNAMITE.get();
    }

    @Override
    protected void onHit(HitResult result) {
        super.onHit(result);

        if (!(level() instanceof ServerLevel serverLevel)) {
            return;
        }

        float power = Config.DYNAMITE_EXPLOSION_POWER.get().floatValue();
        // Same explode() overload vanilla's PrimedTnt uses: source entity, position, power, interaction type.
        serverLevel.explode(this, this.getX(), this.getY(), this.getZ(), power, Level.ExplosionInteraction.TNT);

        this.discard();
    }
}
