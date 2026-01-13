package net.paishofish49.jsonclientcontroller.commands.voidCommands;

import net.minecraft.client.MinecraftClient;
import net.paishofish49.jsonclientcontroller.ClientSocketConnection;
import net.paishofish49.jsonclientcontroller.ServerContext;
import net.paishofish49.jsonclientcontroller.dataHelpers.ArgumentElement;

public class RemoveCommands extends VoidCommand {
    public RemoveCommands(ClientSocketConnection clientSocketConnection, MinecraftClient client, ArgumentElement args, int syn) {
        super(clientSocketConnection, client, args, syn);
    }

    @Override
    protected void voidExecute() {
        int target = args.easyGet("target", "integer").getAsInt();
        ServerContext.COMMAND_SCHEDULER.removeCommands(target);
    }
}
