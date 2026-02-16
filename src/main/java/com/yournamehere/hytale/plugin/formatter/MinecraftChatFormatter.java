package com.yournamehere.hytale.plugin.formatter;

import javax.annotation.Nonnull;
import com.hypixel.hytale.server.core.Message;
import com.hypixel.hytale.server.core.event.events.player.PlayerChatEvent.Formatter;
import com.hypixel.hytale.server.core.universe.PlayerRef;
import java.awt.Color;

/**
 * Formats chat messages like vanilla Minceraft messages
 */
public class MinecraftChatFormatter implements Formatter {
    @Override
    @Nonnull
    public Message format(@Nonnull PlayerRef playerRef, @Nonnull String message) {
        return Message.join(
                Message.raw("<" + playerRef.getUsername() + ">").color(Color.white),
                Message.raw(message).color(Color.white));
    }
}
