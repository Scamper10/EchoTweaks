package net.echo.echotweaks.client.screen;

import static net.echo.echotweaks.EchoTweaks.MOD_ID;

import net.echo.echotweaks.screenHandler.CrusherScreenHandler;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

public class CrusherScreen extends HandledScreen<CrusherScreenHandler> {
	// if updated, also update dependants in CrusherScreenHandler
	private static final Identifier TEXTURE = Identifier.of(MOD_ID, "textures/gui/container/crusher.png");
	private static final int TEXTURE_HEIGHT = 176;

	public CrusherScreen(CrusherScreenHandler handler, PlayerInventory playerInventory, Text title) {
		super(handler, playerInventory, title);
		backgroundHeight = TEXTURE_HEIGHT;
		playerInventoryTitleY = 84;
		
		titleX = (backgroundWidth - textRenderer.getWidth(title)) / 2;
	}

	@Override
	protected void drawBackground(DrawContext context, float deltaTicks, int mouseX, int mouseY) {
		context.drawTexture(
			  RenderPipelines.GUI_TEXTURED
			, TEXTURE
			, x, y, 0, 0
			, backgroundWidth, backgroundHeight, 256, 256
		);
	}

	@Override
	public void render(DrawContext context, int mouseX, int mouseY, float deltaTicks) {
		super.render(context, mouseX, mouseY, deltaTicks);
		drawMouseoverTooltip(context, mouseX, mouseY);
	}
}
