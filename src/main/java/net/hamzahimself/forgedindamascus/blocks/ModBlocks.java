package net.hamzahimself.forgedindamascus.blocks;

import java.util.List;
import java.util.function.Supplier;
import net.hamzahimself.forgedindamascus.ForgedInDamascus;
import net.hamzahimself.forgedindamascus.items.Moditems;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModBlocks {
    public static final DeferredRegister.Blocks BLOCKS =
            DeferredRegister.createBlocks(ForgedInDamascus.MOD_ID);

    //damascus steel
    public static final DeferredBlock<Block> DAMASCUS_STEEL_BLOCK = registerblock("block_of_damascus_steel",
            () -> new Block(BlockBehaviour.Properties.of().strength(4f)
                    .requiresCorrectToolForDrops()
                    .mapColor(MapColor.COLOR_GRAY)
                    .instrument(NoteBlockInstrument.BASS)
                    .sound(SoundType.NETHERITE_BLOCK)));

    public static final DeferredBlock<Block> DAMASCUS_STEEL_BUTTON = registerblock("damascus_steel_button",
            () -> new ButtonBlock(BlockSetType.IRON,200,BlockBehaviour.Properties.of().strength(4f)
                    .requiresCorrectToolForDrops()
                    .pushReaction(PushReaction.DESTROY)
                    .noCollission()
                    .sound(SoundType.METAL)),Component.translatable("tooltip.forgedindamascus.damascus.steel.button"));

    public static final DeferredBlock<Block> DAMASCUS_STEEL_PRESSURE_PLATE = registerblock("damascus_steel_pressure_plate",
            () -> new PressurePlateBlock(BlockSetType.IRON,BlockBehaviour.Properties.of()
                    .forceSolidOn()
                    .mapColor(MapColor.COLOR_GRAY)
                    .instrument(NoteBlockInstrument.BASS)
                    .noCollission()
                    .pushReaction(PushReaction.DESTROY)
                    .strength(4f)
                    .requiresCorrectToolForDrops().sound(SoundType.METAL)));

    public static final DeferredBlock<Block> DAMASCUS_STEEL_TRAPDOOR = registerblock("damascus_steel_trapdoor",
            () -> new TrapDoorBlock(BlockSetType.IRON,BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_GRAY)
                    .instrument(NoteBlockInstrument.BASS)
                    .noOcclusion()
                    .explosionResistance(1200.0f)
                    .pushReaction(PushReaction.DESTROY)
                    .strength(4f)
                    .requiresCorrectToolForDrops().sound(SoundType.METAL)));

    public static final DeferredBlock<Block> DAMASCUS_STEEL_DOOR = registerblock("damascus_steel_door",
            () -> new DoorBlock(BlockSetType.IRON,BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_GRAY)
                    .instrument(NoteBlockInstrument.BASS)
                    .noOcclusion()
                    .explosionResistance(1200.0f)
                    .pushReaction(PushReaction.DESTROY)
                    .strength(4f)
                    .requiresCorrectToolForDrops().sound(SoundType.METAL)));

    //coke coal
    public static final DeferredBlock<Block> COKE_COAL_BLOCK = registerblock("block_of_coke_coal",
            () -> new Block(BlockBehaviour.Properties.of().strength(4f)
                    .requiresCorrectToolForDrops()
                    .mapColor(MapColor.TERRACOTTA_CYAN)
                    .instrument(NoteBlockInstrument.PIGLIN)
                    .sound(SoundType.STONE)),Component.translatable("tooltip.forgedindamascus.coke.coal.block"));

    public static final DeferredBlock<Block> COKE_BRICKS = registerblock("coke_bricks",
            () -> new Block(BlockBehaviour.Properties.of().strength(3f)
                    .requiresCorrectToolForDrops()
                    .mapColor(MapColor.TERRACOTTA_ORANGE)
                    .instrument(NoteBlockInstrument.PIGLIN)
                    .sound(SoundType.MUD_BRICKS)));

    public static final DeferredBlock<Block> COKE_BRICKS_STAIRS = registerblock("coke_bricks_stairs",
            () -> new StairBlock(ModBlocks.COKE_BRICKS.get().defaultBlockState(),BlockBehaviour.Properties.of().strength(3f)
                    .requiresCorrectToolForDrops()
                    .mapColor(MapColor.TERRACOTTA_ORANGE)
                    .instrument(NoteBlockInstrument.PIGLIN)
                    .sound(SoundType.MUD_BRICKS)));

    public static final DeferredBlock<Block> COKE_BRICKS_SLAB = registerblock("coke_bricks_slab",
            () -> new SlabBlock(BlockBehaviour.Properties.of().strength(3f)
                    .requiresCorrectToolForDrops()
                    .mapColor(MapColor.TERRACOTTA_ORANGE)
                    .instrument(NoteBlockInstrument.PIGLIN)
                    .sound(SoundType.MUD_BRICKS)));

    public static final DeferredBlock<Block> COKE_BRICKS_WALL = registerblock("coke_bricks_wall",
            () -> new WallBlock(BlockBehaviour.Properties.of().strength(4f)
                    .requiresCorrectToolForDrops()
                    .mapColor(MapColor.TERRACOTTA_ORANGE)
                    .instrument(NoteBlockInstrument.PIGLIN)
                    .sound(SoundType.MUD_BRICKS)));

    //pig iron
    public static final DeferredBlock<Block> PIG_IRON_BLOCK = registerblock("block_of_pig_iron",
            () -> new Block(BlockBehaviour.Properties.of().strength(4f)
                    .requiresCorrectToolForDrops()
                    .mapColor(MapColor.TERRACOTTA_PINK)
                    .instrument(NoteBlockInstrument.BASS)
                    .sound(SoundType.METAL)));

    public static final DeferredBlock<Block> PIG_IRON_BUTTON = registerblock("pig_iron_button",
            () -> new ButtonBlock(BlockSetType.IRON,100,BlockBehaviour.Properties.of().strength(4f)
                    .forceSolidOn()
                    .requiresCorrectToolForDrops()
                    .pushReaction(PushReaction.DESTROY)
                    .noCollission()
                    .sound(SoundType.METAL)),Component.translatable("tooltip.forgedindamascus.pigiron_button.block"));

    public static final DeferredBlock<Block> PIG_IRON_PRESSURE_PLATE = registerblock("pig_iron_pressure_plate",
            () -> new PressurePlateBlock(BlockSetType.IRON,BlockBehaviour.Properties.of()
                    .forceSolidOn()
                    .mapColor(MapColor.COLOR_PINK)
                    .instrument(NoteBlockInstrument.BASS)
                    .noCollission()
                    .pushReaction(PushReaction.DESTROY)
                    .strength(4f)
                    .requiresCorrectToolForDrops().sound(SoundType.METAL)));

    public static final DeferredBlock<Block> PIG_IRON_TRAPDOOR = registerblock("pig_iron_trapdoor",
            () -> new TrapDoorBlock(BlockSetType.COPPER,BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_PINK)
                    .instrument(NoteBlockInstrument.BASS)
                    .noOcclusion()
                    .pushReaction(PushReaction.DESTROY)
                    .strength(4f)
                    .requiresCorrectToolForDrops().sound(SoundType.METAL)));

    public static final DeferredBlock<Block> PIG_IRON_DOOR = registerblock("pig_iron_door",
            () -> new DoorBlock(BlockSetType.COPPER,BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_PINK)
                    .instrument(NoteBlockInstrument.BASS)
                    .noOcclusion()
                    .pushReaction(PushReaction.DESTROY)
                    .strength(4f)
                    .requiresCorrectToolForDrops().sound(SoundType.METAL)));

    //cast iron
    public static final DeferredBlock<Block> CAST_IRON_BLOCK = registerblock("block_of_cast_iron",
            () -> new Block(BlockBehaviour.Properties.of().strength(4f)
                    .requiresCorrectToolForDrops()
                    .mapColor(MapColor.COLOR_CYAN)
                    .instrument(NoteBlockInstrument.BASS)
                    .sound(SoundType.METAL)));

 public static final DeferredBlock<Block> CAST_IRON_BUTTON = registerblock("cast_iron_button",
            () -> new ButtonBlock(BlockSetType.IRON,60,BlockBehaviour.Properties.of().strength(4f)
                    .requiresCorrectToolForDrops()
                    .pushReaction(PushReaction.DESTROY)
                    .noCollission()
                    .sound(SoundType.METAL)),Component.translatable("tooltip.forgedindamascus.cast.iron.button"));

  public static final DeferredBlock<Block> CAST_IRON_PRESSURE_PLATE = registerblock("cast_iron_pressure_plate",
            () -> new PressurePlateBlock(BlockSetType.IRON,BlockBehaviour.Properties.of()
                    .forceSolidOn()
                    .mapColor(MapColor.COLOR_CYAN)
                    .instrument(NoteBlockInstrument.BASS)
                    .noCollission()
                    .pushReaction(PushReaction.DESTROY)
                    .strength(4f)
                    .requiresCorrectToolForDrops().sound(SoundType.METAL)));

  public static final DeferredBlock<Block> CAST_IRON_TRAPDOOR = registerblock("cast_iron_trapdoor",
            () -> new TrapDoorBlock(BlockSetType.COPPER,BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_CYAN)
                    .instrument(NoteBlockInstrument.BASS)
                    .noOcclusion()
                    .pushReaction(PushReaction.DESTROY)
                    .strength(4f)
                    .requiresCorrectToolForDrops().sound(SoundType.METAL)));

    public static final DeferredBlock<Block> CAST_IRON_DOOR = registerblock("cast_iron_door",
            () -> new DoorBlock(BlockSetType.COPPER,BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_CYAN)
                    .instrument(NoteBlockInstrument.BASS)
                    .noOcclusion()
                    .pushReaction(PushReaction.DESTROY)
                    .strength(4f)
                    .requiresCorrectToolForDrops().sound(SoundType.METAL)));

    //lantern
    public static final DeferredBlock<Block> ENGRAVED_LANTERN = registerblock("engraved_lantern",
            () -> new EngravedLantern(BlockBehaviour.Properties.of().strength(3f)
                    .requiresCorrectToolForDrops()
                    .mapColor(MapColor.COLOR_GRAY)
                    .instrument(NoteBlockInstrument.COW_BELL)
                    .lightLevel(state -> 15)
                    .sound(SoundType.METAL)));
    // machines
    public static final DeferredBlock<Block> FORGE_FURNACE = registerblock("forge_furnace",
            () -> new ForgeFurnace(BlockBehaviour.Properties.of().strength(5f)
                    .requiresCorrectToolForDrops()
                    .mapColor(MapColor.COLOR_RED)
                    .instrument(NoteBlockInstrument.BASS)
                    .sound(SoundType.NETHER_BRICKS)
                    .lightLevel(state -> state.getValue(ForgeFurnace.ACTIVE) ? 13 : 0)),Component.translatable("tooltip.forgedindamascus.forge_furnace"));
    public static final DeferredBlock<Block> PIGGY_BANK = registerblock("piggy_bank",
            () -> new PiggyBank(BlockBehaviour.Properties.of().strength(2f)
                    .mapColor(MapColor.TERRACOTTA_PINK)
                    .instrument(NoteBlockInstrument.COW_BELL)
                    .sound(SoundType.METAL)),Component.translatable("tooltip.forgedindamascus.piggy_bank"));

    public static final DeferredBlock<Block> COKE_KILN = registerblock("coke_kiln",
            () -> new CokeKiln(BlockBehaviour.Properties.of().strength(4f)
                    .requiresCorrectToolForDrops()
                    .mapColor(MapColor.COLOR_BROWN)
                    .instrument(NoteBlockInstrument.FLUTE)
                    .sound(SoundType.MUD_BRICKS)
                    .lightLevel(state -> state.getValue(CokeKiln.ACTIVE) ? 13 : 0))
    ,Component.translatable("tooltip.forgedindamascus.coke_kiln"));

    private static <T extends Block> DeferredBlock<T> registerblock(String name, Supplier<T> supplier) {
        DeferredBlock<T> block = BLOCKS.register(name, supplier);
        Moditems.ITEMS.registerSimpleBlockItem(name, block);
        return block;
    }

    private static <T extends Block> DeferredBlock<T> registerblock(String name, Supplier<T> supplier, Component tooltip) {
        DeferredBlock<T> block = BLOCKS.register(name, supplier);
        Moditems.ITEMS.register(name, () -> new BlockItem(block.get(), new Item.Properties()) {
            @Override
            public void appendHoverText(ItemStack stack, Item.TooltipContext context, List<Component> lines, TooltipFlag flag) {
                lines.add(tooltip);
                super.appendHoverText(stack, context, lines, flag);
            }
        });
        return block;
    }

    public static void register(IEventBus eventBus) {
        BLOCKS.register(eventBus);
    }
}
