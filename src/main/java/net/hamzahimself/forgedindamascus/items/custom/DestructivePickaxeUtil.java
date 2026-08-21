package net.hamzahimself.forgedindamascus.items.custom;

import net.hamzahimself.forgedindamascus.data.ModDataComponents;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public final class DestructivePickaxeUtil {


    public static final int[] MODE_SIZES = {3, 5, 7, 9};

    private static final double REACH = 5.0D;

    private DestructivePickaxeUtil() {
    }

    public static int getMode(ItemStack stack) {
        Integer mode = stack.get(ModDataComponents.DESTRUCTIVE_PICKAXE_MODE.get());
        return mode == null ? 0 : Math.floorMod(mode, MODE_SIZES.length);
    }

    public static int getAreaSize(ItemStack stack) {
        return MODE_SIZES[getMode(stack)];
    }


    public static Optional<Direction> raytraceHitFace(Player player) {
        HitResult hit = player.pick(REACH, 0.0F, false);
        if (!(hit instanceof BlockHitResult blockHit) || hit.getType() != HitResult.Type.BLOCK) {
            return Optional.empty();
        }
        return Optional.of(blockHit.getDirection());
    }


    public static List<BlockPos> computeMiningArea(BlockPos origin, Direction face, int size) {
        Direction axisA;
        Direction axisB;

        if (face.getAxis() == Direction.Axis.Y) {
            axisA = Direction.EAST;
            axisB = Direction.SOUTH;
        } else if (face.getAxis() == Direction.Axis.X) {
            axisA = Direction.UP;
            axisB = Direction.SOUTH;
        } else {
            axisA = Direction.UP;
            axisB = Direction.EAST;
        }

        int[] rangeA = offsetRange(axisA, size);
        int[] rangeB = offsetRange(axisB, size);

        List<BlockPos> positions = new ArrayList<>();
        for (int a = rangeA[0]; a <= rangeA[1]; a++) {
            for (int b = rangeB[0]; b <= rangeB[1]; b++) {
                positions.add(origin.relative(axisA, a).relative(axisB, b));
            }
        }
        return positions;
    }

    private static int[] offsetRange(Direction axis, int size) {
        if (axis.getAxis() == Direction.Axis.Y) {
            return new int[]{-1, size - 2};
        }
        int half = (size - 1) / 2;
        return new int[]{-half, half};
    }
}