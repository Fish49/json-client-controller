package net.paishofish49.jsonclientcontroller.commands.voidCommands;

import net.minecraft.client.MinecraftClient;
import net.paishofish49.jsonclientcontroller.ClientSocketConnection;
import net.paishofish49.jsonclientcontroller.commands.CommandHelpers;
import net.paishofish49.jsonclientcontroller.dataHelpers.ArgumentElement;
import net.paishofish49.jsonclientcontroller.dataHelpers.MathHelpers;

public class SetVelocity extends VoidCommand {
    public SetVelocity(ClientSocketConnection clientSocketConnection, MinecraftClient client, ArgumentElement args, int syn) {
        super(clientSocketConnection, client, args, syn);
    }

    @Override
    protected void voidExecute() {
        ArgumentElement vel = args.get("velocity", "array");
        CommandHelpers.assertPlayer(client);
        client.player.setVelocity(MathHelpers.jsonToPosition(vel));

        if (args.has("velocityAdd", "array")) {
            ArgumentElement velAdd = args.get("velocity", "array");
            client.player.addVelocity(MathHelpers.jsonToPosition(velAdd));
        }
    }
}
