package com.yournamehere.hytale.plugin.listeners;

import com.hypixel.hytale.server.core.event.events.player.PlayerChatEvent;
import com.yournamehere.hytale.plugin.formatter.MinecraftChatFormatter;

/**
 * Executes when player types something in chat
 */
public class PlayerChatListener {
    private static final MinecraftChatFormatter FORMATTER = new MinecraftChatFormatter();

    public static void onPlayerChat(PlayerChatEvent event) {
        event.setFormatter(FORMATTER);
    }
}