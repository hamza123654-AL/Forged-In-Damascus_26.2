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

    public static final String CATEGORY_DYNAMITE = "dynamite";
    public static ModConfigSpec.DoubleValue DYNAMITE_EXPLOSION_POWER;

    public static final String CATEGORY_EXPLOSIVE_SPEAR = "explosive_spear";
    public static ModConfigSpec.DoubleValue EXPLOSIVE_SPEAR_BASE_EXPLOSION_POWER;
    public static ModConfigSpec.DoubleValue EXPLOSIVE_SPEAR_DAMAGE_TO_POWER_RATIO;
    public static ModConfigSpec.DoubleValue EXPLOSIVE_SPEAR_MAX_EXPLOSION_POWER;
    public static ModConfigSpec.DoubleValue EXPLOSIVE_SPEAR_KNOCKBACK_STRENGTH;

    public static final String CATEGORY_AQUATIC_SPEAR = "aquatic_spear";
    public static ModConfigSpec.DoubleValue AQUATIC_SPEAR_UNDERWATER_DAMAGE_BONUS_PERCENT;
    public static ModConfigSpec.DoubleValue AQUATIC_SPEAR_ACCELERATION;
    public static ModConfigSpec.IntValue AQUATIC_SPEAR_DURABILITY_COST_PER_SECOND;

    public static final String CATEGORY_SPONGE_BALL = "sponge_ball";
    public static ModConfigSpec.IntValue SPONGE_BALL_ABSORPTION_RADIUS;
    public static ModConfigSpec.IntValue SPONGE_BALL_MAX_ABSORBED_WATER;

    public static void register(ModContainer container) {
        combatConfig();
        flamingSwordConfig();
        flamingPickaxeConfig();
        starSwordConfig();
        dynamiteConfig();
        explosiveSpearConfig();
        aquaticSpearConfig();
        spongeBallConfig();
        SERVER_CONFIG = SERVER_BUILDER.build();
        container.registerConfig(ModConfig.Type.SERVER, SERVER_CONFIG);
    }

    private static String translation(String category, String key) {
        return key == null ? TRANSLATION_PREFIX + category : TRANSLATION_PREFIX + category + "." + key;
    }

    private static void combatConfig() {
        SERVER_BUILDER.translation(translation(CATEGORY_COMBAT, null))
                .comment("Settings shared by all fire-based weapons (Flaming Damascus Sword, Flaming Damascus Steel Pickaxe, Molotov Cocktail)")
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

    private static void dynamiteConfig() {
        SERVER_BUILDER.translation(translation(CATEGORY_DYNAMITE, null))
                .comment("Dynamite settings")
                .push(CATEGORY_DYNAMITE);
        DYNAMITE_EXPLOSION_POWER = SERVER_BUILDER.translation(translation(CATEGORY_DYNAMITE, "explosion_power"))
                .comment("Explosion power of thrown Dynamite (for reference, vanilla TNT is 4.0)")
                .defineInRange("explosion_power", 4.0, 0.0, 100.0);
        SERVER_BUILDER.pop();
    }

    private static void explosiveSpearConfig() {
        SERVER_BUILDER.translation(translation(CATEGORY_EXPLOSIVE_SPEAR, null))
                .comment("Explosive Damascus Steel Spear settings. The spear's charge attack explodes on hit: " +
                        "the explosion never breaks blocks, never destroys dropped items, and never damages the wielder.")
                .push(CATEGORY_EXPLOSIVE_SPEAR);
        EXPLOSIVE_SPEAR_BASE_EXPLOSION_POWER = SERVER_BUILDER.translation(translation(CATEGORY_EXPLOSIVE_SPEAR, "base_explosion_power"))
                .comment("Explosion power with a charge attack that deals 0 damage (a fresh, un-scaled explosion)")
                .defineInRange("base_explosion_power", 1.5, 0.0, 100.0);
        EXPLOSIVE_SPEAR_DAMAGE_TO_POWER_RATIO = SERVER_BUILDER.translation(translation(CATEGORY_EXPLOSIVE_SPEAR, "damage_to_power_ratio"))
                .comment("Additional explosion power granted per point of charge-attack damage dealt")
                .defineInRange("damage_to_power_ratio", 0.15, 0.0, 10.0);
        EXPLOSIVE_SPEAR_MAX_EXPLOSION_POWER = SERVER_BUILDER.translation(translation(CATEGORY_EXPLOSIVE_SPEAR, "max_explosion_power"))
                .comment("Hard cap on explosion power, regardless of how much charge damage was dealt")
                .defineInRange("max_explosion_power", 6.0, 0.0, 100.0);
        EXPLOSIVE_SPEAR_KNOCKBACK_STRENGTH = SERVER_BUILDER.translation(translation(CATEGORY_EXPLOSIVE_SPEAR, "knockback_strength"))
                .comment("How hard the explosion launches nearby entities away from its center")
                .defineInRange("knockback_strength", 1.2, 0.0, 10.0);
        SERVER_BUILDER.pop();
    }

    private static void aquaticSpearConfig() {
        SERVER_BUILDER.translation(translation(CATEGORY_AQUATIC_SPEAR, null))
                .comment("Aquatic Damascus Steel Spear settings. Charging underwater accelerates the wielder " +
                        "in their look direction and grants bonus damage, at the cost of durability.")
                .push(CATEGORY_AQUATIC_SPEAR);
        AQUATIC_SPEAR_UNDERWATER_DAMAGE_BONUS_PERCENT = SERVER_BUILDER.translation(translation(CATEGORY_AQUATIC_SPEAR, "underwater_damage_bonus_percent"))
                .comment("Percentage damage bonus applied to the charge attack while underwater (e.g. 25 = +25% damage)")
                .defineInRange("underwater_damage_bonus_percent", 25.0, 0.0, 1000.0);
        AQUATIC_SPEAR_ACCELERATION = SERVER_BUILDER.translation(translation(CATEGORY_AQUATIC_SPEAR, "acceleration"))
                .comment("Velocity added per tick, in the player's look direction, while charging underwater")
                .defineInRange("acceleration", 0.10, 0.0, 5.0);
        AQUATIC_SPEAR_DURABILITY_COST_PER_SECOND = SERVER_BUILDER.translation(translation(CATEGORY_AQUATIC_SPEAR, "durability_cost_per_second"))
                .comment("Durability damage taken by the spear for every full second spent accelerating underwater")
                .defineInRange("durability_cost_per_second", 1, 0, 100);
        SERVER_BUILDER.pop();
    }

    private static void spongeBallConfig() {
        SERVER_BUILDER.translation(translation(CATEGORY_SPONGE_BALL, null))
                .comment("Sponge Ball settings. While flying, it absorbs (removes) nearby water blocks until it " +
                        "either hits its absorption cap or hits a block, then falls as a Wet Sponge Ball item.")
                .push(CATEGORY_SPONGE_BALL);
        SPONGE_BALL_ABSORPTION_RADIUS = SERVER_BUILDER.translation(translation(CATEGORY_SPONGE_BALL, "absorption_radius"))
                .comment("Radius (in blocks) around the ball, checked every tick, for water blocks to absorb")
                .defineInRange("absorption_radius", 2, 1, 8);
        SPONGE_BALL_MAX_ABSORBED_WATER = SERVER_BUILDER.translation(translation(CATEGORY_SPONGE_BALL, "max_absorbed_water"))
                .comment("Maximum total number of water blocks the ball can absorb before it converts to a Wet Sponge Ball")
                .defineInRange("max_absorbed_water", 96, 1, 100000);
        SERVER_BUILDER.pop();
    }

    private static boolean validateItemName(final Object obj) {
        return obj instanceof String itemName && BuiltInRegistries.ITEM.containsKey(Identifier.parse(itemName));
    }
}