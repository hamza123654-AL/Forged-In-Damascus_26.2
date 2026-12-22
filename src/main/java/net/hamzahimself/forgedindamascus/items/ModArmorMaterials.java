package net.hamzahimself.forgedindamascus.items;

import net.hamzahimself.forgedindamascus.ForgedInDamascus;
import net.hamzahimself.forgedindamascus.tags.items.ModItemTags;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.crafting.Ingredient;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.List;
import java.util.Map;

public class ModArmorMaterials {
    public static final DeferredRegister<ArmorMaterial> ARMOR_MATERIALS =
            DeferredRegister.create(Registries.ARMOR_MATERIAL, ForgedInDamascus.MOD_ID);

    public static final Holder<ArmorMaterial> DAMASCUS_STEEL = ARMOR_MATERIALS.register("damascus_steel",
            () -> new ArmorMaterial(
                    Map.of(ArmorItem.Type.BOOTS, 5, ArmorItem.Type.LEGGINGS, 8, ArmorItem.Type.CHESTPLATE, 10,
                            ArmorItem.Type.HELMET, 5, ArmorItem.Type.BODY, 19),
                    26,
                    SoundEvents.ARMOR_EQUIP_NETHERITE,
                    () -> Ingredient.of(ModItemTags.DAMASCUS_STEEL_REPAIRABLE),
                    List.of(new ArmorMaterial.Layer(
                            ResourceLocation.fromNamespaceAndPath(ForgedInDamascus.MOD_ID, "damascus_steel"))),
                    5.0F,
                    0.15F));

    public static void register(IEventBus eventBus) {
        ARMOR_MATERIALS.register(eventBus);
    }
}
