package net.hamzahimself.forgedindamascus.client;

import net.hamzahimself.forgedindamascus.ForgedInDamascus;
import net.hamzahimself.forgedindamascus.menu.ForgeFurnaceMenu;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.Inventory;

public class ForgeFurnaceScreen extends AbstractContainerScreen<ForgeFurnaceMenu> {

    private static final Identifier GUI_TEXTURE =
            Identifier.fromNamespaceAndPath(ForgedInDamascus.MOD_ID, "textures/gui/forge_furnace.png");


    private static final Identifier ARROW_TEXTURE =
            Identifier.fromNamespaceAndPath(ForgedInDamascus.MOD_ID, "textures/gui/forge_arrow_progress.png");


    private static final int ARROW_X = 30;
    private static final int ARROW_Y = 35;
    private static final int ARROW_WIDTH = 93;
    private static final int ARROW_HEIGHT = 36;

    public ForgeFurnaceScreen(ForgeFurnaceMenu menu, Inventory playerInventory, Component title) {
        super(menu, playerInventory, title);
    }

    @Override
    public void extractBackground(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float partialTick) {
        super.extractBackground(graphics, mouseX, mouseY, partialTick);

        int x = (this.width - this.imageWidth) / 2;
        int y = (this.height - this.imageHeight) / 2;

        // blit signature in this version: pipeline, texture, x, y, u, v, width, height, texWidth, texHeight
        graphics.blit(RenderPipelines.GUI_TEXTURED, GUI_TEXTURE, x, y, 0.0F, 0.0F, this.imageWidth, this.imageHeight, 256, 256);

        renderProgressArrow(graphics, x, y);
    }

    private void renderProgressArrow(GuiGraphicsExtractor graphics, int x, int y) {
        if (this.menu.isCrafting()) {
            int filledWidth = this.menu.getScaledArrowProgress();
            graphics.blit(RenderPipelines.GUI_TEXTURED, ARROW_TEXTURE,
                    x + ARROW_X, y + ARROW_Y, 0.0F, 0.0F, filledWidth, ARROW_HEIGHT, ARROW_WIDTH, ARROW_HEIGHT);
        }
    }

}
