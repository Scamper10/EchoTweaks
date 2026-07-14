package net.echo.echotweaks.entity;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnGroup;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.util.Identifier;

import static net.echo.echotweaks.EchoTweaks.MOD_ID;

public abstract class ModEntityTypes {

	public static final EntityType<ChorusSnapEntity> CHORUS_SNAP = register(
		  "chorus_snap"
		, EntityType.Builder.create(ChorusSnapEntity::new, SpawnGroup.MISC)
	);
	
	private static <T extends Entity> EntityType<T> register(String name, EntityType.Builder<T> builder) {
		RegistryKey<EntityType<?>> key = RegistryKey.of(Registries.ENTITY_TYPE.getKey(), Identifier.of(MOD_ID, name));
		return Registry.register(Registries.ENTITY_TYPE, key, builder.build(key));
	}
	
	public static void init() {}
}
