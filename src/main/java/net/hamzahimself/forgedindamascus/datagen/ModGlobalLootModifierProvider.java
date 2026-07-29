package net.hamzahimself.forgedindamascus.datagen;

import net.hamzahimself.forgedindamascus.ForgedInDamascus;
import net.hamzahimself.forgedindamascus.items.Moditems;
import net.hamzahimself.forgedindamascus.loot.AddItemLootModifier;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemRandomChanceCondition;
import net.neoforged.neoforge.common.data.GlobalLootModifierProvider;
import net.neoforged.neoforge.common.loot.LootTableIdCondition;

import java.util.concurrent.CompletableFuture;

public class ModGlobalLootModifierProvider extends GlobalLootModifierProvider {

    public ModGlobalLootModifierProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider) {
        super(output, lookupProvider, ForgedInDamascus.MOD_ID);
    }

    @Override
    protected void start() {
        this.add(
                "ancient_city_smithing_template",
                new AddItemLootModifier(
                        new LootItemCondition[]{
                                LootTableIdCondition.builder(
                                        Identifier.fromNamespaceAndPath("minecraft", "chests/ancient_city")
                                ).build(),
                                LootItemRandomChanceCondition.randomChance(0.05f).build() // ~1.2% chance, matching the Silence trim
                        },
                        1000,
                        Moditems.DAMASCUS_STEEL_UPGRADE_TEMPLATE.get(),
                        1
                )
        );
    }
}