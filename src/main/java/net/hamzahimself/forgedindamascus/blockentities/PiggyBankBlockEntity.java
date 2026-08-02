package net.hamzahimself.forgedindamascus.blockentities;

import net.hamzahimself.forgedindamascus.datagen.ModBlockEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.WorldlyContainer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;

public class PiggyBankBlockEntity extends BlockEntity implements WorldlyContainer {
    private static final int SLOT = 0;
    private static final int[] SLOTS = new int[]{SLOT};

    private ItemStack storedItem = ItemStack.EMPTY;

    public PiggyBankBlockEntity(BlockPos pos, BlockState state) {
        super(ModBlockEntities.PIGGY_BANK.get(), pos, state);
    }

    public ItemStack getStoredItem() {
        return storedItem;
    }

    public void setStoredItem(ItemStack storedItem) {
        this.storedItem = storedItem;
        setChanged();
    }

    @Override
    public boolean isEmpty() {
        return storedItem.isEmpty();
    }

    @Override
    public int getContainerSize() {
        return 1;
    }

    @Override
    public ItemStack getItem(int slot) {
        return slot == SLOT ? storedItem : ItemStack.EMPTY;
    }

    @Override
    public ItemStack removeItem(int slot, int count) {
        if (slot != SLOT || storedItem.isEmpty()) {
            return ItemStack.EMPTY;
        }
        ItemStack removed = storedItem.split(count);
        if (!removed.isEmpty()) {
            setChanged();
        }
        return removed;
    }

    @Override
    public ItemStack removeItemNoUpdate(int slot) {
        if (slot != SLOT) {
            return ItemStack.EMPTY;
        }
        ItemStack removed = storedItem;
        storedItem = ItemStack.EMPTY;
        return removed;
    }

    @Override
    public void setItem(int slot, ItemStack stack) {
        if (slot == SLOT) {
            storedItem = stack;
            setChanged();
        }
    }

    @Override
    public void clearContent() {
        storedItem = ItemStack.EMPTY;
    }

    @Override
    public boolean stillValid(Player player) {
        return false;
    }

    @Override
    public int[] getSlotsForFace(Direction side) {
        return SLOTS;
    }

    @Override
    public boolean canPlaceItemThroughFace(int slot, ItemStack itemStack, Direction direction) {
        return false;
    }

    @Override
    public boolean canTakeItemThroughFace(int slot, ItemStack itemStack, Direction direction) {
        return slot == SLOT;
    }

    @Override
    protected void saveAdditional(ValueOutput output) {
        super.saveAdditional(output);
        output.store("Item", ItemStack.OPTIONAL_CODEC, storedItem);
    }

    @Override
    protected void loadAdditional(ValueInput input) {
        super.loadAdditional(input);
        storedItem = input.read("Item", ItemStack.OPTIONAL_CODEC).orElse(ItemStack.EMPTY);
    }
}
