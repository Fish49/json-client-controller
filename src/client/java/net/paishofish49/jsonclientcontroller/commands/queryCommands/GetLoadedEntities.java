package net.paishofish49.jsonclientcontroller.commands.queryCommands;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;
import net.paishofish49.jsonclientcontroller.ClientSocketConnection;
import net.paishofish49.jsonclientcontroller.commands.CommandHelpers;
import net.paishofish49.jsonclientcontroller.dataHelpers.ArgumentElement;
import net.paishofish49.jsonclientcontroller.dataHelpers.EntityHelpers;

public class GetLoadedEntities extends QueryCommand {
    public GetLoadedEntities(ClientSocketConnection clientSocketConnection, MinecraftClient client, ArgumentElement args, int syn) {
        super(clientSocketConnection, client, args, syn);
    }

    @Override
    protected JsonObject queryExecute() {
        CommandHelpers.assertWorld(client);
        Iterable<Entity> entities = client.world.getEntities();
        JsonArray entitiesJson = new JsonArray();
        for (Entity entity : entities) {
            entitiesJson.add(EntityHelpers.entityToJson(entity, client));
        }
        JsonObject ret = new JsonObject();
        ret.add("entities", entitiesJson);
        return ret;
    }
}
