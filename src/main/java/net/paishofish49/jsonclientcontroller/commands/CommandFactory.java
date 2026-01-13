package net.paishofish49.jsonclientcontroller.commands;

import net.minecraft.client.MinecraftClient;
import net.paishofish49.jsonclientcontroller.ClientSocketConnection;
import net.paishofish49.jsonclientcontroller.dataHelpers.ArgumentElement;

@FunctionalInterface
public interface CommandFactory<C extends Command> {
    C create(ClientSocketConnection clientSocketConnection, ArgumentElement args, int syn);
}
