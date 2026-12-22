package net.hamzahimself.forgedindamascus.tags.items;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;

public class CommonItemTags {
    //tags
    public static final TagKey<Item> INGOT_DAMASCUS_STEEL = createCItemTag("ingots/damascus_steel");
    public static final TagKey<Item> INGOT_PIG_IRON = createCItemTag("ingots/pig_iron");
    public static final TagKey<Item> INGOT_CAST_IRON = createCItemTag("ingots/cast_iron");
    public static final TagKey<Item> INGOTS = createCItemTag("ingots");
    public static final TagKey<Item> NUGGETS = createCItemTag("nuggets");
    public static final TagKey<Item> NUGGETS_CAST_IRON = createCItemTag("nuggets/cast_iron");
    public static final TagKey<Item> NUGGETS_PIG_IRON = createCItemTag("nuggets/pig_iron");
    public static final TagKey<Item> NUGGETS_DAMASCUS_STEEL = createCItemTag("nuggets/damascus_steel");
    public static final TagKey<Item> MELEE_WEAPONS = createCItemTag("tools/melee_weapon");
    public static final TagKey<Item> MINING_TOOLS = createCItemTag("tools/mining_tool");
    public static final TagKey<Item> TOOLS = createCItemTag("tools");
    public static final TagKey<Item> ARMORS = createCItemTag("armors");
    public static final TagKey<Item> SHIELDS = createCItemTag("shields");
    public static final TagKey<Item> COALS = createCItemTag("coals");
















    private static TagKey<Item> createCItemTag(String name) {
        return TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("c",name));
    }
}
