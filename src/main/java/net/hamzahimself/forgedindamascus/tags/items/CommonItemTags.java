package net.hamzahimself.forgedindamascus.tags.items;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;

public class CommonItemTags {
    //tags
    public static final TagKey<Item> INGOT_DAMASCUS_STEEL = createCItemTag("ingots/damascus_steel");
    public static final TagKey<Item> INGOT_PIG_IRON = createCItemTag("ingots/pig_iron");
    public static final TagKey<Item> INGOT_CAST_IRON = createCItemTag("ingots/cast_iron");
    public static final TagKey<Item> INGOTS = createCItemTag("ingots");















    private static TagKey<Item> createCItemTag(String name) {
        return TagKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath("c",name));
    }
}
