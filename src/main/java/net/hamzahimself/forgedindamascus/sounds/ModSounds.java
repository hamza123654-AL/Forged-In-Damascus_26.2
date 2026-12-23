package net.hamzahimself.forgedindamascus.sounds;

import net.hamzahimself.forgedindamascus.ForgedInDamascus;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.bus.api.IEventBus;

import java.util.function.Supplier;

public class ModSounds {
    public static final DeferredRegister<SoundEvent> SOUND_EVENTS =
            DeferredRegister.create(net.minecraft.core.registries.Registries.SOUND_EVENT, ForgedInDamascus.MOD_ID);

    // Ray Gun A-10-A by nlux -- https://freesound.org/s/620859/ -- License: Attribution 4.0
    public static final Supplier<SoundEvent> STAR_SWORD_USE = SOUND_EVENTS.register("star_sword_use",
            () -> SoundEvent.createVariableRangeEvent(
                    ResourceLocation.fromNamespaceAndPath(ForgedInDamascus.MOD_ID, "star_sword_use")));

    // Fireball 1 by CTCollab -- https://freesound.org/s/223615/ -- License: Attribution 3.0
    public static final Supplier<SoundEvent> FLAMING_SWORD_OVERHEATED = SOUND_EVENTS.register("flaming_damascus_sword_overheated",
            () -> SoundEvent.createVariableRangeEvent(
                    ResourceLocation.fromNamespaceAndPath(ForgedInDamascus.MOD_ID, "flaming_damascus_sword_overheated")));

    public static void register(IEventBus eventBus) {
        SOUND_EVENTS.register(eventBus);
    }
}