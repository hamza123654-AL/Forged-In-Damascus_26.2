package net.hamzahimself.forgedindamascus.items;

import com.google.common.collect.Maps;
import net.hamzahimself.forgedindamascus.ForgedInDamascus;
import net.hamzahimself.forgedindamascus.tags.items.ModItemTags;
import net.minecraft.core.Registry;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.equipment.ArmorMaterial;
import net.minecraft.world.item.equipment.ArmorType;
import net.minecraft.world.item.equipment.EquipmentAsset;

import java.util.Map;

public class ModArmorMaterials {
    public static final ResourceKey<? extends Registry<EquipmentAsset>>ROOT_ID = ResourceKey.createRegistryKey(Identifier.withDefaultNamespace("equipment_asset"));
    public static final ResourceKey<EquipmentAsset> DAMASCUS_STEEL_KEY = ResourceKey.create(ROOT_ID, Identifier.fromNamespaceAndPath(ForgedInDamascus.MOD_ID,"damascus_steel"));

    public static final ArmorMaterial DAMASCUS_STEEL_ARMOR_MATERIAL = new ArmorMaterial(80, makeDefense(5, 8, 10, 5, 19), 26, SoundEvents.ARMOR_EQUIP_NETHERITE,5,0.15F, ModItemTags.DAMASCUS_STEEL_REPAIRABLE,DAMASCUS_STEEL_KEY);

    private static Map<ArmorType, Integer> makeDefense(int boots, int legs, int chest, int helm, int body) {
        return Maps.newEnumMap(Map.of(ArmorType.BOOTS, boots, ArmorType.LEGGINGS, legs, ArmorType.CHESTPLATE, chest, ArmorType.HELMET, helm, ArmorType.BODY, body));
    }
}
