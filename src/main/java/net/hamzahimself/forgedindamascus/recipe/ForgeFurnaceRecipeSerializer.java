package net.hamzahimself.forgedindamascus.recipe;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeSerializer;

public class ForgeFurnaceRecipeSerializer {
    public static final MapCodec<ForgeFurnaceRecipe> CODEC = RecordCodecBuilder.mapCodec(builder -> builder.group(
            Ingredient.CODEC.fieldOf("input_1").forGetter(ForgeFurnaceRecipe::getInput1),
            Ingredient.CODEC.fieldOf("input_2").forGetter(ForgeFurnaceRecipe::getInput2),
            Ingredient.CODEC.fieldOf("input_3").forGetter(ForgeFurnaceRecipe::getInput3),
            ItemStackTemplate.CODEC.fieldOf("result").forGetter(ForgeFurnaceRecipe::getResult)
    ).apply(builder, ForgeFurnaceRecipe::new));

    public static final StreamCodec<RegistryFriendlyByteBuf, ForgeFurnaceRecipe> STREAM_CODEC = StreamCodec.composite(
            Ingredient.CONTENTS_STREAM_CODEC, ForgeFurnaceRecipe::getInput1,
            Ingredient.CONTENTS_STREAM_CODEC, ForgeFurnaceRecipe::getInput2,
            Ingredient.CONTENTS_STREAM_CODEC, ForgeFurnaceRecipe::getInput3,
            ItemStackTemplate.STREAM_CODEC, ForgeFurnaceRecipe::getResult,
            ForgeFurnaceRecipe::new
    );

    public static final RecipeSerializer<ForgeFurnaceRecipe> INSTANCE = new RecipeSerializer<>(CODEC, STREAM_CODEC);
}