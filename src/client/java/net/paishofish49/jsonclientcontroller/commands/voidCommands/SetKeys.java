package net.paishofish49.jsonclientcontroller.commands.voidCommands;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.paishofish49.jsonclientcontroller.ClientSocketConnection;
import net.paishofish49.jsonclientcontroller.dataHelpers.ArgumentElement;

public class SetKeys extends VoidCommand {
    public SetKeys(ClientSocketConnection clientSocketConnection, MinecraftClient client, ArgumentElement args, int syn) {
        super(clientSocketConnection, client, args, syn);
    }

    @Override
    protected void voidExecute() {
        setIfPresent("forward", client.options.forwardKey);
        setIfPresent("back", client.options.backKey);
        setIfPresent("left", client.options.leftKey);
        setIfPresent("right", client.options.rightKey);
        setIfPresent("jump", client.options.jumpKey);
        setIfPresent("sneak", client.options.sneakKey);
        setIfPresent("sprint", client.options.sprintKey);
        setIfPresent("use", client.options.useKey);
        setIfPresent("attack", client.options.attackKey);
        setIfPresent("pick", client.options.pickItemKey);
        setIfPresent("swap", client.options.swapHandsKey);
        setIfPresent("inventory", client.options.inventoryKey);
        setIfPresent("chat", client.options.chatKey);
        setIfPresent("playerList", client.options.playerListKey);
        setIfPresent("command", client.options.commandKey);
        setIfPresent("screenshot", client.options.screenshotKey);
        setIfPresent("perspective", client.options.togglePerspectiveKey);
        setIfPresent("advancements", client.options.advancementsKey);
    }

    private void setIfPresent(String key, KeyBinding keyBinding) {
        if (args.has(key, "string")) {
            String pressType = args.easyGet(key, "string").getAsString();
            switch (pressType) {
                case "set": {
                    keyBinding.setPressed(true);
                    break;
                }
                case "reset": {
                    keyBinding.setPressed(false);
                    break;
                }
                case "toggle": {
                    keyBinding.setPressed(!keyBinding.isPressed());
                    break;
                }
                default: {
                    keyBinding.setPressed(InputUtil.isKeyPressed(client.getWindow().getHandle(), keyBinding.getDefaultKey().getCode()));
                }
            }
        }
    }
}
