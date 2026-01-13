package net.paishofish49.jsonclientcontroller.commands.queryCommands;

import com.google.gson.JsonObject;
import net.minecraft.client.MinecraftClient;
import net.paishofish49.jsonclientcontroller.ClientSocketConnection;
import net.paishofish49.jsonclientcontroller.commands.CommandHelpers;
import net.paishofish49.jsonclientcontroller.dataHelpers.ArgumentElement;
import net.paishofish49.jsonclientcontroller.dataHelpers.MathHelpers;

public class GetUUID extends QueryCommand {
    public GetUUID(ClientSocketConnection clientSocketConnection, MinecraftClient client, ArgumentElement args, int syn) {
        super(clientSocketConnection, client, args, syn);
    }

    @Override
    protected JsonObject queryExecute() {
        JsonObject ret = new JsonObject();
        CommandHelpers.assertPlayer(client);
        ret.add("uuid", MathHelpers.jsonArrayFromUUID(client.player.getUuid()));
        return ret;
    }
}
