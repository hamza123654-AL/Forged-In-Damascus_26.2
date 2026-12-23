package net.hamzahimself.forgedindamascus.items;

import net.minecraft.resources.ResourceLocation;
import net.hamzahimself.forgedindamascus.items.custom.DynamiteItem;
import net.hamzahimself.forgedindamascus.items.custom.MolotovCocktailItem;
import net.hamzahimself.forgedindamascus.items.custom.SpongeBallItem;
import net.hamzahimself.forgedindamascus.items.custom.CastIronSkilletItem;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.hamzahimself.forgedindamascus.items.custom.StarDamascusSwordItem;
import net.hamzahimself.forgedindamascus.items.custom.FlamingDamascusSwordItem;
import net.hamzahimself.forgedindamascus.items.custom.FlamingDamascusSteelPickaxeItem;
import net.hamzahimself.forgedindamascus.items.custom.DestructiveDamascusSteelPickaxeItem;
import net.hamzahimself.forgedindamascus.items.custom.DamascusSteelMattockItem;
import net.hamzahimself.forgedindamascus.ForgedInDamascus;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.*;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.List;

public class Moditems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(ForgedInDamascus.MOD_ID);

    public static final DeferredItem<Item> PIGIRONINGOT = ITEMS.registerSimpleItem("pig_iron_ingot");
    public static final DeferredItem<Item> CASTIRONINGOT = ITEMS.registerSimpleItem("cast_iron_ingot");
    public static final DeferredItem<Item> DAMASCUSSTEELINGOT = ITEMS.registerSimpleItem("damascus_steel_ingot");
    public static final DeferredItem<Item> PIGIRONNUGGET = ITEMS.registerSimpleItem("pig_iron_nugget");
    public static final DeferredItem<Item> CASTIRONNUGGET = ITEMS.registerSimpleItem("cast_iron_nugget");
    public static final DeferredItem<Item> DAMASCUSSTEELNUGGET = ITEMS.registerSimpleItem("damascus_steel_nugget");
    public static final DeferredItem<Item> COKECOAL = ITEMS.registerSimpleItem("coke_coal");
    public static final DeferredItem<Item> HIGH_EXPLOSIVE_CUBE = ITEMS.registerSimpleItem("high_explosive_cube");
    public static final DeferredItem<Item> FLAMING_CUBE = ITEMS.registerSimpleItem("flaming_cube");
    public static final DeferredItem<Item> AQUATIC_CUBE = ITEMS.registerSimpleItem("aquatic_cube");
    public static final DeferredItem<Item> WET_SPONGE_BALL = ITEMS.registerSimpleItem("wet_sponge_ball");
    public static final DeferredItem<Item> EARTH_CUBE = ITEMS.registerSimpleItem("earth_cube");
    public static final DeferredItem<Item> ENDER_CUBE = ITEMS.registerSimpleItem("ender_cube");

    public static final DeferredItem<SwordItem> DAMASCUS_STEEL_SWORD = ITEMS.register("damascus_sword",
            () -> new SwordItem(ModToolTiers.DAMASCUS_STEEL, new Item.Properties()
                    .attributes(SwordItem.createAttributes(ModToolTiers.DAMASCUS_STEEL, 7, -2.2f))
                    .fireResistant().rarity(Rarity.RARE)));

    public static final DeferredItem<PickaxeItem> DAMASCUS_STEEL_PICKAXE = ITEMS.register("damascus_steel_pickaxe",
            () -> new PickaxeItem(ModToolTiers.DAMASCUS_STEEL, new Item.Properties()
                    .attributes(PickaxeItem.createAttributes(ModToolTiers.DAMASCUS_STEEL, -2.0f, -2.8f))
                    .fireResistant().rarity(Rarity.RARE)));

    public static final DeferredItem<ShovelItem> DAMASCUS_STEEL_SHOVEL = ITEMS.register("damascus_steel_shovel",
            () -> new ShovelItem(ModToolTiers.DAMASCUS_STEEL, new Item.Properties()
                    .attributes(ShovelItem.createAttributes(ModToolTiers.DAMASCUS_STEEL, -0.5f, -3.0f))
                    .fireResistant().rarity(Rarity.RARE)));

    public static final DeferredItem<AxeItem> DAMASCUS_STEEL_AXE = ITEMS.register("damascus_steel_axe",
            () -> new AxeItem(ModToolTiers.DAMASCUS_STEEL, new Item.Properties()
                    .attributes(AxeItem.createAttributes(ModToolTiers.DAMASCUS_STEEL, 5.0f, -3.0f))
                    .fireResistant().rarity(Rarity.RARE)));

    public static final DeferredItem<HoeItem> DAMASCUS_STEEL_HOE = ITEMS.register("damascus_steel_hoe",
            () -> new HoeItem(ModToolTiers.DAMASCUS_STEEL, new Item.Properties()
                    .attributes(HoeItem.createAttributes(ModToolTiers.DAMASCUS_STEEL, -6.0f, 0.0f))
                    .fireResistant().rarity(Rarity.RARE)));

    public static final DeferredItem<ArmorItem> DAMASCUS_STEEL_HELMET = ITEMS.register("damascus_steel_helmet",
            () -> new ArmorItem(ModArmorMaterials.DAMASCUS_STEEL, ArmorItem.Type.HELMET, new Item.Properties()
                    .durability(ArmorItem.Type.HELMET.getDurability(80))
                    .fireResistant().rarity(Rarity.RARE)));

    public static final DeferredItem<ArmorItem> DAMASCUS_STEEL_CHESTPLATE = ITEMS.register("damascus_steel_chestplate",
            () -> new ArmorItem(ModArmorMaterials.DAMASCUS_STEEL, ArmorItem.Type.CHESTPLATE, new Item.Properties()
                    .durability(ArmorItem.Type.CHESTPLATE.getDurability(80))
                    .fireResistant().rarity(Rarity.RARE)));

    public static final DeferredItem<ArmorItem> DAMASCUS_STEEL_LEGGINGS = ITEMS.register("damascus_steel_leggings",
            () -> new ArmorItem(ModArmorMaterials.DAMASCUS_STEEL, ArmorItem.Type.LEGGINGS, new Item.Properties()
                    .durability(ArmorItem.Type.LEGGINGS.getDurability(80))
                    .fireResistant().rarity(Rarity.RARE)));

    public static final DeferredItem<ArmorItem> DAMASCUS_STEEL_BOOTS = ITEMS.register("damascus_steel_boots",
            () -> new ArmorItem(ModArmorMaterials.DAMASCUS_STEEL, ArmorItem.Type.BOOTS, new Item.Properties()
                    .durability(ArmorItem.Type.BOOTS.getDurability(80))
                    .fireResistant().rarity(Rarity.RARE)));

    public static final DeferredItem<SmithingTemplateItem> DAMASCUS_STEEL_UPGRADE_TEMPLATE =
            ITEMS.register("damascus_steel_upgrade_template", () -> new SmithingTemplateItem(
                    Component.translatable("item.forgedindamascus.damascus_upgrade_smithing_template.applies_to"),
                    Component.translatable("item.forgedindamascus.damascus_upgrade_smithing_template.ingredients"),
                    Component.translatable("upgrade.forgedindamascus.damascus_steel_upgrade"),
                    Component.translatable("item.forgedindamascus.damascus_upgrade_smithing_template.base_slot_description"),
                    Component.translatable("item.forgedindamascus.damascus_upgrade_smithing_template.additions_slot_description"),
                    List.of(
                            ResourceLocation.withDefaultNamespace("item/empty_slot_sword"),
                            ResourceLocation.withDefaultNamespace("item/empty_slot_pickaxe"),
                            ResourceLocation.withDefaultNamespace("item/empty_slot_axe"),
                            ResourceLocation.withDefaultNamespace("item/empty_slot_shovel"),
                            ResourceLocation.withDefaultNamespace("item/empty_slot_hoe"),
                            ResourceLocation.withDefaultNamespace("item/empty_armor_slot_helmet"),
                            ResourceLocation.withDefaultNamespace("item/empty_armor_slot_chestplate"),
                            ResourceLocation.withDefaultNamespace("item/empty_armor_slot_leggings"),
                            ResourceLocation.withDefaultNamespace("item/empty_armor_slot_boots")),
                    List.of(ResourceLocation.withDefaultNamespace("item/empty_slot_ingot"))));

    public static final DeferredItem<StarDamascusSwordItem> STAR_DAMASCUS_STEEL_SWORD = ITEMS.register("star_infused_damascus_sword",
            () -> new StarDamascusSwordItem(ModToolTiers.STAR_DAMASCUS_STEEL, new Item.Properties()
                    .attributes(SwordItem.createAttributes(ModToolTiers.STAR_DAMASCUS_STEEL, 7, -2.2f))
                    .fireResistant().rarity(Rarity.EPIC)));

    public static final DeferredItem<FlamingDamascusSwordItem> FLAMING_DAMASCUS_STEEL_SWORD = ITEMS.register("flaming_damascus_sword",
            () -> new FlamingDamascusSwordItem(ModToolTiers.FLAMING_DAMASCUS_STEEL, new Item.Properties()
                    .attributes(SwordItem.createAttributes(ModToolTiers.FLAMING_DAMASCUS_STEEL, 7, -2.2f))
                    .fireResistant().rarity(Rarity.EPIC)));

    public static final DeferredItem<FlamingDamascusSteelPickaxeItem> FLAMING_DAMASCUS_STEEL_PICKAXE = ITEMS.register("flaming_damascus_steel_pickaxe",
            () -> new FlamingDamascusSteelPickaxeItem(ModToolTiers.FLAMING_DAMASCUS_STEEL, new Item.Properties()
                    .attributes(PickaxeItem.createAttributes(ModToolTiers.FLAMING_DAMASCUS_STEEL, -2.0f, -2.8f))
                    .fireResistant().rarity(Rarity.EPIC)));

    public static final DeferredItem<DestructiveDamascusSteelPickaxeItem> DESTRUCTIVE_DAMASCUS_STEEL_PICKAXE = ITEMS.register("destructive_damascus_steel_pickaxe",
            () -> new DestructiveDamascusSteelPickaxeItem(ModToolTiers.EARTH_DAMASCUS_STEEL, new Item.Properties()
                    .attributes(PickaxeItem.createAttributes(ModToolTiers.EARTH_DAMASCUS_STEEL, -2.0f, -2.8f))
                    .fireResistant().rarity(Rarity.EPIC)));

    public static final DeferredItem<DamascusSteelMattockItem> DAMASCUS_STEEL_MATTOCK = ITEMS.register("damascus_steel_mattock",
            () -> new DamascusSteelMattockItem(ModToolTiers.DAMASCUS_STEEL, new Item.Properties()
                    .attributes(ShovelItem.createAttributes(ModToolTiers.DAMASCUS_STEEL, 4.0f, -2.8f))
                    .fireResistant().rarity(Rarity.RARE)));

    public static final DeferredItem<DynamiteItem> DYNAMITE = ITEMS.register("dynamite",
            () -> new DynamiteItem(new Item.Properties().stacksTo(16)));

    public static final DeferredItem<MolotovCocktailItem> MOLOTOV_COCKTAIL = ITEMS.register("molotov_cocktail",
            () -> new MolotovCocktailItem(new Item.Properties().stacksTo(16)));

    public static final DeferredItem<SpongeBallItem> SPONGE_BALL = ITEMS.register("sponge_ball",
            () -> new SpongeBallItem(new Item.Properties().stacksTo(16)));

    public static final DeferredItem<CastIronSkilletItem> CAST_IRON_SKILLET = ITEMS.register("cast_iron_skillet",
            () -> new CastIronSkilletItem(new Item.Properties()
                    .durability(167)
                    .attributes(ItemAttributeModifiers.builder()
                            .add(Attributes.ATTACK_DAMAGE,
                                    new AttributeModifier(ResourceLocation.fromNamespaceAndPath(ForgedInDamascus.MOD_ID, "cast_iron_skillet_damage"),
                                            5.0, AttributeModifier.Operation.ADD_VALUE),
                                    EquipmentSlotGroup.MAINHAND)
                            .add(Attributes.ATTACK_SPEED,
                                    new AttributeModifier(ResourceLocation.fromNamespaceAndPath(ForgedInDamascus.MOD_ID, "cast_iron_skillet_speed"),
                                            -3.0, AttributeModifier.Operation.ADD_VALUE),
                                    EquipmentSlotGroup.MAINHAND)
                            .build())
                    .rarity(Rarity.UNCOMMON)));

    // registered in ModSpears, unbound without vanillabackport
    public static final DeferredItem<Item> DAMASCUS_STEEL_SPEAR = DeferredItem.createItem(
            ResourceLocation.fromNamespaceAndPath(ForgedInDamascus.MOD_ID, "damascus_steel_spear"));
    public static final DeferredItem<Item> EXPLOSIVE_DAMASCUS_STEEL_SPEAR = DeferredItem.createItem(
            ResourceLocation.fromNamespaceAndPath(ForgedInDamascus.MOD_ID, "explosive_damascus_steel_spear"));
    public static final DeferredItem<Item> AQUATIC_DAMASCUS_STEEL_SPEAR = DeferredItem.createItem(
            ResourceLocation.fromNamespaceAndPath(ForgedInDamascus.MOD_ID, "aquatic_damascus_steel_spear"));

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
