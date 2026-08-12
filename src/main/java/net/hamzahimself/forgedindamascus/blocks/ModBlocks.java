package net.hamzahimself.forgedindamascus.blocks;

import net.hamzahimself.forgedindamascus.ForgedInDamascus;
import net.hamzahimself.forgedindamascus.items.Moditems;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipDisplay;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Consumer;
import java.util.function.Function;

public class ModBlocks {
    public static final DeferredRegister.Blocks BLOCKS =
            DeferredRegister.createBlocks(ForgedInDamascus.MOD_ID);

    //damascus steel
    public static final DeferredBlock<Block> DAMASCUS_STEEL_BLOCK = registerblock("block_of_damascus_steel",
            properties -> new Block(properties.strength(4f)
                    .requiresCorrectToolForDrops()
                    .mapColor(MapColor.COLOR_GRAY)
                    .instrument(NoteBlockInstrument.BASS)
                    .sound(SoundType.NETHERITE_BLOCK)));

    public static final DeferredBlock<Block> DAMASCUS_STEEL_BUTTON = registerblock("damascus_steel_button",
            properties -> new ButtonBlock(BlockSetType.IRON,200,properties.strength(4f)
                    .requiresCorrectToolForDrops()
                    .pushReaction(PushReaction.DESTROY)
                    .noCollision()
                    .sound(SoundType.METAL)),Component.translatable("tooltip.forgedindamascus.damascus.steel.button"));

    public static final DeferredBlock<Block> DAMASCUS_STEEL_PRESSURE_PLATE = registerblock("damascus_steel_pressure_plate",
            properties -> new PressurePlateBlock(BlockSetType.IRON,properties
                    .forceSolidOn()
                    .mapColor(MapColor.COLOR_GRAY)
                    .instrument(NoteBlockInstrument.BASS)
                    .noCollision()
                    .pushReaction(PushReaction.DESTROY)
                    .strength(4f)
                    .requiresCorrectToolForDrops().sound(SoundType.METAL)));

    public static final DeferredBlock<Block> DAMASCUS_STEEL_TRAPDOOR = registerblock("damascus_steel_trapdoor",
            properties -> new TrapDoorBlock(BlockSetType.IRON,properties
                    .mapColor(MapColor.COLOR_GRAY)
                    .instrument(NoteBlockInstrument.BASS)
                    .noOcclusion()
                    .explosionResistance(1200.0f)
                    .pushReaction(PushReaction.DESTROY)
                    .strength(4f)
                    .requiresCorrectToolForDrops().sound(SoundType.METAL)));

    public static final DeferredBlock<Block> DAMASCUS_STEEL_DOOR = registerblock("damascus_steel_door",
            properties -> new DoorBlock(BlockSetType.IRON,properties
                    .mapColor(MapColor.COLOR_GRAY)
                    .instrument(NoteBlockInstrument.BASS)
                    .noOcclusion()
                    .explosionResistance(1200.0f)
                    .pushReaction(PushReaction.DESTROY)
                    .strength(4f)
                    .requiresCorrectToolForDrops().sound(SoundType.METAL)));

    //coke coal
    public static final DeferredBlock<Block> COKE_COAL_BLOCK = registerblock("block_of_coke_coal",
            properties -> new Block(properties.strength(4f)
                    .requiresCorrectToolForDrops()
                    .mapColor(MapColor.TERRACOTTA_CYAN)
                    .instrument(NoteBlockInstrument.PIGLIN)
                    .sound(SoundType.STONE)),Component.translatable("tooltip.forgedindamascus.coke.coal.block"));

    public static final DeferredBlock<Block> COKE_BRICKS = registerblock("coke_bricks",
            properties -> new Block(properties.strength(3f)
                    .requiresCorrectToolForDrops()
                    .mapColor(MapColor.TERRACOTTA_ORANGE)
                    .instrument(NoteBlockInstrument.PIGLIN)
                    .sound(SoundType.MUD_BRICKS)));

    public static final DeferredBlock<Block> COKE_BRICKS_STAIRS = registerblock("coke_bricks_stairs",
            properties -> new StairBlock(ModBlocks.COKE_BRICKS.get().defaultBlockState(),properties.strength(3f)
                    .requiresCorrectToolForDrops()
                    .mapColor(MapColor.TERRACOTTA_ORANGE)
                    .instrument(NoteBlockInstrument.PIGLIN)
                    .sound(SoundType.MUD_BRICKS)));

