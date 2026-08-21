package net.hamzahimself.forgedindamascus.items.custom;

import net.hamzahimself.forgedindamascus.ForgedInDamascus;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.stats.Stats;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;
import net.neoforged.neoforge.event.level.block.BreakBlockEvent;

import java.util.List;
import java.util.Optional;

@EventBusSubscriber(modid = ForgedInDamascus.MOD_ID)
public class DestructivePickaxeEvents {


    @SubscribeEvent
    public static void onBlockBreak(BreakBlockEvent event) {
        Player player = event.getPlayer();
        ItemStack tool = player.getMainHandItem();
        if (!(tool.getItem() instanceof DestructiveDamascusSteelPickaxeItem)) {
            return;
        }
        if (!(player instanceof ServerPlayer serverPlayer)) {
            return;
        }
        if (!(event.getLevel() instanceof ServerLevel level)) {
            return;
        }

        Optional<Direction> face = DestructivePickaxeUtil.raytraceHitFace(player);
        if (face.isEmpty()) {
            return;
        }

        int size = DestructivePickaxeUtil.getAreaSize(tool);
        BlockPos origin = event.getPos();
        List<BlockPos> area = DestructivePickaxeUtil.computeMiningArea(origin, face.get(), size);

        int minedCount = 0;
        for (BlockPos pos : area) {
            if (pos.equals(origin) || !isMineableExtraBlock(level, pos)) {
                continue;
            }

            BlockState targetState = level.getBlockState(pos);
            boolean shouldDrop = !serverPlayer.isCreative() && serverPlayer.hasCorrectToolForDrops(targetState);
            if (shouldDrop) {

                Block.dropResources(targetState, level, pos, level.getBlockEntity(pos), serverPlayer, tool);
            }
            level.destroyBlock(pos, false, serverPlayer);

            if (!serverPlayer.isCreative()) {
                serverPlayer.awardStat(Stats.BLOCK_MINED.get(targetState.getBlock()));
                serverPlayer.causeFoodExhaustion(0.005F);
                minedCount++;
            }
        }

        if (minedCount > 0 && !serverPlayer.isCreative()) {
            tool.hurtAndBreak(minedCount, serverPlayer, EquipmentSlot.MAINHAND);
        }
    }

    private static boolean isMineableExtraBlock(ServerLevel level, BlockPos pos) {
        BlockState state = level.getBlockState(pos);
        if (state.isAir()) {
            return false;
        }
        if (!(state.is(BlockTags.MINEABLE_WITH_PICKAXE) || state.is(BlockTags.MINEABLE_WITH_SHOVEL))) {
            return false;
        }
        if (state.getDestroySpeed(level, pos) < 0) {
            return false;
        }
        return level.getBlockEntity(pos) == null;
    }


    @SubscribeEvent
    public static void onBreakSpeed(PlayerEvent.BreakSpeed event) {
        Player player = event.getEntity();
        ItemStack tool = player.getMainHandItem();
        if (!(tool.getItem() instanceof DestructiveDamascusSteelPickaxeItem)) {
            return;
        }


        Optional<BlockPos> originOpt = event.getPosition();
        if (originOpt.isEmpty()) {
            return;
        }
        BlockPos origin = originOpt.get();

        Optional<Direction> face = DestructivePickaxeUtil.raytraceHitFace(player);
        if (face.isEmpty()) {
            return;
        }

        Level level = player.level();
        int size = DestructivePickaxeUtil.getAreaSize(tool);
        List<BlockPos> area = DestructivePickaxeUtil.computeMiningArea(origin, face.get(), size);

        BlockState targetState = event.getState();
        float targetToolSpeed = tool.getDestroySpeed(targetState);
        if (targetToolSpeed <= 0.0F) {
            return;
        }


        float targetHardness = Math.max(targetState.getDestroySpeed(level, origin), 0.0001F);
        int targetDivisor = player.hasCorrectToolForDrops(targetState) ? 30 : 100;
        float targetEffective = targetToolSpeed / targetHardness / targetDivisor;

        float slowestEffective = targetEffective;
        for (BlockPos pos : area) {
            BlockState state = level.getBlockState(pos);
            if (state.isAir()) {
                continue;
            }
            float speed = tool.getDestroySpeed(state);
            if (speed <= 0.0F) {
                continue;
            }
            float hardness = state.getDestroySpeed(level, pos);
            if (hardness < 0.0F) {
                continue;
            }
            int divisor = player.hasCorrectToolForDrops(state) ? 30 : 100;
            float effective = speed / Math.max(hardness, 0.0001F) / divisor;
            if (effective < slowestEffective) {
                slowestEffective = effective;
            }
        }


        if (slowestEffective < targetEffective) {
            float ratio = slowestEffective / targetEffective;
            event.setNewSpeed(event.getNewSpeed() * ratio);
        }
    }
}