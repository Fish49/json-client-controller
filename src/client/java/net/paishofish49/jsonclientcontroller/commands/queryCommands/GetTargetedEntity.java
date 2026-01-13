package net.paishofish49.jsonclientcontroller.commands.queryCommands;

import com.google.gson.JsonObject;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.hit.HitResult;
import net.paishofish49.jsonclientcontroller.ClientSocketConnection;
import net.paishofish49.jsonclientcontroller.commands.CommandError;
import net.paishofish49.jsonclientcontroller.commands.CommandHelpers;
import net.paishofish49.jsonclientcontroller.dataHelpers.ArgumentElement;
import net.paishofish49.jsonclientcontroller.dataHelpers.EntityHelpers;

public class GetTargetedEntity extends QueryCommand {
    public GetTargetedEntity(ClientSocketConnection clientSocketConnection, MinecraftClient client, ArgumentElement args, int syn) {
        super(clientSocketConnection, client, args, syn);
    }

    protected JsonObject queryExecute() {
        CommandHelpers.assertPlayer(client);
        CommandHelpers.assertWorld(client);

        HitResult hit = client.crosshairTarget;
        if (!(hit instanceof EntityHitResult)) {
            throw CommandError.CommandErrorType.WRONG_TARGET.create();
        }
        Entity entity = ((EntityHitResult) hit).getEntity();

        JsonObject ret = new JsonObject();
        ret.add("entity", EntityHelpers.entityToJson(entity, client));

        return ret;
    }
}
