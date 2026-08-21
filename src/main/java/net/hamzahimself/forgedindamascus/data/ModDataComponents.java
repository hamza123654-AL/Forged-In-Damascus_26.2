package net.hamzahimself.forgedindamascus.data;

import net.hamzahimself.forgedindamascus.ForgedInDamascus;
import com.mojang.serialization.Codec;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.codec.ByteBufCodecs;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModDataComponents {
    public static final DeferredRegister<DataComponentType<?>> COMPONENTS =
            DeferredRegister.createDataComponents(Registries.DATA_COMPONENT_TYPE, ForgedInDamascus.MOD_ID);

    // Tracks how many times the Star Damascus Sword has fired
    public static final DeferredHolder<DataComponentType<?>, DataComponentType<Integer>> STAR_SWORD_SHOTS =
            COMPONENTS.register("star_sword_shots", () -> DataComponentType.<Integer>builder()
                    .persistent(Codec.INT)
                    .networkSynchronized(ByteBufCodecs.VAR_INT)
                    .build());

    // Ticks remaining in the Flaming Damascus Sword's overheated state
    public static final DeferredHolder<DataComponentType<?>, DataComponentType<Integer>> FLAMING_SWORD_OVERHEAT_TICKS =
            COMPONENTS.register("flaming_sword_overheat_ticks", () -> DataComponentType.<Integer>builder()
                    .persistent(Codec.INT)
                    .networkSynchronized(ByteBufCodecs.VAR_INT)
                    .build());

    public static final DeferredHolder<DataComponentType<?>, DataComponentType<Boolean>> FLAMING_PICKAXE_SMELTING =
            COMPONENTS.register("flaming_pickaxe_smelting", () -> DataComponentType.<Boolean>builder()
                    .persistent(Codec.BOOL)
                    .networkSynchronized(ByteBufCodecs.BOOL)
                    .build());

    public static final DeferredHolder<DataComponentType<?>, DataComponentType<Integer>> DESTRUCTIVE_PICKAXE_MODE =
            COMPONENTS.register("destructive_pickaxe_mode", () -> DataComponentType.<Integer>builder()
                    .persistent(Codec.INT)
                    .networkSynchronized(ByteBufCodecs.VAR_INT)
                    .build());


    public static void register(IEventBus eventBus) {
        COMPONENTS.register(eventBus);
    }
}