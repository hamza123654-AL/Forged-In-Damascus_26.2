package net.hamzahimself.forgedindamascus.items;

import net.hamzahimself.forgedindamascus.items.custom.AquaticDamascusSteelSpearItem;
import net.hamzahimself.forgedindamascus.items.custom.ExplosiveDamascusSteelSpearItem;
import com.blackgear.vanillabackport.common.level.items.spear.SpearItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;

// only call when vanillabackport is loaded
public class ModSpears {

    public static void register() {
        Moditems.ITEMS.register("damascus_steel_spear",
                () -> new SpearItem(ModToolTiers.DAMASCUS_STEEL,
                        1.20F, 1.4F, 0.3F, 2.5F, 9.0F,
                        5.7F, 5.3F, 9.0F, 4.9F,
                        new Item.Properties().fireResistant().rarity(Rarity.RARE)));
        Moditems.ITEMS.register("explosive_damascus_steel_spear",
                () -> new ExplosiveDamascusSteelSpearItem(ModToolTiers.EXPLOSIVE_DAMASCUS_STEEL,
                        1.40F, 1.8F, 0.3F, 2.5F, 9.0F,
                        5.7F, 6.0F, 9.0F, 5.5F,
                        new Item.Properties().fireResistant().rarity(Rarity.EPIC)));
        Moditems.ITEMS.register("aquatic_damascus_steel_spear",
                () -> new AquaticDamascusSteelSpearItem(ModToolTiers.AQUATIC_DAMASCUS_STEEL,
                        1.20F, 1.4F, 0.3F, 2.5F, 9.0F,
                        5.7F, 5.3F, 9.0F, 4.9F,
                        new Item.Properties().fireResistant().rarity(Rarity.EPIC)));
    }
}
