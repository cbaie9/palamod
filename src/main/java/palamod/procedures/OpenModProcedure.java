package palamod.procedures;

import palamod.PalamodMod;

import net.neoforged.fml.loading.FMLPaths;

import java.io.IOException;
import java.io.FileWriter;
import java.io.File;

public class OpenModProcedure {
	public static void execute() {
		File file = new File("");
		File file2 = new File("");
		com.google.gson.JsonObject main = new com.google.gson.JsonObject();
		com.google.gson.JsonObject main2 = new com.google.gson.JsonObject();
		file2 = new File((FMLPaths.GAMEDIR.get().toString() + "/config/palamod/"), File.separator + "palamod-configuration-client.json");
		file = new File((FMLPaths.GAMEDIR.get().toString() + "/serverconfig/palamod/defaultconfig/"), File.separator + "palamod-configuration-custom.json");
		if (!file2.exists()) {
			try {
				File _fmParentDir = file2.getAbsoluteFile().getParentFile();
				if (_fmParentDir != null)
					_fmParentDir.mkdirs();
				file2.createNewFile();
			} catch (IOException e) {
				PalamodMod.LOGGER.error("Failed to create file " + file2, e);
			}
			main2.addProperty("Devmod", false);
			main2.addProperty("language", "english");
			try (FileWriter _fmJsonWriter = new FileWriter(file2, java.nio.charset.StandardCharsets.UTF_8)) {
				_fmJsonWriter.write(new com.google.gson.GsonBuilder().setPrettyPrinting().disableHtmlEscaping().create().toJson(main2));
			} catch (IOException e) {
				PalamodMod.LOGGER.error("Failed to write JSON file " + file2, e);
			}
		}
		if (!file.exists()) {
			try {
				File _fmParentDir = file.getAbsoluteFile().getParentFile();
				if (_fmParentDir != null)
					_fmParentDir.mkdirs();
				file.createNewFile();
			} catch (IOException e) {
				PalamodMod.LOGGER.error("Failed to create file " + file, e);
			}
			main.addProperty("Crusher-Custom", false);
			main.addProperty("Crusher-amethyst-input", 32);
			main.addProperty("Crusher-titane-input", 32);
			main.addProperty("Crusher-paladium-input", 64);
			main.addProperty("Crusher-endium-input", 128);
			main.addProperty("Crusher-amethyst-output", 5);
			main.addProperty("Crusher-titane-output", 15);
			main.addProperty("Crusher-paladium-output", 15);
			main.addProperty("Crusher-endium-output", 1);
			main.addProperty("Grinder-Custom", false);
			main.addProperty("Grinder-Capacity", 100);
			main.addProperty("Grinder-loading_time1", 4);
			main.addProperty("Grinder-loading_time2", 10);
			main.addProperty("Grinder-loading_time3", 10);
			try (FileWriter _fmJsonWriter = new FileWriter(file, java.nio.charset.StandardCharsets.UTF_8)) {
				_fmJsonWriter.write(new com.google.gson.GsonBuilder().setPrettyPrinting().disableHtmlEscaping().create().toJson(main));
			} catch (IOException e) {
				PalamodMod.LOGGER.error("Failed to write JSON file " + file, e);
			}
		}
	}
}