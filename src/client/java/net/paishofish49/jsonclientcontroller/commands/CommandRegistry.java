package net.paishofish49.jsonclientcontroller.commands;

import net.minecraft.client.MinecraftClient;
import net.paishofish49.jsonclientcontroller.ClientSocketConnection;
import net.paishofish49.jsonclientcontroller.commands.queryCommands.*;
import net.paishofish49.jsonclientcontroller.commands.voidCommands.*;
import net.paishofish49.jsonclientcontroller.dataHelpers.ArgumentElement;

import java.util.HashMap;

public class CommandRegistry {
    private final HashMap<String, CommandFactory<? extends Command>> REGISTRY = new HashMap<>();

    public CommandRegistry(){
        register();
    }

    public void register() {
        // query commands
        REGISTRY.put("getTargetedBlock", GetTargetedBlock::new);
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

    public Command getCommand(String command, ClientSocketConnection clientSocketConnection, MinecraftClient client, ArgumentElement args, int syn) {
        CommandFactory<? extends Command> ret = REGISTRY.get((command));
        if (ret == null) {
            throw CommandError.CommandErrorType.COMMAND_DOES_NOT_EXIST.create();
        }
        return ret.create(clientSocketConnection, client, args, syn);
    }

    public Command getCommand(ArgumentElement args, ClientSocketConnection clientSocketConnection, MinecraftClient client) {
        int syn = 0;
        try {
            syn = args.has("syn", "integer") ? args.easyGet("syn", "integer").getAsInt() : 0;
            String commandString = args.easyGet("command", "string").getAsString();
            return getCommand(commandString, clientSocketConnection, client, args, syn);
        } catch (Exception e) {
            clientSocketConnection.safeWriteLine(CommandHelpers.getErrorObject(syn, e).toString());
        }
        return getCommand("doNothing", clientSocketConnection, client, args, syn);
    }
}
