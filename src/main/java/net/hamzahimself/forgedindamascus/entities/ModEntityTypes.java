package net.hamzahimself.forgedindamascus.entities;

import net.hamzahimself.forgedindamascus.ForgedInDamascus;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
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
                            .build(ResourceKey.create(Registries.ENTITY_TYPE,
                                    Identifier.fromNamespaceAndPath(ForgedInDamascus.MOD_ID, "star_projectile"))));

    public static final DeferredHolder<EntityType<?>, EntityType<MolotovCocktailEntity>> MOLOTOV_COCKTAIL =
            ENTITY_TYPES.register("molotov_cocktail",
                    () -> EntityType.Builder.<MolotovCocktailEntity>of(MolotovCocktailEntity::new, MobCategory.MISC)
                            .sized(0.25F, 0.25F)
                            .eyeHeight(0.13F)
                            .clientTrackingRange(4)
                            .updateInterval(10)
                            .build(ResourceKey.create(Registries.ENTITY_TYPE,
                                    Identifier.fromNamespaceAndPath(ForgedInDamascus.MOD_ID, "molotov_cocktail"))));

    public static final DeferredHolder<EntityType<?>, EntityType<DynamiteEntity>> DYNAMITE =
            ENTITY_TYPES.register("dynamite",
                    () -> EntityType.Builder.<DynamiteEntity>of(DynamiteEntity::new, MobCategory.MISC)
                            .sized(0.25F, 0.25F)
                            .eyeHeight(0.13F)
                            .clientTrackingRange(4)
                            .updateInterval(10)
                            .build(ResourceKey.create(Registries.ENTITY_TYPE,
                                    Identifier.fromNamespaceAndPath(ForgedInDamascus.MOD_ID, "dynamite"))));

    public static final DeferredHolder<EntityType<?>, EntityType<SpongeBallEntity>> SPONGE_BALL =
            ENTITY_TYPES.register("sponge_ball",
                    () -> EntityType.Builder.<SpongeBallEntity>of(SpongeBallEntity::new, MobCategory.MISC)
                            .sized(0.25F, 0.25F)
                            .eyeHeight(0.13F)
                            .clientTrackingRange(4)
                            .updateInterval(10)
                            .build(ResourceKey.create(Registries.ENTITY_TYPE,
                                    Identifier.fromNamespaceAndPath(ForgedInDamascus.MOD_ID, "sponge_ball"))));

    public static void register(IEventBus eventBus) {
        ENTITY_TYPES.register(eventBus);
    }
}