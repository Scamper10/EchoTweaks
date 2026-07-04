package net.echo.echotweaks.screenHandler;

import net.echo.echotweaks.block.entities.CrusherBlockEntity;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.inventory.Inventory;
import net.minecraft.inventory.SimpleInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.slot.Slot;

public class CrusherScreenHandler extends ScreenHandler {
	// these depend on CrusherScreen#TEXTURE
	private static final int
		  INVENTORY_Y = 96
		, INVENTORY_X = 8
		, TOP_SLOT_X = 59
		, TOP_SLOT_Y = 25
		, BOTTOM_SLOT_X = 105
		, BOTTOM_SLOT_Y = 59
		, OUTPUT_SLOT_X = 82
		, OUTPUT_SLOT_Y = 42
		;

	public final Inventory inventory;
	
	@Environment(EnvType.CLIENT)
	public CrusherScreenHandler(int syncId, PlayerInventory playerInventory) {
		this(syncId, playerInventory, new SimpleInventory(CrusherBlockEntity.SLOT_COUNT));
	}

	public CrusherScreenHandler(int syncId, PlayerInventory playerInventory, Inventory inventory) {
		super(ModScreenHandlerTypes.CRUSHER, syncId);

		checkSize(inventory, CrusherBlockEntity.SLOT_COUNT);

		this.inventory = inventory;
		inventory.onOpen(playerInventory.player);

		addSlot(new Slot(inventory, CrusherBlockEntity.TOP_SLOT_INDEX, TOP_SLOT_X, TOP_SLOT_Y));
		addSlot(new Slot(inventory, CrusherBlockEntity.BOTTOM_SLOT_INDEX, BOTTOM_SLOT_X, BOTTOM_SLOT_Y));

		addSlot(new Slot(inventory, CrusherBlockEntity.OUTPUT_SLOT_INDEX, OUTPUT_SLOT_X, OUTPUT_SLOT_Y) {
			public boolean canInsert(ItemStack stack) {
				return false;
			}
		});

		addPlayerSlots(playerInventory, INVENTORY_X, INVENTORY_Y);
	}

	public boolean canUse(PlayerEntity player) {
		return inventory.canPlayerUse(player);
	}

	public ItemStack quickMove(PlayerEntity player, int slotIndex) {
		//TODO quickMove()
		throw new UnsupportedOperationException("Quick move into echotweaks:crusher not implemented");
	}

	public void onClosed(PlayerEntity player) {
		super.onClosed(player);
		inventory.onClose(player);
	}
}
