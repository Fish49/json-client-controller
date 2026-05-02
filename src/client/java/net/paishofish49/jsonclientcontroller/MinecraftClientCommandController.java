package net.paishofish49.jsonclientcontroller;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;

public class MinecraftClientCommandController implements MinecraftClientCommandInterface {
    private MinecraftClient client;

    MinecraftClientCommandController() {
        client = MinecraftClient.getInstance();
    }

    @Override
    public void jump() {
        client.player.jump();
    }
}
