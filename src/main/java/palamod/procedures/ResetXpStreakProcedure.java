package palamod.procedures;

import palamod.init.PalamodModGameRules;

import palamod.PalamodMod;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.Entity;
import net.minecraft.server.level.ServerLevel;

import java.io.IOException;
import java.io.FileWriter;
import java.io.FileReader;
import java.io.File;
import java.io.BufferedReader;

public class ResetXpStreakProcedure {
	public static void execute(LevelAccessor world, Entity entity) {
		if (entity == null)
			return;
		File jobs = new File("");
		com.google.gson.JsonObject main = new com.google.gson.JsonObject();
		jobs = GetjobsfileProcedure.execute(entity);
		if (jobs.exists() && !(world instanceof ServerLevel _serverLevelGR1 && _serverLevelGR1.getGameRules().get(PalamodModGameRules.DISABLEJOBSGAMERULE.get()))) {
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
					main.addProperty("xpstreak_miner", 0);
					main.addProperty("xpstreak_farmer", 0);
					main.addProperty("xpstreak_hunter", 0);
					main.addProperty("xpstreak_alchi", 0);
				}
			}
			PalamodMod.LOGGER.debug(("[ResetXpStreak] Reseted Xp streak for %1".replace("%1", entity.getDisplayName().getString())));
			try (FileWriter _fmJsonWriter = new FileWriter(jobs, java.nio.charset.StandardCharsets.UTF_8)) {
				_fmJsonWriter.write(new com.google.gson.GsonBuilder().setPrettyPrinting().disableHtmlEscaping().create().toJson(main));
			} catch (IOException e) {
				PalamodMod.LOGGER.error("Failed to write JSON file " + jobs, e);
			}
		}
	}
}