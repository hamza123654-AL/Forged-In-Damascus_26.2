package net.hamzahimself.forgedindamascus.items;

import net.hamzahimself.forgedindamascus.tags.blocks.ModBlocksTags;
import net.hamzahimself.forgedindamascus.tags.items.ModItemTags;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.crafting.Ingredient;
import net.neoforged.neoforge.common.SimpleTier;

public class ModToolTiers {
    public static final Tier DAMASCUS_STEEL = tier(4062, 14f, 6.0f);
    public static final Tier STAR_DAMASCUS_STEEL = tier(8124, 12f, 12.0f);
    public static final Tier FLAMING_DAMASCUS_STEEL = tier(8124, 12f, 10.0f);
    public static final Tier EXPLOSIVE_DAMASCUS_STEEL = tier(8124, 12f, 10.0f);
    public static final Tier AQUATIC_DAMASCUS_STEEL = tier(8124, 12f, 10.0f);
    public static final Tier EARTH_DAMASCUS_STEEL = tier(12186, 16f, 6.0f);

    private static Tier tier(int uses, float speed, float damage) {
        return new SimpleTier(ModBlocksTags.INCORRECT_DAMASCUS_STEEL_TOOL, uses, speed, damage, 26,
                () -> Ingredient.of(ModItemTags.DAMASCUS_STEEL_REPAIRABLE));
    }
}
