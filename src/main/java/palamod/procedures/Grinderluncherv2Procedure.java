package palamod.procedures;

import palamod.PalamodMod;

import net.neoforged.fml.loading.FMLPaths;

import net.minecraft.world.level.LevelAccessor;

import java.io.IOException;
import java.io.FileReader;
import java.io.File;
import java.io.BufferedReader;

public class Grinderluncherv2Procedure {
	public static void execute(LevelAccessor world, double x, double y, double z) {
		File file = new File("");
		com.google.gson.JsonObject main_obj = new com.google.gson.JsonObject();
		file = new File((FMLPaths.GAMEDIR.get().toString() + "/serverconfig/palamod/defaultconfig/"), File.separator + "palamod-configuration-custom.json");
		if (!file.exists()) {
			Gcodev4Procedure.execute(world, x, y, z);
		}
		if (file.exists()) {
			{
				com.google.gson.JsonObject _fm_main_obj_read = new Object() {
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
				}.read(file);
				if (_fm_main_obj_read != null) {
					main_obj = _fm_main_obj_read;
					if (new Object() {
						public boolean get(com.google.gson.JsonObject _json, String _name) {
							try {
								return _json.get(_name).getAsBoolean();
							} catch (Exception e) {
								return false;
							}
						}
					}.get(main_obj, "Grinder-Custom")) {
						Gcodev4customProcedure.execute(world, x, y, z);
					} else {
						Gcodev4Procedure.execute(world, x, y, z);
					}
				}
			}
		}
	}
}