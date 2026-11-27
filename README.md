# 🍀 Lucky Clover: Cobblemon Edition

![Minecraft Version](https://img.shields.io/badge/Minecraft-1.21.1-brightgreen.svg)
![Mod Loaders](https://img.shields.io/badge/Mod_Loaders-NeoForge_%7C_Fabric-orange.svg)
![Dependencies](https://img.shields.io/badge/Dependencies-Lucky_Clover_Reborn_%7C_Cobblemon-blue.svg)
![License](https://img.shields.io/badge/License-MIT-yellow.svg)
![Java](https://img.shields.io/badge/Java-21-red.svg)

**Lucky Clover: Cobblemon Edition** is an official **Cobblemon** addon for **Lucky Clover Reborn**.

With this addon installed, using a **Lucky Clover** can also summon random wild Pokémon (including a chance for **Shinies**!) and Cobblemon-themed hazard events—on top of rolling random items from Vanilla, Cobblemon, and all other installed mods!

---

## ✨ Features

- 🐾 **Random Wild Pokémon Spawns**: Each Lucky Clover activation has a configurable chance (`25%` by default) to spawn a random implemented Pokémon from Cobblemon instead of a regular item roll.
- ✨ **Shiny Chance**: Every Pokémon spawned by a Lucky Clover has a configurable chance (`2%` by default) to appear as a **Shiny** with celebratory particles and sound effects.
- 📊 **Configurable Level Range & Filters**: Customize minimum/maximum levels (`5–35` by default), toggle Legendary/Mythical/Ultra Beast spawns, or blacklist specific species for modpack balancing.
- 💥 **Cobblemon Hazard Events**: Bad-luck triggers have a configurable chance (`35%` by default) to spawn an angry wild **Voltorb**, **Electrode**, **Koffing**, or **Gastly** instead of a vanilla hazard.
- 🎲 **Full Item Compatibility**: Non-Pokémon rolls continue to use Lucky Clover Reborn's dynamic registry pool—dropping items from Vanilla, Cobblemon (Poké Balls, Apricorns, Rare Candies, Evolution Stones, etc.), and any other mods in your pack.
- 🌐 **Translations**: Built-in support for English (`en_us`) and Brazilian Portuguese (`pt_br`).

---

## 📦 Requirements

- **Minecraft**: `1.21.1` (Java 21)
- **Mod Loader**: **NeoForge** or **Fabric** (+ Fabric API on Fabric)
- **Required Mods**:
  - **Lucky Clover Reborn** `1.2.0` or newer
  - **Cobblemon** `1.6.0` or newer

---

## ⚙️ Configuration Guide

The addon automatically generates a configuration file for both mod loaders:
- **NeoForge**: `config/lucky_clover_cobblemon-common.toml`
- **Fabric**: `config/lucky_clover_cobblemon.json`

```toml
# Cobblemon spawn settings for Lucky Clover: Cobblemon Edition
[spawns]
    # Chance of spawning a random wild Pokémon when using a Lucky Clover (instead of an item/hazard).
    # Default: 0.25 (25%).
    # Range: 0.0 ~ 1.0
    pokemonSpawnChance = 0.25

    # Chance for a Pokémon spawned by a Lucky Clover to be Shiny.
    # Default: 0.02 (2%).
    # Range: 0.0 ~ 1.0
    shinyChance = 0.02

    # Minimum level of Pokémon spawned by a Lucky Clover.
    # Range: 1 ~ 100
    minLevel = 5

    # Maximum level of Pokémon spawned by a Lucky Clover.
    # Range: 1 ~ 100
    maxLevel = 35

    # Allow Legendary, Mythical, and Ultra Beast Pokémon to be rolled.
    allowLegendaries = true

    # List of Pokémon species names or IDs (e.g. 'mewtwo' or 'cobblemon:mewtwo') that should never spawn.
    pokemonBlacklist = []

# Cobblemon hazard settings
[hazards]
    # Chance for a bad-luck trigger to spawn an angry Cobblemon hazard (Voltorb/Electrode/Koffing/Gastly) instead of a vanilla hazard.
    # Default: 0.35 (35%).
    # Range: 0.0 ~ 1.0
    cobblemonHazardChance = 0.35
```

---

## 🛠️ Building from Source

> **Note**: Make sure `Lucky Clover Reborn` (`1.21.1-1.2.0+`) is published to Maven Local (`./gradlew publishToMavenLocal`) before building this addon.

```bash
git clone https://github.com/GabehEPW/Lucky-Clover-Reborn-Cobblemon-Edition.git
cd Lucky-Clover-Reborn-Cobblemon-Edition
./gradlew build
```

The compiled `.jar` files will be generated in:
- `neoforge/build/libs/lucky_clover_cobblemon-neoforge-1.21.1-1.0.0.jar`
- `fabric/build/libs/lucky_clover_cobblemon-fabric-1.21.1-1.0.0.jar`

---

## 📜 License

This project is licensed under the **MIT License**.

Copyright © 2026 **GabehEPW**
