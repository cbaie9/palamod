package palamod.procedures;

import palamod.init.PalamodModGameRules;

import palamod.PalamodMod;

import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.Entity;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.core.registries.BuiltInRegistries;

import java.io.IOException;
import java.io.FileWriter;
import java.io.FileReader;
import java.io.File;
import java.io.BufferedReader;

public class JobsfilecreateautorepairProcedure {
	public static void execute(LevelAccessor world, Entity entity) {
		if (entity == null)
			return;
		File jobs = new File("");
		File cache = new File("");
		com.google.gson.JsonObject main = new com.google.gson.JsonObject();
		com.google.gson.JsonObject main_cache = new com.google.gson.JsonObject();
		String jobs_name = "";
		double i = 0;
		PalamodMod.LOGGER.debug("[Palamod] [ Jobs File create autorepair ] Start procedure");
		if (!(world instanceof ServerLevel _serverLevelGR1 && _serverLevelGR1.getGameRules().get(PalamodModGameRules.DISABLEJOBSGAMERULE.get()))) {
			jobs = ReadjobsserverProcedure.execute(entity);
			cache = ReadcacheProcedure.execute(entity);
			if (!cache.exists()) {
				try {
					File _fmParentDir = cache.getAbsoluteFile().getParentFile();
					if (_fmParentDir != null)
						_fmParentDir.mkdirs();
					cache.createNewFile();
				} catch (IOException e) {
					PalamodMod.LOGGER.error("Failed to create file " + cache, e);
				}
				main.addProperty("last_block_state", (-1));
				main.addProperty("block", (BuiltInRegistries.BLOCK.getKey(Blocks.AIR).toString()));
				try (FileWriter _fmJsonWriter = new FileWriter(cache, java.nio.charset.StandardCharsets.UTF_8)) {
					_fmJsonWriter.write(new com.google.gson.GsonBuilder().setPrettyPrinting().disableHtmlEscaping().create().toJson(main));
				} catch (IOException e) {
					PalamodMod.LOGGER.error("Failed to write JSON file " + cache, e);
				}
			} else {
				{
					com.google.gson.JsonObject _fm_main_cache_read = new Object() {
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
					}.read(cache);
					if (_fm_main_cache_read != null) {
						main_cache = _fm_main_cache_read;
						if (!main_cache.has("last_block_state")) {
							main.addProperty("last_block_state", (-1));
						}
						if (!main_cache.has("block")) {
							main.addProperty("block", (BuiltInRegistries.BLOCK.getKey(Blocks.AIR).toString()));
						}
					}
				}
				try (FileWriter _fmJsonWriter = new FileWriter(cache, java.nio.charset.StandardCharsets.UTF_8)) {
					_fmJsonWriter.write(new com.google.gson.GsonBuilder().setPrettyPrinting().disableHtmlEscaping().create().toJson(main));
				} catch (IOException e) {
					PalamodMod.LOGGER.error("Failed to write JSON file " + cache, e);
				}
			}
			if (!jobs.exists()) {
				try {
					File _fmParentDir = jobs.getAbsoluteFile().getParentFile();
					if (_fmParentDir != null)
						_fmParentDir.mkdirs();
					jobs.createNewFile();
				} catch (IOException e) {
					PalamodMod.LOGGER.error("Failed to create file " + jobs, e);
				}
				main.addProperty("multi_exp", ((world instanceof ServerLevel _serverLevelGR17 ? _serverLevelGR17.getGameRules().get(PalamodModGameRules.JOBS_XP_BASE_MULTIPLIER.get()) : 0) / 100d));
				main.addProperty("next_level_miner", 480);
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
				main.addProperty("last_unlocked_lvl", 0);
				main.addProperty("last_unlocked_type", 0);
				try (FileWriter _fmJsonWriter = new FileWriter(jobs, java.nio.charset.StandardCharsets.UTF_8)) {
					_fmJsonWriter.write(new com.google.gson.GsonBuilder().setPrettyPrinting().disableHtmlEscaping().create().toJson(main));
				} catch (IOException e) {
					PalamodMod.LOGGER.error("Failed to write JSON file " + jobs, e);
				}
			} else {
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
						if (!main.has("multi_exp")) {
							main.addProperty("multi_exp", ((world instanceof ServerLevel _serverLevelGR43 ? _serverLevelGR43.getGameRules().get(PalamodModGameRules.JOBS_XP_BASE_MULTIPLIER.get()) : 0) / 100d));
						}
						jobs_name = "miner";
						for (int _i1 = 0; _i1 < 4; _i1++) {
							if (!main.has(("next_level_" + jobs_name))) {
								main.addProperty(("next_level_" + jobs_name), 480);
							}
							if (!main.has(("lvl_" + jobs_name))) {
								main.addProperty(("lvl_" + jobs_name), 0);
							}
							if (!main.has(("xp_" + jobs_name))) {
								main.addProperty(("xp_" + jobs_name), 0);
							}
							if (!main.has(("xpstreak_" + jobs_name))) {
								main.addProperty(("xpstreak_" + jobs_name), 0);
							}
							if (!main.has(("xpstreak_time_" + jobs_name))) {
								main.addProperty(("xpstreak_time_" + jobs_name), 0);
							}
							if (i == 0) {
								jobs_name = "farmer";
							} else if (i == 1) {
								jobs_name = "hunter";
							} else if (i == 2) {
								jobs_name = "alchi";
							}
							i = i + 1;
						}
						if (!main.has("last_unlocked_lvl")) {
							main.addProperty("last_unlocked_lvl", 0);
						}
						if (!main.has("last_unlocked_type")) {
							main.addProperty("last_unlocked_type", 0);
						}
					}
				}
				try (FileWriter _fmJsonWriter = new FileWriter(jobs, java.nio.charset.StandardCharsets.UTF_8)) {
					_fmJsonWriter.write(new com.google.gson.GsonBuilder().setPrettyPrinting().disableHtmlEscaping().create().toJson(main));
				} catch (IOException e) {
					PalamodMod.LOGGER.error("Failed to write JSON file " + jobs, e);
				}
			}
		}
	}
}