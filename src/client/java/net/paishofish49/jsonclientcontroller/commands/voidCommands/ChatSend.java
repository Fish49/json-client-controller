package net.paishofish49.jsonclientcontroller.commands.voidCommands;

import net.minecraft.client.MinecraftClient;
import net.paishofish49.jsonclientcontroller.ClientSocketConnection;
import net.paishofish49.jsonclientcontroller.commands.CommandError;
import net.paishofish49.jsonclientcontroller.commands.CommandHelpers;
import net.paishofish49.jsonclientcontroller.dataHelpers.ArgumentElement;

public class ChatSend extends VoidCommand {
    public ChatSend(ClientSocketConnection clientSocketConnection, MinecraftClient client, ArgumentElement args, int syn) {
        super(clientSocketConnection, client, args, syn);
    }

    protected void voidExecute() {
        CommandHelpers.assertWorld(client);
        if (client.getNetworkHandler() == null) {
            throw CommandError.CommandErrorType.NO_NETWORK_HANDLER.create();
        }
        client.getNetworkHandler().sendChatMessage(args.easyGet("msg", "string").getAsString());
    }
}
