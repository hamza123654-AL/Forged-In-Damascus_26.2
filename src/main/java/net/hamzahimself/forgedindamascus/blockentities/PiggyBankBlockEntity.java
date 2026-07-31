package net.hamzahimself.forgedindamascus.blockentities;

import net.hamzahimself.forgedindamascus.datagen.ModBlockEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;

public class PiggyBankBlockEntity extends BlockEntity {
    private ItemStack storedItem = ItemStack.EMPTY;

    public PiggyBankBlockEntity(BlockPos pos, BlockState state) {
        super(ModBlockEntities.PIGGY_BANK.get(), pos, state);
    }

    public ItemStack getStoredItem() {
        return storedItem;
    }

    public void setStoredItem(ItemStack storedItem) {
        this.storedItem = storedItem;
    }

    public boolean isEmpty() {
        return storedItem.isEmpty();
    }

    @Override
    protected void saveAdditional(ValueOutput output) {
        super.saveAdditional(output);
        output.store("Item", ItemStack.CODEC, storedItem);
    }

    @Override
    protected void loadAdditional(ValueInput input) {
        super.loadAdditional(input);
        storedItem = input.read("Item", ItemStack.CODEC).orElse(ItemStack.EMPTY);
    }
}
