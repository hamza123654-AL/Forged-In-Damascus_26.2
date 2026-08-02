package net.hamzahimself.forgedindamascus.client;

import net.hamzahimself.forgedindamascus.ForgedInDamascus;
import net.hamzahimself.forgedindamascus.menu.CokeKilnMenu;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.Inventory;

public class CokeKilnScreen extends AbstractContainerScreen<CokeKilnMenu> {
    private static final Identifier GUI_TEXTURE =
            Identifier.fromNamespaceAndPath(ForgedInDamascus.MOD_ID, "textures/gui/coke_kiln.png");

    private static final Identifier LIT_TEXTURE =
            Identifier.fromNamespaceAndPath(ForgedInDamascus.MOD_ID, "textures/gui/kiln_lit_progress.png");

    private static final Identifier ARROW_TEXTURE =
            Identifier.fromNamespaceAndPath(ForgedInDamascus.MOD_ID, "textures/gui/kiln_arrow_progress.png");

    private static final int LIT_X = 58;
    private static final int LIT_Y = 55;
    private static final int LIT_WIDTH = 14;
    private static final int LIT_HEIGHT = 14;

    private static final int ARROW_X = 80;
    private static final int ARROW_Y = 35;
    private static final int ARROW_WIDTH = 24;
    private static final int ARROW_HEIGHT = 16;

    public CokeKilnScreen(CokeKilnMenu menu, Inventory playerInventory, Component title) {
        super(menu, playerInventory, title);
    }

    @Override
    public void extractBackground(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float partialTick) {
        super.extractBackground(graphics, mouseX, mouseY, partialTick);

        int x = (this.width - this.imageWidth) / 2;
        int y = (this.height - this.imageHeight) / 2;

        graphics.blit(RenderPipelines.GUI_TEXTURED, GUI_TEXTURE, x, y, 0.0F, 0.0F, this.imageWidth, this.imageHeight, 256, 256);

        if (this.menu.isCrafting()) {
            graphics.blit(RenderPipelines.GUI_TEXTURED, LIT_TEXTURE,
                    x + LIT_X, y + LIT_Y, 0.0F, 0.0F, LIT_WIDTH, LIT_HEIGHT, LIT_WIDTH, LIT_HEIGHT);

            int filledWidth = this.menu.getScaledArrowProgress();
            graphics.blit(RenderPipelines.GUI_TEXTURED, ARROW_TEXTURE,
                    x + ARROW_X, y + ARROW_Y, 0.0F, 0.0F, filledWidth, ARROW_HEIGHT, ARROW_WIDTH, ARROW_HEIGHT);
        }
    }
}