package palamod.procedures;

import net.neoforged.neoforge.server.ServerLifecycleHooks;
import net.neoforged.fml.loading.FMLPaths;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.Entity;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.network.chat.Component;

import java.io.File;

public class GetdirectoryjobsProcedure {
	public static void execute(LevelAccessor world, Entity entity) {
		if (entity == null)
			return;
		File jobs = new File("");
		if (entity instanceof ServerPlayer _player)
			_player.sendSystemMessage(Component.literal((FMLPaths.GAMEDIR.get().toString() + "\\saves\\" + (new Object() {
				public String getWorldName(LevelAccessor _world) {
					net.minecraft.server.MinecraftServer _server = _world instanceof ServerLevel _serverLevel ? _serverLevel.getServer() : ServerLifecycleHooks.getCurrentServer();
					return _server != null ? _server.getWorldData().getLevelName() : "";
				}
			}.getWorldName(world)) + "\\jobs\\" + entity.getStringUUID())), false);
	}
}