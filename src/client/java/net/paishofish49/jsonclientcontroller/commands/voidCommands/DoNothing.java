package net.paishofish49.jsonclientcontroller.commands.voidCommands;

import com.google.gson.JsonObject;
import net.minecraft.client.MinecraftClient;
import net.paishofish49.jsonclientcontroller.ClientSocketConnection;
import net.paishofish49.jsonclientcontroller.commands.Command;
import net.paishofish49.jsonclientcontroller.dataHelpers.ArgumentElement;

public class DoNothing extends Command {
    public DoNothing(ClientSocketConnection clientSocketConnection, MinecraftClient client, ArgumentElement args, int syn) {
        super(clientSocketConnection, client, args, syn);
    }

    @Override
    public void execute() {}

    @Override
    public JsonObject jsonExecute() {
        return new JsonObject();
    }
}
