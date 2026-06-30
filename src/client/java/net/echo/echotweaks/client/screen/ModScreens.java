package net.echo.echotweaks.client.screen;

import net.echo.echotweaks.screenHandler.ModScreenHandlerTypes;
import net.minecraft.client.gui.screen.ingame.HandledScreens;

public class ModScreens {
	public static void init() {
		HandledScreens.register(ModScreenHandlerTypes.CRUSHER, CrusherScreen::new);
	}
}
