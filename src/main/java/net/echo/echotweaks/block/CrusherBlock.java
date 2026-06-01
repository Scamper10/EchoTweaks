/* TODO

This block gives access to a new (very powerful) recipe type
which allows you to combine items that you otherwise couldn't
(usually enchantments)

It needs redstone to activate, and makes a sound like a piston and a stonecutter

Recipe:
	DPD
	i i
	DPD
D = deepslate
P = piston
i = netherite ingot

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
		2x same damageable → 1.5x max durability (= 3/4 of the sum) (removes decorative trims)
*/
package net.echo.echotweaks.block;

import org.jspecify.annotations.Nullable;

import com.mojang.serialization.MapCodec;

import net.minecraft.block.BlockState;
import net.minecraft.block.BlockWithEntity;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.util.math.BlockPos;

public class CrusherBlock extends BlockWithEntity {
	public static final MapCodec<CrusherBlock> CODEC = createCodec(CrusherBlock::new);

	@Override
	protected MapCodec<CrusherBlock> getCodec() {
		return CODEC;
	}

	CrusherBlock(Settings settings) {
		super(settings);
	}

	@Override
	public @Nullable BlockEntity createBlockEntity(BlockPos pos, BlockState state) {
		return null;
	}

}
