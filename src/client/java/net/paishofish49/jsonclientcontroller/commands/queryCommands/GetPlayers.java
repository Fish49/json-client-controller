package net.paishofish49.jsonclientcontroller.commands.queryCommands;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.paishofish49.jsonclientcontroller.ClientSocketConnection;
import net.paishofish49.jsonclientcontroller.commands.CommandHelpers;
import net.paishofish49.jsonclientcontroller.dataHelpers.ArgumentElement;
import net.paishofish49.jsonclientcontroller.dataHelpers.EntityHelpers;

public class GetPlayers extends QueryCommand {
    public GetPlayers(ClientSocketConnection clientSocketConnection, MinecraftClient client, ArgumentElement args, int syn) {
        super(clientSocketConnection, client, args, syn);
    }

    @Override
    protected JsonObject queryExecute() {
        JsonObject ret = new JsonObject();
        JsonArray players = new JsonArray();

        CommandHelpers.assertWorld(client);
        for (AbstractClientPlayerEntity player : client.world.getPlayers()) {
            players.add(EntityHelpers.playerToJson(player, client));
        }

        ret.add("players", players);
        return ret;
    }
}
