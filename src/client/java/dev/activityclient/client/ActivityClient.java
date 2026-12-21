package dev.activityclient.client;

import net.fabricmc.api.ClientModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class ActivityClient implements ClientModInitializer {
    public static final String MOD_ID = "activityclient";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    private static boolean menuOpen = false;

    @Override
    public void onInitializeClient() {
        ModuleRegistry.registerDefaults();
        LOGGER.info("Activity Client framework initialized with {} modules.", ModuleRegistry.all().size());
    }

    public static boolean isMenuOpen() {
        return menuOpen;
    }

    public static void setMenuOpen(boolean open) {
        menuOpen = open;
    }
}
