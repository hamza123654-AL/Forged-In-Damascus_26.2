package net.hamzahimself.forgedindamascus.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.hamzahimself.forgedindamascus.ForgedInDamascus;
import net.hamzahimself.forgedindamascus.items.custom.DestructiveDamascusSteelPickaxeItem;
import net.hamzahimself.forgedindamascus.items.custom.DestructivePickaxeUtil;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ExtractBlockOutlineRenderStateEvent;

import java.util.List;
import java.util.Optional;


@EventBusSubscriber(modid = ForgedInDamascus.MOD_ID, value = Dist.CLIENT)
public class DestructivePickaxeClientEvents {

    @SubscribeEvent
    public static void onExtractBlockOutline(ExtractBlockOutlineRenderStateEvent event) {
        Player player = Minecraft.getInstance().player;
        if (player == null) {
            return;
        }

        ItemStack heldItem = player.getMainHandItem();
        if (!(heldItem.getItem() instanceof DestructiveDamascusSteelPickaxeItem)) {
            return;
        }

        BlockPos targetPos = event.getBlockPos();
        Optional<Direction> face = DestructivePickaxeUtil.raytraceHitFace(player);
        if (face.isEmpty()) {
            return;
        }

        Level level = player.level();
        int size = DestructivePickaxeUtil.getAreaSize(heldItem);
        List<BlockPos> extraPositions = DestructivePickaxeUtil.computeMiningArea(targetPos, face.get(), size);
        extraPositions.removeIf(pos -> pos.equals(targetPos)); // vanilla already outlines this one

        if (extraPositions.isEmpty()) {
            return;
        }

        Vec3 cameraPos = event.getCamera().position();

        event.addCustomRenderer((renderState, bufferSource, poseStack, translucentPass, levelRenderState) -> {
            VertexConsumer buffer = bufferSource.getBuffer(RenderTypes.lines());
            for (BlockPos pos : extraPositions) {
                BlockState state = level.getBlockState(pos);
                if (state.isAir()) {
                    continue;
                }
                outlineBlock(poseStack, buffer, player, level, pos, state, cameraPos);
            }
            return false;
        });
    }

    private static void outlineBlock(PoseStack poseStack, VertexConsumer buffer, Player player, Level level,
                                     BlockPos pos, BlockState state, Vec3 cameraPos) {
        VoxelShape shape = state.getShape(level, pos, CollisionContext.of(player));
        double offsetX = pos.getX() - cameraPos.x();
        double offsetY = pos.getY() - cameraPos.y();
        double offsetZ = pos.getZ() - cameraPos.z();
        drawEdges(poseStack, buffer, shape, offsetX, offsetY, offsetZ);
    }


    private static void drawEdges(PoseStack poseStack, VertexConsumer buffer, VoxelShape shape,
                                  double offsetX, double offsetY, double offsetZ) {
        PoseStack.Pose pose = poseStack.last();

        shape.forAllEdges((x1, y1, z1, x2, y2, z2) -> {
            float dx = (float) (x2 - x1);
            float dy = (float) (y2 - y1);
            float dz = (float) (z2 - z1);
            float length = Mth.sqrt(dx * dx + dy * dy + dz * dz);
            dx /= length;
            dy /= length;
            dz /= length;

            buffer.addVertex(pose.pose(), (float) (x1 + offsetX), (float) (y1 + offsetY), (float) (z1 + offsetZ))
                    .setColor(0.0F, 0.0F, 0.0F, 0.4F)
                    .setNormal(pose, dx, dy, dz)
                    .setLineWidth(2.0F);
            buffer.addVertex(pose.pose(), (float) (x2 + offsetX), (float) (y2 + offsetY), (float) (z2 + offsetZ))
                    .setColor(0.0F, 0.0F, 0.0F, 0.4F)
                    .setNormal(pose, dx, dy, dz)
                    .setLineWidth(2.0F);
        });
    }
}