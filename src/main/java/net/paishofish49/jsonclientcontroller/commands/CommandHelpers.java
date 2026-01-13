package net.paishofish49.jsonclientcontroller.commands;

import com.google.gson.*;
import net.minecraft.client.MinecraftClient;

import java.util.Arrays;
import java.util.List;
import java.util.Objects;

public class CommandHelpers {
    public static JsonObject getErrorObject(int syn, Exception e) {
        JsonObject ret = new JsonObject();
        ret.addProperty("status", "error");
        ret.addProperty("error", e.getMessage());
        ret.addProperty("syn", syn);
        return ret;
    }

    public static JsonElement fromPath(String path, JsonElement element) {
        List<String> path2 = Arrays.stream(path.split("/")).toList();
        JsonElement currentElement = element;
        for (String branch : path2) {
            boolean arrayCond1 = currentElement.isJsonArray();
            boolean arrayCond2 = false;
            int branchInt = 0;
            try {
                branchInt = Integer.parseInt(branch);
                arrayCond2 = branchInt < currentElement.getAsJsonArray().size();
            } catch (NumberFormatException ignored){}

            boolean objectCond1 = currentElement.isJsonObject();
            boolean objectCond2 = false;
            try {
                objectCond2 = currentElement.getAsJsonObject().has(branch);
            } catch (IllegalStateException ignored) {}

            if (arrayCond1 && arrayCond2){
                currentElement = currentElement.getAsJsonArray().get(branchInt);
            } else if (objectCond1 && objectCond2) {
                currentElement = currentElement.getAsJsonObject().get(branch);
            } else {
                return JsonNull.INSTANCE;
            }
        }
        return currentElement;
    }

    public static JsonObject fromString(String s) throws JsonParseException, JsonSyntaxException, IllegalStateException {
        return JsonParser.parseString(s).getAsJsonObject();
    }

    public static void assertWorld(MinecraftClient client) throws CommandError {
        try {
            Objects.requireNonNull(client.world);
        } catch (NullPointerException e) {
            throw CommandError.CommandErrorType.NO_WORLD.create();
        }
    }

    public static void assertPlayer(MinecraftClient client) throws CommandError {
        try {
            Objects.requireNonNull(client.player);
        } catch (NullPointerException e) {
            throw CommandError.CommandErrorType.NO_PLAYER.create();
        }
    }
}
