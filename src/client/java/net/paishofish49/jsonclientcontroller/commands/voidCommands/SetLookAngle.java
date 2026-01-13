package net.paishofish49.jsonclientcontroller.commands.voidCommands;

import net.minecraft.client.MinecraftClient;
import net.paishofish49.jsonclientcontroller.ClientSocketConnection;
import net.paishofish49.jsonclientcontroller.commands.CommandHelpers;
import net.paishofish49.jsonclientcontroller.dataHelpers.ArgumentElement;
import net.paishofish49.jsonclientcontroller.dataHelpers.MathHelpers;

public class SetLookAngle extends VoidCommand {
    public SetLookAngle(ClientSocketConnection clientSocketConnection, MinecraftClient client, ArgumentElement args, int syn) {
        super(clientSocketConnection, client, args, syn);
    }

    @Override
    protected void voidExecute() {
        CommandHelpers.assertPlayer(client);

        if (args.has("pitch", "float")) {
            float pitch = args.easyGet("pitch", "float").getAsFloat();
            client.player.setPitch(MathHelpers.normalizePitch(pitch));
        }
        if (args.has("yaw", "float")) {
            float yaw = args.easyGet("yaw", "float").getAsFloat();
            client.player.setYaw(MathHelpers.normalizeYaw(yaw));
        }

    }
}
