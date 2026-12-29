package palamod.procedures;

import palamod.init.PalamodModMobEffects;
import palamod.init.PalamodModGameRules;

import palamod.PalamodMod;

import net.neoforged.neoforge.event.level.block.BreakBlockEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.bus.api.Event;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.server.level.ServerLevel;

import javax.annotation.Nullable;

import java.io.IOException;
import java.io.FileWriter;
import java.io.FileReader;
import java.io.File;
import java.io.BufferedReader;

@EventBusSubscriber
public class RecalcJobsXpBaseMultiplierProcedure {
	@SubscribeEvent
	public static void onBlockBreak(BreakBlockEvent event) {
		execute(event, event.getLevel(), event.getPlayer());
	}

	public static void execute(LevelAccessor world, Entity entity) {
		execute(null, world, entity);
	}

	private static void execute(@Nullable Event event, LevelAccessor world, Entity entity) {
		if (entity == null)
			return;
		File jobs = new File("");
		com.google.gson.JsonObject main = new com.google.gson.JsonObject();
		double base = 0;
		double actual_multi_exp = 0;
		jobs = GetjobsfileProcedure.execute(entity);
		base = (world instanceof ServerLevel _serverLevelGR0 ? _serverLevelGR0.getGameRules().get(PalamodModGameRules.JOBS_XP_BASE_MULTIPLIER.get()) : 0) / 100d;
		if (entity instanceof LivingEntity _livEnt1 && _livEnt1.hasEffect(PalamodModMobEffects.MULTIEXP_2)) {
			base = base * 2;
		}
		if (entity instanceof LivingEntity _livEnt2 && _livEnt2.hasEffect(PalamodModMobEffects.MULTIEXP_10)) {
			base = base * 10;
		}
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
					actual_multi_exp = new Object() {
						public double get(com.google.gson.JsonObject _json, String _name) {
							try {
								return _json.get(_name).getAsDouble();
							} catch (Exception e) {
								return 0;
							}
						}
					}.get(main, "multi_exp");
				}
			}
			if (actual_multi_exp != base) {
				main.addProperty("multi_exp", base);
				try (FileWriter _fmJsonWriter = new FileWriter(jobs, java.nio.charset.StandardCharsets.UTF_8)) {
					_fmJsonWriter.write(new com.google.gson.GsonBuilder().setPrettyPrinting().disableHtmlEscaping().create().toJson(main));
				} catch (IOException e) {
					PalamodMod.LOGGER.error("Failed to write JSON file " + jobs, e);
				}
			}
		}
	}
}