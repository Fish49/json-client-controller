package net.paishofish49.jsonclientcontroller.commands.queryCommands;

import com.google.gson.JsonObject;
import net.minecraft.client.MinecraftClient;
import net.paishofish49.jsonclientcontroller.ClientSocketConnection;
import net.paishofish49.jsonclientcontroller.commands.Command;
import net.paishofish49.jsonclientcontroller.dataHelpers.ArgumentElement;

public abstract class QueryCommand extends Command {
    public QueryCommand(ClientSocketConnection clientSocketConnection, MinecraftClient client, ArgumentElement args, int syn) {
        super(clientSocketConnection, client, args, syn);
    }

    protected abstract JsonObject queryExecute();

    @Override
    public JsonObject jsonExecute() {
        JsonObject ret = new JsonObject();
        try {
            ret = queryExecute();
            ret.addProperty("status", "success");
        } catch (Exception e) {
            ret.addProperty("status", "error");
            ret.addProperty("error", e.getMessage());
        }
        ret.addProperty("syn", syn);
        return ret;
    }

    @Override
    public void execute() {
        clientSocketConnection.safeWriteLine(jsonExecute().toString());
    }
}
