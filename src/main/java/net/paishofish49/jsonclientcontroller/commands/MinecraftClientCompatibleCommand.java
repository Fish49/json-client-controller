package net.paishofish49.jsonclientcontroller.commands;

import net.paishofish49.jsonclientcontroller.MinecraftClientCommandInterface;
import net.paishofish49.jsonclientcontroller.dataHelpers.ArgumentElement;

public interface MinecraftClientCompatibleCommand {
    void clientExecute(MinecraftClientCommandInterface clientCommandInterface);
}