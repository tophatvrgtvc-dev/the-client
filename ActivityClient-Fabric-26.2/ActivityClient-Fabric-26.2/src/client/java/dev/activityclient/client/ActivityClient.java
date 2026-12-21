package dev.activityclient.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class ActivityClient implements ClientModInitializer {
    public static final String MOD_ID = "activityclient";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    private static boolean lastToggleKeyState = false;
    private static boolean menuOpen = false;

    @Override
    public void onInitializeClient() {
        ModuleRegistry.registerDefaults();

        // Right Shift toggles the framework's menu state.
        // The first build intentionally keeps the interaction simple while the
        // renderer is added and tested against the exact 26.2 client mappings.
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (client.getWindow() == null) return;

            boolean pressed = org.lwjgl.glfw.GLFW.glfwGetKey(
                client.getWindow().getWindow(),
                org.lwjgl.glfw.GLFW.GLFW_KEY_RIGHT_SHIFT
            ) == org.lwjgl.glfw.GLFW.GLFW_PRESS;

            if (pressed && !lastToggleKeyState) {
                menuOpen = !menuOpen;
                if (client.player != null) {
                    client.player.displayClientMessage(
                        net.minecraft.network.chat.Component.literal(
                            "Activity Client: " + (menuOpen ? "menu enabled" : "menu hidden")
                            + " | " + ModuleRegistry.enabledCount() + " modules enabled"
                        ),
                        false
                    );
                }
            }
            lastToggleKeyState = pressed;
        });

        LOGGER.info("Activity Client initialized. Right Shift toggles the menu state.");
    }

    public static boolean isMenuOpen() {
        return menuOpen;
    }
}
