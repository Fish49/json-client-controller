package net.paishofish49.jsonclientcontroller.commands.queryCommands;

import com.google.gson.JsonObject;
import net.minecraft.client.MinecraftClient;
import net.paishofish49.jsonclientcontroller.ClientSocketConnection;
import net.paishofish49.jsonclientcontroller.commands.CommandHelpers;
import net.paishofish49.jsonclientcontroller.dataHelpers.ArgumentElement;
import net.paishofish49.jsonclientcontroller.dataHelpers.MathHelpers;

public class GetPosition extends QueryCommand {
    public GetPosition(ClientSocketConnection clientSocketConnection, MinecraftClient client, ArgumentElement args, int syn) {
        super(clientSocketConnection, client, args, syn);
    }

    @Override
    protected JsonObject queryExecute() {
        JsonObject ret = new JsonObject();

        CommandHelpers.assertPlayer(client);

        ret.add("pos", MathHelpers.positionToJson(client.player.getPos()));
        ret.add("pos", MathHelpers.positionToJson(client.player.getEyePos()));
        CommandHelpers.assertWorld(client);
        ret.addProperty("dimension", client.world.getDimensionEntry().getIdAsString());
        return ret;
    }
}
