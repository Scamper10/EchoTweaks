package net.echo.echotweaks.block.entities;

import org.jspecify.annotations.Nullable;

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
		return Slot.slotCount;
	}


	@Override
	public boolean canExtract(int slot, ItemStack stack, Direction dir) {
		return true;
	}

	@Override
	public boolean canInsert(int slotIndex, ItemStack stack, @Nullable Direction dir) {
		return slotIndex != Slot.OUTPUT.index;
	}
	

	@Override
	public int[] getAvailableSlots(Direction fromSide) {
		if(fromSide == Direction.DOWN) {
			return new int[]{ Slot.OUTPUT.index };
		} else {
			return new int[]{ Slot.TOP.index, Slot.BOTTOM.index };
		}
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
		// TODO Auto-generated method stub
		throw new UnsupportedOperationException("Unimplemented method 'createScreenHandler'");
	}


	private static enum Slot {
		  TOP(0)
		, BOTTOM(1)
		, OUTPUT(2)
		;

		private final int index;
		Slot(int index) {
			this.index = index;
		}

		public static final int slotCount = values().length;
	}
}
