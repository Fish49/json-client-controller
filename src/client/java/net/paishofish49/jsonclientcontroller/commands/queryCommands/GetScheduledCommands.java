package net.paishofish49.jsonclientcontroller.commands.queryCommands;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import net.minecraft.client.MinecraftClient;
import net.paishofish49.jsonclientcontroller.ClientSocketConnection;
import net.paishofish49.jsonclientcontroller.ServerContext;
import net.paishofish49.jsonclientcontroller.dataHelpers.ArgumentElement;

import java.util.ArrayList;

public class GetScheduledCommands extends QueryCommand{
    public GetScheduledCommands(ClientSocketConnection clientSocketConnection, MinecraftClient client, ArgumentElement args, int syn) {
        super(clientSocketConnection, client, args, syn);
    }

    @Override
    protected JsonObject queryExecute() {
        ArrayList<Integer> syns = ServerContext.COMMAND_SCHEDULER.getScheduledCommands();
        JsonArray jsonSyns = new JsonArray();
        for (Integer i : syns) {
            jsonSyns.add(i);
        }
        JsonObject ret = new JsonObject();
        ret.add("scheduledCommands", jsonSyns);
        return ret;
    }
}
