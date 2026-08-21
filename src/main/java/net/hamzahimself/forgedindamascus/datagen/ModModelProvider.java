package net.hamzahimself.forgedindamascus.datagen;

import net.hamzahimself.forgedindamascus.ForgedInDamascus;
import net.hamzahimself.forgedindamascus.blocks.ModBlocks;
import net.hamzahimself.forgedindamascus.items.ModArmorMaterials;
import net.hamzahimself.forgedindamascus.data.ModDataComponents;
import net.hamzahimself.forgedindamascus.items.Moditems;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.ModelProvider;
import net.minecraft.client.data.models.model.ItemModelUtils;
import net.minecraft.client.data.models.model.ModelTemplates;
import net.minecraft.client.renderer.item.ClientItem;
import net.minecraft.client.renderer.item.ConditionalItemModel;
import net.minecraft.client.renderer.item.ItemModel;
import net.minecraft.client.renderer.item.properties.conditional.HasComponent;
import net.minecraft.core.Holder;
import net.minecraft.data.PackOutput;
import net.minecraft.world.level.block.Block;

import java.util.Optional;
import java.util.Set;
import java.util.stream.Stream;

public class ModModelProvider extends ModelProvider {

    private static final Set<Block> HAND_MODELED_BLOCKS = Set.of(
            ModBlocks.FORGE_FURNACE.get(),
            ModBlocks.PIGGY_BANK.get(),
            ModBlocks.COKE_KILN.get(),
            ModBlocks.ENGRAVED_LANTERN.get()
    );

    public ModModelProvider(PackOutput output) {
        super(output, ForgedInDamascus.MOD_ID);
    }

    @Override
    protected Stream<? extends Holder<Block>> getKnownBlocks() {
        return super.getKnownBlocks().filter(h -> !HAND_MODELED_BLOCKS.contains(h.value()));
    }

