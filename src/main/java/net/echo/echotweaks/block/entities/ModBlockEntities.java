package net.echo.echotweaks.block.entities;

import net.fabricmc.fabric.api.object.builder.v1.block.entity.FabricBlockEntityTypeBuilder;
import net.minecraft.block.Block;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.BlockEntityType;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

import static net.echo.echotweaks.EchoTweaks.MOD_ID;

import net.echo.echotweaks.block.ModBlocks;


public class ModBlockEntities {

	public static final BlockEntityType<CrusherBlockEntity> CRUSHER = register(
		  "crusher"
		, CrusherBlockEntity::new
		, ModBlocks.CRUSHER
	);

	private static <T extends BlockEntity> BlockEntityType<T> register(
		String name,
		FabricBlockEntityTypeBuilder.Factory<? extends T> entityFactory,
		Block... blocks
	) {
		Identifier id = Identifier.of(MOD_ID, name);
		return Registry.register(Registries.BLOCK_ENTITY_TYPE, id, FabricBlockEntityTypeBuilder.<T>create(entityFactory, blocks).build());
	}
	
	public static void init() {}
}
