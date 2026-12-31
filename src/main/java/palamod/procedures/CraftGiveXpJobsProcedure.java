package palamod.procedures;

import palamod.init.PalamodModItems;
import palamod.init.PalamodModGameRules;

import palamod.PalamodMod;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.Level;
import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.tags.ItemTags;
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

public class CraftGiveXpJobsProcedure {
	public static void execute(LevelAccessor world, Entity entity, ItemStack item_craft, String recipe) {
		if (entity == null || recipe == null)
			return;
		com.google.gson.JsonObject main = new com.google.gson.JsonObject();
		ItemStack item = ItemStack.EMPTY;
		File jobs = new File("");
		File money = new File("");
		double xp_receive = 0;
		double jobs_type_xpbottle = 0;
		double multi_exp = 0;
		double xpstreak = 0;
		String jobs_string = "";
		String type_of_recipe = "";
		type_of_recipe = recipe;
		if (((type_of_recipe).equals("craft") || (type_of_recipe).equals("smelt")) && !world.isClientSide()) {
			item = item_craft.copy();
			if (!(world instanceof ServerLevel _serverLevelGR1 && _serverLevelGR1.getGameRules().get(PalamodModGameRules.DISABLEJOBSGAMERULE.get()))) {
				jobs = ReadjobsserverProcedure.execute(entity);
				money = ReadMoneyFileProcedure.execute(entity);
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
							if ((world instanceof Level _level4 ? _level4.getDefaultClockTime() : 0) > new Object() {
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
							if ((world instanceof Level _level7 ? _level7.getDefaultClockTime() : 0) > new Object() {
								public double get(com.google.gson.JsonObject _json, String _name) {
									try {
										return _json.get(_name).getAsDouble();
									} catch (Exception e) {
										return 0;
									}
								}
							}.get(main, "xpstreak_time_farmer")) {
								main.addProperty("xpstreak_farmer", 0);
							}
							if ((world instanceof Level _level10 ? _level10.getDefaultClockTime() : 0) > new Object() {
								public double get(com.google.gson.JsonObject _json, String _name) {
									try {
										return _json.get(_name).getAsDouble();
									} catch (Exception e) {
										return 0;
									}
								}
							}.get(main, "xpstreak_time_hunter")) {
								main.addProperty("xpstreak_hunter", 0);
							}
							if ((world instanceof Level _level13 ? _level13.getDefaultClockTime() : 0) > new Object() {
								public double get(com.google.gson.JsonObject _json, String _name) {
									try {
										return _json.get(_name).getAsDouble();
									} catch (Exception e) {
										return 0;
									}
								}
							}.get(main, "xpstreak_time_alchi")) {
								main.addProperty("xpstreak_alchi", 0);
							}
							xp_receive = GetXpcraftjobsProcedure.execute(item, new Object() {
								public double get(com.google.gson.JsonObject _json, String _name) {
									try {
										return _json.get(_name).getAsDouble();
									} catch (Exception e) {
										return 0;
									}
								}
							}.get(main, "lvl_alchi"), new Object() {
								public double get(com.google.gson.JsonObject _json, String _name) {
									try {
										return _json.get(_name).getAsDouble();
									} catch (Exception e) {
										return 0;
									}
								}
							}.get(main, "lvl_farmer"), new Object() {
								public double get(com.google.gson.JsonObject _json, String _name) {
									try {
										return _json.get(_name).getAsDouble();
									} catch (Exception e) {
										return 0;
									}
								}
							}.get(main, "lvl_hunter"), new Object() {
								public double get(com.google.gson.JsonObject _json, String _name) {
									try {
										return _json.get(_name).getAsDouble();
									} catch (Exception e) {
										return 0;
									}
								}
							}.get(main, "lvl_miner"), type_of_recipe);
							multi_exp = new Object() {
								public double get(com.google.gson.JsonObject _json, String _name) {
									try {
										return _json.get(_name).getAsDouble();
									} catch (Exception e) {
										return 0;
									}
								}
							}.get(main, "multi_exp");
							if (0 < xp_receive) {
								if (item.is(ItemTags.create(Identifier.parse("palamod:farmer_jobs")))) {
									jobs_string = "farmer";
									jobs_type_xpbottle = 2;
								} else if (item.is(ItemTags.create(Identifier.parse("palamod:alchimist_jobs")))) {
									jobs_string = "alchi";
									jobs_type_xpbottle = 4;
								} else if (item.is(ItemTags.create(Identifier.parse("palamod:miner_jobs")))) {/*No craft are in the palamod in paladium here, futurproofing*/
									jobs_string = "miner";
									jobs_type_xpbottle = 1;
								} else if (item.is(ItemTags.create(Identifier.parse("palamod:hunter_jobs")))) {/*No craft are in the palamod in paladium here, futurproofing*/
									jobs_string = "hunter";
									jobs_type_xpbottle = 3;
								} else {
									jobs_string = "alchi";
									PalamodMod.LOGGER.error(("[ Palamod ][ from craftgivejobs.java] : error -> Craft with approved xp amount but no attribued jobs | item :  '" + item + "' , fallback to alchimist"));
								}
								xpstreak = new Object() {
									public double get(com.google.gson.JsonObject _json, String _name) {
										try {
											return _json.get(_name).getAsDouble();
										} catch (Exception e) {
											return 0;
										}
									}
								}.get(main, ("xpstreak_" + jobs_string));
								if ((entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY)
										.getEnchantmentLevel(world.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(ResourceKey.create(Registries.ENCHANTMENT, Identifier.parse("palamod:botteled")))) != 0
										&& (0 == (entity instanceof LivingEntity _livEnt ? _livEnt.getOffhandItem() : ItemStack.EMPTY).getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag().getDoubleOr("jobs_type", 0)
												|| 1 == (entity instanceof LivingEntity _livEnt ? _livEnt.getOffhandItem() : ItemStack.EMPTY).getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag().getDoubleOr("jobs_type", 0))
										&& (entity instanceof LivingEntity _livEnt ? _livEnt.getOffhandItem() : ItemStack.EMPTY).getItem() == PalamodModItems.XP_BOTTLE.get()) {
									{
										final String _tagName = "xp_jobs";
										final double _tagValue = (xp_receive * multi_exp * item.getCount()
												+ (entity instanceof LivingEntity _livEnt ? _livEnt.getOffhandItem() : ItemStack.EMPTY).getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag().getDoubleOr("xp_jobs", 0));
										CustomData.update(DataComponents.CUSTOM_DATA, (entity instanceof LivingEntity _livEnt ? _livEnt.getOffhandItem() : ItemStack.EMPTY), tag -> tag.putDouble(_tagName, _tagValue));
									}
									{
										final String _tagName = "jobs_type";
										final double _tagValue = jobs_type_xpbottle;
										CustomData.update(DataComponents.CUSTOM_DATA, (entity instanceof LivingEntity _livEnt ? _livEnt.getOffhandItem() : ItemStack.EMPTY), tag -> tag.putDouble(_tagName, _tagValue));
									}
								} else {
									main.addProperty(("xp_" + jobs_string), (xp_receive * multi_exp * item.getCount() + new Object() {
										public double get(com.google.gson.JsonObject _json, String _name) {
											try {
												return _json.get(_name).getAsDouble();
											} catch (Exception e) {
												return 0;
											}
										}
									}.get(main, ("xp_" + jobs_string))));
								}
								main.addProperty(("xpstreak_" + jobs_string), (xp_receive * multi_exp * item.getCount() + new Object() {
									public double get(com.google.gson.JsonObject _json, String _name) {
										try {
											return _json.get(_name).getAsDouble();
										} catch (Exception e) {
											return 0;
										}
									}
								}.get(main, ("xpstreak_" + jobs_string))));
								main.addProperty(("xpstreak_time_" + jobs_string), ((world instanceof Level _level48 ? _level48.getDefaultClockTime() : 0) + 80));
								PalamodMod.LOGGER.debug(
										((((("[PalaMod] [CraftGiveXp] Giving %1 Xp In %2 to %3, source %4 %5".replace("%4", "" + item.getCount())).replace("%5", item.getDisplayName().getString())).replace("%3", entity.getDisplayName().getString()))
												.replace("%2", jobs_string)).replace("%1", "" + (xp_receive * multi_exp * item.getCount() + xpstreak))));
								if (entity instanceof ServerPlayer _player)
									_player.sendSystemMessage(
											Component.literal((Component.translatable("palamod.procedure.jobswin1").getString() + "" + (xp_receive * multi_exp * item.getCount() + xpstreak)
													+ Component.translatable(("palamod.procedure.jobswin2" + recipe)).getString() + " "
													+ Component.translatable(((BuiltInRegistries.ITEM.getKey(item.getItem()).toString()).replace("minecraft:", ("" + item).contains("palamod") ? "item.palamod." : "item.minecraft."))).getString())),
											true);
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