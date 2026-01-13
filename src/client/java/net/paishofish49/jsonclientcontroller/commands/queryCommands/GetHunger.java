package net.paishofish49.jsonclientcontroller.commands.queryCommands;

import com.google.gson.JsonObject;
import net.minecraft.client.MinecraftClient;
import net.paishofish49.jsonclientcontroller.ClientSocketConnection;
import net.paishofish49.jsonclientcontroller.commands.CommandHelpers;
import net.paishofish49.jsonclientcontroller.dataHelpers.ArgumentElement;
import net.paishofish49.jsonclientcontroller.mixin.client.HungerManagerAccessorMixin;

public class GetHunger extends QueryCommand {
    public GetHunger(ClientSocketConnection clientSocketConnection, MinecraftClient client, ArgumentElement args, int syn) {
        super(clientSocketConnection, client, args, syn);
    }

    @Override
    protected JsonObject queryExecute() {
        JsonObject ret = new JsonObject();
        CommandHelpers.assertPlayer(client);
        ret.addProperty("hunger", client.player.getHungerManager().getFoodLevel());
        ret.addProperty("saturation", client.player.getHungerManager().getSaturationLevel());
        ret.addProperty("exhaustion", ((HungerManagerAccessorMixin) client.player.getHungerManager()).getExhaustion());
        ret.addProperty("foodTickTimer", ((HungerManagerAccessorMixin) client.player.getHungerManager()).getFoodTickTimer());
        return ret;
    }
}
