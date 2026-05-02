package net.paishofish49.jsonclientcontroller;

import net.fabricmc.api.ClientModInitializer;

public class JsonClientControllerClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		JsonClientController.registerMinecraftClientPlayerCommandController(new MinecraftClientCommandController());
	}
}