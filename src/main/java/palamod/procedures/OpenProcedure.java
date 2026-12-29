package palamod.procedures;

import palamod.PalamodMod;

import net.neoforged.fml.loading.FMLPaths;

import net.minecraft.world.entity.Entity;

import java.io.IOException;
import java.io.FileWriter;
import java.io.File;

public class OpenProcedure {
	public static void execute(Entity entity) {
		if (entity == null)
			return;
		File money = new File("");
		File jobs = new File("");
		com.google.gson.JsonObject main = new com.google.gson.JsonObject();
		jobs = new File((FMLPaths.GAMEDIR.get().toString() + "/serverconfig/palamod/jobs/"), File.separator + (entity.getStringUUID() + ".json"));
		if (!jobs.exists()) {
			try {
				File _fmParentDir = jobs.getAbsoluteFile().getParentFile();
				if (_fmParentDir != null)
					_fmParentDir.mkdirs();
				jobs.createNewFile();
			} catch (IOException e) {
				PalamodMod.LOGGER.error("Failed to create file " + jobs, e);
			}
			main.addProperty("next_level_miner", 50);
			main.addProperty("next_level_farmer", 480);
			main.addProperty("next_level_hunter", 480);
			main.addProperty("next_level_alchi", 480);
			main.addProperty("lvl_miner", 0);
			main.addProperty("lvl_farmer", 0);
			main.addProperty("lvl_hunter", 0);
			main.addProperty("lvl_alchi", 0);
			main.addProperty("xp_miner", 0);
			main.addProperty("xp_farmer", 0);
			main.addProperty("xp_hunter", 0);
			main.addProperty("xp_alchi", 0);
			main.addProperty("xpstreak_miner", 0);
			main.addProperty("xpstreak_time_miner", 0);
			main.addProperty("xpstreak_time_farmer", 0);
			main.addProperty("xpstreak_farmer", 0);
			main.addProperty("xpstreak_time_hunter", 0);
			main.addProperty("xpstreak_hunter", 0);
			main.addProperty("xpstreak_time_alchi", 0);
			main.addProperty("xpstreak_alchi", 0);
			try (FileWriter _fmJsonWriter = new FileWriter(jobs, java.nio.charset.StandardCharsets.UTF_8)) {
				_fmJsonWriter.write(new com.google.gson.GsonBuilder().setPrettyPrinting().disableHtmlEscaping().create().toJson(main));
			} catch (IOException e) {
				PalamodMod.LOGGER.error("Failed to write JSON file " + jobs, e);
			}
		}
	}
}