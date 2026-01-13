package net.paishofish49.jsonclientcontroller.commands.queryCommands;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import net.minecraft.client.MinecraftClient;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.slot.Slot;
import net.paishofish49.jsonclientcontroller.ClientSocketConnection;
import net.paishofish49.jsonclientcontroller.commands.CommandError;
import net.paishofish49.jsonclientcontroller.commands.CommandHelpers;
import net.paishofish49.jsonclientcontroller.dataHelpers.ArgumentElement;
import net.paishofish49.jsonclientcontroller.dataHelpers.ItemStackHelpers;

public class GetAvailableSlots extends QueryCommand {
    public GetAvailableSlots(ClientSocketConnection clientSocketConnection, MinecraftClient client, ArgumentElement args, int syn) {
        super(clientSocketConnection, client, args, syn);
    }

    protected JsonObject queryExecute() {
        JsonObject ret = new JsonObject();
        CommandHelpers.assertPlayer(client);
        ScreenHandler handler = client.player.currentScreenHandler;
        if (handler == null){
            throw CommandError.CommandErrorType.NO_CURRENT_SCREEN.create();
        }

        JsonObject inventories = new JsonObject();
        for (int i = 0; i < handler.slots.size(); i++) {
            Slot slot = handler.slots.get(i);
            String invStr = slot.inventory.getClass().getSimpleName();
            invStr = invStr.substring(0,1).toLowerCase() + invStr.substring(1);
            JsonObject stackJson = ItemStackHelpers.slotToJson(slot, i, client);
            if (inventories.has(invStr)) {
                inventories.get(invStr).getAsJsonArray().add(stackJson);
            } else {
                JsonArray arr = new JsonArray();
                arr.add(stackJson);
                inventories.add(invStr, arr);
            }
        }
        ret.add("inventories", inventories);
        return ret;
    }
}
