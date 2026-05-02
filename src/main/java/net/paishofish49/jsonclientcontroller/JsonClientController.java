package net.paishofish49.jsonclientcontroller;

import net.fabricmc.api.ModInitializer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class JsonClientController implements ModInitializer {
	public static final String MOD_ID = "json-client-controller";
	static private MinecraftClientCommandInterface clientCommandControllerInterface;
	static private boolean hasClient = false;

	// This logger is used to write text to the console and the log file.
	// It is considered best practice to use your mod id as the logger's name.
	// That way, it's clear which mod wrote info, warnings, and errors.
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		JsonSocketServer.startServer();
	}

	public static void registerMinecraftClientPlayerCommandController(MinecraftClientCommandInterface client) {
		if (!hasClient){
			clientCommandControllerInterface = client;
			hasClient = true;
		}
	}

	public static MinecraftClientCommandInterface getClientCommandControllerInterface() {
		if (hasClient){
			return clientCommandControllerInterface;
		}
		return null;
	}
}