    public static final DeferredBlock<Block> COKE_BRICKS_SLAB = registerblock("coke_bricks_slab",
            properties -> new SlabBlock(properties.strength(3f)
                    .requiresCorrectToolForDrops()
                    .mapColor(MapColor.TERRACOTTA_ORANGE)
                    .instrument(NoteBlockInstrument.PIGLIN)
                    .sound(SoundType.MUD_BRICKS)));


    public static final DeferredBlock<Block> COKE_BRICKS_WALL = registerblock("coke_bricks_wall",
            properties -> new WallBlock(properties.strength(4f)
                    .requiresCorrectToolForDrops()
                    .mapColor(MapColor.TERRACOTTA_ORANGE)
                    .instrument(NoteBlockInstrument.PIGLIN)
                    .sound(SoundType.MUD_BRICKS)));


    //pig iron
    public static final DeferredBlock<Block> PIG_IRON_BLOCK = registerblock("block_of_pig_iron",
            properties -> new Block(properties.strength(4f)
                    .requiresCorrectToolForDrops()
                    .mapColor(MapColor.TERRACOTTA_PINK)
                    .instrument(NoteBlockInstrument.BASS)
                    .sound(SoundType.METAL)));

    public static final DeferredBlock<Block> PIG_IRON_BUTTON = registerblock("pig_iron_button",
            properties -> new ButtonBlock(BlockSetType.IRON,100,properties.strength(4f)
                    .forceSolidOn()
                    .requiresCorrectToolForDrops()
                    .pushReaction(PushReaction.DESTROY)
                    .noCollision()
                    .sound(SoundType.METAL)),Component.translatable("tooltip.forgedindamascus.pigiron_button.block"));

    public static final DeferredBlock<Block> PIG_IRON_PRESSURE_PLATE = registerblock("pig_iron_pressure_plate",
            properties -> new PressurePlateBlock(BlockSetType.IRON,properties
                    .forceSolidOn()
                    .mapColor(MapColor.COLOR_PINK)
                    .instrument(NoteBlockInstrument.BASS)
                    .noCollision()
                    .pushReaction(PushReaction.DESTROY)
                    .strength(4f)
                    .requiresCorrectToolForDrops().sound(SoundType.METAL)));

    public static final DeferredBlock<Block> PIG_IRON_TRAPDOOR = registerblock("pig_iron_trapdoor",
            properties -> new TrapDoorBlock(BlockSetType.COPPER,properties
                    .mapColor(MapColor.COLOR_PINK)
                    .instrument(NoteBlockInstrument.BASS)
                    .noOcclusion()
                    .pushReaction(PushReaction.DESTROY)
                    .strength(4f)
                    .requiresCorrectToolForDrops().sound(SoundType.METAL)));

    public static final DeferredBlock<Block> PIG_IRON_DOOR = registerblock("pig_iron_door",
            properties -> new DoorBlock(BlockSetType.COPPER,properties
                    .mapColor(MapColor.COLOR_PINK)
                    .instrument(NoteBlockInstrument.BASS)
                    .noOcclusion()
                    .pushReaction(PushReaction.DESTROY)
                    .strength(4f)
                    .requiresCorrectToolForDrops().sound(SoundType.METAL)));

    //cast iron
    public static final DeferredBlock<Block> CAST_IRON_BLOCK = registerblock("block_of_cast_iron",
            properties -> new Block(properties.strength(4f)
                    .requiresCorrectToolForDrops()
                    .mapColor(MapColor.COLOR_CYAN)
                    .instrument(NoteBlockInstrument.BASS)
                    .sound(SoundType.METAL)));

 public static final DeferredBlock<Block> CAST_IRON_BUTTON = registerblock("cast_iron_button",
            properties -> new ButtonBlock(BlockSetType.IRON,60,properties.strength(4f)
                    .requiresCorrectToolForDrops()
                    .pushReaction(PushReaction.DESTROY)
                    .noCollision()
                    .sound(SoundType.METAL)),Component.translatable("tooltip.forgedindamascus.cast.iron.button"));

  public static final DeferredBlock<Block> CAST_IRON_PRESSURE_PLATE = registerblock("cast_iron_pressure_plate",
            properties -> new PressurePlateBlock(BlockSetType.IRON,properties
                    .forceSolidOn()
                    .mapColor(MapColor.COLOR_CYAN)
                    .instrument(NoteBlockInstrument.BASS)
                    .noCollision()
                    .pushReaction(PushReaction.DESTROY)
                    .strength(4f)
                    .requiresCorrectToolForDrops().sound(SoundType.METAL)));


