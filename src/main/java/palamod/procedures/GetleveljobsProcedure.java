package palamod.procedures;

import palamod.init.PalamodModGameRules;

import palamod.PalamodMod;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.Entity;
import net.minecraft.server.level.ServerLevel;

import java.io.IOException;
import java.io.FileReader;
import java.io.File;
import java.io.BufferedReader;

public class GetleveljobsProcedure {
	public static double execute(LevelAccessor world, Entity entity, String jobs_name) {
		if (entity == null || jobs_name == null)
			return 0;
		double lvl = 0;
		File jobs = new File("");
		com.google.gson.JsonObject jobs_main = new com.google.gson.JsonObject();
		jobs = GetjobsfileProcedure.execute(entity);
		if (!(world instanceof ServerLevel _serverLevelGR0 && _serverLevelGR0.getGameRules().get(PalamodModGameRules.DISABLEJOBSGAMERULE.get()))) {
			if (jobs.exists() && ((jobs_name).equals("miner") || (jobs_name).equals("farmer") || (jobs_name).equals("hunter") || (jobs_name).equals("alchi"))) {
				{
					com.google.gson.JsonObject _fm_jobs_main_read = new Object() {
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
					if (_fm_jobs_main_read != null) {
						jobs_main = _fm_jobs_main_read;
						lvl = new Object() {
							public double get(com.google.gson.JsonObject _json, String _name) {
								try {
									return _json.get(_name).getAsDouble();
								} catch (Exception e) {
									return 0;
								}
							}
						}.get(jobs_main, ("lvl_" + jobs_name));
					}
				}
				return Math.round(lvl);
			} else {
				lvl = -1;
			}
		} else {/*failsafe when jobs are disable | used in cauldron to get levels to craft glueball*/
			lvl = 99999;
		}
		return lvl;
	}
}