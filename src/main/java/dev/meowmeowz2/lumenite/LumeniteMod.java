package dev.meowmeowz2.lumenite;

import dev.meowmeowz2.lumenite.registry.ModBlocks;
import dev.meowmeowz2.lumenite.registry.ModItems;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;
import net.minecraft.world.gen.GenerationStep;
import net.minecraft.world.gen.feature.PlacedFeature;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class LumeniteMod implements ModInitializer {
    public static final String MOD_ID = "lumenite";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    private static final RegistryKey<PlacedFeature> LUMENITE_ORE_PLACED =
            RegistryKey.of(RegistryKeys.PLACED_FEATURE, Identifier.of(MOD_ID, "lumenite_ore"));

    @Override
    public void onInitialize() {
        ModItems.initialize();
        ModBlocks.initialize();

        BiomeModifications.addFeature(
                BiomeSelectors.foundInOverworld(),
                GenerationStep.Feature.UNDERGROUND_ORES,
                LUMENITE_ORE_PLACED
        );

        LOGGER.info("Lumenite Expansion initialized; Overworld Lumenite ore generation enabled.");
    }
}
