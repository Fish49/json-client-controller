package net.paishofish49.jsonclientcontroller;

import com.google.gson.JsonElement;
import net.paishofish49.jsonclientcontroller.commands.*;
import net.paishofish49.jsonclientcontroller.dataHelpers.ArgumentElement;

import java.util.HashMap;

public class CommandController {
    public void handleCommand(SocketClientConnection connection, ArgumentElement args) {
        int syn = args.getOrNull("syn").resolveAsIntOrDefault(-1);
        try {
            Command command = createCommand(args);
            String environmentString = args.getOrNull("env").resolveAsStringOrNull();
            switch (environmentString) {
                case "client": {
                    if (!(command instanceof MinecraftClientCompatibleCommand)) {
                        throw CommandError.CommandErrorType.COMMAND_NOT_AVAILABLE_IN_ENVIRONMENT.create();
                    }
                    ((MinecraftClientCompatibleCommand) command).clientExecute(JsonClientController.getClientCommandControllerInterface());
                }
                case null: throw CommandError.CommandErrorType.UNSPECIFIED_ENVIRONMENT.create();
                default: throw CommandError.CommandErrorType.INVALID_ENVIRONMENT.create();
            }
        } catch (CommandError e) {
            JsonElement errorObject = CommandHelpers.getErrorObject(syn, e);
            connection.safeWriteLine(errorObject.toString());
        }
    }
    public Command createCommand(ArgumentElement args) {
        ArgumentElement commandElement = args.getOrNull("command");
        if (!commandElement.exists()) {
            throw CommandError.CommandErrorType.COMMAND_DOES_NOT_EXIST.create();
        }
        String commandString = commandElement.resolveAsStringOrNull();
        if (commandString == null) {
            throw CommandError.CommandErrorType.COMMAND_DOES_NOT_EXIST.create();
        }
        switch (commandString) {
            case "jump": return new Jump(args);
            default: throw CommandError.CommandErrorType.COMMAND_DOES_NOT_EXIST.create();
        }
    }
}
