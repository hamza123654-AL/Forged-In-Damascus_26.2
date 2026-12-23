package net.hamzahimself.forgedindamascus.recipe;

import net.minecraft.world.item.ItemStack;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeSerializer;

public class CokeKilnRecipeSerializer implements RecipeSerializer<CokeKilnRecipe> {
    public static final MapCodec<CokeKilnRecipe> CODEC = RecordCodecBuilder.mapCodec(builder -> builder.group(
            Ingredient.CODEC_NONEMPTY.fieldOf("input").forGetter(CokeKilnRecipe::getInput),
            ItemStack.STRICT_CODEC.fieldOf("result").forGetter(CokeKilnRecipe::getResult)
    ).apply(builder, CokeKilnRecipe::new));

    public static final StreamCodec<RegistryFriendlyByteBuf, CokeKilnRecipe> STREAM_CODEC = StreamCodec.composite(
            Ingredient.CONTENTS_STREAM_CODEC, CokeKilnRecipe::getInput,
            ItemStack.STREAM_CODEC, CokeKilnRecipe::getResult,
            CokeKilnRecipe::new
    );

    public static final CokeKilnRecipeSerializer INSTANCE = new CokeKilnRecipeSerializer();

    @Override
    public MapCodec<CokeKilnRecipe> codec() {
        return CODEC;
    }

    @Override
    public StreamCodec<RegistryFriendlyByteBuf, CokeKilnRecipe> streamCodec() {
        return STREAM_CODEC;
    }
}
