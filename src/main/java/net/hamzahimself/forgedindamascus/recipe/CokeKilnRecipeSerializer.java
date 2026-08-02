package net.hamzahimself.forgedindamascus.recipe;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeSerializer;

public class CokeKilnRecipeSerializer {
    public static final MapCodec<CokeKilnRecipe> CODEC = RecordCodecBuilder.mapCodec(builder -> builder.group(
            Ingredient.CODEC.fieldOf("input").forGetter(CokeKilnRecipe::getInput),
            ItemStackTemplate.CODEC.fieldOf("result").forGetter(CokeKilnRecipe::getResult)
    ).apply(builder, CokeKilnRecipe::new));

    public static final StreamCodec<RegistryFriendlyByteBuf, CokeKilnRecipe> STREAM_CODEC = StreamCodec.composite(
            Ingredient.CONTENTS_STREAM_CODEC, CokeKilnRecipe::getInput,
            ItemStackTemplate.STREAM_CODEC, CokeKilnRecipe::getResult,
            CokeKilnRecipe::new
    );

    public static final RecipeSerializer<CokeKilnRecipe> INSTANCE = new RecipeSerializer<>(CODEC, STREAM_CODEC);
}
