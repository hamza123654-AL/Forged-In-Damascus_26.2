package net.hamzahimself.forgedindamascus.tags.blocks;

import net.hamzahimself.forgedindamascus.ForgedInDamascus;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;

public class ModBlocksTags {
    private static TagKey<Block> createBlockTag(String name) {
        return BlockTags.create(Identifier.fromNamespaceAndPath(ForgedInDamascus.MOD_ID,name));
    }

}
