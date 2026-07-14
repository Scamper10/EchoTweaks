package net.echo.echotweaks.item;

import net.minecraft.item.Item;

public class ChorusSnapItem extends Item {

	public ChorusSnapItem(Settings settings) {
		super(settings);
	}

	public static Settings createSettings() {
		return new Settings();
	}
	
}
