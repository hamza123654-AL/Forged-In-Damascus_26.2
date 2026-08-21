package net.hamzahimself.forgedindamascus.items;

import net.hamzahimself.forgedindamascus.ForgedInDamascus;
import net.hamzahimself.forgedindamascus.items.custom.*;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.*;
import net.minecraft.world.item.component.BlocksAttacks;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.minecraft.world.item.component.Weapon;
import net.minecraft.world.item.equipment.ArmorType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.List;
import java.util.Optional;

public class Moditems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(ForgedInDamascus.MOD_ID);


    //Materials
    public static final DeferredItem<Item> PIGIRONINGOT = ITEMS.registerSimpleItem("pig_iron_ingot");
    public static final DeferredItem<Item> CASTIRONINGOT = ITEMS.registerSimpleItem("cast_iron_ingot");
    public static final DeferredItem<Item> DAMASCUSSTEELINGOT = ITEMS.registerSimpleItem("damascus_steel_ingot");
    public static final DeferredItem<Item> PIGIRONNUGGET = ITEMS.registerSimpleItem("pig_iron_nugget");
    public static final DeferredItem<Item> CASTIRONNUGGET = ITEMS.registerSimpleItem("cast_iron_nugget");
    public static final DeferredItem<Item> DAMASCUSSTEELNUGGET = ITEMS.registerSimpleItem("damascus_steel_nugget");
    public static final DeferredItem<Item> COKECOAL = ITEMS.registerSimpleItem("coke_coal");


    //Weapons/Tools
    public static final DeferredItem<Item> DAMASCUS_STEEL_SWORD
            = ITEMS.registerItem("damascus_sword", properties ->
            new ModSwordItem(properties.sword(ModToolTiers.DAMASCUS_STEEL, 7f, -2.2f).fireResistant().rarity(Rarity.RARE)));

    public static final DeferredItem<Item> STAR_DAMASCUS_STEEL_SWORD
            = ITEMS.registerItem("star_infused_damascus_sword", properties ->
            new StarDamascusSwordItem(properties.sword(ModToolTiers.STAR_DAMASCUS_STEEL, 7f, -2.2f).fireResistant().rarity(Rarity.EPIC)));

    public static final DeferredItem<Item> DAMASCUS_STEEL_PICKAXE
            = ITEMS.registerItem("damascus_steel_pickaxe", properties ->
            new Item(properties.pickaxe(ModToolTiers.DAMASCUS_STEEL, -2.0f, -2.8f).fireResistant().rarity(Rarity.RARE)));

    public static final DeferredItem<Item> DAMASCUS_STEEL_SHOVEL
            = ITEMS.registerItem("damascus_steel_shovel", properties ->
            new ShovelItem(ModToolTiers.DAMASCUS_STEEL, -0.5f, -3.0f, properties.fireResistant().rarity(Rarity.RARE)));

    public static final DeferredItem<Item> DAMASCUS_STEEL_AXE
            = ITEMS.registerItem("damascus_steel_axe", properties ->
            new AxeItem(ModToolTiers.DAMASCUS_STEEL, 5.0f, -3.0f, properties.fireResistant().rarity(Rarity.RARE)));

    public static final DeferredItem<Item> DAMASCUS_STEEL_HOE
            = ITEMS.registerItem("damascus_steel_hoe", properties ->
            new HoeItem(ModToolTiers.DAMASCUS_STEEL, -6.0f, 0.0f, properties.fireResistant().rarity(Rarity.RARE)));

    public static final DeferredItem<Item> DAMASCUS_STEEL_MATTOCK
            = ITEMS.registerItem("damascus_steel_mattock", properties ->
            new DamascusSteelMattockItem(ModToolTiers.DAMASCUS_STEEL, 4.0f, -2.8f, properties.fireResistant().rarity(Rarity.RARE)));

    public static final DeferredItem<Item> DAMASCUS_STEEL_SPEAR
            = ITEMS.registerItem("damascus_steel_spear", properties ->
            new Item(properties.spear(ModToolTiers.DAMASCUS_STEEL, 1.20F, 1.4F, 0.3F,
                    2.5F, 9.0F, 5.7F, 5.3F,
                    9.0F, 4.9F).fireResistant().rarity(Rarity.RARE)));


    //explosive items
    public static final DeferredItem<Item> DYNAMITE
            = ITEMS.registerItem("dynamite", properties ->
            new DynamiteItem(properties.stacksTo(16)));

    public static final DeferredItem<Item> EXPLOSIVE_DAMASCUS_STEEL_SPEAR
            = ITEMS.registerItem("explosive_damascus_steel_spear", properties ->
            new ExplosiveDamascusSteelSpearItem(properties.spear(ModToolTiers.EXPLOSIVE_DAMASCUS_STEEL, 1.40F, 1.8F, 0.3F,
                    2.5F, 9.0F, 5.7F, 6.0F,
                    9.0F, 5.5F).fireResistant().rarity(Rarity.EPIC)));

    public static final DeferredItem<Item> HIGH_EXPLOSIVE_CUBE = ITEMS.registerSimpleItem("high_explosive_cube");



    //flaming
    public static final DeferredItem<Item> FLAMING_DAMASCUS_STEEL_PICKAXE
            = ITEMS.registerItem("flaming_damascus_steel_pickaxe", properties ->
            new FlamingDamascusSteelPickaxeItem(ModToolTiers.FLAMING_DAMASCUS_STEEL, -2.0f, -2.8f, properties.fireResistant().rarity(Rarity.EPIC)));

    public static final DeferredItem<Item> FLAMING_DAMASCUS_STEEL_SWORD
            = ITEMS.registerItem("flaming_damascus_sword", properties ->
            new FlamingDamascusSwordItem(properties.sword(ModToolTiers.FLAMING_DAMASCUS_STEEL, 7f, -2.2f).fireResistant().rarity(Rarity.EPIC)));

    public static final DeferredItem<Item> FLAMING_CUBE = ITEMS.registerSimpleItem("flaming_cube");

    public static final DeferredItem<Item> MOLOTOV_COCKTAIL
            = ITEMS.registerItem("molotov_cocktail", properties ->
            new MolotovCocktailItem(properties.stacksTo(16)));

    //Aquatic items
    public static final DeferredItem<Item> AQUATIC_CUBE = ITEMS.registerSimpleItem("aquatic_cube");

    public static final DeferredItem<Item> AQUATIC_DAMASCUS_STEEL_SPEAR
            = ITEMS.registerItem("aquatic_damascus_steel_spear", properties ->
            new AquaticDamascusSteelSpearItem(properties.spear(ModToolTiers.AQUATIC_DAMASCUS_STEEL, 1.20F, 1.4F, 0.3F,
                    2.5F, 9.0F, 5.7F, 5.3F,
                    9.0F, 4.9F).fireResistant().rarity(Rarity.EPIC)));

    public static final DeferredItem<Item> SPONGE_BALL
            = ITEMS.registerItem("sponge_ball", properties ->
            new SpongeBallItem(properties.stacksTo(16)));

    public static final DeferredItem<Item> WET_SPONGE_BALL = ITEMS.registerSimpleItem("wet_sponge_ball");
    //Earth items
    public static final DeferredItem<Item> EARTH_CUBE = ITEMS.registerSimpleItem("earth_cube");

    public static final DeferredItem<Item> DESTRUCTIVE_DAMASCUS_STEEL_PICKAXE
            = ITEMS.registerItem("destructive_damascus_steel_pickaxe", properties ->
            new DestructiveDamascusSteelPickaxeItem(ModToolTiers.EARTH_DAMASCUS_STEEL, -2.0f, -2.8f, properties.fireResistant().rarity(Rarity.EPIC)));

    //Ender items
    public static final DeferredItem<Item> ENDER_CUBE = ITEMS.registerSimpleItem("ender_cube");

    //armors
    public static final DeferredItem<Item> DAMASCUS_STEEL_HELMET
            = ITEMS.registerItem("damascus_steel_helmet", properties ->
            new Item(properties.humanoidArmor(ModArmorMaterials.DAMASCUS_STEEL_ARMOR_MATERIAL, ArmorType.HELMET).fireResistant().rarity(Rarity.RARE)));

    public static final DeferredItem<Item> DAMASCUS_STEEL_CHESTPLATE
            = ITEMS.registerItem("damascus_steel_chestplate", properties ->
            new Item(properties.humanoidArmor(ModArmorMaterials.DAMASCUS_STEEL_ARMOR_MATERIAL, ArmorType.CHESTPLATE).fireResistant().rarity(Rarity.RARE)));


    public static final DeferredItem<Item> DAMASCUS_STEEL_LEGGINGS
            = ITEMS.registerItem("damascus_steel_leggings", properties ->
            new Item(properties.humanoidArmor(ModArmorMaterials.DAMASCUS_STEEL_ARMOR_MATERIAL, ArmorType.LEGGINGS).fireResistant().rarity(Rarity.RARE)));


    public static final DeferredItem<Item> DAMASCUS_STEEL_BOOTS
            = ITEMS.registerItem("damascus_steel_boots", properties ->
            new Item(properties.humanoidArmor(ModArmorMaterials.DAMASCUS_STEEL_ARMOR_MATERIAL, ArmorType.BOOTS).fireResistant().rarity(Rarity.RARE)));

    //Skillet
    private static Identifier ResourceLocation;
    public static final DeferredItem<Item> CAST_IRON_SKILLET
            = ITEMS.registerItem("cast_iron_skillet", properties ->
            new Item(properties
                    .durability(167)
                    .attributes(
                            ItemAttributeModifiers.builder()
                                    .add(
                                            Attributes.ATTACK_DAMAGE,
                                            new AttributeModifier(
                                                    ResourceLocation.fromNamespaceAndPath("forgedindamascus", "cast_iron_skillet_damage"),
                                                    5.0,
                                                    AttributeModifier.Operation.ADD_VALUE
                                            ),
                                            EquipmentSlotGroup.MAINHAND
                                    )
                                    .add(
                                            Attributes.ATTACK_SPEED,
                                            new AttributeModifier(
                                                    ResourceLocation.fromNamespaceAndPath("forgedindamascus", "cast_iron_skillet_speed"),
                                                    -3.0,
                                                    AttributeModifier.Operation.ADD_VALUE
                                            ),
                                            EquipmentSlotGroup.MAINHAND
                                    )
                                    .build()
                    )
                    .component(
                            DataComponents.WEAPON,
                            new Weapon(1, 3.0f)
                    )
                    .component(
                            DataComponents.BLOCKS_ATTACKS,
                            new BlocksAttacks(
                                    0.25f,
                                    0.75f,
                                    List.of(
                                            new BlocksAttacks.DamageReduction(
                                                    180f,
                                                    Optional.empty(),
                                                    3f,
                                                    0.5f
                                            )
                                    ),
                                    new BlocksAttacks.ItemDamageFunction(
                                            4f,
                                            1f,
                                            0.5f
                                    ),
                                    Optional.empty(),
                                    Optional.of(SoundEvents.SHIELD_BLOCK),
                                    Optional.of(SoundEvents.SHIELD_BREAK)
                            )
                    )
                    .rarity(Rarity.UNCOMMON)

            ));


    //Smithing Template
    public static final DeferredItem<Item> DAMASCUS_STEEL_UPGRADE_TEMPLATE =
            ITEMS.registerItem(
                    "damascus_steel_upgrade_template",
                    properties -> new SmithingTemplateItem(
                            Component.translatable(
                                    "item.forgedindamascus.damascus_upgrade_smithing_template.applies_to"
                            ),
                            Component.translatable(
                                    "item.forgedindamascus.damascus_upgrade_smithing_template.ingredients"
                            ),
                            Component.translatable(
                                    "item.forgedindamascus.damascus_upgrade_smithing_template.base_slot_description"
                            ),
                            Component.translatable(
                                    "item.forgedindamascus.damascus_upgrade_smithing_template.additions_slot_description"
                            ),
                            List.of(
                                    Identifier.fromNamespaceAndPath(
                                            "minecraft",
                                            "container/slot/sword"
                                    ),
                                    Identifier.fromNamespaceAndPath(
                                            "minecraft",
                                            "container/slot/pickaxe"
                                    ),
                                    Identifier.fromNamespaceAndPath(
                                            "minecraft",
                                            "container/slot/axe"
                                    ),
                                    Identifier.fromNamespaceAndPath(
                                            "minecraft",
                                            "container/slot/shovel"
                                    ),
                                    Identifier.fromNamespaceAndPath(
                                            "minecraft",
                                            "container/slot/hoe"
                                    ),
                                    Identifier.fromNamespaceAndPath(
                                            "minecraft",
                                            "container/slot/spear"
                                    ),
                                    Identifier.fromNamespaceAndPath(
                                            "minecraft",
                                            "container/slot/helmet"
                                    ),
                                    Identifier.fromNamespaceAndPath(
                                            "minecraft",
                                            "container/slot/chestplate"
                                    )
                                    ,
                                    Identifier.fromNamespaceAndPath(
                                            "minecraft",
                                            "container/slot/leggings"
                                    )
                                    ,
                                    Identifier.fromNamespaceAndPath(
                                            "minecraft",
                                            "container/slot/boots"
                                    )
                            ),
                            List.of(
                                    Identifier.fromNamespaceAndPath(
                                            "minecraft",
                                            "container/slot/ingot"
                                    )
                            ),
                            properties
                    )
            );


    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }

    public static ResourceKey<Item> getRK(Item item) {
        return BuiltInRegistries.ITEM.getResourceKey(item).get();
    }
}