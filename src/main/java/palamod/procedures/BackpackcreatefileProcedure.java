package palamod.procedures;

import palamod.PalamodMod;

import net.neoforged.neoforge.server.ServerLifecycleHooks;
import net.neoforged.fml.loading.FMLPaths;

import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.Entity;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.core.registries.BuiltInRegistries;

import java.io.IOException;
import java.io.FileWriter;
import java.io.File;

public class BackpackcreatefileProcedure {
	public static void execute(LevelAccessor world, Entity entity) {
		if (entity == null)
			return;
		double i = 0;
		File backpack_titane = new File("");
		File backpack_endium = new File("");
		File backpack = new File("");
		File backpack_paladium = new File("");
		File backpack_backup = new File("");
		com.google.gson.JsonObject main_backpack_ame = new com.google.gson.JsonObject();
		com.google.gson.JsonObject main_backpack_titane = new com.google.gson.JsonObject();
		com.google.gson.JsonObject main_backpack_pala = new com.google.gson.JsonObject();
		com.google.gson.JsonObject main_backpack_endium = new com.google.gson.JsonObject();
		com.google.gson.JsonObject main_backpack_backup = new com.google.gson.JsonObject();
		backpack = new File((FMLPaths.GAMEDIR.get().toString() + "\\saves\\" + (new Object() {
			public String getWorldName(LevelAccessor _world) {
				net.minecraft.server.MinecraftServer _server = _world instanceof ServerLevel _serverLevel ? _serverLevel.getServer() : ServerLifecycleHooks.getCurrentServer();
				return _server != null ? _server.getWorldData().getLevelName() : "";
			}
		}.getWorldName(world)) + "\\backpack\\" + entity.getStringUUID()), File.separator + "backpack_1.json");
		backpack_titane = new File((FMLPaths.GAMEDIR.get().toString() + "\\saves\\" + (new Object() {
			public String getWorldName(LevelAccessor _world) {
				net.minecraft.server.MinecraftServer _server = _world instanceof ServerLevel _serverLevel ? _serverLevel.getServer() : ServerLifecycleHooks.getCurrentServer();
				return _server != null ? _server.getWorldData().getLevelName() : "";
			}
		}.getWorldName(world)) + "\\backpack\\" + entity.getStringUUID()), File.separator + "backpack_2.json");
		backpack_paladium = new File((FMLPaths.GAMEDIR.get().toString() + "\\saves\\" + (new Object() {
			public String getWorldName(LevelAccessor _world) {
				net.minecraft.server.MinecraftServer _server = _world instanceof ServerLevel _serverLevel ? _serverLevel.getServer() : ServerLifecycleHooks.getCurrentServer();
				return _server != null ? _server.getWorldData().getLevelName() : "";
			}
		}.getWorldName(world)) + "\\backpack\\" + entity.getStringUUID()), File.separator + "backpack_3.json");
		backpack_endium = new File((FMLPaths.GAMEDIR.get().toString() + "\\saves\\" + (new Object() {
			public String getWorldName(LevelAccessor _world) {
				net.minecraft.server.MinecraftServer _server = _world instanceof ServerLevel _serverLevel ? _serverLevel.getServer() : ServerLifecycleHooks.getCurrentServer();
				return _server != null ? _server.getWorldData().getLevelName() : "";
			}
		}.getWorldName(world)) + "\\backpack\\" + entity.getStringUUID()), File.separator + "backpack_4.json");
		backpack_backup = new File((FMLPaths.GAMEDIR.get().toString() + "\\saves\\" + (new Object() {
			public String getWorldName(LevelAccessor _world) {
				net.minecraft.server.MinecraftServer _server = _world instanceof ServerLevel _serverLevel ? _serverLevel.getServer() : ServerLifecycleHooks.getCurrentServer();
				return _server != null ? _server.getWorldData().getLevelName() : "";
			}
		}.getWorldName(world)) + "\\backpack\\" + entity.getStringUUID()), File.separator + "backup.json");
		try {
			File _fmParentDir = backpack.getAbsoluteFile().getParentFile();
			if (_fmParentDir != null)
				_fmParentDir.mkdirs();
			backpack.createNewFile();
		} catch (IOException e) {
			PalamodMod.LOGGER.error("Failed to create file " + backpack, e);
		}
		try {
			File _fmParentDir = backpack_titane.getAbsoluteFile().getParentFile();
			if (_fmParentDir != null)
				_fmParentDir.mkdirs();
			backpack_titane.createNewFile();
		} catch (IOException e) {
			PalamodMod.LOGGER.error("Failed to create file " + backpack_titane, e);
		}
		try {
			File _fmParentDir = backpack_paladium.getAbsoluteFile().getParentFile();
			if (_fmParentDir != null)
				_fmParentDir.mkdirs();
			backpack_paladium.createNewFile();
		} catch (IOException e) {
			PalamodMod.LOGGER.error("Failed to create file " + backpack_paladium, e);
		}
		try {
			File _fmParentDir = backpack_endium.getAbsoluteFile().getParentFile();
			if (_fmParentDir != null)
				_fmParentDir.mkdirs();
			backpack_endium.createNewFile();
		} catch (IOException e) {
			PalamodMod.LOGGER.error("Failed to create file " + backpack_endium, e);
		}
		try {
			File _fmParentDir = backpack_backup.getAbsoluteFile().getParentFile();
			if (_fmParentDir != null)
				_fmParentDir.mkdirs();
			backpack_backup.createNewFile();
		} catch (IOException e) {
			PalamodMod.LOGGER.error("Failed to create file " + backpack_backup, e);
		}
		for (int _i1 = 0; _i1 < 81; _i1++) {
			if (i >= 0 && i <= 8) {
				main_backpack_ame.addProperty(("backpack_inv_" + i), (BuiltInRegistries.ITEM.getKey(Blocks.AIR.asItem()).toString()));
				main_backpack_ame.addProperty(("backpack_num_" + i), 0);
				main_backpack_backup.addProperty("backpack_backup1", 0);
			} else if (i >= 9 && i <= 26) {
				main_backpack_titane.addProperty(("backpack_inv_" + i), (BuiltInRegistries.ITEM.getKey(Blocks.AIR.asItem()).toString()));
				main_backpack_titane.addProperty(("backpack_num_" + i), 0);
				main_backpack_backup.addProperty("backpack_backup2", 0);
			} else if (i >= 27 && i <= 54) {
				main_backpack_pala.addProperty(("backpack_inv_" + i), (BuiltInRegistries.ITEM.getKey(Blocks.AIR.asItem()).toString()));
				main_backpack_pala.addProperty(("backpack_num_" + i), 0);
				main_backpack_backup.addProperty("backpack_backup3", 0);
			} else if (i >= 55 && i <= 80) {
				main_backpack_endium.addProperty(("backpack_inv_" + i), (BuiltInRegistries.ITEM.getKey(Blocks.AIR.asItem()).toString()));
				main_backpack_endium.addProperty(("backpack_num_" + i), 0);
				main_backpack_backup.addProperty("backpack_backup4", 0);
			}
			i = i + 1;
		}
		try (FileWriter _fmJsonWriter = new FileWriter(backpack, java.nio.charset.StandardCharsets.UTF_8)) {
			_fmJsonWriter.write(new com.google.gson.GsonBuilder().setPrettyPrinting().disableHtmlEscaping().create().toJson(main_backpack_ame));
		} catch (IOException e) {
			PalamodMod.LOGGER.error("Failed to write JSON file " + backpack, e);
		}
		try (FileWriter _fmJsonWriter = new FileWriter(backpack_titane, java.nio.charset.StandardCharsets.UTF_8)) {
			_fmJsonWriter.write(new com.google.gson.GsonBuilder().setPrettyPrinting().disableHtmlEscaping().create().toJson(main_backpack_titane));
		} catch (IOException e) {
			PalamodMod.LOGGER.error("Failed to write JSON file " + backpack_titane, e);
		}
		try (FileWriter _fmJsonWriter = new FileWriter(backpack_paladium, java.nio.charset.StandardCharsets.UTF_8)) {
			_fmJsonWriter.write(new com.google.gson.GsonBuilder().setPrettyPrinting().disableHtmlEscaping().create().toJson(main_backpack_pala));
		} catch (IOException e) {
			PalamodMod.LOGGER.error("Failed to write JSON file " + backpack_paladium, e);
		}
		try (FileWriter _fmJsonWriter = new FileWriter(backpack_endium, java.nio.charset.StandardCharsets.UTF_8)) {
			_fmJsonWriter.write(new com.google.gson.GsonBuilder().setPrettyPrinting().disableHtmlEscaping().create().toJson(main_backpack_endium));
		} catch (IOException e) {
			PalamodMod.LOGGER.error("Failed to write JSON file " + backpack_endium, e);
		}
		try (FileWriter _fmJsonWriter = new FileWriter(backpack_backup, java.nio.charset.StandardCharsets.UTF_8)) {
			_fmJsonWriter.write(new com.google.gson.GsonBuilder().setPrettyPrinting().disableHtmlEscaping().create().toJson(main_backpack_backup));
		} catch (IOException e) {
			PalamodMod.LOGGER.error("Failed to write JSON file " + backpack_backup, e);
		}
	}
}