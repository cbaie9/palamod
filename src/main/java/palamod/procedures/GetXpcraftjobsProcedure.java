package palamod.procedures;

import palamod.init.PalamodModItems;
import palamod.init.PalamodModBlocks;

import palamod.PalamodMod;

import net.minecraft.world.item.Items;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.Entity;
import net.minecraft.tags.ItemTags;
import net.minecraft.resources.Identifier;

import java.io.IOException;
import java.io.FileReader;
import java.io.File;
import java.io.BufferedReader;

public class GetXpcraftjobsProcedure {
	public static double execute(Entity entity, ItemStack item_craft, String recipe) {
		if (entity == null || recipe == null)
			return 0;
		File jobs = new File("");
		com.google.gson.JsonObject jobs_main = new com.google.gson.JsonObject();
		ItemStack item = ItemStack.EMPTY;
		double output = 0;
		double lvl = 0;
		double lvl_farmer = 0;
		double lvl_hunter = 0;
		double lvl_alchi = 0;
		item = item_craft.copy();
		jobs = GetjobsfileProcedure.execute(entity);
		if (jobs.exists()) {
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
					lvl_farmer = new Object() {
						public double get(com.google.gson.JsonObject _json, String _name) {
							try {
								return _json.get(_name).getAsDouble();
							} catch (Exception e) {
								return 0;
							}
						}
					}.get(jobs_main, "lvl_farmer");
					lvl_hunter = new Object() {
						public double get(com.google.gson.JsonObject _json, String _name) {
							try {
								return _json.get(_name).getAsDouble();
							} catch (Exception e) {
								return 0;
							}
						}
					}.get(jobs_main, "lvl_hunter");
					lvl_alchi = new Object() {
						public double get(com.google.gson.JsonObject _json, String _name) {
							try {
								return _json.get(_name).getAsDouble();
							} catch (Exception e) {
								return 0;
							}
						}
					}.get(jobs_main, "lvl_alchi");
				}
			}
			if (("craft").equals(recipe)) {
				if (item.getItem() == PalamodModItems.FLASK.get()) {
					output = 0.2;
				} else if (item.getItem() == PalamodModBlocks.EXTRACTOR.get().asItem()) {
					output = 20;
				} else if (item.is(ItemTags.create(Identifier.parse("palamod:glueball_tier_one"))) && lvl_alchi >= 6) {
					output = 2;
				} else if (item.is(ItemTags.create(Identifier.parse("palamod:glueball_tier_two"))) && lvl_alchi >= 10) {
					output = 15;
				} else if (item.getItem() == Items.BREAD) {
					output = 1;
				} else if (item.getItem() == Items.PUMPKIN_PIE && lvl_farmer >= 11) {
					output = 4;
				}
			} else if (("smelt").equals(recipe)) {
				if (item.getItem() == Items.NETHER_BRICK) {
					output = 0.1;
				} else if (Items.CHARCOAL == item.getItem()) {
					output = 6;
				} else if (Items.IRON_INGOT == item.getItem() && lvl >= 2) {
					output = 8;
				} else if (Items.GOLD_INGOT == item.getItem() && lvl >= 4) {
					output = 30;
				} else if (PalamodModItems.AMETHYST_INGOT.get() == item.getItem() && lvl >= 5) {
					output = 35;
				} else if (PalamodModItems.TITANE_INGOT.get() == item.getItem() && lvl >= 7) {
					output = 50;
				} else if (PalamodModItems.PALADIUM_INGOT.get() == item.getItem() && lvl >= 10) {
					output = 150;
				} else if (PalamodModItems.GREEN_PALADIUM_INGOT.get() == item.getItem() && lvl >= 12) {
					output = 200;
				} else if (item.is(ItemTags.create(Identifier.parse("palamod:smeltable_corpse_xp")))) {
					output = 10;
				} else if (item.is(ItemTags.create(Identifier.parse("palamod:smeltable_corpse_fish")))) {
					output = 15;
				}
			}
		}
		PalamodMod.LOGGER.info(("[Palamod] [GetXpCraftJobs] return : " + output + " | " + item + " | mode : " + recipe));
		return output;
	}
}