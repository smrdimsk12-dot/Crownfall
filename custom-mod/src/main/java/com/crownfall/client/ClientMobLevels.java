package com.crownfall.client;

import it.unimi.dsi.fastutil.ints.Int2IntOpenHashMap;

/** Client-side copy of the levels the server sent (entity id -> level). Display only. */
public final class ClientMobLevels {
    private static final Int2IntOpenHashMap LEVELS = new Int2IntOpenHashMap();

    private ClientMobLevels() {}

    public static void set(int entityId, int level) {
        LEVELS.put(entityId, level);
    }

    public static int get(int entityId) {
        return LEVELS.getOrDefault(entityId, 0);
    }

    public static void remove(int entityId) {
        LEVELS.remove(entityId);
    }

    public static void clear() {
        LEVELS.clear();
    }
}
