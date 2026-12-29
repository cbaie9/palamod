package palamod.procedures;

import palamod.network.PalamodModVariables;

import palamod.PalamodMod;

import net.neoforged.neoforge.server.ServerLifecycleHooks;
import net.neoforged.fml.loading.FMLPaths;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.Entity;
import net.minecraft.server.level.ServerLevel;

import java.io.IOException;
import java.io.FileReader;
import java.io.File;
import java.io.BufferedReader;

public class Clickergetdizp2Procedure {
	public static double execute(LevelAccessor world, Entity entity) {
		if (entity == null)
			return 0;
		File clicker_buildings = new File("");
		com.google.gson.JsonObject main_clicker_buildings = new com.google.gson.JsonObject();
		double exit = 0;
		double input = 0;
		clicker_buildings = new File((FMLPaths.GAMEDIR.get().toString() + "\\saves\\" + (new Object() {
			public String getWorldName(LevelAccessor _world) {
				net.minecraft.server.MinecraftServer _server = _world instanceof ServerLevel _serverLevel ? _serverLevel.getServer() : ServerLifecycleHooks.getCurrentServer();
				return _server != null ? _server.getWorldData().getLevelName() : "";
			}
		}.getWorldName(world)) + "\\clicker\\" + entity.getStringUUID()), File.separator + "clicker_build.json");
		if (clicker_buildings.exists()) {
			{
				com.google.gson.JsonObject _fm_main_clicker_buildings_read = new Object() {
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
				}.read(clicker_buildings);
				if (_fm_main_clicker_buildings_read != null) {
					main_clicker_buildings = _fm_main_clicker_buildings_read;
					input = new Object() {
						public double get(com.google.gson.JsonObject _json, String _name) {
							try {
								return _json.get(_name).getAsDouble();
							} catch (Exception e) {
								return 0;
							}
						}
					}.get(main_clicker_buildings, ("building_p" + Math.round(PalamodModVariables.MapVariables.get(world).clicker_page) + "_n2"));
				}
			}
			if (9 >= input && 0 <= input) {
				exit = 0;
			} else if (19 >= input && 10 <= input) {
				exit = 1;
			} else if (29 >= input && 20 <= input) {
				exit = 2;
			} else if (39 >= input && 30 <= input) {
				exit = 3;
			} else if (49 >= input && 40 <= input) {
				exit = 4;
			} else if (59 >= input && 50 <= input) {
				exit = 5;
			} else if (69 >= input && 60 <= input) {
				exit = 6;
			} else if (79 >= input && 70 <= input) {
				exit = 7;
			} else if (89 >= input && 80 <= input) {
				exit = 8;
			} else if (99 >= input && 90 <= input) {
				exit = 9;
			} else {
				exit = 10;
			}
		}
		return exit;
	}
}