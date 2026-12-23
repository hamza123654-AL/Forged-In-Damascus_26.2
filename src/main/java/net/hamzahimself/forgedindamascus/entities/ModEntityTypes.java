package net.hamzahimself.forgedindamascus.entities;

import net.hamzahimself.forgedindamascus.ForgedInDamascus;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModEntityTypes {
    public static final DeferredRegister<EntityType<?>> ENTITY_TYPES =
            DeferredRegister.create(Registries.ENTITY_TYPE, ForgedInDamascus.MOD_ID);

    public static final DeferredHolder<EntityType<?>, EntityType<StarProjectile>> STAR_PROJECTILE =
            ENTITY_TYPES.register("star_projectile",
                    () -> EntityType.Builder.<StarProjectile>of(StarProjectile::new, MobCategory.MISC)
                            .sized(0.5F, 0.5F)
                            .eyeHeight(0.13F)
                            .clientTrackingRange(4)
                            .updateInterval(20)
                            .build("star_projectile"));

    public static void register(IEventBus eventBus) {
        ENTITY_TYPES.register(eventBus);
    }
}
