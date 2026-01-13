package net.paishofish49.jsonclientcontroller.commands.voidCommands;

import net.minecraft.client.MinecraftClient;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.slot.SlotActionType;
import net.paishofish49.jsonclientcontroller.ClientSocketConnection;
import net.paishofish49.jsonclientcontroller.commands.CommandError;
import net.paishofish49.jsonclientcontroller.commands.CommandHelpers;
import net.paishofish49.jsonclientcontroller.dataHelpers.ArgumentElement;

import java.util.HashMap;
import java.util.Map;

public class ClickSlot extends VoidCommand {
    private static final Map<String, SlotActionType> SLOT_ACTION_TYPE_MAP = new HashMap<>();
    static {
        SLOT_ACTION_TYPE_MAP.put("pickup", SlotActionType.PICKUP);
        SLOT_ACTION_TYPE_MAP.put("quickMove", SlotActionType.QUICK_MOVE);
        SLOT_ACTION_TYPE_MAP.put("swap", SlotActionType.SWAP);
        SLOT_ACTION_TYPE_MAP.put("throw", SlotActionType.CLONE);
        SLOT_ACTION_TYPE_MAP.put("quickCraft", SlotActionType.QUICK_CRAFT);
        SLOT_ACTION_TYPE_MAP.put("pickupAll", SlotActionType.PICKUP_ALL);
    }

    public ClickSlot(ClientSocketConnection clientSocketConnection, MinecraftClient client, ArgumentElement args, int syn) {
        super(clientSocketConnection, client, args, syn);
    }

    @Override
    protected void voidExecute() {
        CommandHelpers.assertPlayer(client);
        ScreenHandler screenHandler = client.player.currentScreenHandler;
        if (client.interactionManager == null) {
            throw CommandError.CommandErrorType.NO_INTERACTION_MANAGER.create();
        }
        if (screenHandler == null){
            throw CommandError.CommandErrorType.NO_CURRENT_SCREEN.create();
        }
        int slotIndex = args.easyGet("slot", "integer").getAsInt();
        int button = args.has("button", "integer")? args.easyGet("button", "integer").getAsInt() : 0;
        SlotActionType actionType = SLOT_ACTION_TYPE_MAP.get(args.easyGet("action", "string").getAsString());

        client.interactionManager.clickSlot(screenHandler.syncId, slotIndex, button, actionType, client.player);
    }
}
