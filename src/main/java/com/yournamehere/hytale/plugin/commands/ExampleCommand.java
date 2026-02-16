package com.yournamehere.hytale.plugin.commands;

import com.hypixel.hytale.server.core.Message;
import com.hypixel.hytale.server.core.command.system.CommandContext;
import com.hypixel.hytale.server.core.command.system.basecommands.CommandBase;
import com.hypixel.hytale.server.core.entity.entities.Player;
import com.hypixel.hytale.server.core.inventory.Inventory;

import javax.annotation.Nonnull;

public class ExampleCommand extends CommandBase {
    public ExampleCommand() {
        super("example", "Prints a message in chat");
    }

    @Override
    protected void executeSync(@Nonnull CommandContext context) {
        if(!context.isPlayer()) {
            return;
        }

        Player player = (Player)context.sender();

        player.sendMessage(Message.raw("Hello World"));
    }
}