  public static final DeferredBlock<Block> CAST_IRON_TRAPDOOR = registerblock("cast_iron_trapdoor",
            properties -> new TrapDoorBlock(BlockSetType.COPPER,properties
                    .mapColor(MapColor.COLOR_CYAN)
                    .instrument(NoteBlockInstrument.BASS)
                    .noOcclusion()
                    .pushReaction(PushReaction.DESTROY)
                    .strength(4f)
                    .requiresCorrectToolForDrops().sound(SoundType.METAL)));

    public static final DeferredBlock<Block> CAST_IRON_DOOR = registerblock("cast_iron_door",
            properties -> new DoorBlock(BlockSetType.COPPER,properties
                    .mapColor(MapColor.COLOR_CYAN)
                    .instrument(NoteBlockInstrument.BASS)
                    .noOcclusion()
                    .pushReaction(PushReaction.DESTROY)
                    .strength(4f)
                    .requiresCorrectToolForDrops().sound(SoundType.METAL)));

    //forge furnace
    public static final DeferredBlock<Block> FORGE_FURNACE = registerblock("forge_furnace",
            properties -> new ForgeFurnace(properties.strength(5f)
                    .requiresCorrectToolForDrops()
                    .mapColor(MapColor.COLOR_RED)
                    .instrument(NoteBlockInstrument.BASS)
                    .sound(SoundType.NETHER_BRICKS)
                    .lightLevel(state -> state.getValue(ForgeFurnace.ACTIVE) ? 13 : 0)),Component.translatable("tooltip.forgedindamascus.forge_furnace"));

    //piggy bank
    public static final DeferredBlock<Block> PIGGY_BANK = registerblock("piggy_bank",
            properties -> new PiggyBank(properties.strength(2f)
                    .mapColor(MapColor.TERRACOTTA_PINK)
                    .instrument(NoteBlockInstrument.COW_BELL)
                    .sound(SoundType.METAL)),Component.translatable("tooltip.forgedindamascus.piggy_bank"));

    //lantern
    public static final DeferredBlock<Block> ENGRAVED_LANTERN = registerblock("engraved_lantern",
            properties -> new EngravedLantern(properties.strength(3f)
                    .requiresCorrectToolForDrops()
                    .mapColor(MapColor.COLOR_GRAY)
                    .instrument(NoteBlockInstrument.COW_BELL)
                    .lightLevel(state -> 15)
                    .sound(SoundType.METAL)));
    //kiln
    public static final DeferredBlock<Block> COKE_KILN = registerblock("coke_kiln",
            properties -> new CokeKiln(properties.strength(4f)
                    .requiresCorrectToolForDrops()
                    .mapColor(MapColor.COLOR_BROWN)
                    .instrument(NoteBlockInstrument.FLUTE)
                    .sound(SoundType.MUD_BRICKS)
                    .lightLevel(state -> state.getValue(CokeKiln.ACTIVE) ? 13 : 0))
    ,Component.translatable("tooltip.forgedindamascus.coke_kiln"));








  
    private static <T extends Block> DeferredBlock<T> registerblock(String name, Function<BlockBehaviour.Properties,T> function) {
        DeferredBlock<T> toReturn = BLOCKS.registerBlock(name, function);
        registerBlockItem(name, toReturn);
        return toReturn;
    }

    public static <T extends Block> void registerBlockItem(String name, DeferredBlock<T> block){
        Moditems.ITEMS.registerItem(name, properties -> new BlockItem(block.get(),properties.useBlockDescriptionPrefix()));
    }


    private static <T extends Block> DeferredBlock<T> registerblock(String name, Function<BlockBehaviour.Properties,T> function, Component... components) {
        DeferredBlock<T> toReturn = BLOCKS.registerBlock(name, function);
        registerBlockItem(name, toReturn, components);
        return toReturn;
    }

    public static <T extends Block> void registerBlockItem(String name, DeferredBlock<T> block, Component... components){
        Moditems.ITEMS.registerItem(name, properties -> new BlockItem(block.get(),properties.useBlockDescriptionPrefix()){
            @Override
            public void appendHoverText(ItemStack itemStack, TooltipContext context, TooltipDisplay display, Consumer<Component> builder, TooltipFlag tooltipFlag) {
                for(var component : components){
                    builder.accept(component);
                }
                super.appendHoverText(itemStack, context, display, builder, tooltipFlag);
            }
        });
    }


    public static void register(IEventBus eventBus) {
        BLOCKS.register(eventBus);
    }


    public static ResourceKey<Block> getRK(Block block) {
        return BuiltInRegistries.BLOCK.getResourceKey(block).get();
    }
}


