package palamod.procedures;

import palamod.init.PalamodModItems;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.nbt.NbtOps;
import net.minecraft.nbt.CompoundTag;

public class TankbreaktransfertProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
		if (entity == null)
			return;
		ItemStack output = ItemStack.EMPTY;
		if (!(PalamodModItems.CUSTOM_AIR.get() == (getItemStackNbtFromEntity(entity, "tank_preload")).getItem())) {
			if (world instanceof ServerLevel _level) {
				ItemEntity entityToSpawn = new ItemEntity(_level, x, y, z, (getItemStackNbtFromEntity(entity, "tank_preload")));
				entityToSpawn.setPickUpDelay(10);
				_level.addFreshEntity(entityToSpawn);
			}
		}
		Entity _entity4 = entity;
		_entity4.getPersistentData().put("tank_preload",
				(CompoundTag) ItemStack.OPTIONAL_CODEC.encode(new ItemStack(PalamodModItems.CUSTOM_AIR.get()), _entity4.registryAccess().createSerializationContext(NbtOps.INSTANCE), new CompoundTag()).result().orElseGet(CompoundTag::new));
	}

	private static ItemStack getItemStackNbtFromEntity(Entity entity, String tagName) {
		return ItemStack.OPTIONAL_CODEC.parse(entity.level().registryAccess().createSerializationContext(NbtOps.INSTANCE), entity.getPersistentData().getCompoundOrEmpty(tagName)).result().orElse(ItemStack.EMPTY);
	}
}