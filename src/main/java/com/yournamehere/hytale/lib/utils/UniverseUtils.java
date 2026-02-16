package com.yournamehere.hytale.lib.utils;

import com.hypixel.hytale.server.core.universe.Universe;

public class UniverseUtils {
    public static void executeWorld(Runnable task) {
        Universe.get().getDefaultWorld().execute(task);
    }
}
