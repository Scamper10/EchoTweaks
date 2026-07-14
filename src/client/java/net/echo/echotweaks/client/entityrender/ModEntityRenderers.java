package net.echo.echotweaks.client.entityrender;

import net.echo.echotweaks.entity.ModEntityTypes;
import net.minecraft.client.render.entity.EntityRendererFactories;
import net.minecraft.client.render.entity.FlyingItemEntityRenderer;

public abstract class ModEntityRenderers {
	public static void init() {
		EntityRendererFactories.register(ModEntityTypes.CHORUS_SNAP, FlyingItemEntityRenderer::new);
	}
}
