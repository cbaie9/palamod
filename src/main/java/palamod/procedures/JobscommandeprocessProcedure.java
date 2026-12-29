package palamod.procedures;

import palamod.PalamodMod;

import net.neoforged.fml.loading.FMLPaths;

import net.minecraft.world.entity.Entity;
import net.minecraft.commands.CommandSourceStack;

import java.io.IOException;
import java.io.FileReader;
import java.io.File;
import java.io.BufferedReader;

import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.arguments.DoubleArgumentType;
import com.mojang.brigadier.arguments.BoolArgumentType;

public class JobscommandeprocessProcedure {
	public static void execute(CommandContext<CommandSourceStack> arguments, Entity entity) {
		if (entity == null)
			return;
		com.google.gson.JsonObject main = new com.google.gson.JsonObject();
		double lvl = 0;
		File jobs = new File("");
		jobs = new File((FMLPaths.GAMEDIR.get().toString() + "/serverconfig/palamod/jobs/"), File.separator + (entity.getStringUUID() + ".json"));
		if (jobs.exists()) {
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
					if (1 == DoubleArgumentType.getDouble(arguments, "jobs")) {
						if (BoolArgumentType.getBool(arguments, "set")) {
							main.addProperty("lvl_miner", (DoubleArgumentType.getDouble(arguments, "num")));
						} else {
							main.addProperty("lvl_miner", (new Object() {
								public double get(com.google.gson.JsonObject _json, String _name) {
									try {
										return _json.get(_name).getAsDouble();
									} catch (Exception e) {
										return 0;
									}
								}
							}.get(main, "lvl_miner") + DoubleArgumentType.getDouble(arguments, "num")));
						}
					} else if (2 == DoubleArgumentType.getDouble(arguments, "jobs")) {
						if (BoolArgumentType.getBool(arguments, "set")) {
							main.addProperty("lvl_farmer", (DoubleArgumentType.getDouble(arguments, "num")));
						} else {
							main.addProperty("lvl_farmer", (new Object() {
								public double get(com.google.gson.JsonObject _json, String _name) {
									try {
										return _json.get(_name).getAsDouble();
									} catch (Exception e) {
										return 0;
									}
								}
							}.get(main, "lvl_farmer") + DoubleArgumentType.getDouble(arguments, "num")));
						}
					} else if (3 == DoubleArgumentType.getDouble(arguments, "jobs")) {
						if (BoolArgumentType.getBool(arguments, "set")) {
							main.addProperty("lvl_hunter", (DoubleArgumentType.getDouble(arguments, "num")));
						} else {
							main.addProperty("lvl_hunter", (new Object() {
								public double get(com.google.gson.JsonObject _json, String _name) {
									try {
										return _json.get(_name).getAsDouble();
									} catch (Exception e) {
										return 0;
									}
								}
							}.get(main, "lvl_hunter") + DoubleArgumentType.getDouble(arguments, "num")));
						}
					} else if (4 == DoubleArgumentType.getDouble(arguments, "jobs")) {
						if (BoolArgumentType.getBool(arguments, "set")) {
							main.addProperty("lvl_alchi", (DoubleArgumentType.getDouble(arguments, "num")));
						} else {
							main.addProperty("lvl_alchi", (new Object() {
								public double get(com.google.gson.JsonObject _json, String _name) {
									try {
										return _json.get(_name).getAsDouble();
									} catch (Exception e) {
										return 0;
									}
								}
							}.get(main, "lvl_alchi") + DoubleArgumentType.getDouble(arguments, "num")));
						}
					}
				}
			}
		}
	}
}