package palamod.procedures;

import palamod.init.PalamodModBlocks;

import palamod.PalamodMod;

import net.neoforged.neoforge.server.ServerLifecycleHooks;
import net.neoforged.fml.loading.FMLPaths;

import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.Entity;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.resources.Identifier;
import net.minecraft.core.registries.BuiltInRegistries;

import java.io.IOException;
import java.io.FileReader;
import java.io.File;
import java.io.BufferedReader;

public class JobsminermoddedoresheetlvlProcedure {
	public static double execute(LevelAccessor world, Entity entity) {
		if (entity == null)
			return 0;
		BlockState block = Blocks.AIR.defaultBlockState();
		File cache = new File("");
		File jobs = new File("");
		com.google.gson.JsonObject cache_main = new com.google.gson.JsonObject();
		com.google.gson.JsonObject jobs_main = new com.google.gson.JsonObject();
		double blockstate_value = 0;
		double output = 0;
		double nloop = 0;
		double lvl = 0;
		cache = new File((FMLPaths.GAMEDIR.get().toString() + "\\saves\\" + (new Object() {
			public String getWorldName(LevelAccessor _world) {
				net.minecraft.server.MinecraftServer _server = _world instanceof ServerLevel _serverLevel ? _serverLevel.getServer() : ServerLifecycleHooks.getCurrentServer();
				return _server != null ? _server.getWorldData().getLevelName() : "";
			}
		}.getWorldName(world)) + "\\jobs\\" + entity.getStringUUID()), File.separator + "cache_jobs.json");
		jobs = new File((FMLPaths.GAMEDIR.get().toString() + "\\saves\\" + (new Object() {
			public String getWorldName(LevelAccessor _world) {
				net.minecraft.server.MinecraftServer _server = _world instanceof ServerLevel _serverLevel ? _serverLevel.getServer() : ServerLifecycleHooks.getCurrentServer();
				return _server != null ? _server.getWorldData().getLevelName() : "";
			}
		}.getWorldName(world)) + "\\jobs\\" + entity.getStringUUID()), File.separator + "jobs.json");
		if (cache.exists() && jobs.exists()) {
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
					}.get(jobs_main, "lvl_miner");
				}
			}
			{
				com.google.gson.JsonObject _fm_cache_main_read = new Object() {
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
				if (_fm_cache_main_read != null) {
					cache_main = _fm_cache_main_read;
					blockstate_value = new Object() {
						public double get(com.google.gson.JsonObject _json, String _name) {
							try {
								return _json.get(_name).getAsDouble();
							} catch (Exception e) {
								return 0;
							}
						}
					}.get(cache_main, "last_block_state");
					for (int _i1 = 0; _i1 < 9; _i1++) {
						block = BuiltInRegistries.BLOCK.getValue(Identifier.parse(((new Object() {
							public String get(com.google.gson.JsonObject _json, String _name) {
								try {
									return _json.get(_name).getAsString();
								} catch (Exception e) {
									return "";
								}
							}
						}.get(cache_main, (8 == nloop ? "block" : "block_hammer_cache_" + nloop)))).toLowerCase(java.util.Locale.ENGLISH))).defaultBlockState();
						if (block.getBlock() == PalamodModBlocks.PALADIUM_ORE.get() || block.getBlock() == PalamodModBlocks.DEEPSLATE_PALADIUM_ORE.get()) {
							if (40 < lvl) {
								output = output + 150;
							}
						} else if (block.getBlock() == PalamodModBlocks.TITANE_ORE.get() || block.getBlock() == PalamodModBlocks.DEEPSLATE_TITANE_ORE.get()) {
							if (30 < lvl) {
								output = output + 50;
							}
						} else if (block.getBlock() == PalamodModBlocks.AMETHYST_ORE.get() || block.getBlock() == PalamodModBlocks.DEEPSLATE_AMETHYST_ORE.get()) {
							if (20 < lvl) {
								output = output + 35;
							}
						} else if (block.getBlock() == PalamodModBlocks.FINDIUM_ORE.get() || block.getBlock() == PalamodModBlocks.DEEPSLATE_FINDIUM_ORE.get()) {
							if (50 < lvl) {
								output = output + 110;
							}
						} else if (block.getBlock() == PalamodModBlocks.PALADIUM_GREEN_ORE.get() || block.getBlock() == PalamodModBlocks.DEEPSLATE_GREEN_PALADIUM_ORE.get()) {
							if (60 < lvl) {
								output = output + 200;
							}
						}
						nloop = nloop + 1;
					}
				}
			}
		}
		return output;
	}
}