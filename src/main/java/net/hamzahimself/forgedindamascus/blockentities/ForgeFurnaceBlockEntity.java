package net.hamzahimself.forgedindamascus.blockentities;

import net.hamzahimself.forgedindamascus.blocks.ForgeFurnace;
import net.hamzahimself.forgedindamascus.datagen.ModBlockEntities;
import net.hamzahimself.forgedindamascus.menu.ForgeFurnaceMenu;
import net.hamzahimself.forgedindamascus.recipe.ForgeFurnaceRecipe;
import net.hamzahimself.forgedindamascus.recipe.ForgeFurnaceRecipeInput;
import net.hamzahimself.forgedindamascus.recipe.ModRecipes;
import net.hamzahimself.forgedindamascus.tags.blocks.ModBlocksTags;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.NonNullList;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.WorldlyContainer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BaseContainerBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;

import java.util.Optional;

public class ForgeFurnaceBlockEntity extends BaseContainerBlockEntity implements WorldlyContainer {
    public static final int SLOT_INPUT_1 = 0;
    public static final int SLOT_INPUT_2 = 1;
    public static final int SLOT_INPUT_3 = 2;
    public static final int SLOT_OUTPUT = 3;
    public static final int SLOT_COUNT = 4;

    public static final int CRAFT_TIME_TICKS = 100;

    private NonNullList<ItemStack> items = NonNullList.withSize(SLOT_COUNT, ItemStack.EMPTY);
    private int progress = 0;
    private int maxProgress = CRAFT_TIME_TICKS;

    private final ContainerData containerData = new ContainerData() {
        @Override
        public int get(int index) {
            return switch (index) {
                case 0 -> progress;
                case 1 -> maxProgress;
                default -> 0;
            };
        }

        @Override
        public void set(int index, int value) {
            switch (index) {
                case 0 -> progress = value;
                case 1 -> maxProgress = value;
            }
        }

        @Override
        public int getCount() {
            return 2;
        }
    };

    public ForgeFurnaceBlockEntity(BlockPos pos, BlockState state) {
        super(ModBlockEntities.FORGE_FURNACE.get(), pos, state);
    }

    @Override
    public int getContainerSize() {
        return SLOT_COUNT;
    }

    private static final int[] ALL_SLOTS = new int[]
            {SLOT_INPUT_1, SLOT_INPUT_2, SLOT_INPUT_3, SLOT_OUTPUT};

    @Override
    public int[] getSlotsForFace(Direction side) {
        return ALL_SLOTS;
    }

    @Override
    public boolean canPlaceItemThroughFace(int slot, ItemStack itemStack, Direction direction) {
        return slot != SLOT_OUTPUT && canPlaceItem(slot, itemStack);
    }

    @Override
    public boolean canTakeItemThroughFace(int slot, ItemStack itemStack, Direction direction) {
        return slot == SLOT_OUTPUT;
    }

    @Override
    public NonNullList<ItemStack> getItems() {
        return items;
    }

    @Override
    protected void setItems(NonNullList<ItemStack> items) {
        this.items = items;
    }

    @Override
    protected Component getDefaultName() {
        return Component.translatable("container.forgedindamascus.forge_furnace");
    }

    @Override
    protected AbstractContainerMenu createMenu(int containerId, Inventory playerInventory) {
        return new ForgeFurnaceMenu(containerId, playerInventory, this, containerData);
    }

    public static void serverTick(Level level, BlockPos pos, BlockState state, ForgeFurnaceBlockEntity blockEntity) {
        if (level.isClientSide()) {
            return;
        }

        boolean wasActive = state.getValue(ForgeFurnace.ACTIVE);

        Optional<RecipeHolder<ForgeFurnaceRecipe>> recipeHolder = blockEntity.getCurrentRecipe(level);
        boolean canCraft = blockEntity.hasHeatSourceBelow(level, pos)
                && recipeHolder.isPresent()
                && blockEntity.canInsertResult(recipeHolder.get());

        if (canCraft) {
            blockEntity.maxProgress = recipeHolder.get().value().getCookingTime();
            blockEntity.progress++;
            blockEntity.setChanged();
            if (blockEntity.progress >= blockEntity.maxProgress) {
                blockEntity.craftItem(level, recipeHolder.get());
                blockEntity.resetProgress();
            }
        } else {
            blockEntity.resetProgress();
        }

        boolean isActive = blockEntity.progress > 0;
        if (isActive != wasActive) {
            level.setBlock(pos, state.setValue(ForgeFurnace.ACTIVE, isActive), 3);
        }
    }

