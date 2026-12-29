package palamod.procedures;

import palamod.init.PalamodModItems;

import palamod.PalamodMod;

import net.neoforged.fml.loading.FMLPaths;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.Level;
import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.Entity;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.network.chat.Component;
import net.minecraft.core.component.DataComponents;

import java.io.IOException;
import java.io.FileWriter;
import java.io.FileReader;
import java.io.File;
import java.io.BufferedReader;

public class XpbottleprocessProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity, ItemStack itemstack) {
		if (entity == null)
			return;
		double money_add = 0;
		File money = new File("");
		File jobs = new File("");
		boolean money_getadd = false;
		String jobs_text = "";
		com.google.gson.JsonObject main = new com.google.gson.JsonObject();
		com.google.gson.JsonObject main_money = new com.google.gson.JsonObject();
		if (itemstack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag().getDoubleOr("xp_jobs", 0) > 0) {
			if (itemstack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag().getDoubleOr("jobs_type", 0) == 1) {
				jobs_text = "miner";
			} else if (itemstack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag().getDoubleOr("jobs_type", 0) == 2) {
				jobs_text = "farmer";
			} else if (itemstack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag().getDoubleOr("jobs_type", 0) == 3) {
				jobs_text = "hunter";
			} else if (itemstack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag().getDoubleOr("jobs_type", 0) == 4) {
				jobs_text = "alchi";
			}
			jobs = GetjobsfileProcedure.execute(entity);
			money = new File((FMLPaths.GAMEDIR.get().toString() + "/serverconfig/palamod/money/"), File.separator + (entity.getStringUUID() + ".json"));
			if (jobs.exists() && money.exists()) {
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
						if ((world instanceof Level _level15 ? _level15.getDefaultClockTime() : 0) > new Object() {
							public double get(com.google.gson.JsonObject _json, String _name) {
								try {
									return _json.get(_name).getAsDouble();
								} catch (Exception e) {
									return 0;
								}
							}
						}.get(main, ("xpstreak_time_" + jobs_text))) {
							main.addProperty(("xpstreak_" + jobs_text), 0);
						}
						main.addProperty(("xp_" + jobs_text), (itemstack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag().getDoubleOr("xp_jobs", 0) * new Object() {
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
						}.get(main, ("xp_" + jobs_text))));
						main.addProperty(("xpstreak_" + jobs_text), (itemstack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag().getDoubleOr("xp_jobs", 0) * new Object() {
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
						}.get(main, ("xpstreak_" + jobs_text))));
						main.addProperty(("xpstreak_time_" + jobs_text), ((world instanceof Level _level28 ? _level28.getDefaultClockTime() : 0) + 80));
						if (world instanceof ServerLevel _level) {
							itemstack.hurtAndBreak(1, _level, null, _stkprov -> {
							});
						}
						if (entity instanceof ServerPlayer _player)
							_player.sendSystemMessage(
									Component.literal((Component.translatable("palamod.procedure.jobswin1").getString() + "" + (itemstack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag().getDoubleOr("xp_jobs", 0) * new Object() {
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
									}.get(main, ("xpstreak_" + jobs_text))) + Component.translatable("palamod.procedure.jobswin3").getString() + " " + new ItemStack(PalamodModItems.XP_BOTTLE.get()).getDisplayName().getString())), true);
					}
				}
				try (FileWriter _fmJsonWriter = new FileWriter(jobs, java.nio.charset.StandardCharsets.UTF_8)) {
					_fmJsonWriter.write(new com.google.gson.GsonBuilder().setPrettyPrinting().disableHtmlEscaping().create().toJson(main));
				} catch (IOException e) {
					PalamodMod.LOGGER.error("Failed to write JSON file " + jobs, e);
				}
			}
			if (("miner").equals(jobs_text)) {
				ChecklvlminerProcedure.execute(world, x, y, z, entity);
			} else if (("farmer").equals(jobs_text)) {
				ChecklvlfarmerProcedure.execute(world, x, y, z, entity);
			} else if (("hunter").equals(jobs_text)) {
				ChecklvlhunterProcedure.execute(world, x, y, z, entity);
			} else if (("alchi").equals(jobs_text)) {
				ChecklvlalchimistProcedure.execute(world, x, y, z, entity);
			}
		}
	}
}