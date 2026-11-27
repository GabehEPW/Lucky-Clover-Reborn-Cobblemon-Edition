package net.luckyclover.cobblemon;

import com.cobblemon.mod.common.api.pokemon.PokemonProperties;
import com.cobblemon.mod.common.api.pokemon.PokemonSpecies;
import com.cobblemon.mod.common.entity.pokemon.PokemonEntity;
import com.cobblemon.mod.common.pokemon.Species;
import net.luckyclover.api.LuckyCloverEvents;
import net.luckyclover.item.LuckyCloverItem;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.random.Random;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.function.BooleanSupplier;
import java.util.function.DoubleSupplier;
import java.util.function.IntSupplier;
import java.util.function.Supplier;

public final class LuckyCloverCobblemon {
    public static final String MOD_ID = "lucky_clover_cobblemon";
    private static final Logger LOGGER = LoggerFactory.getLogger(LuckyCloverCobblemon.class);

    // Config suppliers (bound to TOML config on NeoForge; defaults on Fabric)
    public static DoubleSupplier pokemonSpawnChanceSupplier = () -> 0.25;
    public static DoubleSupplier shinyChanceSupplier = () -> 0.02;
    public static IntSupplier minLevelSupplier = () -> 5;
    public static IntSupplier maxLevelSupplier = () -> 35;
    public static BooleanSupplier allowLegendariesSupplier = () -> true;
    public static DoubleSupplier cobblemonHazardChanceSupplier = () -> 0.35;
    public static Supplier<List<? extends String>> pokemonBlacklistSupplier = List::of;

    private LuckyCloverCobblemon() {
    }

    public static void init() {
        LuckyCloverEvents.registerBeforeRoll(LuckyCloverCobblemon::handleBeforeRoll);
        LuckyCloverEvents.registerBadLuck(LuckyCloverCobblemon::handleBadLuck);
        LOGGER.info("Lucky Clover: Cobblemon Edition initialized!");
    }

    private static boolean handleBeforeRoll(LuckyCloverEvents.CloverContext context) {
        double spawnChance = pokemonSpawnChanceSupplier.getAsDouble();
        if (spawnChance <= 0.0 || context.random().nextDouble() >= spawnChance) {
            return false;
        }

        return spawnRandomPokemon(context);
    }

    private static boolean handleBadLuck(LuckyCloverEvents.CloverContext context) {
        double hazardChance = cobblemonHazardChanceSupplier.getAsDouble();
        if (hazardChance <= 0.0 || context.random().nextDouble() >= hazardChance) {
            return false;
        }

        return spawnHazardPokemon(context);
    }

    private static boolean spawnRandomPokemon(LuckyCloverEvents.CloverContext context) {
        ServerWorld world = context.world();
        Random random = context.random();
        Vec3d pos = context.spawnVec();

        boolean allowLegendaries = allowLegendariesSupplier.getAsBoolean();
        Set<String> blacklist = new HashSet<>();
        for (String entry : pokemonBlacklistSupplier.get()) {
            blacklist.add(entry.toLowerCase());
        }

        List<Species> candidates = PokemonSpecies.INSTANCE.getImplemented().stream()
                .filter(species -> {
                    String id = species.getResourceIdentifier().toString().toLowerCase();
                    String name = species.getName().toLowerCase();
                    if (blacklist.contains(id) || blacklist.contains(name)) {
                        return false;
                    }
                    if (!allowLegendaries && isLegendaryOrMythical(species)) {
                        return false;
                    }
                    return true;
                })
                .toList();

        if (candidates.isEmpty()) {
            return false;
        }

        Species chosen = candidates.get(random.nextInt(candidates.size()));
        int minLvl = Math.max(1, minLevelSupplier.getAsInt());
        int maxLvl = Math.max(minLvl, maxLevelSupplier.getAsInt());
        int level = minLvl + random.nextInt(maxLvl - minLvl + 1);
        boolean shiny = random.nextDouble() < shinyChanceSupplier.getAsDouble();

        String propsString = chosen.getResourceIdentifier().getPath()
                + " level=" + level
                + (shiny ? " shiny=yes" : "");

        try {
            PokemonProperties props = PokemonProperties.Companion.parse(propsString);
            PokemonEntity entity = props.createEntity(world);
            entity.refreshPositionAndAngles(pos.x, pos.y, pos.z, random.nextFloat() * 360f, 0f);
            world.spawnEntity(entity);

            LuckyCloverItem.spawnLuckyEffects(world, pos);
            if (shiny) {
                world.spawnParticles(ParticleTypes.TOTEM_OF_UNDYING, pos.x, pos.y + 0.5, pos.z, 16, 0.4, 0.4, 0.4, 0.1);
                world.playSound(null, pos.x, pos.y, pos.z, SoundEvents.UI_TOAST_CHALLENGE_COMPLETE, SoundCategory.PLAYERS, 0.6f, 1.2f);
            }

            PlayerEntity player = context.player();
            if (player != null) {
                String key = shiny
                        ? "message.lucky_clover_cobblemon.shiny_spawned"
                        : "message.lucky_clover_cobblemon.pokemon_spawned";
                player.sendMessage(
                        Text.translatable(key, chosen.getTranslatedName(), level)
                                .formatted(shiny ? Formatting.GOLD : Formatting.GREEN),
                        true
                );
            }

            return true;
        } catch (Throwable t) {
            LOGGER.warn("Failed to spawn Cobblemon species {}: {}", chosen.getName(), t.getMessage());
            return false;
        }
    }

    private static boolean spawnHazardPokemon(LuckyCloverEvents.CloverContext context) {
        ServerWorld world = context.world();
        Random random = context.random();
        Vec3d pos = context.spawnVec();

        String[] hazardSpecies = {"voltorb", "electrode", "koffing", "gastly"};
        String chosen = hazardSpecies[random.nextInt(hazardSpecies.length)];
        int level = Math.max(15, maxLevelSupplier.getAsInt());

        try {
            PokemonProperties props = PokemonProperties.Companion.parse(chosen + " level=" + level);
            PokemonEntity entity = props.createEntity(world);
            entity.refreshPositionAndAngles(pos.x, pos.y, pos.z, random.nextFloat() * 360f, 0f);
            world.spawnEntity(entity);

            world.playSound(null, pos.x, pos.y, pos.z, SoundEvents.ENTITY_CREEPER_PRIMED, SoundCategory.HOSTILE, 0.8f, 1.1f);
            world.spawnParticles(ParticleTypes.SMOKE, pos.x, pos.y + 0.4, pos.z, 10, 0.3, 0.3, 0.3, 0.03);

            PlayerEntity player = context.player();
            if (player != null) {
                player.sendMessage(
                        Text.translatable("message.lucky_clover_cobblemon.hazard_voltorb", entity.getName(), level)
                                .formatted(Formatting.RED),
                        true
                );
            }

            return true;
        } catch (Throwable t) {
            LOGGER.warn("Failed to spawn Cobblemon hazard {}: {}", chosen, t.getMessage());
            return false;
        }
    }

    private static boolean isLegendaryOrMythical(Species species) {
        Set<String> labels = species.getLabels();
        return labels.contains("legendary") || labels.contains("mythical") || labels.contains("ultra_beast");
    }
}
