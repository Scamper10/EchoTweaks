package net.echo.echotweaks.screenHandler;

import static net.echo.echotweaks.EchoTweaks.MOD_ID;

import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.resource.featuretoggle.FeatureFlags;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.ScreenHandlerType;
import net.minecraft.screen.ScreenHandlerType.Factory;

public class ModScreenHandlerTypes {
	public static final ScreenHandlerType<CrusherScreenHandler> CRUSHER = register(
		"crusher", CrusherScreenHandler::new
	);

	private static <T extends ScreenHandler> ScreenHandlerType<T> register(
		String name, Factory<T> factory
	) {
		return Registry.register(Registries.SCREEN_HANDLER, MOD_ID+":"+name, new ScreenHandlerType<T>(factory, FeatureFlags.DEFAULT_ENABLED_FEATURES));
	}

	public static void init() {}
}
