package com.example.examplemod;

import net.fabricmc.api.ClientModInitializer;

public final class ExampleModClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        ExampleMod.LOGGER.info("Example Mod client initialized!");
        // Register keybindings, renderers, screens, and other client-only content here.
    }
}
