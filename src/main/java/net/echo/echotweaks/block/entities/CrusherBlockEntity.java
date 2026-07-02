package net.echo.echotweaks.block.entities;

import org.jspecify.annotations.Nullable;

import net.echo.echotweaks.EchoTweaks.LOGGER;
import net.echo.echotweaks.screenHandler.CrusherScreenHandler;
import net.minecraft.block.BlockState;
import net.minecraft.block.entity.LockableContainerBlockEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.inventory.Inventories;
import net.minecraft.inventory.SidedInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import net.minecraft.text.Text;
import net.minecraft.util.collection.DefaultedList;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.random.Random;

public class CrusherBlockEntity extends LockableContainerBlockEntity implements SidedInventory {

	private static final float FAIL_DAMAGE_PERCENTAGE = 0.01f;
	private static final Text CONTAINER_NAME = Text.translatable("container.echotweaks.crusher");


	private static final int[] INPUT_SLOT_INDICES = new int[]{
		  CrusherScreenHandler.TOP_SLOT_INDEX
		, CrusherScreenHandler.BOTTOM_SLOT_INDEX
	};
	private static final int[] OUTPUT_SLOT_INDICES = new int[]{
		  CrusherScreenHandler.OUTPUT_SLOT_INDEX
	};
	

	private DefaultedList<ItemStack> inventory = createEmptyInventory();

	public CrusherBlockEntity(BlockPos blockPos, BlockState blockState) {
		super(ModBlockEntities.CRUSHER, blockPos, blockState);
	}


	public void attemptCrush(Random random) {
		LOGGER.log("Attempting crush");
		ItemStack topStack = inventory.get(CrusherScreenHandler.TOP_SLOT_INDEX);
		ItemStack bottomStack = inventory.get(CrusherScreenHandler.BOTTOM_SLOT_INDEX);
		ItemStack previousOutputStack = inventory.get(CrusherScreenHandler.OUTPUT_SLOT_INDEX);
		if(cannotCrush(topStack, bottomStack, previousOutputStack)) {
			fail(topStack, bottomStack, previousOutputStack, random);
			return;
		}
		//TODO not fail
	}
	private boolean cannotCrush(ItemStack topStack, ItemStack bottomStack, ItemStack previousOutputStack) {
		return
			topStack.isEmpty() || bottomStack.isEmpty()
			|| topStack.getItem() != bottomStack.getItem()
			|| !previousOutputStack.isEmpty();
	}

	private void fail(ItemStack inputStackA, ItemStack inputStackB, ItemStack previousOutputStack, Random random) {
		LOGGER.log("Failing crush");
		int itemsDamaged = 0;
		if(!inputStackA.isEmpty()) {
			if(damageStack(inputStackA))
				itemsDamaged++;
		}
		if(!inputStackB.isEmpty()) {
			if(damageStack(inputStackB)) {
				itemsDamaged++;
			}
		}
		setOutputOnFail(previousOutputStack, itemsDamaged, random);
	}

	private void setOutputOnFail(ItemStack previousOutput, int damagedItemCount, Random random) {
		tryOutputSand(previousOutput, damagedItemCount, random);
		damageStack(previousOutput);
	}

	private void tryOutputSand(ItemStack previousOutput, int damagedItemCount, Random random) {
		if(damagedItemCount < 1)
			return;

		int sandCount = random.nextInt(damagedItemCount + 1);

		if(previousOutput.isEmpty()) {
			setStack(CrusherScreenHandler.OUTPUT_SLOT_INDEX, new ItemStack(Items.SAND, sandCount));
		} else if(previousOutput.isOf(Items.SAND)) {
			previousOutput.increment(sandCount);
			previousOutput.capCount(previousOutput.getMaxCount());
		}
	}


	/** @returns stack.isDamageable() */
	private boolean damageStack(ItemStack stack) {
		int previousDamage = stack.getDamage();
		int maxDamage = stack.getMaxDamage();
		if(!stack.isDamageable() || previousDamage >= maxDamage)
			return false;

		int penalty = (int) Math.ceil(maxDamage * FAIL_DAMAGE_PERCENTAGE);
		stack.setDamage(previousDamage + penalty);
		return true;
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
