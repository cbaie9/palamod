package palamod.procedures;

import palamod.init.PalamodModItems;

import palamod.PalamodMod;

import net.neoforged.neoforge.server.ServerLifecycleHooks;
import net.neoforged.fml.loading.FMLPaths;

import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.GameType;
import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.Identifier;
import net.minecraft.network.chat.Component;
import net.minecraft.core.registries.Registries;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.component.DataComponents;

import java.io.IOException;
import java.io.FileWriter;
import java.io.FileReader;
import java.io.File;
import java.io.BufferedReader;

public class ModdedorejobsminergivexpProcedure {
	public static void execute(LevelAccessor world, Entity entity) {
		if (entity == null)
			return;
		boolean money_getadd = false;
		File jobs = new File("");
		File money = new File("");
		File cache = new File("");
		com.google.gson.JsonObject main = new com.google.gson.JsonObject();
		com.google.gson.JsonObject cache_main = new com.google.gson.JsonObject();
		double lvl = 0;
		double money_add = 0;
		double blockstate = 0;
		double get_lvl_needed = 0;
		double xp_reward = 0;
		BlockState block = Blocks.AIR.defaultBlockState();
		money = new File((FMLPaths.GAMEDIR.get().toString() + "/serverconfig/palamod/money/"), File.separator + (entity.getStringUUID() + ".json"));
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
		if (cache.exists()) {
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
					blockstate = new Object() {
						public double get(com.google.gson.JsonObject _json, String _name) {
							try {
								return _json.get(_name).getAsDouble();
							} catch (Exception e) {
								return 0;
							}
						}
					}.get(cache_main, "last_block_state");
					block = BuiltInRegistries.BLOCK.getValue(Identifier.parse(((new Object() {
						public String get(com.google.gson.JsonObject _json, String _name) {
							try {
								return _json.get(_name).getAsString();
							} catch (Exception e) {
								return "";
							}
						}
					}.get(cache_main, "block"))).toLowerCase(java.util.Locale.ENGLISH))).defaultBlockState();
				}
			}
			xp_reward = JobsminermoddedoresheetlvlProcedure.execute(world, entity);
			if (0 == blockstate) {
				if (jobs.exists() && !(entity instanceof Player _plr17 && _plr17.gameMode() == GameType.CREATIVE) && money.exists()) {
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
							if ((world instanceof Level _level19 ? _level19.getDefaultClockTime() : 0) > new Object() {
								public double get(com.google.gson.JsonObject _json, String _name) {
									try {
										return _json.get(_name).getAsDouble();
									} catch (Exception e) {
										return 0;
									}
								}
							}.get(main, "xpstreak_time_miner")) {
								main.addProperty("xpstreak_miner", 0);
							}
							if (0 < xp_reward) {
								if ((entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY)
										.getEnchantmentLevel(world.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(ResourceKey.create(Registries.ENCHANTMENT, Identifier.parse("palamod:botteled")))) != 0
										&& (0 == (entity instanceof LivingEntity _livEnt ? _livEnt.getOffhandItem() : ItemStack.EMPTY).getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag().getDoubleOr("jobs_type", 0)
												|| 1 == (entity instanceof LivingEntity _livEnt ? _livEnt.getOffhandItem() : ItemStack.EMPTY).getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag().getDoubleOr("jobs_type", 0))
										&& (entity instanceof LivingEntity _livEnt ? _livEnt.getOffhandItem() : ItemStack.EMPTY).getItem() == PalamodModItems.XP_BOTTLE.get()) {
									{
										final String _tagName = "xp_jobs";
										final double _tagValue = (xp_reward * new Object() {
											public double get(com.google.gson.JsonObject _json, String _name) {
												try {
													return _json.get(_name).getAsDouble();
												} catch (Exception e) {
													return 0;
												}
											}
										}.get(main, "multi_exp") + (entity instanceof LivingEntity _livEnt ? _livEnt.getOffhandItem() : ItemStack.EMPTY).getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag().getDoubleOr("xp_jobs", 0));
										CustomData.update(DataComponents.CUSTOM_DATA, (entity instanceof LivingEntity _livEnt ? _livEnt.getOffhandItem() : ItemStack.EMPTY), tag -> tag.putDouble(_tagName, _tagValue));
									}
									{
										final String _tagName = "jobs_type";
										final double _tagValue = 1;
										CustomData.update(DataComponents.CUSTOM_DATA, (entity instanceof LivingEntity _livEnt ? _livEnt.getOffhandItem() : ItemStack.EMPTY), tag -> tag.putDouble(_tagName, _tagValue));
									}
								} else {
									main.addProperty("xp_miner", ((xp_reward / 2) * new Object() {
										public double get(com.google.gson.JsonObject _json, String _name) {
											try {
												return _json.get(_name).getAsDouble();
											} catch (Exception e) {
												return 0;
											}
										}
									}.get(main, "multi_exp") + new Object() {
										public double get(com.google.gson.JsonObject _json, String _name) {
											try {
												return _json.get(_name).getAsDouble();
											} catch (Exception e) {
												return 0;
											}
										}
									}.get(main, "xp_miner")));
								}
								main.addProperty("xpstreak_miner", ((xp_reward / 2) * new Object() {
									public double get(com.google.gson.JsonObject _json, String _name) {
										try {
											return _json.get(_name).getAsDouble();
										} catch (Exception e) {
											return 0;
										}
									}
								}.get(main, "multi_exp") + new Object() {
									public double get(com.google.gson.JsonObject _json, String _name) {
										try {
											return _json.get(_name).getAsDouble();
										} catch (Exception e) {
											return 0;
										}
									}
								}.get(main, "xpstreak_miner")));
								main.addProperty("xpstreak_time_miner", ((world instanceof Level _level43 ? _level43.getDefaultClockTime() : 0) + 80));
								if (entity instanceof ServerPlayer _player)
									_player.sendSystemMessage(Component.literal((Component.translatable("palamod.procedure.jobswin1").getString() + "" + new Object() {
										public double get(com.google.gson.JsonObject _json, String _name) {
											try {
												return _json.get(_name).getAsDouble();
											} catch (Exception e) {
												return 0;
											}
										}
									}.get(main, "xpstreak_miner") + Component.translatable("palamod.procedure.jobswin2").getString() + " "
											+ Component.translatable(("block.palamod." + (BuiltInRegistries.BLOCK.getKey(block.getBlock()).toString()).replace("palamod:", ""))).getString())), true);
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
}