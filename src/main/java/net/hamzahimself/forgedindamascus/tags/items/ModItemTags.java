package net.hamzahimself.forgedindamascus.tags.items;

import net.hamzahimself.forgedindamascus.ForgedInDamascus;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;

public class ModItemTags {
    private static TagKey<Item> createItemTag(String name) {
        return ItemTags.create(Identifier.fromNamespaceAndPath(ForgedInDamascus.MOD_ID,name));
    }
}
