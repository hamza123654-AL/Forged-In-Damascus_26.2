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
                    () -> BlockEntityType.Builder.of(PiggyBankBlockEntity::new, ModBlocks.PIGGY_BANK.get()).build(null));

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<ForgeFurnaceBlockEntity>> FORGE_FURNACE =
            BLOCK_ENTITIES.register("forge_furnace",
                    () -> BlockEntityType.Builder.of(ForgeFurnaceBlockEntity::new, ModBlocks.FORGE_FURNACE.get()).build(null));

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<CokeKilnBlockEntity>> COKE_KILN =
            BLOCK_ENTITIES.register("coke_kiln",
                    () -> BlockEntityType.Builder.of(CokeKilnBlockEntity::new, ModBlocks.COKE_KILN.get()).build(null));

    public static void register(IEventBus eventBus) {
        BLOCK_ENTITIES.register(eventBus);
    }
}
