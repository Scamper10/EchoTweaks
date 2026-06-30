package net.echo.echotweaks.block.entities;

import org.jspecify.annotations.Nullable;

import net.echo.echotweaks.screenHandler.CrusherScreenHandler;
import net.minecraft.block.BlockState;
import net.minecraft.block.entity.LockableContainerBlockEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.inventory.Inventories;
import net.minecraft.inventory.SidedInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import net.minecraft.text.Text;
import net.minecraft.util.collection.DefaultedList;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;

public class CrusherBlockEntity extends LockableContainerBlockEntity implements SidedInventory {
	private static final int[] INPUT_SLOT_INDICES = new int[]{
		  CrusherScreenHandler.TOP_SLOT_INDEX
		, CrusherScreenHandler.BOTTOM_SLOT_INDEX
	};
	private static final int[] OUTPUT_SLOT_INDICES = new int[]{
		  CrusherScreenHandler.OUTPUT_SLOT_INDEX
	};
	
	private static final Text CONTAINER_NAME = Text.translatable("container.echotweaks.crusher");
	private DefaultedList<ItemStack> inventory = createEmptyInventory();



	public CrusherBlockEntity(BlockPos blockPos, BlockState blockState) {
		super(ModBlockEntities.CRUSHER, blockPos, blockState);
	}


	@Override
	protected void writeData(WriteView view) {
		super.writeData(view);
		Inventories.writeData(view, inventory);
	}

	private DefaultedList<ItemStack> createEmptyInventory() {
		return DefaultedList.ofSize(size(), ItemStack.EMPTY);
	}
	@Override
	protected void readData(ReadView view) {
		super.readData(view);
		inventory = createEmptyInventory();
		Inventories.readData(view, inventory);
	}


	@Override
	public int size() {
		return CrusherScreenHandler.SLOT_COUNT;
	}


	@Override
	public boolean canExtract(int slot, ItemStack stack, Direction dir) {
		return true;
	}

	@Override
	public boolean canInsert(int slotIndex, ItemStack stack, @Nullable Direction dir) {
		return slotIndex != CrusherScreenHandler.OUTPUT_SLOT_INDEX;
	}


	@Override
	public int[] getAvailableSlots(Direction fromSide) {
		return fromSide == Direction.DOWN ?
			  OUTPUT_SLOT_INDICES
			: INPUT_SLOT_INDICES;
	}


	@Override
	protected Text getContainerName() {
		return CONTAINER_NAME;
	}


	@Override
	protected DefaultedList<ItemStack> getHeldStacks() {
		return inventory;
	}

	@Override
	protected void setHeldStacks(DefaultedList<ItemStack> inventory) {
		this.inventory = inventory;
	}
	

	@Override
	protected ScreenHandler createScreenHandler(int syncId, PlayerInventory playerInventory) {
		return new CrusherScreenHandler(syncId, playerInventory, this);
	}
}
