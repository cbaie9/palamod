package palamod.procedures;

import palamod.init.PalamodModMenus;

import palamod.PalamodMod;

import net.minecraft.world.level.block.state.properties.Property;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.Entity;

import java.io.IOException;
import java.io.FileReader;
import java.io.File;
import java.io.BufferedReader;

public class GetSpriteNumGainJobsPalahelpProcedure {
	public static double execute(LevelAccessor world, Entity entity, double slotNum) {
		if (entity == null)
			return 0;
		ItemStack item = ItemStack.EMPTY;
		double xpGain = 0;
		double lvl_miner = 0;
		double lvl_farmer = 0;
		double lvl_hunter = 0;
		double lvl_alchi = 0;
		File jobs = new File("");
		com.google.gson.JsonObject main = new com.google.gson.JsonObject();
		BlockState age_up = Blocks.AIR.defaultBlockState();
		item = (entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof PalamodModMenus.MenuAccessor _menu0 ? _menu0.getSlots().get((int) slotNum).getItem() : ItemStack.EMPTY).copy();
		if (!(Blocks.AIR.asItem() == item.getItem())) {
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
						if (main.has("lvl_miner")) {
							lvl_miner = new Object() {
								public double get(com.google.gson.JsonObject _json, String _name) {
									try {
										return _json.get(_name).getAsDouble();
									} catch (Exception e) {
										return 0;
									}
								}
							}.get(main, "lvl_miner");
						}
						if (main.has("lvl_farmer")) {
							lvl_farmer = new Object() {
								public double get(com.google.gson.JsonObject _json, String _name) {
									try {
										return _json.get(_name).getAsDouble();
									} catch (Exception e) {
										return 0;
									}
								}
							}.get(main, "lvl_farmer");
						}
						if (main.has("lvl_hunter")) {
							lvl_hunter = new Object() {
								public double get(com.google.gson.JsonObject _json, String _name) {
									try {
										return _json.get(_name).getAsDouble();
									} catch (Exception e) {
										return 0;
									}
								}
							}.get(main, "lvl_hunter");
						}
						if (main.has("lvl_alchi")) {
							lvl_alchi = new Object() {
								public double get(com.google.gson.JsonObject _json, String _name) {
									try {
										return _json.get(_name).getAsDouble();
									} catch (Exception e) {
										return 0;
									}
								}
							}.get(main, "lvl_alchi");
						}
					}
				}
			}
			if ((entity.getPersistentData().getStringOr("jobs_mode", "")).equals("farmer")) {
				if ((entity.getPersistentData().getStringOr("xp_mode", "")).equals("grow")) {
					age_up = (blockStateWithInt((item.getItem() instanceof BlockItem _bi ? _bi.getBlock().defaultBlockState() : Blocks.AIR.defaultBlockState()), "age", 7));
					xpGain = GetxpfarmerbreakblockProcedure.execute(age_up, lvl_farmer);
				} else if ((entity.getPersistentData().getStringOr("xp_mode", "")).equals("craft")) {
					xpGain = GetXpcraftjobsProcedure.execute(item, lvl_alchi, lvl_farmer, lvl_hunter, lvl_miner, "craft");
				}
			} else if ((entity.getPersistentData().getStringOr("jobs_mode", "")).equals("miner")) {
				if ((entity.getPersistentData().getStringOr("xp_mode", "")).equals("mine")) {
					xpGain = GetxpminerbreakblockProcedure.execute(world, item.getItem() instanceof BlockItem _bi ? _bi.getBlock().defaultBlockState() : Blocks.AIR.defaultBlockState(), entity, true, lvl_miner);
				} else if ((entity.getPersistentData().getStringOr("xp_mode", "")).equals("smelt")) {
					xpGain = GetXpcraftjobsProcedure.execute(item, lvl_alchi, lvl_farmer, lvl_hunter, lvl_miner, "smelt");
				}
			} else if ((entity.getPersistentData().getStringOr("jobs_mode", "")).equals("hunter")) {
				if ((entity.getPersistentData().getStringOr("xp_mode", "")).equals("kill")) {
					xpGain = GetXpcraftjobsentityProcedure.execute(lvl_alchi, lvl_farmer, lvl_hunter, lvl_miner, ConvertSpawnEggToEntityRegistryProcedure.execute(item));
				} else if ((entity.getPersistentData().getStringOr("xp_mode", "")).equals("smelt")) {
					xpGain = GetXpcraftjobsProcedure.execute(item, lvl_alchi, lvl_farmer, lvl_hunter, lvl_miner, "smelt");
				}
			} else if ((entity.getPersistentData().getStringOr("jobs_mode", "")).equals("alchi")) {
				if ((entity.getPersistentData().getStringOr("xp_mode", "")).equals("craft")) {
					xpGain = GetXpcraftjobsProcedure.execute(item, lvl_alchi, lvl_farmer, lvl_hunter, lvl_miner, "craft");
				} else if ((entity.getPersistentData().getStringOr("xp_mode", "")).equals("break")) {
					xpGain = GetxpalchibreakblockProcedure.execute(item.getItem() instanceof BlockItem _bi ? _bi.getBlock().defaultBlockState() : Blocks.AIR.defaultBlockState(), lvl_alchi);
				}
			}
		}
		if (0 < xpGain) {
			return 0;
		}
		return 1;
	}

	private static BlockState blockStateWithInt(BlockState blockState, String property, int newValue) {
		Property<?> prop = blockState.getBlock().getStateDefinition().getProperty(property);
		return prop instanceof IntegerProperty ip && prop.getPossibleValues().contains(newValue) ? blockState.setValue(ip, newValue) : blockState;
	}
}