    @Override
    protected void registerModels(BlockModelGenerators blockModels, ItemModelGenerators itemModels) {
        itemModels.generateFlatItem(Moditems.PIGIRONINGOT.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(Moditems.CASTIRONINGOT.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(Moditems.COKECOAL.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(Moditems.PIGIRONNUGGET.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(Moditems.CASTIRONNUGGET.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(Moditems.FLAMING_CUBE.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(Moditems.MOLOTOV_COCKTAIL.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(Moditems.DYNAMITE.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(Moditems.HIGH_EXPLOSIVE_CUBE.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(Moditems.SPONGE_BALL.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(Moditems.WET_SPONGE_BALL.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(Moditems.AQUATIC_CUBE.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(Moditems.EARTH_CUBE.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(Moditems.ENDER_CUBE.get(), ModelTemplates.FLAT_ITEM);

        itemModels.generateFlatItem(Moditems.CAST_IRON_SKILLET.get(), ModelTemplates.FLAT_HANDHELD_ITEM);


        //damascus steel
        itemModels.generateFlatItem(Moditems.DAMASCUSSTEELINGOT.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(Moditems.DAMASCUSSTEELNUGGET.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(Moditems.DAMASCUS_STEEL_SWORD.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModels.generateFlatItem(Moditems.STAR_DAMASCUS_STEEL_SWORD.get(), ModelTemplates.FLAT_HANDHELD_ITEM);

        ItemModel.Unbaked unbakedFlamingSword = ItemModelUtils.plainModel(
                itemModels.createFlatItemModel(Moditems.FLAMING_DAMASCUS_STEEL_SWORD.get(), ModelTemplates.FLAT_HANDHELD_ITEM));
        ItemModel.Unbaked unbakedFlamingSwordOverheated = ItemModelUtils.plainModel(
                itemModels.createFlatItemModel(Moditems.FLAMING_DAMASCUS_STEEL_SWORD.get(), "_overheated", ModelTemplates.FLAT_HANDHELD_ITEM));
        itemModels.itemModelOutput.register(Moditems.FLAMING_DAMASCUS_STEEL_SWORD.get(),
                new ClientItem(new ConditionalItemModel.Unbaked(Optional.empty(), new HasComponent(ModDataComponents.FLAMING_SWORD_OVERHEAT_TICKS.get(), false),
                        unbakedFlamingSwordOverheated, unbakedFlamingSword), new ClientItem.Properties(false, false, 1f)));

        itemModels.generateFlatItem(Moditems.DAMASCUS_STEEL_AXE.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModels.generateFlatItem(Moditems.DAMASCUS_STEEL_PICKAXE.get(), ModelTemplates.FLAT_HANDHELD_ITEM);

        itemModels.generateSpear(Moditems.EXPLOSIVE_DAMASCUS_STEEL_SPEAR.get());

        ItemModel.Unbaked unbakedFlamingPickaxe = ItemModelUtils.plainModel(
                itemModels.createFlatItemModel(Moditems.FLAMING_DAMASCUS_STEEL_PICKAXE.get(), ModelTemplates.FLAT_HANDHELD_ITEM));
        ItemModel.Unbaked unbakedFlamingPickaxeSmelting = ItemModelUtils.plainModel(
                itemModels.createFlatItemModel(Moditems.FLAMING_DAMASCUS_STEEL_PICKAXE.get(), "_smelting", ModelTemplates.FLAT_HANDHELD_ITEM));
        itemModels.itemModelOutput.register(Moditems.FLAMING_DAMASCUS_STEEL_PICKAXE.get(),
                new ClientItem(new ConditionalItemModel.Unbaked(Optional.empty(), new HasComponent(ModDataComponents.FLAMING_PICKAXE_SMELTING.get(), false),
                        unbakedFlamingPickaxeSmelting, unbakedFlamingPickaxe), new ClientItem.Properties(false, false, 1f)));
        itemModels.generateFlatItem(Moditems.DESTRUCTIVE_DAMASCUS_STEEL_PICKAXE.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModels.generateFlatItem(Moditems.DAMASCUS_STEEL_SHOVEL.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModels.generateFlatItem(Moditems.DAMASCUS_STEEL_HOE.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModels.generateFlatItem(Moditems.DAMASCUS_STEEL_MATTOCK.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModels.generateSpear(Moditems.DAMASCUS_STEEL_SPEAR.get());
        itemModels.generateSpear(Moditems.AQUATIC_DAMASCUS_STEEL_SPEAR.get());
        itemModels.generateFlatItem(Moditems.DAMASCUS_STEEL_UPGRADE_TEMPLATE.get(), ModelTemplates.FLAT_ITEM);


        itemModels.generateTrimmableItem(Moditems.DAMASCUS_STEEL_HELMET.get(), ModArmorMaterials.DAMASCUS_STEEL_KEY,ItemModelGenerators.TRIM_PREFIX_HELMET,false);
        itemModels.generateTrimmableItem(Moditems.DAMASCUS_STEEL_CHESTPLATE.get(), ModArmorMaterials.DAMASCUS_STEEL_KEY,ItemModelGenerators.TRIM_PREFIX_CHESTPLATE,false);
        itemModels.generateTrimmableItem(Moditems.DAMASCUS_STEEL_LEGGINGS.get(), ModArmorMaterials.DAMASCUS_STEEL_KEY,ItemModelGenerators.TRIM_PREFIX_LEGGINGS,false);
        itemModels.generateTrimmableItem(Moditems.DAMASCUS_STEEL_BOOTS.get(), ModArmorMaterials.DAMASCUS_STEEL_KEY,ItemModelGenerators.TRIM_PREFIX_BOOTS,false);


        //Blocks
        blockModels.createTrivialCube(ModBlocks.COKE_COAL_BLOCK.get());
        //block families
        blockModels.family(ModBlocks.DAMASCUS_STEEL_BLOCK.get())
                .button(ModBlocks.DAMASCUS_STEEL_BUTTON.get())
                .pressurePlate(ModBlocks.DAMASCUS_STEEL_PRESSURE_PLATE.get())
                .door(ModBlocks.DAMASCUS_STEEL_DOOR.get())
                .trapdoor(ModBlocks.DAMASCUS_STEEL_TRAPDOOR.get());

        blockModels.family(ModBlocks.PIG_IRON_BLOCK.get())
                .button(ModBlocks.PIG_IRON_BUTTON.get())
                .pressurePlate(ModBlocks.PIG_IRON_PRESSURE_PLATE.get())
                .door(ModBlocks.PIG_IRON_DOOR.get())
                .trapdoor(ModBlocks.PIG_IRON_TRAPDOOR.get());

        blockModels.family(ModBlocks.CAST_IRON_BLOCK.get())
                .button(ModBlocks.CAST_IRON_BUTTON.get())
                .pressurePlate(ModBlocks.CAST_IRON_PRESSURE_PLATE.get())
                .door(ModBlocks.CAST_IRON_DOOR.get())
                .trapdoor(ModBlocks.CAST_IRON_TRAPDOOR.get());

        blockModels.family(ModBlocks.COKE_BRICKS.get())
                .slab(ModBlocks.COKE_BRICKS_SLAB.get())
                .stairs(ModBlocks.COKE_BRICKS_STAIRS.get())
                .wall(ModBlocks.COKE_BRICKS_WALL.get());

    }


}