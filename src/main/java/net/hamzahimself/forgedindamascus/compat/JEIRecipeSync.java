package net.hamzahimself.forgedindamascus.compat;

import net.hamzahimself.forgedindamascus.ForgedInDamascus;
import net.hamzahimself.forgedindamascus.recipe.ModRecipes;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.item.crafting.RecipeMap;
import net.minecraft.world.item.crafting.RecipeType;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RecipesReceivedEvent;
import net.neoforged.neoforge.event.OnDatapackSyncEvent;

import java.util.Collection;

@EventBusSubscriber(modid = ForgedInDamascus.MOD_ID)
public class JEIRecipeSync {
    public static volatile RecipeMap CLIENT_RECIPES = RecipeMap.EMPTY;

    @SubscribeEvent
    public static void onDatapackSync(OnDatapackSyncEvent event) {
        event.sendRecipes(
                ModRecipes.FORGE_FURNACE_TYPE.get(),
                ModRecipes.COKE_KILN_TYPE.get()
        );
    }

    @SubscribeEvent
    public static void onRecipesReceived(RecipesReceivedEvent event) {
        CLIENT_RECIPES = event.getRecipeMap();
    }

    @SuppressWarnings({"unchecked", "rawtypes"})
    public static <T extends Recipe<?>> Collection<RecipeHolder<T>> byType(RecipeType<T> type) {
        return (Collection<RecipeHolder<T>>) (Collection) CLIENT_RECIPES.byType((RecipeType) type);
    }
}
