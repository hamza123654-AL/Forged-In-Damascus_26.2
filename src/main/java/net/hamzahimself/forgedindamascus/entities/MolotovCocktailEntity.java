package net.hamzahimself.forgedindamascus.entities;

import net.hamzahimself.forgedindamascus.Config;
import net.hamzahimself.forgedindamascus.items.Moditems;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.throwableitemprojectile.ThrowableItemProjectile;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BaseFireBlock;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.HitResult;


public class MolotovCocktailEntity extends ThrowableItemProjectile {

    private static final int RADIUS = 3; // = 7x7

    public MolotovCocktailEntity(EntityType<? extends ThrowableItemProjectile> type, Level level) {
        super(type, level);
    }

    public MolotovCocktailEntity(Level level, LivingEntity shooter, ItemStack itemStack) {
        super(ModEntityTypes.MOLOTOV_COCKTAIL.get(), shooter, level, itemStack);
    }

    @Override
    protected Item getDefaultItem() {
        return Moditems.MOLOTOV_COCKTAIL.get();
    }

    @Override
    protected void onHit(HitResult result) {
        super.onHit(result);

        if (!(level() instanceof ServerLevel serverLevel)) {
            return;
        }

        BlockPos center = BlockPos.containing(result.getLocation());

        serverLevel.playSound(null, this.getX(), this.getY(), this.getZ(),
                SoundEvents.GLASS_BREAK, SoundSource.PLAYERS, 0.9F, 1.0F);
        serverLevel.playSound(null, this.getX(), this.getY(), this.getZ(),
                SoundEvents.BLAZE_SHOOT, SoundSource.PLAYERS, 0.8F, 1.0F);

        igniteArea(serverLevel, center);
        igniteNearbyEntities(serverLevel, center);

        this.discard();
    }

    private void igniteNearbyEntities(ServerLevel level, BlockPos center) {
        AABB igniteBox = new AABB(center).inflate(RADIUS, 2.0, RADIUS);
        for (LivingEntity target : level.getEntitiesOfClass(LivingEntity.class, igniteBox)) {
            if (!target.fireImmune()) {
                target.igniteForSeconds((float) Config.IGNITE_SECONDS.get());
            }
        }
    }

    private void igniteArea(ServerLevel level, BlockPos center) {
        for (int dx = -RADIUS; dx <= RADIUS; dx++) {
            for (int dz = -RADIUS; dz <= RADIUS; dz++) {
                BlockPos pos = center.offset(dx, 0, dz);
                if (!level.getBlockState(pos).isAir()) {
                    continue;
                }
                if (BaseFireBlock.canBePlacedAt(level, pos, Direction.UP)) {
                    level.setBlockAndUpdate(pos, BaseFireBlock.getState(level, pos));
                }
            }
        }
    }
}