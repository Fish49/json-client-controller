package net.paishofish49.jsonclientcontroller.commands.voidCommands;

import net.minecraft.client.MinecraftClient;
import net.minecraft.command.argument.EntityAnchorArgumentType;
import net.paishofish49.jsonclientcontroller.ClientSocketConnection;
import net.paishofish49.jsonclientcontroller.commands.CommandHelpers;
import net.paishofish49.jsonclientcontroller.dataHelpers.ArgumentElement;
import net.paishofish49.jsonclientcontroller.dataHelpers.MathHelpers;

public class LookAt extends VoidCommand {
    public LookAt(ClientSocketConnection clientSocketConnection, MinecraftClient client, ArgumentElement args, int syn) {
        super(clientSocketConnection, client, args, syn);
    }

    @Override
    protected void voidExecute() {
        ArgumentElement target = args.get("target", "array");
        CommandHelpers.assertPlayer(client);
        client.player.lookAt(EntityAnchorArgumentType.EntityAnchor.EYES, MathHelpers.jsonToPosition(target));
    }
}
