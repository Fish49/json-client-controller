package net.paishofish49.jsonclientcontroller.commands;
import net.paishofish49.jsonclientcontroller.MinecraftClientCommandInterface;
import net.paishofish49.jsonclientcontroller.dataHelpers.ArgumentElement;

public class Jump extends Command implements MinecraftClientCompatibleCommand, MinecraftServerPlayerCompatibleCommand {
    public Jump(ArgumentElement args) {
        super(args);
    }

    @Override
    public void clientExecute(MinecraftClientCommandInterface clientCommandInterface) {
        clientCommandInterface.jump();
    }
}
