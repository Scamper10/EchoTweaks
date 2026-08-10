package net.echo.echotweaks.client.mixin;

import org.objectweb.asm.Opcodes;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import com.llamalad7.mixinextras.sugar.Local;

import net.minecraft.advancement.AdvancementDisplay;
import net.minecraft.advancement.PlacedAdvancement;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.advancement.AdvancementTab;
import net.minecraft.client.gui.screen.advancement.AdvancementWidget;
import net.minecraft.client.gui.screen.advancement.AdvancementsScreen;
import net.minecraft.text.Text;

@Mixin(AdvancementWidget.class)
public abstract class AdvancementIDTooltips {

	@Shadow private @Final PlacedAdvancement advancement;
	@Shadow private @Final MinecraftClient client;

	@Unique private static final int TEXT_Y_OFFSET = -14; // calibrate as desired
	@Unique private static final int COLOR = 0xFFAAAAAA;

	@Unique private Text ID_TEXT;


	@Inject(
		  method = "<init>"
		, at = @At(
			  value = "FIELD"
			, target = "Lnet/minecraft/client/gui/screen/advancement/AdvancementWidget;advancement:Lnet/minecraft/advancement/PlacedAdvancement;"
		)
	)
	private void initIdText(
		  AdvancementTab tab
		, MinecraftClient client
		, PlacedAdvancement advancement, AdvancementDisplay display
		, CallbackInfo ci
	) {
		ID_TEXT = Text.of(advancement.getAdvancementEntry().id());
	}

	@Inject(
		  method = "drawTooltip"
		, at = @At(value = "JUMP", opcode = Opcodes.IFEQ, ordinal = 3)
	)
	private void drawId(
		  DrawContext context
		, int originX, int originY
		, float alpha
		, int x, int y
		, CallbackInfo ci

		, @Local TextRenderer textRenderer
	) {
		if(!client.options.advancedItemTooltips)
			return;

		final int textY = AdvancementsScreen.WINDOW_HEIGHT + TEXT_Y_OFFSET;
		context.drawText(textRenderer, ID_TEXT, 0, textY, COLOR, false);
	}
}
