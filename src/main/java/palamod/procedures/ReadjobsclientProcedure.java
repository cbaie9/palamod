package palamod.procedures;

import net.neoforged.neoforge.server.ServerLifecycleHooks;
import net.neoforged.fml.loading.FMLPaths;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.Entity;
import net.minecraft.server.level.ServerLevel;

import java.io.File;

public class ReadjobsclientProcedure {
	public static File execute(LevelAccessor world, Entity entity) {
		if (entity == null)
			return new File("");
		File money = new File("");
		File jobs = new File("");
		if (world.isClientSide()) {
			return new File((FMLPaths.GAMEDIR.get().toString() + "\\saves\\" + (new Object() {
				public String getWorldName(LevelAccessor _world) {
					net.minecraft.server.MinecraftServer _server = _world instanceof ServerLevel _serverLevel ? _serverLevel.getServer() : ServerLifecycleHooks.getCurrentServer();
					return _server != null ? _server.getWorldData().getLevelName() : "";
				}
			}.getWorldName(world)) + "\\jobs\\" + entity.getStringUUID()), File.separator + "jobs.json");
		}
		return ReadjobsserverProcedure.execute(entity);
	}
}