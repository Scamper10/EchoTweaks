/* TODO

This block gives access to a new (very powerful) recipe type
which allows you to combine items that you otherwise couldn't
(usually enchantments)

It needs redstone to activate, and makes a sound like a piston and a stonecutter

Example uses:
	Enchantments:
		infinity + mending
		sharpness + smite + bane + breach + density
		protection combinations (generic, fire, blast, projectile)
		multishot + piercing
		quick charge IV and V

	Items:
		gravel -> sand
		anvil repair
		2x same damageable → max durability according to temp/dura.py (uses top decorative trim if conflict)
*/
package net.echo.echotweaks.block;

import java.util.Optional;

import org.jspecify.annotations.Nullable;

import com.mojang.serialization.MapCodec;

import net.echo.echotweaks.block.ModBlocks.ItemSettingsHelper;
import net.echo.echotweaks.block.entities.CrusherBlockEntity;
import net.echo.echotweaks.block.entities.ModBlockEntities;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.BlockWithEntity;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemPlacementContext;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.BooleanProperty;
import net.minecraft.state.property.EnumProperty;
import net.minecraft.state.property.Properties;
import net.minecraft.state.property.Property;
import net.minecraft.util.ActionResult;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.World;
import net.minecraft.world.block.WireOrientation;

public class CrusherBlock extends BlockWithEntity {
	public static final MapCodec<CrusherBlock> CODEC = createCodec(CrusherBlock::new);
	public static final EnumProperty<Direction> FACING = Properties.HORIZONTAL_FACING;
	public static final BooleanProperty TRIGGERED = Properties.TRIGGERED;

	private static final int DELAY_TICKS = 4;

	@Override
	protected MapCodec<CrusherBlock> getCodec() {
		return CODEC;
	}

	public static final String NAME = "crusher";

	public static final Settings BLOCK_SETTINGS = Settings.create()
		.requiresTool()
		.hardness(11)
		.resistance(267)
		;

	public static final Optional<Item.Settings> ITEM_SETTINGS = ItemSettingsHelper.DEFAULT_ITEM;
	protected CrusherBlock(Settings settings) {
		super(settings);
		this.setDefaultState(getDefaultState()
			.with(FACING, Direction.NORTH)
			.with(TRIGGERED, false)
		);
	}

	@Override
	protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
		builder.add(new Property[]{FACING, TRIGGERED});
	}

	@Override
	public @Nullable BlockEntity createBlockEntity(BlockPos pos, BlockState state) {
		return new CrusherBlockEntity(pos, state);
	}


	@Override
	protected ActionResult onUse(BlockState state, World world, BlockPos pos, PlayerEntity player, BlockHitResult hit) {
		if(!world.isClient() && world.getBlockEntity(pos) instanceof CrusherBlockEntity blockEntity) {
			player.openHandledScreen(blockEntity);
			//TODO player.incrementStat(ModStats...)
		}
		return ActionResult.SUCCESS;
	}


	@Override
	protected void neighborUpdate(
		  BlockState state
		, World world, BlockPos pos
		, Block source, @Nullable WireOrientation wireOrientation
		, boolean notify
	) {
		boolean hasRedstone = world.isReceivingRedstonePower(pos);
		boolean isTriggered = state.get(TRIGGERED);
		if(hasRedstone && !isTriggered) {
			trigger(world, pos, state);
		} else if(!hasRedstone && isTriggered) {
			untrigger(world, pos, state);
		}
	}

	protected void trigger(World world, BlockPos pos, BlockState state) {
		world.scheduleBlockTick(pos, this, DELAY_TICKS);
		world.setBlockState(pos, state.with(TRIGGERED, true), Block.NOTIFY_LISTENERS);
	}

	protected void untrigger(World world, BlockPos pos, BlockState state) {
		world.setBlockState(pos, state.with(TRIGGERED, false), Block.NOTIFY_LISTENERS);
	}

	@Override
	protected void scheduledTick(BlockState state, ServerWorld world, BlockPos pos, Random random) {
		Optional<CrusherBlockEntity> blockEntity = world.getBlockEntity(pos, ModBlockEntities.CRUSHER);
		if(blockEntity.isEmpty())
			return;
		blockEntity.get().attemptCrush(random);
	}


	public BlockState getPlacementState(ItemPlacementContext ctx) {
		return this.getDefaultState()
			.with(FACING, ctx.getHorizontalPlayerFacing().getOpposite());
	}
}
