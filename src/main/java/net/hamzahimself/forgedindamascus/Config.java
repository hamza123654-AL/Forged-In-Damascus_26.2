package net.hamzahimself.forgedindamascus;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.neoforge.common.ModConfigSpec;

public class Config {
    private static final ModConfigSpec.Builder SERVER_BUILDER = new ModConfigSpec.Builder();

    private static final String TRANSLATION_PREFIX = "forgedindamascus.configuration.";

    public static ModConfigSpec SERVER_CONFIG;

    public static final String CATEGORY_COMBAT = "combat";
    public static ModConfigSpec.IntValue IGNITE_SECONDS;
    public static ModConfigSpec.DoubleValue FIRE_BURST_DAMAGE;

    public static final String CATEGORY_FLAMING_SWORD = "flaming_sword";
    public static ModConfigSpec.IntValue FLAMING_SWORD_OVERHEAT_DURATION_TICKS;
    public static ModConfigSpec.IntValue FLAMING_SWORD_COOLDOWN_TICKS;
    public static ModConfigSpec.DoubleValue FLAMING_SWORD_OVERHEAT_DAMAGE_BONUS;
    public static ModConfigSpec.DoubleValue FLAMING_SWORD_OVERHEAT_SPEED_BONUS;

    public static final String CATEGORY_FLAMING_PICKAXE = "flaming_pickaxe";
    public static ModConfigSpec.IntValue FLAMING_PICKAXE_TOGGLE_COOLDOWN_TICKS;

    public static final String CATEGORY_STAR_SWORD = "star_sword";
    public static ModConfigSpec.IntValue STAR_SWORD_MAX_SHOTS_BEFORE_COOLDOWN;
    public static ModConfigSpec.IntValue STAR_SWORD_COOLDOWN_TICKS;
    public static ModConfigSpec.DoubleValue STAR_SWORD_ARROW_DAMAGE;

    public static void register(ModContainer container) {
        combatConfig();
        flamingSwordConfig();
        flamingPickaxeConfig();
        starSwordConfig();
        SERVER_CONFIG = SERVER_BUILDER.build();
        container.registerConfig(ModConfig.Type.SERVER, SERVER_CONFIG);
    }

    private static String translation(String category, String key) {
        return key == null ? TRANSLATION_PREFIX + category : TRANSLATION_PREFIX + category + "." + key;
    }

    private static void combatConfig() {
        SERVER_BUILDER.translation(translation(CATEGORY_COMBAT, null))
                .comment("Settings shared by all flaming weapons (Flaming Damascus Sword, Flaming Damascus Steel Pickaxe)")
                .push(CATEGORY_COMBAT);
        IGNITE_SECONDS = SERVER_BUILDER.translation(translation(CATEGORY_COMBAT, "ignite_seconds"))
                .comment("How many seconds a target is set on fire for when hit by a flaming weapon. 20 ticks = 1 second internally, this value is in seconds.")
                .defineInRange("ignite_seconds", 8, 0, 60);
        FIRE_BURST_DAMAGE = SERVER_BUILDER.translation(translation(CATEGORY_COMBAT, "fire_burst_damage"))
                .comment("Extra damage dealt on hit instead of re-igniting, when the target is already burning for at least ignite_seconds more")
                .defineInRange("fire_burst_damage", 4.0, 0.0, 1000.0);
        SERVER_BUILDER.pop();
    }

    private static void flamingSwordConfig() {
        SERVER_BUILDER.translation(translation(CATEGORY_FLAMING_SWORD, null))
                .comment("Flaming Damascus Sword overheat ability settings")
                .push(CATEGORY_FLAMING_SWORD);
        FLAMING_SWORD_OVERHEAT_DURATION_TICKS = SERVER_BUILDER.translation(translation(CATEGORY_FLAMING_SWORD, "overheat_duration_ticks"))
                .comment("How long the Flaming Damascus Sword stays overheated after right-click, in ticks (20 ticks = 1 second)")
                .defineInRange("overheat_duration_ticks", 200, 1, Integer.MAX_VALUE);
        FLAMING_SWORD_COOLDOWN_TICKS = SERVER_BUILDER.translation(translation(CATEGORY_FLAMING_SWORD, "cooldown_ticks"))
                .comment("How long the Flaming Damascus Sword is on cooldown after overheating ends, in ticks (20 ticks = 1 second)")
                .defineInRange("cooldown_ticks", 6000, 0, Integer.MAX_VALUE);
        FLAMING_SWORD_OVERHEAT_DAMAGE_BONUS = SERVER_BUILDER.translation(translation(CATEGORY_FLAMING_SWORD, "overheat_damage_bonus"))
                .comment("Bonus attack damage granted while overheated")
                .defineInRange("overheat_damage_bonus", 10.0, 0.0, 1000.0);
        FLAMING_SWORD_OVERHEAT_SPEED_BONUS = SERVER_BUILDER.translation(translation(CATEGORY_FLAMING_SWORD, "overheat_speed_bonus"))
                .comment("Bonus attack speed granted while overheated")
                .defineInRange("overheat_speed_bonus", 0.7, -4.0, 4.0);
        SERVER_BUILDER.pop();
    }

    private static void flamingPickaxeConfig() {
        SERVER_BUILDER.translation(translation(CATEGORY_FLAMING_PICKAXE, null))
                .comment("Flaming Damascus Steel Pickaxe smelting toggle settings")
                .push(CATEGORY_FLAMING_PICKAXE);
        FLAMING_PICKAXE_TOGGLE_COOLDOWN_TICKS = SERVER_BUILDER.translation(translation(CATEGORY_FLAMING_PICKAXE, "toggle_cooldown_ticks"))
                .comment("Minimum ticks between toggling the smelting state, to prevent spam-clicking (20 ticks = 1 second)")
                .defineInRange("toggle_cooldown_ticks", 30, 0, Integer.MAX_VALUE);
        SERVER_BUILDER.pop();
    }

    private static void starSwordConfig() {
        SERVER_BUILDER.translation(translation(CATEGORY_STAR_SWORD, null))
                .comment("Star Infused Damascus Sword settings")
                .push(CATEGORY_STAR_SWORD);
        STAR_SWORD_MAX_SHOTS_BEFORE_COOLDOWN = SERVER_BUILDER.translation(translation(CATEGORY_STAR_SWORD, "max_shots_before_cooldown"))
                .comment("How many Star Projectiles can be fired before the sword goes on cooldown")
                .defineInRange("max_shots_before_cooldown", 5, 1, Integer.MAX_VALUE);
        STAR_SWORD_COOLDOWN_TICKS = SERVER_BUILDER.translation(translation(CATEGORY_STAR_SWORD, "cooldown_ticks"))
                .comment("How long the Star Sword is on cooldown after reaching max shots, in ticks (20 ticks = 1 second)")
                .defineInRange("cooldown_ticks", 200, 0, Integer.MAX_VALUE);
        STAR_SWORD_ARROW_DAMAGE = SERVER_BUILDER.translation(translation(CATEGORY_STAR_SWORD, "arrow_damage"))
                .comment("Base damage dealt by the Star Projectile fired from the Star Sword")
                .defineInRange("arrow_damage", 8.0, 0.0, 1000.0);
        SERVER_BUILDER.pop();
    }

    private static boolean validateItemName(final Object obj) {
        return obj instanceof String itemName && BuiltInRegistries.ITEM.containsKey(Identifier.parse(itemName));
    }
}