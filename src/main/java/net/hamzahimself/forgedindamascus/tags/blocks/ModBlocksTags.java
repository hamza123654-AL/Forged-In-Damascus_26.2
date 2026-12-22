package net.hamzahimself.forgedindamascus.tags.blocks;

import net.hamzahimself.forgedindamascus.ForgedInDamascus;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;

public class ModBlocksTags {
    private static TagKey<Block> createBlockTag(String name) {
        return BlockTags.create(ResourceLocation.fromNamespaceAndPath(ForgedInDamascus.MOD_ID,name));
    }

    public static final TagKey<Block> NEEDS_DAMASCUS_STEEL_TOOL = createBlockTag("needs_damascus_steel_tool");
    public static final TagKey<Block> INCORRECT_DAMASCUS_STEEL_TOOL = createBlockTag("incorrect_damascus_steel_tool");
    public static final TagKey<Block> WORKSTATION_HEAT_SOURCE = createBlockTag("coke_kiln_heat_source");


}
