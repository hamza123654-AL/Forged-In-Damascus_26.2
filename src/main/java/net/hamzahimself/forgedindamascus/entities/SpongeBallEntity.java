package net.hamzahimself.forgedindamascus.entities;

import net.hamzahimself.forgedindamascus.Config;
import net.hamzahimself.forgedindamascus.items.Moditems;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.projectile.throwableitemprojectile.ThrowableItemProjectile;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.HitResult;

public class SpongeBallEntity extends ThrowableItemProjectile {

    private int absorbedCount = 0;

    public SpongeBallEntity(EntityType<? extends ThrowableItemProjectile> type, Level level) {
        super(type, level);
    }

    public SpongeBallEntity(Level level, LivingEntity shooter, ItemStack itemStack) {
        super(ModEntityTypes.SPONGE_BALL.get(), shooter, level, itemStack);
    }

    @Override
    protected Item getDefaultItem() {
        return Moditems.SPONGE_BALL.get();
    }

    @Override
    public void tick() {
        super.tick();


        if (this.isRemoved()) {
            return;
        }

        if (level() instanceof ServerLevel serverLevel) {
            absorbNearbyWater(serverLevel);

            if (absorbedCount >= Config.SPONGE_BALL_MAX_ABSORBED_WATER.get()) {
                convertToWetSpongeBall(serverLevel);
            }
        }
    }

    @Override
    protected void onHit(HitResult result) {
        super.onHit(result);

        if (!(level() instanceof ServerLevel serverLevel)) {
            return;
        }
        if (this.isRemoved()) {

            return;
        }

        convertToWetSpongeBall(serverLevel);
    }

    private void absorbNearbyWater(ServerLevel level) {
        int maxAbsorbed = Config.SPONGE_BALL_MAX_ABSORBED_WATER.get();
        if (absorbedCount >= maxAbsorbed) {
            return;
        }

        int radius = Config.SPONGE_BALL_ABSORPTION_RADIUS.get();
        BlockPos center = blockPosition();
        boolean absorbedAny = false;

        for (BlockPos pos : BlockPos.betweenClosed(
                center.offset(-radius, -radius, -radius),
                center.offset(radius, radius, radius))) {
            if (absorbedCount >= maxAbsorbed) {
                break;
            }

            BlockState state = level.getBlockState(pos);
            if (state.is(Blocks.WATER)) {
                level.setBlockAndUpdate(pos, Blocks.AIR.defaultBlockState());
                absorbedCount++;
                absorbedAny = true;
            }
        }

        if (absorbedAny) {
            level.playSound(null, getX(), getY(), getZ(), SoundEvents.SPONGE_ABSORB, SoundSource.NEUTRAL, 1.0F, 1.0F);
        }
    }

    private void convertToWetSpongeBall(ServerLevel level) {
        ItemEntity droppedItem = new ItemEntity(level, getX(), getY(), getZ(), new ItemStack(Moditems.WET_SPONGE_BALL.get()));
        level.addFreshEntity(droppedItem);
        this.discard();
    }
}
