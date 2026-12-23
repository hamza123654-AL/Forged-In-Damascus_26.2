package net.hamzahimself.forgedindamascus.recipe;

import net.hamzahimself.forgedindamascus.ForgedInDamascus;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModRecipes {
    public static final DeferredRegister<RecipeType<?>> RECIPE_TYPES =
            DeferredRegister.create(Registries.RECIPE_TYPE, ForgedInDamascus.MOD_ID);
    public static final DeferredRegister<RecipeSerializer<?>> RECIPE_SERIALIZERS =
            DeferredRegister.create(Registries.RECIPE_SERIALIZER, ForgedInDamascus.MOD_ID);

    public static final DeferredHolder<RecipeType<?>, RecipeType<ForgeFurnaceRecipe>> FORGE_FURNACE_TYPE =
            RECIPE_TYPES.register("forge_furnace", () -> new RecipeType<ForgeFurnaceRecipe>() {});

    public static final DeferredHolder<RecipeSerializer<?>, RecipeSerializer<ForgeFurnaceRecipe>> FORGE_FURNACE_SERIALIZER =
            RECIPE_SERIALIZERS.register("forge_furnace", () -> ForgeFurnaceRecipeSerializer.INSTANCE);

    public static final DeferredHolder<RecipeType<?>, RecipeType<CokeKilnRecipe>> COKE_KILN_TYPE =
            RECIPE_TYPES.register("coke_kiln", () -> new RecipeType<CokeKilnRecipe>() {});

    public static final DeferredHolder<RecipeSerializer<?>, RecipeSerializer<CokeKilnRecipe>> COKE_KILN_SERIALIZER =
            RECIPE_SERIALIZERS.register("coke_kiln", () -> CokeKilnRecipeSerializer.INSTANCE);

    public static void register(IEventBus eventBus) {
        RECIPE_TYPES.register(eventBus);
        RECIPE_SERIALIZERS.register(eventBus);
    }
}
