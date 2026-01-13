package net.paishofish49.jsonclientcontroller.commands.voidCommands;

import net.minecraft.client.MinecraftClient;
import net.paishofish49.jsonclientcontroller.ClientSocketConnection;
import net.paishofish49.jsonclientcontroller.commands.CommandError;
import net.paishofish49.jsonclientcontroller.dataHelpers.ArgumentElement;

public class ChatCommandSend extends VoidCommand {
    public ChatCommandSend(ClientSocketConnection clientSocketConnection, MinecraftClient client, ArgumentElement args, int syn) {
        super(clientSocketConnection, client, args, syn);
    }

    @Override
    protected void voidExecute() {
        String commandString = args.easyGet("msg", "string").getAsString();
        if (client.getNetworkHandler() == null) {
            throw CommandError.CommandErrorType.NO_NETWORK_HANDLER.create();
        }
        client.getNetworkHandler().sendChatCommand(commandString);
    }
}
