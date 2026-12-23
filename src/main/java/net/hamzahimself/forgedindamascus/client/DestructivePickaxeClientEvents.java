package net.hamzahimself.forgedindamascus.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.hamzahimself.forgedindamascus.ForgedInDamascus;
import net.hamzahimself.forgedindamascus.items.custom.DestructiveDamascusSteelPickaxeItem;
import net.hamzahimself.forgedindamascus.items.custom.DestructivePickaxeUtil;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.core.BlockPos;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RenderHighlightEvent;

@EventBusSubscriber(modid = ForgedInDamascus.MOD_ID, value = Dist.CLIENT)
public class DestructivePickaxeClientEvents {

    @SubscribeEvent
    public static void onBlockHighlight(RenderHighlightEvent.Block event) {
        Minecraft mc = Minecraft.getInstance();
        ClientLevel level = mc.level;
        if (level == null || mc.player == null) {
            return;
        }

        ItemStack heldItem = mc.player.getMainHandItem();
        if (!(heldItem.getItem() instanceof DestructiveDamascusSteelPickaxeItem)) {
            return;
        }

        BlockHitResult hit = event.getTarget();
        BlockPos target = hit.getBlockPos();
        int size = DestructivePickaxeUtil.getAreaSize(heldItem);

        PoseStack poseStack = event.getPoseStack();
        VertexConsumer lines = event.getMultiBufferSource().getBuffer(RenderType.lines());
        Vec3 camera = event.getCamera().getPosition();

        for (BlockPos pos : DestructivePickaxeUtil.computeMiningArea(target, hit.getDirection(), size)) {
            // vanilla already outlines the targeted block
            if (pos.equals(target)) {
                continue;
            }

            BlockState state = level.getBlockState(pos);
            if (state.isAir() || !state.getFluidState().isEmpty()) {
                continue;
            }

            VoxelShape shape = state.getShape(level, pos);
            double x = pos.getX() - camera.x;
            double y = pos.getY() - camera.y;
            double z = pos.getZ() - camera.z;
            shape.forAllBoxes((x1, y1, z1, x2, y2, z2) -> LevelRenderer.renderLineBox(poseStack, lines,
                    x + x1, y + y1, z + z1, x + x2, y + y2, z + z2, 0F, 0F, 0F, 1F));
        }
    }
}
