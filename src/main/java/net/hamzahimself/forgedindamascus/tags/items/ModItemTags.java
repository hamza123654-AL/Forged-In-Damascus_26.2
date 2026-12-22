package net.hamzahimself.forgedindamascus.tags.items;

import net.hamzahimself.forgedindamascus.ForgedInDamascus;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;

public class ModItemTags {
    private static TagKey<Item> createItemTag(String name) {
        return ItemTags.create(ResourceLocation.fromNamespaceAndPath(ForgedInDamascus.MOD_ID,name));
    }

    public static TagKey<Item> DAMASCUS_STEEL_REPAIRABLE = createItemTag("damascus_steel_repairable");
    public static TagKey<Item> DAMASCUS_TOOL_MATERIAL = createItemTag("damascus_tool_material");


}
