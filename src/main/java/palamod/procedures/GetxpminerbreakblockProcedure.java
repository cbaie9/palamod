package palamod.procedures;

import palamod.PalamodMod;

import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.tags.ItemTags;
import net.minecraft.resources.Identifier;
import net.minecraft.core.registries.BuiltInRegistries;

import java.io.IOException;
import java.io.FileReader;
import java.io.File;
import java.io.BufferedReader;

public class GetxpminerbreakblockProcedure {
	public static double execute(Entity entity) {
		if (entity == null)
			return 0;
		double output = 0;
		double blockstate_value = 0;
		double nloop = 0;
		double lvl = 0;
		File cache = new File("");
		File jobs = new File("");
		BlockState block = Blocks.AIR.defaultBlockState();
		com.google.gson.JsonObject jobs_main = new com.google.gson.JsonObject();
		com.google.gson.JsonObject cache_main = new com.google.gson.JsonObject();
		cache = ReadcacheProcedure.execute(entity);
		jobs = GetjobsfileProcedure.execute(entity);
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
					if ((entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).is(ItemTags.create(Identifier.parse("palamod:hammer_smt")))) {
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
							if (block.getBlock() == Blocks.DEEPSLATE || block.getBlock() == Blocks.STONE) {
								output = output + 0.5;
							} else if (block.getBlock() == Blocks.DIORITE) {
								output = output + 3;
							} else if (block.getBlock() == Blocks.GRANITE) {
								output = output + 3;
							} else if (block.getBlock() == Blocks.ANDESITE) {
								output = output + 3;
							} else if (block.getBlock() == Blocks.COAL_ORE || block.getBlock() == Blocks.DEEPSLATE_COAL_ORE) {
								output = output + 4;
							} else if (block.getBlock() == Blocks.NETHER_QUARTZ_ORE) {
								output = output + 6;
							} else if (block.getBlock() == Blocks.OBSIDIAN) {
								output = output + 6;
							} else if (block.getBlock() == Blocks.REDSTONE_ORE || block.getBlock() == Blocks.AIR || block.getBlock() == Blocks.DEEPSLATE_REDSTONE_ORE) {
								output = output + 15;
							} else if (block.getBlock() == Blocks.EMERALD_ORE || block.getBlock() == Blocks.DEEPSLATE_EMERALD_ORE) {
								output = output + 50;
							} else if (block.getBlock() == Blocks.DIAMOND_ORE || block.getBlock() == Blocks.DEEPSLATE_DIAMOND_ORE) {
								if (10 < lvl) {
									output = output + 25;
								}
							}
							if ((entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).is(ItemTags.create(Identifier.parse("palamod:hammer_smt")))) {
								nloop = nloop + 1;
							} else {
								break;
							}
						}
					} else {
						block = BuiltInRegistries.BLOCK.getValue(Identifier.parse(((new Object() {
							public String get(com.google.gson.JsonObject _json, String _name) {
								try {
									return _json.get(_name).getAsString();
								} catch (Exception e) {
									return "";
								}
							}
						}.get(cache_main, "block"))).toLowerCase(java.util.Locale.ENGLISH))).defaultBlockState();
						if (block.getBlock() == Blocks.DEEPSLATE || block.getBlock() == Blocks.STONE) {
							output = output + 0.5;
						} else if (block.getBlock() == Blocks.DIORITE) {
							output = output + 3;
						} else if (block.getBlock() == Blocks.GRANITE) {
							output = output + 3;
						} else if (block.getBlock() == Blocks.ANDESITE) {
							output = output + 3;
						} else if (block.getBlock() == Blocks.COAL_ORE || block.getBlock() == Blocks.DEEPSLATE_COAL_ORE) {
							output = output + 4;
						} else if (block.getBlock() == Blocks.NETHER_QUARTZ_ORE) {
							output = output + 6;
						} else if (block.getBlock() == Blocks.OBSIDIAN) {
							output = output + 6;
						} else if (block.getBlock() == Blocks.REDSTONE_ORE || block.getBlock() == Blocks.AIR || block.getBlock() == Blocks.DEEPSLATE_REDSTONE_ORE) {
							output = output + 15;
						} else if (block.getBlock() == Blocks.EMERALD_ORE || block.getBlock() == Blocks.DEEPSLATE_EMERALD_ORE) {
							output = output + 50;
						} else if (block.getBlock() == Blocks.DIAMOND_ORE || block.getBlock() == Blocks.DEEPSLATE_DIAMOND_ORE) {
							if (10 < lvl) {
								output = output + 25;
							}
						}
					}
				}
			}
		}
		return output;
	}
}