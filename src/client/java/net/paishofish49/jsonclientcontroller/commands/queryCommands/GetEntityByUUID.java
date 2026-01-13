package net.paishofish49.jsonclientcontroller.commands.queryCommands;

import com.google.gson.JsonObject;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;
import net.paishofish49.jsonclientcontroller.ClientSocketConnection;
import net.paishofish49.jsonclientcontroller.commands.CommandError;
import net.paishofish49.jsonclientcontroller.commands.CommandHelpers;
import net.paishofish49.jsonclientcontroller.dataHelpers.ArgumentElement;
import net.paishofish49.jsonclientcontroller.dataHelpers.EntityHelpers;
import net.paishofish49.jsonclientcontroller.dataHelpers.MathHelpers;

import java.util.UUID;

public class GetEntityByUUID extends QueryCommand {
    public GetEntityByUUID(ClientSocketConnection clientSocketConnection, MinecraftClient client, ArgumentElement args, int syn) {
        super(clientSocketConnection, client, args, syn);
    }

    @Override
    protected JsonObject queryExecute() {
        ArgumentElement uuidInts = args.get("uuid", "array");
        UUID uuid = MathHelpers.uuidFromJsonArray(uuidInts);
        CommandHelpers.assertWorld(client);
        Entity entity = client.world.getEntity(uuid);

        if (entity == null) {
            throw CommandError.CommandErrorType.ENTITY_DOES_NOT_EXIST.create();
        }

        JsonObject ret = new JsonObject();
        ret.add("entity", EntityHelpers.entityToJson(entity, client));
        return ret;
    }
}
