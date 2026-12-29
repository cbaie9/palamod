package palamod.procedures;

import palamod.network.PalamodModVariables;

import palamod.PalamodMod;

import net.minecraft.world.entity.Entity;

import java.io.IOException;
import java.io.FileReader;
import java.io.File;
import java.io.BufferedReader;

public class LastunlockedgetspriteProcedure {
	public static double execute(Entity entity) {
		if (entity == null)
			return 0;
		File jobs = new File("");
		com.google.gson.JsonObject main = new com.google.gson.JsonObject();
		double output = 0;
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
					if (100 <= new Object() {
						public double get(com.google.gson.JsonObject _json, String _name) {
							try {
								return _json.get(_name).getAsDouble();
							} catch (Exception e) {
								return 0;
							}
						}
					}.get(main, "lvl_miner")) {
						{
							PalamodModVariables.PlayerVariables _vars = entity.getData(PalamodModVariables.PLAYER_VARIABLES);
							_vars.last_unlocked_miner = "Endium pickaxe";
							_vars.markSyncDirty();
						}
						output = 24;
					} else if (95 <= new Object() {
						public double get(com.google.gson.JsonObject _json, String _name) {
							try {
								return _json.get(_name).getAsDouble();
							} catch (Exception e) {
								return 0;
							}
						}
					}.get(main, "lvl_miner")) {
						{
							PalamodModVariables.PlayerVariables _vars = entity.getData(PalamodModVariables.PLAYER_VARIABLES);
							_vars.last_unlocked_miner = "God villager";
							_vars.markSyncDirty();
						}
						output = 23;
					} else if (74 <= new Object() {
						public double get(com.google.gson.JsonObject _json, String _name) {
							try {
								return _json.get(_name).getAsDouble();
							} catch (Exception e) {
								return 0;
							}
						}
					}.get(main, "lvl_miner")) {
						{
							PalamodModVariables.PlayerVariables _vars = entity.getData(PalamodModVariables.PLAYER_VARIABLES);
							_vars.last_unlocked_miner = "Sponge Tnt";
							_vars.markSyncDirty();
						}
						output = 22;
					} else if (65 <= new Object() {
						public double get(com.google.gson.JsonObject _json, String _name) {
							try {
								return _json.get(_name).getAsDouble();
							} catch (Exception e) {
								return 0;
							}
						}
					}.get(main, "lvl_miner")) {
						{
							PalamodModVariables.PlayerVariables _vars = entity.getData(PalamodModVariables.PLAYER_VARIABLES);
							_vars.last_unlocked_miner = "Paladium excavator";
							_vars.markSyncDirty();
						}
						output = 21;
					} else if (56 <= new Object() {
						public double get(com.google.gson.JsonObject _json, String _name) {
							try {
								return _json.get(_name).getAsDouble();
							} catch (Exception e) {
								return 0;
							}
						}
					}.get(main, "lvl_miner")) {
						{
							PalamodModVariables.PlayerVariables _vars = entity.getData(PalamodModVariables.PLAYER_VARIABLES);
							_vars.last_unlocked_miner = "Paladium Forge";
							_vars.markSyncDirty();
						}
						output = 20;
					} else if (50 <= new Object() {
						public double get(com.google.gson.JsonObject _json, String _name) {
							try {
								return _json.get(_name).getAsDouble();
							} catch (Exception e) {
								return 0;
							}
						}
					}.get(main, "lvl_miner")) {
						{
							PalamodModVariables.PlayerVariables _vars = entity.getData(PalamodModVariables.PLAYER_VARIABLES);
							_vars.last_unlocked_miner = "Xp Bottle";
							_vars.markSyncDirty();
						}
						output = 19;
					} else if (48 <= new Object() {
						public double get(com.google.gson.JsonObject _json, String _name) {
							try {
								return _json.get(_name).getAsDouble();
							} catch (Exception e) {
								return 0;
							}
						}
					}.get(main, "lvl_miner")) {
						{
							PalamodModVariables.PlayerVariables _vars = entity.getData(PalamodModVariables.PLAYER_VARIABLES);
							_vars.last_unlocked_miner = "Wither Tnt";
							_vars.markSyncDirty();
						}
						output = 18;
					} else if (45 <= new Object() {
						public double get(com.google.gson.JsonObject _json, String _name) {
							try {
								return _json.get(_name).getAsDouble();
							} catch (Exception e) {
								return 0;
							}
						}
					}.get(main, "lvl_miner")) {
						{
							PalamodModVariables.PlayerVariables _vars = entity.getData(PalamodModVariables.PLAYER_VARIABLES);
							_vars.last_unlocked_miner = "Titane excavator";
							_vars.markSyncDirty();
						}
						output = 17;
					} else if (44 <= new Object() {
						public double get(com.google.gson.JsonObject _json, String _name) {
							try {
								return _json.get(_name).getAsDouble();
							} catch (Exception e) {
								return 0;
							}
						}
					}.get(main, "lvl_miner")) {
						{
							PalamodModVariables.PlayerVariables _vars = entity.getData(PalamodModVariables.PLAYER_VARIABLES);
							_vars.last_unlocked_miner = "Slime Obsidian";
							_vars.markSyncDirty();
						}
						output = 16;
					} else if (42 <= new Object() {
						public double get(com.google.gson.JsonObject _json, String _name) {
							try {
								return _json.get(_name).getAsDouble();
							} catch (Exception e) {
								return 0;
							}
						}
					}.get(main, "lvl_miner")) {
						{
							PalamodModVariables.PlayerVariables _vars = entity.getData(PalamodModVariables.PLAYER_VARIABLES);
							_vars.last_unlocked_miner = "Sulfuric obsidian";
							_vars.markSyncDirty();
						}
						output = 15;
					} else if (39 <= new Object() {
						public double get(com.google.gson.JsonObject _json, String _name) {
							try {
								return _json.get(_name).getAsDouble();
							} catch (Exception e) {
								return 0;
							}
						}
					}.get(main, "lvl_miner")) {
						{
							PalamodModVariables.PlayerVariables _vars = entity.getData(PalamodModVariables.PLAYER_VARIABLES);
							_vars.last_unlocked_miner = "Lava obsidian";
							_vars.markSyncDirty();
						}
						output = 14;
					} else if (37 <= new Object() {
						public double get(com.google.gson.JsonObject _json, String _name) {
							try {
								return _json.get(_name).getAsDouble();
							} catch (Exception e) {
								return 0;
							}
						}
					}.get(main, "lvl_miner")) {
						{
							PalamodModVariables.PlayerVariables _vars = entity.getData(PalamodModVariables.PLAYER_VARIABLES);
							_vars.last_unlocked_miner = "Dollars Stone";
							_vars.markSyncDirty();
						}
						output = 13;
					} else if (34 <= new Object() {
						public double get(com.google.gson.JsonObject _json, String _name) {
							try {
								return _json.get(_name).getAsDouble();
							} catch (Exception e) {
								return 0;
							}
						}
					}.get(main, "lvl_miner")) {
						{
							PalamodModVariables.PlayerVariables _vars = entity.getData(PalamodModVariables.PLAYER_VARIABLES);
							_vars.last_unlocked_miner = "All spike types";
							_vars.markSyncDirty();
						}
						output = 12;
					} else if (30 <= new Object() {
						public double get(com.google.gson.JsonObject _json, String _name) {
							try {
								return _json.get(_name).getAsDouble();
							} catch (Exception e) {
								return 0;
							}
						}
					}.get(main, "lvl_miner")) {
						{
							PalamodModVariables.PlayerVariables _vars = entity.getData(PalamodModVariables.PLAYER_VARIABLES);
							_vars.last_unlocked_miner = "Voidstone Minage";
							_vars.markSyncDirty();
						}
						output = 11;
					} else if (25 <= new Object() {
						public double get(com.google.gson.JsonObject _json, String _name) {
							try {
								return _json.get(_name).getAsDouble();
							} catch (Exception e) {
								return 0;
							}
						}
					}.get(main, "lvl_miner")) {
						{
							PalamodModVariables.PlayerVariables _vars = entity.getData(PalamodModVariables.PLAYER_VARIABLES);
							_vars.last_unlocked_miner = "Cobblebreaker";
							_vars.markSyncDirty();
						}
						output = 10;
					} else if (23 <= new Object() {
						public double get(com.google.gson.JsonObject _json, String _name) {
							try {
								return _json.get(_name).getAsDouble();
							} catch (Exception e) {
								return 0;
							}
						}
					}.get(main, "lvl_miner")) {
						{
							PalamodModVariables.PlayerVariables _vars = entity.getData(PalamodModVariables.PLAYER_VARIABLES);
							_vars.last_unlocked_miner = "Mega boom obsidian";
							_vars.markSyncDirty();
						}
						output = 9;
					} else if (22 <= new Object() {
						public double get(com.google.gson.JsonObject _json, String _name) {
							try {
								return _json.get(_name).getAsDouble();
							} catch (Exception e) {
								return 0;
							}
						}
					}.get(main, "lvl_miner")) {
						{
							PalamodModVariables.PlayerVariables _vars = entity.getData(PalamodModVariables.PLAYER_VARIABLES);
							_vars.last_unlocked_miner = "Compact obsidian";
							_vars.markSyncDirty();
						}
						output = 8;
					} else if (18 <= new Object() {
						public double get(com.google.gson.JsonObject _json, String _name) {
							try {
								return _json.get(_name).getAsDouble();
							} catch (Exception e) {
								return 0;
							}
						}
					}.get(main, "lvl_miner")) {
						output = 7;
						{
							PalamodModVariables.PlayerVariables _vars = entity.getData(PalamodModVariables.PLAYER_VARIABLES);
							_vars.last_unlocked_miner = "Tnt compact";
							_vars.markSyncDirty();
						}
					} else if (15 <= new Object() {
						public double get(com.google.gson.JsonObject _json, String _name) {
							try {
								return _json.get(_name).getAsDouble();
							} catch (Exception e) {
								return 0;
							}
						}
					}.get(main, "lvl_miner")) {
						{
							PalamodModVariables.PlayerVariables _vars = entity.getData(PalamodModVariables.PLAYER_VARIABLES);
							_vars.last_unlocked_miner = "Boom obsidian";
							_vars.markSyncDirty();
						}
						output = 6;
					} else if (12 <= new Object() {
						public double get(com.google.gson.JsonObject _json, String _name) {
							try {
								return _json.get(_name).getAsDouble();
							} catch (Exception e) {
								return 0;
							}
						}
					}.get(main, "lvl_miner")) {
						{
							PalamodModVariables.PlayerVariables _vars = entity.getData(PalamodModVariables.PLAYER_VARIABLES);
							_vars.last_unlocked_miner = "/nether";
							_vars.markSyncDirty();
						}
						output = 5;
					} else if (10 <= new Object() {
						public double get(com.google.gson.JsonObject _json, String _name) {
							try {
								return _json.get(_name).getAsDouble();
							} catch (Exception e) {
								return 0;
							}
						}
					}.get(main, "lvl_miner")) {
						{
							PalamodModVariables.PlayerVariables _vars = entity.getData(PalamodModVariables.PLAYER_VARIABLES);
							_vars.last_unlocked_miner = "Cave block";
							_vars.markSyncDirty();
						}
						output = 4;
					} else if (5 <= new Object() {
						public double get(com.google.gson.JsonObject _json, String _name) {
							try {
								return _json.get(_name).getAsDouble();
							} catch (Exception e) {
								return 0;
							}
						}
					}.get(main, "lvl_miner")) {
						{
							PalamodModVariables.PlayerVariables _vars = entity.getData(PalamodModVariables.PLAYER_VARIABLES);
							_vars.last_unlocked_miner = "Amethyst excavator";
							_vars.markSyncDirty();
						}
						output = 3;
					} else if (3 <= new Object() {
						public double get(com.google.gson.JsonObject _json, String _name) {
							try {
								return _json.get(_name).getAsDouble();
							} catch (Exception e) {
								return 0;
							}
						}
					}.get(main, "lvl_miner")) {
						{
							PalamodModVariables.PlayerVariables _vars = entity.getData(PalamodModVariables.PLAYER_VARIABLES);
							_vars.last_unlocked_miner = "Voidstone";
							_vars.markSyncDirty();
						}
						output = 2;
					} else if (1 <= new Object() {
						public double get(com.google.gson.JsonObject _json, String _name) {
							try {
								return _json.get(_name).getAsDouble();
							} catch (Exception e) {
								return 0;
							}
						}
					}.get(main, "lvl_miner")) {
						{
							PalamodModVariables.PlayerVariables _vars = entity.getData(PalamodModVariables.PLAYER_VARIABLES);
							_vars.last_unlocked_miner = "Pickaxe of the gods";
							_vars.markSyncDirty();
						}
						output = 1;
					} else {
						output = 0;
					}
				}
			}
		}
		return output;
	}
}