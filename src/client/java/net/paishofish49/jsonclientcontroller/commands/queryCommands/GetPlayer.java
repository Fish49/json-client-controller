package net.paishofish49.jsonclientcontroller.commands.queryCommands;

import com.google.gson.JsonObject;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.paishofish49.jsonclientcontroller.ClientSocketConnection;
import net.paishofish49.jsonclientcontroller.commands.CommandHelpers;
import net.paishofish49.jsonclientcontroller.dataHelpers.ArgumentElement;
import net.paishofish49.jsonclientcontroller.dataHelpers.EntityHelpers;
import net.paishofish49.jsonclientcontroller.dataHelpers.MathHelpers;

public class GetPlayer extends QueryCommand {
    public GetPlayer(ClientSocketConnection clientSocketConnection, MinecraftClient client, ArgumentElement args, int syn) {
        super(clientSocketConnection, client, args, syn);
    }

    @Override
    protected JsonObject queryExecute() {
        CommandHelpers.assertWorld(client);
        AbstractClientPlayerEntity player = (AbstractClientPlayerEntity) client.world.getPlayerByUuid(MathHelpers.uuidFromJsonArray(args.get("uuid", "array")));
        return EntityHelpers.playerToJson(player, client);
    }
}
