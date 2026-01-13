package net.paishofish49.jsonclientcontroller.commands.voidCommands;

import com.google.gson.JsonObject;
import net.paishofish49.jsonclientcontroller.ClientSocketConnection;
import net.paishofish49.jsonclientcontroller.commands.Command;
import net.paishofish49.jsonclientcontroller.dataHelpers.ArgumentElement;

abstract public class VoidCommand extends Command {
    public VoidCommand(ClientSocketConnection clientSocketConnection, ArgumentElement args, int syn) {
        super(clientSocketConnection, args, syn);
    }

    protected abstract void voidExecute();

    @Override
    public JsonObject jsonExecute() {
        JsonObject ret = new JsonObject();
        try {
            voidExecute();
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
