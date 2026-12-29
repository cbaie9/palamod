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

public class GetnextlevelxpProcedure {
	public static double execute(LevelAccessor world, Entity entity, double jobs_id) {
		if (entity == null)
			return 0;
		File jobs = new File("");
		com.google.gson.JsonObject main = new com.google.gson.JsonObject();
		double output = 0;
		double lvl = 0;
		String jobs_str = "";
		if (jobs_id == 1) {
			jobs_str = "miner";
		} else if (jobs_id == 2) {
			jobs_str = "farmer";
		} else if (jobs_id == 3) {
			jobs_str = "hunter";
		} else {
			jobs_str = "alchi";
		}
		jobs = GetjobsfileProcedure.execute(entity);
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
					lvl = new Object() {
						public double get(com.google.gson.JsonObject _json, String _name) {
							try {
								return _json.get(_name).getAsDouble();
							} catch (Exception e) {
								return 0;
							}
						}
					}.get(main, ("lvl_" + jobs_str)) + 1;
					if (world instanceof ServerLevel _serverLevelGR2 && _serverLevelGR2.getGameRules().get(PalamodModGameRules.JOBS_LEVEL_BASE.get())) {/*true=lv sur 100*/
						if (0 <= new Object() {
							public double get(com.google.gson.JsonObject _json, String _name) {
								try {
									return _json.get(_name).getAsDouble();
								} catch (Exception e) {
									return 0;
								}
							}
						}.get(main, ("lvl_" + jobs_str)) && 9 >= new Object() {
							public double get(com.google.gson.JsonObject _json, String _name) {
								try {
									return _json.get(_name).getAsDouble();
								} catch (Exception e) {
									return 0;
								}
							}
						}.get(main, ("lvl_" + jobs_str))) {
							output = Math.pow(435.6292733199 * lvl, 1.30951646);
						} else if (10 <= new Object() {
							public double get(com.google.gson.JsonObject _json, String _name) {
								try {
									return _json.get(_name).getAsDouble();
								} catch (Exception e) {
									return 0;
								}
							}
						}.get(main, ("lvl_" + jobs_str)) && 14 >= new Object() {
							public double get(com.google.gson.JsonObject _json, String _name) {
								try {
									return _json.get(_name).getAsDouble();
								} catch (Exception e) {
									return 0;
								}
							}
						}.get(main, ("lvl_" + jobs_str))) {
							output = Math.pow(171.2616392443 * lvl, 1.7688843774);
						} else if (15 <= new Object() {
							public double get(com.google.gson.JsonObject _json, String _name) {
								try {
									return _json.get(_name).getAsDouble();
								} catch (Exception e) {
									return 0;
								}
							}
						}.get(main, ("lvl_" + jobs_str)) && 19 >= new Object() {
							public double get(com.google.gson.JsonObject _json, String _name) {
								try {
									return _json.get(_name).getAsDouble();
								} catch (Exception e) {
									return 0;
								}
							}
						}.get(main, ("lvl_" + jobs_str))) {
							output = Math.pow(121.6760052337 * lvl, 1.8976294404);
						} else if (20 <= new Object() {
							public double get(com.google.gson.JsonObject _json, String _name) {
								try {
									return _json.get(_name).getAsDouble();
								} catch (Exception e) {
									return 0;
								}
							}
						}.get(main, ("lvl_" + jobs_str)) && 29 >= new Object() {
							public double get(com.google.gson.JsonObject _json, String _name) {
								try {
									return _json.get(_name).getAsDouble();
								} catch (Exception e) {
									return 0;
								}
							}
						}.get(main, ("lvl_" + jobs_str))) {
							output = Math.pow(88.4059273476 * lvl, 2.0044827636);
						} else if (30 <= new Object() {
							public double get(com.google.gson.JsonObject _json, String _name) {
								try {
									return _json.get(_name).getAsDouble();
								} catch (Exception e) {
									return 0;
								}
							}
						}.get(main, ("lvl_" + jobs_str)) && 39 >= new Object() {
							public double get(com.google.gson.JsonObject _json, String _name) {
								try {
									return _json.get(_name).getAsDouble();
								} catch (Exception e) {
									return 0;
								}
							}
						}.get(main, ("lvl_" + jobs_str))) {
							output = Math.pow(67.1551422088 * lvl, 2.0862726528);
						} else if (40 <= new Object() {
							public double get(com.google.gson.JsonObject _json, String _name) {
								try {
									return _json.get(_name).getAsDouble();
								} catch (Exception e) {
									return 0;
								}
							}
						}.get(main, ("lvl_" + jobs_str)) && 49 >= new Object() {
							public double get(com.google.gson.JsonObject _json, String _name) {
								try {
									return _json.get(_name).getAsDouble();
								} catch (Exception e) {
									return 0;
								}
							}
						}.get(main, ("lvl_" + jobs_str))) {
							output = Math.pow(56.7868999727 * lvl, 2.1320486715);
						} else if (50 <= new Object() {
							public double get(com.google.gson.JsonObject _json, String _name) {
								try {
									return _json.get(_name).getAsDouble();
								} catch (Exception e) {
									return 0;
								}
							}
						}.get(main, ("lvl_" + jobs_str))) {
							output = Math.pow(45.0822595645 * lvl, 2.19000911781);
						}
					} else {/*false=lv sur 20*/
						output = -0.0726 * Math.pow(lvl, 5) + 2.8895 * Math.pow(lvl, 4) + 32.403 * Math.pow(lvl, 3) + 5886.4 * Math.pow(lvl, 2) + 1944.3 * lvl + 13715;
						PalamodMod.LOGGER.debug(("getnextlevel:output:" + output + " - Level actuelle - " + lvl));
					}
				}
			}
		}
		return output * ((world instanceof ServerLevel _serverLevelGR18 ? _serverLevelGR18.getGameRules().get(PalamodModGameRules.BASE_JOB_LEVEL_MULTIPLIER.get()) : 0) / 1000d);
	}
}