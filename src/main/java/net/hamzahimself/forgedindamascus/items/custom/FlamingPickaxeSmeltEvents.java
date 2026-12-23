package net.hamzahimself.forgedindamascus.items.custom;

import net.hamzahimself.forgedindamascus.ForgedInDamascus;
import net.hamzahimself.forgedindamascus.items.custom.FlamingDamascusSteelPickaxeItem;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.item.crafting.SingleRecipeInput;
import net.minecraft.world.item.crafting.SmeltingRecipe;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.level.BlockDropsEvent;

import java.util.Optional;

@EventBusSubscriber(modid = ForgedInDamascus.MOD_ID)
public class FlamingPickaxeSmeltEvents {

    @SubscribeEvent
    public static void onBlockDrops(BlockDropsEvent event) {
        if (event.getLevel().isClientSide()) return;

        ItemStack tool = event.getTool();
        if (!(tool.getItem() instanceof FlamingDamascusSteelPickaxeItem)) return;
        if (!FlamingDamascusSteelPickaxeItem.isSmelting(tool)) return;

        ServerLevel level = event.getLevel();

        for (ItemEntity dropEntity : event.getDrops()) {
            ItemStack drop = dropEntity.getItem();
            if (drop.isEmpty()) continue;

            SingleRecipeInput input = new SingleRecipeInput(drop);
            Optional<RecipeHolder<SmeltingRecipe>> recipe =
                    level.getRecipeManager().getRecipeFor(RecipeType.SMELTING, input, level);

            if (recipe.isEmpty()) continue;

            ItemStack smelted = recipe.get().value().assemble(input, level.registryAccess());
            if (smelted.isEmpty()) continue;

            ItemStack result = smelted.copy();
            result.setCount(drop.getCount());
            dropEntity.setItem(result);
        }
    }
}