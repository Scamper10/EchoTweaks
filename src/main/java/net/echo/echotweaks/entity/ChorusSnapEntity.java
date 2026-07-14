package net.echo.echotweaks.entity;

import net.echo.echotweaks.item.ModItems;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.projectile.thrown.ThrownItemEntity;
import net.minecraft.item.Item;
import net.minecraft.world.World;

public class ChorusSnapEntity extends ThrownItemEntity {

	public ChorusSnapEntity(World world) {
		this(ModEntityTypes.CHORUS_SNAP, world);
	}

	public ChorusSnapEntity(EntityType<? extends ChorusSnapEntity> entityType, World world) {
		super(entityType, world);
	}

	@Override
	protected Item getDefaultItem() {
		return ModItems.CHORUS_SNAP;
	}

}
