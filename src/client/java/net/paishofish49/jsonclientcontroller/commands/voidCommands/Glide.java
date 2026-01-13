package net.paishofish49.jsonclientcontroller.commands.voidCommands;

import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.ClientCommandC2SPacket;
import net.paishofish49.jsonclientcontroller.ClientSocketConnection;
import net.paishofish49.jsonclientcontroller.commands.CommandError;
import net.paishofish49.jsonclientcontroller.commands.CommandHelpers;
import net.paishofish49.jsonclientcontroller.dataHelpers.ArgumentElement;

public class Glide extends VoidCommand {
    public Glide(ClientSocketConnection clientSocketConnection, MinecraftClient client, ArgumentElement args, int syn) {
        super(clientSocketConnection, client, args, syn);
    }

    @Override
    protected void voidExecute() {
        if (client.getNetworkHandler() == null) {
            throw CommandError.CommandErrorType.NO_NETWORK_HANDLER.create();
        }
        CommandHelpers.assertPlayer(client);
        client.getNetworkHandler().sendPacket((Packet<?>)new ClientCommandC2SPacket((Entity)client.player, ClientCommandC2SPacket.Mode.START_FALL_FLYING));
    }
}
