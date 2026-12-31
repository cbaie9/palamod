package palamod.procedures;

import palamod.PalamodMod;

import net.neoforged.neoforge.server.ServerLifecycleHooks;
import net.neoforged.fml.loading.FMLPaths;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.Entity;
import net.minecraft.server.level.ServerLevel;

import java.io.IOException;
import java.io.FileWriter;
import java.io.FileReader;
import java.io.File;
import java.io.BufferedReader;

public class AddclickcoinProcedure {
	public static void execute(LevelAccessor world, Entity entity) {
		if (entity == null)
			return;
		File jobs = new File("");
		com.google.gson.JsonObject main = new com.google.gson.JsonObject();
		double lvl = 0;
		double coin = 0;
		double active_cps = 0;
		jobs = new File((FMLPaths.GAMEDIR.get().toString() + "\\saves\\" + (new Object() {
			public String getWorldName(LevelAccessor _world) {
				net.minecraft.server.MinecraftServer _server = _world instanceof ServerLevel _serverLevel ? _serverLevel.getServer() : ServerLifecycleHooks.getCurrentServer();
				return _server != null ? _server.getWorldData().getLevelName() : "";
			}
		}.getWorldName(world)) + "\\clicker\\" + entity.getStringUUID()), File.separator + "clicker_info.json");
		PalamodMod.LOGGER.info("CLICKER ");
		{
			com.google.gson.JsonObject _fm_main_read = new Object() {
				public com.google.gson.JsonObject read(File _file) {
					try (BufferedReader _reader = new BufferedReader(new FileReader(_file, java.nio.charset.StandardCharsets.UTF_8))) {
						com.google.gson.JsonElement _element = com.google.gson.JsonParser.parseReader(_reader);
						if (_element.isJsonObject())
							return _element.getAsJsonObject();
						if (_element.isJsonNull())
							return new com.google.gson.JsonObject();
						PalamodMod.LOGGER.error("JSON file " + _file + " does not contain a JSON object");
					} catch (IOException | RuntimeException e) {
						PalamodMod.LOGGER.error("Failed to read JSON file " + _file, e);
					}
					return null;
				}
			}.read(jobs);
			if (_fm_main_read != null) {
				main = _fm_main_read;
				coin = new Object() {
					public double get(com.google.gson.JsonObject _json, String _name) {
						try {
							return _json.get(_name).getAsDouble();
						} catch (Exception e) {
							return 0;
						}
					}
				}.get(main, "coin");
				active_cps = new Object() {
					public double get(com.google.gson.JsonObject _json, String _name) {
						try {
							return _json.get(_name).getAsDouble();
						} catch (Exception e) {
							return 0;
						}
					}
				}.get(main, "cps_active");
			}
		}
		main.addProperty("coin", (coin + active_cps));
		try (FileWriter _fmJsonWriter = new FileWriter(jobs, java.nio.charset.StandardCharsets.UTF_8)) {
			_fmJsonWriter.write(new com.google.gson.GsonBuilder().setPrettyPrinting().disableHtmlEscaping().create().toJson(main));
		} catch (IOException e) {
			PalamodMod.LOGGER.error("Failed to write JSON file " + jobs, e);
		}
	}
}