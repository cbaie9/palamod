package palamod.procedures;

import palamod.network.PalamodModVariables;

import palamod.PalamodMod;

import net.neoforged.neoforge.event.tick.PlayerTickEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.bus.api.Event;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.Entity;

import javax.annotation.Nullable;

import java.io.IOException;
import java.io.FileWriter;
import java.io.FileReader;
import java.io.File;
import java.io.BufferedReader;

@EventBusSubscriber
public class SyncJobsClientDataProcedure {
	@SubscribeEvent
	public static void onPlayerTick(PlayerTickEvent.Post event) {
		execute(event, event.getEntity().level(), event.getEntity());
	}

	public static void execute(LevelAccessor world, Entity entity) {
		execute(null, world, entity);
	}

	private static void execute(@Nullable Event event, LevelAccessor world, Entity entity) {
		if (entity == null)
			return;
		File jobs = new File("");
		com.google.gson.JsonObject main = new com.google.gson.JsonObject();
		com.google.gson.JsonObject parsed = new com.google.gson.JsonObject();
		String json_text = "";
		if (world.isClientSide()) {
			if (entity.tickCount % 10 == 0) {
				if (!(entity.getStringUUID() + "|" + entity.getData(PalamodModVariables.PLAYER_VARIABLES).jobs_sync_json).equals(PalamodModVariables.jobs_sync_client_seen)) {
					if (entity.getData(PalamodModVariables.PLAYER_VARIABLES).jobs_sync_json.startsWith("{")) {
						jobs = GetjobsfileProcedure.execute(entity);
						try {
							File _fmParentDir = jobs.getAbsoluteFile().getParentFile();
							if (_fmParentDir != null)
								_fmParentDir.mkdirs();
							jobs.createNewFile();
						} catch (IOException e) {
							PalamodMod.LOGGER.error("Failed to create file " + jobs, e);
						}
						parsed = new Object() {
							public com.google.gson.JsonObject parse(String _rawJson) {
								try {
									com.google.gson.JsonObject _json = new com.google.gson.Gson().fromJson(_rawJson, com.google.gson.JsonObject.class);
									if (_json != null)
										return _json;
								} catch (Exception e) {
									PalamodMod.LOGGER.error("Failed to parse JSON", e);
								}
								return new com.google.gson.JsonObject();
							}
						}.parse(entity.getData(PalamodModVariables.PLAYER_VARIABLES).jobs_sync_json);
						try (FileWriter _fmJsonWriter = new FileWriter(jobs, java.nio.charset.StandardCharsets.UTF_8)) {
							_fmJsonWriter.write(new com.google.gson.GsonBuilder().setPrettyPrinting().disableHtmlEscaping().create().toJson(parsed));
						} catch (IOException e) {
							PalamodMod.LOGGER.error("Failed to write JSON file " + jobs, e);
						}
						PalamodModVariables.jobs_sync_client_seen = entity.getStringUUID() + "|" + entity.getData(PalamodModVariables.PLAYER_VARIABLES).jobs_sync_json;
					}
				}
			}
		} else {
			if (entity.tickCount % 10 == 0) {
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
							json_text = main.toString();
							if (!(json_text).equals(entity.getData(PalamodModVariables.PLAYER_VARIABLES).jobs_sync_json)) {
								{
									PalamodModVariables.PlayerVariables _vars = entity.getData(PalamodModVariables.PLAYER_VARIABLES);
									_vars.jobs_sync_json = json_text;
									_vars.markSyncDirty();
								}
							}
						}
					}
				} else {
					if (!("{}").equals(entity.getData(PalamodModVariables.PLAYER_VARIABLES).jobs_sync_json)) {
						{
							PalamodModVariables.PlayerVariables _vars = entity.getData(PalamodModVariables.PLAYER_VARIABLES);
							_vars.jobs_sync_json = "{}";
							_vars.markSyncDirty();
						}
					}
				}
			}
		}
	}
}