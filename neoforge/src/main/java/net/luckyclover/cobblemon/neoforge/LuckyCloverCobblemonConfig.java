package net.luckyclover.cobblemon.neoforge;

import net.neoforged.neoforge.common.ModConfigSpec;

import java.util.List;

public class LuckyCloverCobblemonConfig {
    public static final ModConfigSpec SPEC;
    public static final ModConfigSpec.DoubleValue POKEMON_SPAWN_CHANCE;
    public static final ModConfigSpec.DoubleValue SHINY_CHANCE;
    public static final ModConfigSpec.IntValue MIN_LEVEL;
    public static final ModConfigSpec.IntValue MAX_LEVEL;
    public static final ModConfigSpec.BooleanValue ALLOW_LEGENDARIES;
    public static final ModConfigSpec.DoubleValue COBBLEMON_HAZARD_CHANCE;
    public static final ModConfigSpec.ConfigValue<List<? extends String>> POKEMON_BLACKLIST;

    static {
        ModConfigSpec.Builder builder = new ModConfigSpec.Builder();

        builder.comment("Cobblemon spawn settings for Lucky Clover: Cobblemon Edition").push("spawns");
        POKEMON_SPAWN_CHANCE = builder
                .comment("Chance of spawning a random wild Pokémon when using a Lucky Clover (instead of an item/hazard).",
                         "Default: 0.25 (25%).")
                .defineInRange("pokemonSpawnChance", 0.25, 0.0, 1.0);

        SHINY_CHANCE = builder
                .comment("Chance for a Pokémon spawned by a Lucky Clover to be Shiny.",
                         "Default: 0.02 (2%).")
                .defineInRange("shinyChance", 0.02, 0.0, 1.0);

        MIN_LEVEL = builder
                .comment("Minimum level of Pokémon spawned by a Lucky Clover.")
                .defineInRange("minLevel", 5, 1, 100);

        MAX_LEVEL = builder
                .comment("Maximum level of Pokémon spawned by a Lucky Clover.")
                .defineInRange("maxLevel", 35, 1, 100);

        ALLOW_LEGENDARIES = builder
                .comment("Allow Legendary, Mythical, and Ultra Beast Pokémon to be rolled.")
                .define("allowLegendaries", true);

        POKEMON_BLACKLIST = builder
                .comment("List of Pokémon species names or IDs (e.g. 'mewtwo' or 'cobblemon:mewtwo') that should never spawn.")
                .defineListAllowEmpty("pokemonBlacklist", List.of(), () -> "", obj -> obj instanceof String);
        builder.pop();

        builder.comment("Cobblemon hazard settings").push("hazards");
        COBBLEMON_HAZARD_CHANCE = builder
                .comment("Chance for a bad-luck trigger to spawn an angry Cobblemon hazard (Voltorb/Electrode/Koffing/Gastly) instead of a vanilla hazard.",
                         "Default: 0.35 (35%).")
                .defineInRange("cobblemonHazardChance", 0.35, 0.0, 1.0);
        builder.pop();

        SPEC = builder.build();
    }
}
