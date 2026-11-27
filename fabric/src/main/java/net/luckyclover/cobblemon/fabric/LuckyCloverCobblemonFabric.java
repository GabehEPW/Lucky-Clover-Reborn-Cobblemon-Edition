package net.luckyclover.cobblemon.fabric;

import net.fabricmc.api.ModInitializer;
import net.luckyclover.cobblemon.LuckyCloverCobblemon;

public final class LuckyCloverCobblemonFabric implements ModInitializer {
    @Override
    public void onInitialize() {
        LuckyCloverCobblemonFabricConfig.loadAndBind();
        LuckyCloverCobblemon.init();
    }
}
