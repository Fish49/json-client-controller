package net.paishofish49.jsonclientcontroller.commands.voidCommands;

import net.minecraft.client.MinecraftClient;
import net.paishofish49.jsonclientcontroller.ClientSocketConnection;
import net.paishofish49.jsonclientcontroller.dataHelpers.ArgumentElement;

public class SetHotbarSlot extends VoidCommand {
    public SetHotbarSlot(ClientSocketConnection clientSocketConnection, MinecraftClient client, ArgumentElement args, int syn) {
        super(clientSocketConnection, client, args, syn);
    }

    @Override
    protected void voidExecute() {
        int slot = args.easyGet("slot", "integer").getAsInt();
        client.player.getInventory().setSelectedSlot(slot);
    }
}
