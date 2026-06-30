package net.echo.echotweaks.client;

import net.echo.echotweaks.client.screen.ModScreens;
import net.fabricmc.api.ClientModInitializer;

public class EchoTweaksClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		ModScreens.init();
	}
}
