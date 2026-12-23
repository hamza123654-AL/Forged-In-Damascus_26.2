package net.hamzahimself.forgedindamascus.client;

import net.minecraft.client.gui.GuiGraphics;
import net.hamzahimself.forgedindamascus.ForgedInDamascus;
import net.hamzahimself.forgedindamascus.menu.CokeKilnMenu;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Inventory;

public class CokeKilnScreen extends AbstractContainerScreen<CokeKilnMenu> {
    private static final ResourceLocation GUI_TEXTURE =
            ResourceLocation.fromNamespaceAndPath(ForgedInDamascus.MOD_ID, "textures/gui/coke_kiln.png");

    private static final ResourceLocation LIT_TEXTURE =
            ResourceLocation.fromNamespaceAndPath(ForgedInDamascus.MOD_ID, "textures/gui/kiln_lit_progress.png");

    private static final ResourceLocation ARROW_TEXTURE =
            ResourceLocation.fromNamespaceAndPath(ForgedInDamascus.MOD_ID, "textures/gui/kiln_arrow_progress.png");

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
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        super.render(graphics, mouseX, mouseY, partialTick);
        renderTooltip(graphics, mouseX, mouseY);
    }

    @Override
    protected void renderBg(GuiGraphics graphics, float partialTick, int mouseX, int mouseY) {
        int x = (this.width - this.imageWidth) / 2;
        int y = (this.height - this.imageHeight) / 2;

        graphics.blit(GUI_TEXTURE, x, y, 0.0F, 0.0F, this.imageWidth, this.imageHeight, 256, 256);

        if (this.menu.isCrafting()) {
            graphics.blit(LIT_TEXTURE,
                    x + LIT_X, y + LIT_Y, 0.0F, 0.0F, LIT_WIDTH, LIT_HEIGHT, LIT_WIDTH, LIT_HEIGHT);

            int filledWidth = this.menu.getScaledArrowProgress();
            graphics.blit(ARROW_TEXTURE,
                    x + ARROW_X, y + ARROW_Y, 0.0F, 0.0F, filledWidth, ARROW_HEIGHT, ARROW_WIDTH, ARROW_HEIGHT);
        }
    }
}