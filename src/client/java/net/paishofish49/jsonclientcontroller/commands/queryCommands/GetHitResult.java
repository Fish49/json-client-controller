package net.paishofish49.jsonclientcontroller.commands.queryCommands;

import com.google.gson.JsonObject;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.hit.HitResult;
import net.paishofish49.jsonclientcontroller.ClientSocketConnection;
import net.paishofish49.jsonclientcontroller.commands.CommandError;
import net.paishofish49.jsonclientcontroller.dataHelpers.ArgumentElement;
import net.paishofish49.jsonclientcontroller.dataHelpers.MathHelpers;

public class GetHitResult extends QueryCommand {
    public GetHitResult(ClientSocketConnection clientSocketConnection, MinecraftClient client, ArgumentElement args, int syn) {
        super(clientSocketConnection, client, args, syn);
    }

    @Override
    protected JsonObject queryExecute() {
        JsonObject ret = new JsonObject();
        HitResult hitResult = client.crosshairTarget;
        if (hitResult == null) {
            throw CommandError.CommandErrorType.NO_HIT_TARGET.create();
        }
        ret.addProperty("type", hitResult.getType().toString());
        ret.add("pos", MathHelpers.positionToJson(hitResult.getPos()));
        return ret;
    }
}
