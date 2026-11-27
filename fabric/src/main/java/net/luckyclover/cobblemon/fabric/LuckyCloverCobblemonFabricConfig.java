package net.luckyclover.cobblemon.fabric;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import net.fabricmc.loader.api.FabricLoader;
import net.luckyclover.cobblemon.LuckyCloverCobblemon;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public final class LuckyCloverCobblemonFabricConfig {
    private static final Logger LOGGER = LoggerFactory.getLogger(LuckyCloverCobblemonFabricConfig.class);
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final Path CONFIG_PATH = FabricLoader.getInstance()
            .getConfigDir()
            .resolve("lucky_clover_cobblemon.json");

    public double pokemonSpawnChance = 0.25;
    public double shinyChance = 0.02;
    public int minLevel = 5;
    public int maxLevel = 35;
    public boolean allowLegendaries = true;
    public List<String> pokemonBlacklist = List.of();
    public double cobblemonHazardChance = 0.35;

    public static void loadAndBind() {
        LuckyCloverCobblemonFabricConfig config = load();

        LuckyCloverCobblemon.pokemonSpawnChanceSupplier = () -> clamp(config.pokemonSpawnChance, 0.0, 1.0);
        LuckyCloverCobblemon.shinyChanceSupplier = () -> clamp(config.shinyChance, 0.0, 1.0);
        LuckyCloverCobblemon.minLevelSupplier = () -> Math.max(1, Math.min(100, config.minLevel));
        LuckyCloverCobblemon.maxLevelSupplier = () -> Math.max(1, Math.min(100, config.maxLevel));
        LuckyCloverCobblemon.allowLegendariesSupplier = () -> config.allowLegendaries;
        LuckyCloverCobblemon.pokemonBlacklistSupplier = () -> config.pokemonBlacklist != null ? config.pokemonBlacklist : List.of();
        LuckyCloverCobblemon.cobblemonHazardChanceSupplier = () -> clamp(config.cobblemonHazardChance, 0.0, 1.0);
    }

    private static LuckyCloverCobblemonFabricConfig load() {
        if (Files.exists(CONFIG_PATH)) {
            try (Reader reader = Files.newBufferedReader(CONFIG_PATH)) {
                LuckyCloverCobblemonFabricConfig loaded = GSON.fromJson(reader, LuckyCloverCobblemonFabricConfig.class);
                if (loaded != null) {
                    save(loaded);
                    return loaded;
                }
            } catch (Exception e) {
                LOGGER.warn("Failed to read {}, using defaults: {}", CONFIG_PATH, e.getMessage());
            }
        }

        LuckyCloverCobblemonFabricConfig defaults = new LuckyCloverCobblemonFabricConfig();
        save(defaults);
        return defaults;
    }

    private static void save(LuckyCloverCobblemonFabricConfig config) {
        try {
            Files.createDirectories(CONFIG_PATH.getParent());
            try (Writer writer = Files.newBufferedWriter(CONFIG_PATH)) {
                GSON.toJson(config, writer);
            }
        } catch (IOException e) {
            LOGGER.warn("Failed to write {}: {}", CONFIG_PATH, e.getMessage());
        }
    }

    private static double clamp(double value, double min, double max) {
        return Math.max(min, Math.min(max, value));
    }
}
