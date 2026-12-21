package dev.activityclient.client;

import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;

public final class ModuleRegistry {
    private static final Map<String, ClientModule> MODULES = new LinkedHashMap<>();

    private ModuleRegistry() {}

    public static void registerDefaults() {
        register(new ClientModule("Player ESP", "Visible players only"));
        register(new ClientModule("Mob ESP", "Visible mobs only"));
        register(new ClientModule("Item ESP", "Dropped items in view"));
        register(new ClientModule("Chest ESP", "Visible containers only"));
        register(new ClientModule("Storage ESP", "Visible storage blocks only"));
        register(new ClientModule("Ore ESP", "Exposed ores only"));
        register(new ClientModule("Tracers", "Visible entities only"));
        register(new ClientModule("Waypoint ESP", "Saved waypoint markers"));
        register(new ClientModule("Activity HUD", "Local activity and coordinates"));
        register(new ClientModule("Chunk Activity", "Chunks with activity observed normally"));
    }

    public static void register(ClientModule module) {
        MODULES.put(module.name(), module);
    }

    public static Collection<ClientModule> all() {
        return MODULES.values();
    }

    public static int enabledCount() {
        return (int) MODULES.values().stream().filter(ClientModule::enabled).count();
    }

    public static ClientModule get(String name) {
        return MODULES.get(name);
    }
}
