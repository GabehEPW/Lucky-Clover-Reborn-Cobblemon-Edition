package net.luckyclover.cobblemon.neoforge;

import net.luckyclover.cobblemon.LuckyCloverCobblemon;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;

@Mod(LuckyCloverCobblemon.MOD_ID)
public final class LuckyCloverCobblemonNeoForge {
    public LuckyCloverCobblemonNeoForge(ModContainer modContainer) {
        modContainer.registerConfig(ModConfig.Type.COMMON, LuckyCloverCobblemonConfig.SPEC);

        LuckyCloverCobblemon.pokemonSpawnChanceSupplier = LuckyCloverCobblemonConfig.POKEMON_SPAWN_CHANCE::get;
        LuckyCloverCobblemon.shinyChanceSupplier = LuckyCloverCobblemonConfig.SHINY_CHANCE::get;
        LuckyCloverCobblemon.minLevelSupplier = LuckyCloverCobblemonConfig.MIN_LEVEL::get;
        LuckyCloverCobblemon.maxLevelSupplier = LuckyCloverCobblemonConfig.MAX_LEVEL::get;
        LuckyCloverCobblemon.allowLegendariesSupplier = LuckyCloverCobblemonConfig.ALLOW_LEGENDARIES::get;
        LuckyCloverCobblemon.cobblemonHazardChanceSupplier = LuckyCloverCobblemonConfig.COBBLEMON_HAZARD_CHANCE::get;
        LuckyCloverCobblemon.pokemonBlacklistSupplier = LuckyCloverCobblemonConfig.POKEMON_BLACKLIST::get;

        LuckyCloverCobblemon.init();
    }
}
