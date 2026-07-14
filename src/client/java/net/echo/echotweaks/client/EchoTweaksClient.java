package net.echo.echotweaks.client;

import net.echo.echotweaks.client.entityrender.ModEntityRenderers;
import net.fabricmc.api.ClientModInitializer;

public class EchoTweaksClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		ModEntityRenderers.init();
	}
}
