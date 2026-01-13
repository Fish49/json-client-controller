package net.paishofish49.jsonclientcontroller;

import net.minecraft.client.MinecraftClient;
import net.paishofish49.jsonclientcontroller.commands.commandScheduler.CommandScheduler;

public class ServerContext {
    public static final CommandScheduler COMMAND_SCHEDULER = new CommandScheduler();
    public static final MinecraftClient MINECRAFT_CLIENT = MinecraftClient.getInstance();
}
