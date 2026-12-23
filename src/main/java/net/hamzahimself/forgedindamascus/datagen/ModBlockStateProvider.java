package net.hamzahimself.forgedindamascus.datagen;

import net.hamzahimself.forgedindamascus.ForgedInDamascus;
import net.hamzahimself.forgedindamascus.blocks.ModBlocks;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.*;
import net.neoforged.neoforge.client.model.generators.BlockStateProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.registries.DeferredBlock;

// machines, piggy bank and lantern are handmade
public class ModBlockStateProvider extends BlockStateProvider {

    public ModBlockStateProvider(PackOutput output, ExistingFileHelper helper) {
        super(output, ForgedInDamascus.MOD_ID, helper);
    }

    @Override
    protected void registerStatesAndModels() {
        simpleBlockWithItem(ModBlocks.COKE_COAL_BLOCK.get(), cubeAll(ModBlocks.COKE_COAL_BLOCK.get()));

        metalSet(ModBlocks.DAMASCUS_STEEL_BLOCK, ModBlocks.DAMASCUS_STEEL_BUTTON, ModBlocks.DAMASCUS_STEEL_PRESSURE_PLATE,
                ModBlocks.DAMASCUS_STEEL_DOOR, ModBlocks.DAMASCUS_STEEL_TRAPDOOR);
        metalSet(ModBlocks.PIG_IRON_BLOCK, ModBlocks.PIG_IRON_BUTTON, ModBlocks.PIG_IRON_PRESSURE_PLATE,
                ModBlocks.PIG_IRON_DOOR, ModBlocks.PIG_IRON_TRAPDOOR);
        metalSet(ModBlocks.CAST_IRON_BLOCK, ModBlocks.CAST_IRON_BUTTON, ModBlocks.CAST_IRON_PRESSURE_PLATE,
                ModBlocks.CAST_IRON_DOOR, ModBlocks.CAST_IRON_TRAPDOOR);

        ResourceLocation bricks = blockTexture(ModBlocks.COKE_BRICKS.get());
        simpleBlockWithItem(ModBlocks.COKE_BRICKS.get(), cubeAll(ModBlocks.COKE_BRICKS.get()));

        slabBlock((SlabBlock) ModBlocks.COKE_BRICKS_SLAB.get(), bricks, bricks);
        parentItem(ModBlocks.COKE_BRICKS_SLAB, "");
        stairsBlock((StairBlock) ModBlocks.COKE_BRICKS_STAIRS.get(), bricks);
        parentItem(ModBlocks.COKE_BRICKS_STAIRS, "");
        wallBlock((WallBlock) ModBlocks.COKE_BRICKS_WALL.get(), bricks);
        itemModels().wallInventory(name(ModBlocks.COKE_BRICKS_WALL), bricks);
    }

    private void metalSet(DeferredBlock<? extends Block> block, DeferredBlock<? extends Block> button,
                          DeferredBlock<? extends Block> plate, DeferredBlock<? extends Block> door,
                          DeferredBlock<? extends Block> trapdoor) {
        ResourceLocation texture = blockTexture(block.get());
        simpleBlockWithItem(block.get(), cubeAll(block.get()));

        buttonBlock((ButtonBlock) button.get(), texture);
        itemModels().buttonInventory(name(button), texture);

        pressurePlateBlock((PressurePlateBlock) plate.get(), texture);
        parentItem(plate, "");

        doorBlockWithRenderType((DoorBlock) door.get(), modLoc("block/" + name(door) + "_bottom"),
                modLoc("block/" + name(door) + "_top"), "cutout");
        itemModels().basicItem(door.get().asItem());

        trapdoorBlockWithRenderType((TrapDoorBlock) trapdoor.get(), modLoc("block/" + name(trapdoor)), true, "cutout");
        parentItem(trapdoor, "_bottom");
    }

    private void parentItem(DeferredBlock<? extends Block> block, String suffix) {
        itemModels().withExistingParent(name(block), modLoc("block/" + name(block) + suffix));
    }

    private String name(DeferredBlock<? extends Block> block) {
        return block.getId().getPath();
    }
}
