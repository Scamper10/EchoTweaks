package net.echo.echotweaks.item;

import net.echo.echotweaks.entity.ChorusSnapEntity;
import net.minecraft.entity.projectile.ProjectileEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ProjectileItem;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Position;
import net.minecraft.world.World;

public class ChorusSnapItem extends Item implements ProjectileItem {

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
	
}
