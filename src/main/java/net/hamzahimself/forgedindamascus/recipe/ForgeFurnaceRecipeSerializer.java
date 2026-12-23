package net.hamzahimself.forgedindamascus.recipe;

import net.minecraft.world.item.ItemStack;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeSerializer;

public class ForgeFurnaceRecipeSerializer implements RecipeSerializer<ForgeFurnaceRecipe> {
    private static final int DEFAULT_COOKING_TIME = 100;

    public static final MapCodec<ForgeFurnaceRecipe> CODEC = RecordCodecBuilder.mapCodec(builder -> builder.group(
            Ingredient.CODEC_NONEMPTY.fieldOf("input_1").forGetter(ForgeFurnaceRecipe::getInput1),
            Ingredient.CODEC_NONEMPTY.fieldOf("input_2").forGetter(ForgeFurnaceRecipe::getInput2),
            Ingredient.CODEC_NONEMPTY.fieldOf("input_3").forGetter(ForgeFurnaceRecipe::getInput3),
            ItemStack.STRICT_CODEC.fieldOf("result").forGetter(ForgeFurnaceRecipe::getResult),
            Codec.INT.optionalFieldOf("cooking_time", DEFAULT_COOKING_TIME).forGetter(ForgeFurnaceRecipe::getCookingTime),
            Codec.INT.optionalFieldOf("copy_components_from_input", 0).forGetter(ForgeFurnaceRecipe::getCopyComponentsFromInput)
    ).apply(builder, ForgeFurnaceRecipe::new));

    public static final StreamCodec<RegistryFriendlyByteBuf, ForgeFurnaceRecipe> STREAM_CODEC = StreamCodec.composite(
            Ingredient.CONTENTS_STREAM_CODEC, ForgeFurnaceRecipe::getInput1,
            Ingredient.CONTENTS_STREAM_CODEC, ForgeFurnaceRecipe::getInput2,
            Ingredient.CONTENTS_STREAM_CODEC, ForgeFurnaceRecipe::getInput3,
            ItemStack.STREAM_CODEC, ForgeFurnaceRecipe::getResult,
            ByteBufCodecs.VAR_INT, ForgeFurnaceRecipe::getCookingTime,
            ByteBufCodecs.VAR_INT, ForgeFurnaceRecipe::getCopyComponentsFromInput,
            ForgeFurnaceRecipe::new
    );

    public static final ForgeFurnaceRecipeSerializer INSTANCE = new ForgeFurnaceRecipeSerializer();

    @Override
    public MapCodec<ForgeFurnaceRecipe> codec() {
        return CODEC;
    }

    @Override
    public StreamCodec<RegistryFriendlyByteBuf, ForgeFurnaceRecipe> streamCodec() {
        return STREAM_CODEC;
    }
}