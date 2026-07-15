package net.echo.echotweaks.entity;

import net.echo.echotweaks.item.ModItems;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.projectile.thrown.ThrownItemEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;

public class ChorusSnapEntity extends ThrownItemEntity {

	public ChorusSnapEntity(World world) {
		this(ModEntityTypes.CHORUS_SNAP, world);
	}

	public ChorusSnapEntity(EntityType<? extends ChorusSnapEntity> entityType, World world) {
		super(entityType, world);
	}

	public ChorusSnapEntity(World world, LivingEntity owner, ItemStack stack) {
		super(ModEntityTypes.CHORUS_SNAP, owner, world, stack);
	}

	public ChorusSnapEntity(World world, double x, double y, double z, ItemStack stack) {
		super(ModEntityTypes.CHORUS_SNAP, x, y, z, world, stack);
	}

	@Override
	protected Item getDefaultItem() {
		return ModItems.CHORUS_SNAP;
	}

}
