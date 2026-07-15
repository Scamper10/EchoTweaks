package net.echo.echotweaks.item;

import net.echo.echotweaks.entity.ChorusSnapEntity;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.projectile.ProjectileEntity;
import net.minecraft.entity.projectile.thrown.ExperienceBottleEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ProjectileItem;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.stat.Stats;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Position;
import net.minecraft.world.World;

public class ChorusSnapItem extends Item implements ProjectileItem {

	private static final double THROW_DOWN_POWER = 0.5;
	private static final float THROW_FORWARD_POWER = 1;

	public ChorusSnapItem(Item.Settings settings) {
		super(settings);
	}

	public static Item.Settings createSettings() {
		return new Item.Settings();
	}

	@Override
	public ProjectileEntity createEntity(World world, Position pos, ItemStack stack, Direction direction) {
		return new ChorusSnapEntity(world, pos.getX(), pos.getY(), pos.getZ(), stack);
	}
	
	@Override
	public ActionResult use(World world, PlayerEntity user, Hand hand) {
		ItemStack itemStack = user.getStackInHand(hand);
		// world.playSound(
		// 	  null, user.getX(), user.getY(), user.getZ()
		// 	, null /* here */, SoundCategory.NEUTRAL //TODO soundEvent
		// 	, 0.5F, 0.4F / (world.getRandom().nextFloat() * 0.4F + 0.8F)
		// );
		if (world instanceof ServerWorld serverWorld) {
			ChorusSnapEntity entity = ProjectileEntity.spawnWithVelocity(
				  ChorusSnapEntity::new, serverWorld
				, itemStack, user
				, 0, THROW_FORWARD_POWER, 0 // roll, power, divergence
			);
			entity.addVelocity(0, -THROW_DOWN_POWER, 0);
		}

		user.incrementStat(Stats.USED.getOrCreateStat(this));
		itemStack.decrementUnlessCreative(1, user);
		return ActionResult.SUCCESS;
	}
}
