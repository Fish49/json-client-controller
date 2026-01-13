package net.paishofish49.jsonclientcontroller.commands.queryCommands;

import com.google.gson.JsonObject;
import net.minecraft.client.MinecraftClient;
import net.paishofish49.jsonclientcontroller.ClientSocketConnection;
import net.paishofish49.jsonclientcontroller.commands.CommandHelpers;
import net.paishofish49.jsonclientcontroller.dataHelpers.ArgumentElement;
import net.paishofish49.jsonclientcontroller.dataHelpers.MathHelpers;

public class GetLookAngle extends QueryCommand {
    public GetLookAngle(ClientSocketConnection clientSocketConnection, MinecraftClient client, ArgumentElement args, int syn) {
        super(clientSocketConnection, client, args, syn);
    }

    @Override
    protected JsonObject queryExecute() {
        JsonObject ret = new JsonObject();
        CommandHelpers.assertPlayer(client);
        ret.addProperty("pitch", MathHelpers.normalizePitch(client.player.getPitch()));
        ret.addProperty("yaw", MathHelpers.normalizeYaw(client.player.getYaw()));
        return ret;
    }
}