    private boolean hasHeatSourceBelow(Level level, BlockPos pos) {
        return level.getBlockState(pos.below()).is(ModBlocksTags.WORKSTATION_HEAT_SOURCE);
    }

    private void resetProgress() {
        progress = 0;
        maxProgress = CRAFT_TIME_TICKS;
    }

    private void craftItem(Level level, RecipeHolder<ForgeFurnaceRecipe> recipeHolder) {
        ForgeFurnaceRecipeInput input = new ForgeFurnaceRecipeInput(
                items.get(SLOT_INPUT_1), items.get(SLOT_INPUT_2), items.get(SLOT_INPUT_3));
        ItemStack result = recipeHolder.value().assemble(input);

        items.get(SLOT_INPUT_1).shrink(1);
        items.get(SLOT_INPUT_2).shrink(1);
        items.get(SLOT_INPUT_3).shrink(1);

        ItemStack output = items.get(SLOT_OUTPUT);
        if (output.isEmpty()) {
            items.set(SLOT_OUTPUT, result.copy());
        } else {
            output.grow(result.getCount());
        }
        level.playSound(null, worldPosition, SoundEvents.BLAZE_SHOOT, SoundSource.BLOCKS, 0.25F, 1.0F);
        setChanged();
    }

    private Optional<RecipeHolder<ForgeFurnaceRecipe>> getCurrentRecipe(Level level) {
        ForgeFurnaceRecipeInput input = new ForgeFurnaceRecipeInput(
                items.get(SLOT_INPUT_1), items.get(SLOT_INPUT_2), items.get(SLOT_INPUT_3));

        Optional<RecipeHolder<ForgeFurnaceRecipe>> result = level.getServer().getRecipeManager()
                .getRecipeFor(ModRecipes.FORGE_FURNACE_TYPE.get(), input, level);

        return result;
    }

    private boolean canInsertResult(RecipeHolder<ForgeFurnaceRecipe> recipeHolder) {
        ForgeFurnaceRecipeInput input = new ForgeFurnaceRecipeInput(
                items.get(SLOT_INPUT_1), items.get(SLOT_INPUT_2), items.get(SLOT_INPUT_3));
        ItemStack result = recipeHolder.value().assemble(input);
        return canInsertAmountIntoOutputSlot(result.getCount()) && canInsertItemIntoOutputSlot(result);
    }

    private boolean canInsertItemIntoOutputSlot(ItemStack result) {
        ItemStack output = items.get(SLOT_OUTPUT);
        return output.isEmpty() || ItemStack.isSameItemSameComponents(output, result);
    }

    private boolean canInsertAmountIntoOutputSlot(int resultCount) {
        ItemStack output = items.get(SLOT_OUTPUT);
        int maxCount = output.isEmpty() ? 64 : output.getMaxStackSize();
        return maxCount >= output.getCount() + resultCount;
    }

    @Override
    protected void saveAdditional(ValueOutput output) {
        super.saveAdditional(output);
        output.putInt("Progress", progress);
        output.putInt("MaxProgress", maxProgress);
        for (int i = 0; i < items.size(); i++) {
            output.store("Item_" + i, ItemStack.OPTIONAL_CODEC, items.get(i));
        }
    }

    @Override
    protected void loadAdditional(ValueInput input) {
        super.loadAdditional(input);
        progress = input.getIntOr("Progress", 0);
        maxProgress = input.getIntOr("MaxProgress", CRAFT_TIME_TICKS);
        items = NonNullList.withSize(SLOT_COUNT, ItemStack.EMPTY);
        for (int i = 0; i < items.size(); i++) {
            items.set(i, input.read("Item_" + i, ItemStack.OPTIONAL_CODEC).orElse(ItemStack.EMPTY));
        }
    }
}