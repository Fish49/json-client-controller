package net.paishofish49.jsonclientcontroller.commands;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import net.minecraft.client.MinecraftClient;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.slot.Slot;
import net.paishofish49.jsonclientcontroller.ClientSocketConnection;
import net.paishofish49.jsonclientcontroller.ServerContext;
import net.paishofish49.jsonclientcontroller.commands.queryCommands.*;
import net.paishofish49.jsonclientcontroller.commands.voidCommands.*;
import net.paishofish49.jsonclientcontroller.dataHelpers.ArgumentElement;
import net.paishofish49.jsonclientcontroller.dataHelpers.ItemStackHelpers;

import java.util.HashMap;

public class Command {
    public final ClientSocketConnection clientSocketConnection;
    public final ArgumentElement args;
    public final int syn;
    public final CommandExecuter executer;
    private final HashMap<String, CommandExecuter> REGISTRY = new HashMap<>();

    private void register() {
        // query commands
        REGISTRY.put("getTargetedBlock", this::getTargetedBlock);
        REGISTRY.put("getHandItem", GetHandItem::new);
        REGISTRY.put("getTargetedEntity", GetTargetedEntity::new);
        REGISTRY.put("getTargetedBlockEntity", GetTargetedBlockEntity::new);
        REGISTRY.put("getAvailableSlots", GetAvailableSlots::new);
        REGISTRY.put("getTime", GetTime::new);
        REGISTRY.put("getLoadedEntities", GetLoadedEntities::new);
        REGISTRY.put("getEntityByUUID", GetEntityByUUID::new);
        REGISTRY.put("getLookAngle", GetLookAngle::new);
        REGISTRY.put("getPosition", GetPosition::new);
        REGISTRY.put("getBlockAtPosition", GetBlockAtPosition::new);
        REGISTRY.put("getVelocity", GetVelocity::new);
        REGISTRY.put("getPlayer", GetPlayer::new);
        REGISTRY.put("getPlayers", GetPlayers::new);
        REGISTRY.put("getUUID", GetUUID::new);
        REGISTRY.put("getHunger", GetHunger::new);
        REGISTRY.put("getChunk", GetChunk::new);
        REGISTRY.put("getHitResult", GetHitResult::new);
        // void commands
        REGISTRY.put("chatSend", ChatSend::new);
        REGISTRY.put("jump", Jump::new);
        REGISTRY.put("chatCommandSend", ChatCommandSend::new);
        REGISTRY.put("removeCommands", RemoveCommands::new);
        REGISTRY.put("clickSlot", ClickSlot::new);
        REGISTRY.put("use", Use::new);
        REGISTRY.put("attack", Attack::new);
        REGISTRY.put("pick", Pick::new);
        REGISTRY.put("setHotbarSlot", SetHotbarSlot::new);
        REGISTRY.put("setKeys", SetKeys::new);
        REGISTRY.put("setLookAngle", SetLookAngle::new);
        REGISTRY.put("setPosition", SetPosition::new);
        REGISTRY.put("glide", Glide::new);
        REGISTRY.put("setVelocity", SetVelocity::new);
        REGISTRY.put("lookAt", LookAt::new);
        REGISTRY.put("doNothing", DoNothing::new);
        REGISTRY.put("scheduleTickCommand", ScheduleCommand.ScheduleTickCommand::new);
        REGISTRY.put("scheduleTickRecurringCommand", ScheduleCommand.ScheduleTickRecurringCommand::new);
        REGISTRY.put("scheduleFrameCommand", ScheduleCommand.ScheduleFrameCommand::new);
        REGISTRY.put("scheduleFrameRecurringCommand", ScheduleCommand.ScheduleFrameRecurringCommand::new);
    }

    private Command(ClientSocketConnection clientSocketConnection, ArgumentElement args, int syn, String command) {
        this.clientSocketConnection = clientSocketConnection;
        this.args = args;
        this.syn = syn;
        this.executer = executer;
    }

    public void execute() {
        JsonObject ret = new JsonObject();
        try {
            ret = executer.jsonExecute();
            ret.addProperty("status", "success");
        } catch (Exception e) {
            ret.addProperty("status", "error");
            ret.addProperty("error", e.getMessage());
        }
        ret.addProperty("syn", syn);
        clientSocketConnection.safeWriteLine(ret.toString());
    }

    private static Command create(String command, ClientSocketConnection clientSocketConnection, ArgumentElement args, int syn) {
        Command ret = new Command(clientSocketConnection, args, syn, );
        CommandExecuter ret = REGISTRY.get(command);
        return ;
    }

    public static Command create(ClientSocketConnection clientSocketConnection, ArgumentElement args) {
        int syn = 0;
        try {
            syn = args.has("syn", "integer") ? args.easyGet("syn", "integer").getAsInt() : 0;
            String commandString = args.easyGet("command", "string").getAsString();
            return create(commandString, clientSocketConnection, args, syn);
        } catch (Exception e) {
            clientSocketConnection.safeWriteLine(CommandHelpers.getErrorObject(syn, e).toString());
        }
        return create("doNothing", clientSocketConnection, args, syn);
    }

    protected JsonObject getTargetedBlock() {
        JsonObject ret = new JsonObject();

        if (ServerContext.MINECRAFT_CLIENT.player == null) {
            throw CommandError.CommandErrorType.NO_PLAYER.create();
        }
        ScreenHandler handler = ServerContext.MINECRAFT_CLIENT.player.currentScreenHandler;
        if (handler == null){
            throw CommandError.CommandErrorType.NO_CURRENT_SCREEN.create();
        }

        JsonObject inventories = new JsonObject();
        for (int i = 0; i < handler.slots.size(); i++) {
            Slot slot = handler.slots.get(i);
            String invStr = slot.inventory.getClass().getSimpleName();
            invStr = invStr.substring(0,1).toLowerCase() + invStr.substring(1);
            JsonObject stackJson = ItemStackHelpers.slotToJson(slot, i, ServerContext.MINECRAFT_CLIENT.world);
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

    @FunctionalInterface
    public interface CommandExecuter {
        public JsonObject jsonExecute();
    }
}
