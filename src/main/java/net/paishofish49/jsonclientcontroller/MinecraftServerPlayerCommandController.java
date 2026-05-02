package net.paishofish49.jsonclientcontroller;

import net.minecraft.server.MinecraftServer;
import net.minecraft.server.network.ServerPlayerEntity;

public class MinecraftServerPlayerCommandController {
    private ServerPlayerEntity player;
    public void jump() {
        player.jump();
    }
}
