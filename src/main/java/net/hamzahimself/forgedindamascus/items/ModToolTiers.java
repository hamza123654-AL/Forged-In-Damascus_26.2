package net.hamzahimself.forgedindamascus.items;

import java.util.ArrayList;
import java.util.List;

import net.hamzahimself.forgedindamascus.ForgedInDamascus;
import net.hamzahimself.forgedindamascus.tags.items.ModItemTags;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.common.SimpleTier;

public class ModToolTiers {
    public static final List<TagKey<Block>> TAGS = new ArrayList<>();

    public static final Tier DAMASCUS_STEEL = tier("damascus_steel", 4062, 14f, 6.0f);
    public static final Tier STAR_DAMASCUS_STEEL = tier("star_damascus_steel", 8124, 12f, 12.0f);
    public static final Tier FLAMING_DAMASCUS_STEEL = tier("flaming_damascus_steel", 8124, 12f, 10.0f);
    public static final Tier EXPLOSIVE_DAMASCUS_STEEL = tier("explosive_damascus_steel", 8124, 12f, 10.0f);
    public static final Tier AQUATIC_DAMASCUS_STEEL = tier("aquatic_damascus_steel", 8124, 12f, 10.0f);
    public static final Tier EARTH_DAMASCUS_STEEL = tier("earth_damascus_steel", 12186, 16f, 6.0f);

    // makes sure the correct tier's name is showing
    private static Tier tier(String name, int uses, float speed, float damage) {
        TagKey<Block> tag = BlockTags.create(
                ResourceLocation.fromNamespaceAndPath(ForgedInDamascus.MOD_ID, name));
        TAGS.add(tag);
        return new SimpleTier(tag, uses, speed, damage, 26,
                () -> Ingredient.of(ModItemTags.DAMASCUS_STEEL_REPAIRABLE));
    }
}
