package net.hamzahimself.forgedindamascus.menu;

import net.hamzahimself.forgedindamascus.blockentities.ForgeFurnaceBlockEntity;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.inventory.SimpleContainerData;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;

public class ForgeFurnaceMenu extends AbstractContainerMenu {
    private static final int INPUT_SLOT_1_X = 24, INPUT_SLOT_1_Y = 17;
    private static final int INPUT_SLOT_2_X = 62, INPUT_SLOT_2_Y = 17;
    private static final int INPUT_SLOT_3_X = 100, INPUT_SLOT_3_Y = 17;
    private static final int OUTPUT_SLOT_X = 128, OUTPUT_SLOT_Y = 53;

    private static final int PLAYER_INV_X = 8;
    private static final int PLAYER_INV_Y = 84;

    public final ForgeFurnaceBlockEntity blockEntity;
    private final ContainerData containerData;

    public ForgeFurnaceMenu(int containerId, Inventory playerInventory, RegistryFriendlyByteBuf buf) {
        this(containerId, playerInventory,
                (ForgeFurnaceBlockEntity) playerInventory.player.level().getBlockEntity(buf.readBlockPos()),
                new SimpleContainerData(2));
    }

    // Server-side constructor: called from ForgeFurnaceBlockEntity#createMenu.
    public ForgeFurnaceMenu(int containerId, Inventory playerInventory, ForgeFurnaceBlockEntity blockEntity, ContainerData containerData) {
        super(ModMenuTypes.FORGE_FURNACE_MENU.get(), containerId);
        this.blockEntity = blockEntity;
        this.containerData = containerData;

        addSlot(new Slot(blockEntity, ForgeFurnaceBlockEntity.SLOT_INPUT_1, INPUT_SLOT_1_X, INPUT_SLOT_1_Y));
        addSlot(new Slot(blockEntity, ForgeFurnaceBlockEntity.SLOT_INPUT_2, INPUT_SLOT_2_X, INPUT_SLOT_2_Y));
        addSlot(new Slot(blockEntity, ForgeFurnaceBlockEntity.SLOT_INPUT_3, INPUT_SLOT_3_X, INPUT_SLOT_3_Y));
        addSlot(new Slot(blockEntity, ForgeFurnaceBlockEntity.SLOT_OUTPUT, OUTPUT_SLOT_X, OUTPUT_SLOT_Y) {
            @Override
            public boolean mayPlace(ItemStack stack) {
                return false;
            }
        });

        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 9; col++) {
                addSlot(new Slot(playerInventory, col + row * 9 + 9, PLAYER_INV_X + col * 18, PLAYER_INV_Y + row * 18));
            }
        }
        for (int col = 0; col < 9; col++) {
            addSlot(new Slot(playerInventory, col, PLAYER_INV_X + col * 18, PLAYER_INV_Y + 58));
        }

        addDataSlots(containerData);
    }

    public boolean isCrafting() {
        return containerData.get(0) > 0;
    }

    public int getScaledArrowProgress() {
        int progress = containerData.get(0);
        int maxProgress = containerData.get(1);
        int arrowPixelWidth = 93;
        return maxProgress != 0 && progress != 0 ? progress * arrowPixelWidth / maxProgress : 0;
    }

    @Override
    public ItemStack quickMoveStack(Player player, int index) {
        ItemStack result = ItemStack.EMPTY;
        Slot slot = this.slots.get(index);
        if (slot != null && slot.hasItem()) {
            ItemStack slotStack = slot.getItem();
            result = slotStack.copy();

            if (index < ForgeFurnaceBlockEntity.SLOT_COUNT) {
                if (!this.moveItemStackTo(slotStack, ForgeFurnaceBlockEntity.SLOT_COUNT, this.slots.size(), true)) {
                    return ItemStack.EMPTY;
                }
            } else {
                if (!this.moveItemStackTo(slotStack, ForgeFurnaceBlockEntity.SLOT_INPUT_1, ForgeFurnaceBlockEntity.SLOT_OUTPUT, false)) {
                    return ItemStack.EMPTY;
                }
            }

            if (slotStack.isEmpty()) {
                slot.set(ItemStack.EMPTY);
            } else {
                slot.setChanged();
            }
        }
        return result;
    }

    @Override
    public boolean stillValid(Player player) {
        if (blockEntity.getLevel() == null) {
            return false;
        }
        if (blockEntity.getLevel().getBlockEntity(blockEntity.getBlockPos()) != blockEntity) {
            return false;
        }
        return player.distanceToSqr(
                blockEntity.getBlockPos().getX() + 0.5,
                blockEntity.getBlockPos().getY() + 0.5,
                blockEntity.getBlockPos().getZ() + 0.5) <= 64.0;
    }
}
