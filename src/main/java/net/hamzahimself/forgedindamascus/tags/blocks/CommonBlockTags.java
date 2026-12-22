package net.hamzahimself.forgedindamascus.tags.blocks;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;

public class CommonBlockTags {
    //tags
    public static final TagKey<Block> STORAGE_BLOCKS_DAMASCUS_STEEL = createCBlockTag("storage_blocks/damascus_steel");
    public static final TagKey<Block> STORAGE_BLOCKS_PIG_IRON = createCBlockTag("storage_blocks/pig_iron");
    public static final TagKey<Block> STORAGE_BLOCKS_COKE_COAL = createCBlockTag("storage_blocks/coke_coal");
    public static final TagKey<Block> STORAGE_BLOCKS_CAST_IRON = createCBlockTag("storage_blocks/cast_iron");
    public static final TagKey<Block> STORAGE_BLOCKS = createCBlockTag("storage_blocks");
    public static final TagKey<Block> PLAYER_WORKSTATIONS = createCBlockTag("player_workstations");
    public static final TagKey<Block> PLAYER_WORKSTATIONS_COKE_KILN = createCBlockTag("player_workstations/coke_kiln");
    public static final TagKey<Block> PLAYER_WORKSTATIONS_FORGE_FURNACE = createCBlockTag("player_workstations/forge_furnace");
















    private static TagKey<Block> createCBlockTag(String name) {
        return TagKey.create(Registries.BLOCK, ResourceLocation.fromNamespaceAndPath("c",name));
    }
}
