package net.hamzahimself.forgedindamascus.client;

import com.mojang.blaze3d.vertex.PoseStack;
import net.hamzahimself.forgedindamascus.ForgedInDamascus;
import net.hamzahimself.forgedindamascus.items.custom.DestructiveDamascusSteelPickaxeItem;
import net.hamzahimself.forgedindamascus.items.custom.DestructivePickaxeUtil;
import net.minecraft.client.Camera;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.SubmitCustomGeometryEvent;

import java.util.List;


@EventBusSubscriber(modid = ForgedInDamascus.MOD_ID, value = Dist.CLIENT)
public class DestructivePickaxeClientEvents {

    @SubscribeEvent
    public static void onSubmitCustomGeometry(SubmitCustomGeometryEvent event) {
        render(Minecraft.getInstance().level, Minecraft.getInstance().gameRenderer.mainCamera(),
                event.getPoseStack(), event.getSubmitNodeCollector());
    }

    private static void render(ClientLevel level, Camera camera, PoseStack poseStack, SubmitNodeCollector collector) {
        if (level == null) {
            return;
        }

        var player = Minecraft.getInstance().player;
        if (player == null) {
            return;
        }

        ItemStack heldItem = player.getMainHandItem();
        if (!(heldItem.getItem() instanceof DestructiveDamascusSteelPickaxeItem)) {
            return;
        }

        HitResult hitResult = Minecraft.getInstance().hitResult;
        if (!(hitResult instanceof BlockHitResult blockHit) || hitResult.getType() != HitResult.Type.BLOCK) {
            return;
        }

        BlockPos targetPos = blockHit.getBlockPos();
        Direction face = blockHit.getDirection();
        int size = DestructivePickaxeUtil.getAreaSize(heldItem);
        List<BlockPos> area = DestructivePickaxeUtil.computeMiningArea(targetPos, face, size);

        poseStack.pushPose();
        poseStack.translate(-camera.position().x(), -camera.position().y(), -camera.position().z());

        for (BlockPos pos : area) {
            if (pos.equals(targetPos)) {
                continue;
            }

            BlockState state = level.getBlockState(pos);
            if (state.isAir() || !state.getFluidState().isEmpty()) {
                continue;
            }

            VoxelShape renderShape = state.getVisualShape(level, pos, CollisionContext.empty());

            poseStack.pushPose();
            poseStack.translate(pos.getX(), pos.getY(), pos.getZ());
            collector.submitShapeOutline(poseStack, renderShape, RenderTypes.lines(), 0xFF000000, 4f, true);
            poseStack.popPose();
        }

        poseStack.popPose();
    }
}