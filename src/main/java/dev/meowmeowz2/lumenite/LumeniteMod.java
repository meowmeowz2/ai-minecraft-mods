package dev.meowmeowz2.lumenite;

import dev.meowmeowz2.lumenite.registry.ModBlocks;
import dev.meowmeowz2.lumenite.registry.ModItems;
import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class LumeniteMod implements ModInitializer {
    public static final String MOD_ID = "lumenite";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        ModItems.initialize();
        ModBlocks.initialize();
        LOGGER.info("Lumenite Expansion initialized.");
    }
}
