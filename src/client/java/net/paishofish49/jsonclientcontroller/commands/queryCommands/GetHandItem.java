package net.paishofish49.jsonclientcontroller.commands.queryCommands;

import com.google.gson.JsonObject;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.Hand;
import net.paishofish49.jsonclientcontroller.ClientSocketConnection;
import net.paishofish49.jsonclientcontroller.commands.CommandHelpers;
import net.paishofish49.jsonclientcontroller.dataHelpers.ArgumentElement;
import net.paishofish49.jsonclientcontroller.dataHelpers.ItemStackHelpers;

public class GetHandItem extends QueryCommand {
    public GetHandItem(ClientSocketConnection clientSocketConnection, MinecraftClient client, ArgumentElement args, int syn) {
        super(clientSocketConnection, client, args, syn);
    }

    protected JsonObject queryExecute() {
        CommandHelpers.assertPlayer(client);

        boolean offhand = args.has("offhand", "boolean") && args.easyGet("offhand", "boolean").getAsBoolean();
        JsonObject ret = ItemStackHelpers.itemStackToJson(client.player.getStackInHand(offhand? Hand.OFF_HAND : Hand.MAIN_HAND), client);
        return ret;
    }
}
