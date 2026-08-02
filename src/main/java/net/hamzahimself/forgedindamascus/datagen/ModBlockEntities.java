package net.hamzahimself.forgedindamascus.datagen;

import net.hamzahimself.forgedindamascus.ForgedInDamascus;
import net.hamzahimself.forgedindamascus.blocks.ModBlocks;
import net.hamzahimself.forgedindamascus.blockentities.PiggyBankBlockEntity;
import net.hamzahimself.forgedindamascus.blockentities.ForgeFurnaceBlockEntity;
import net.hamzahimself.forgedindamascus.blockentities.CokeKilnBlockEntity;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModBlockEntities {
    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES =
            DeferredRegister.create(Registries.BLOCK_ENTITY_TYPE, ForgedInDamascus.MOD_ID);

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PiggyBankBlockEntity>> PIGGY_BANK =
            BLOCK_ENTITIES.register("piggy_bank",
                    () -> new BlockEntityType<>(PiggyBankBlockEntity::new, ModBlocks.PIGGY_BANK.get()));

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<ForgeFurnaceBlockEntity>> FORGE_FURNACE =
            BLOCK_ENTITIES.register("forge_furnace",
                    () -> new BlockEntityType<>(ForgeFurnaceBlockEntity::new, ModBlocks.FORGE_FURNACE.get()));

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<CokeKilnBlockEntity>> COKE_KILN =
            BLOCK_ENTITIES.register("coke_kiln",
                    () -> new BlockEntityType<>(CokeKilnBlockEntity::new, ModBlocks.COKE_KILN.get()));

    public static void register(IEventBus eventBus) {
        BLOCK_ENTITIES.register(eventBus);
    }
}
