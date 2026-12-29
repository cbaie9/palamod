package palamod.procedures;

import palamod.PalamodMod;

import net.neoforged.neoforge.server.ServerLifecycleHooks;
import net.neoforged.fml.loading.FMLPaths;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.Entity;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.network.chat.Component;

import java.io.IOException;
import java.io.FileReader;
import java.io.File;
import java.io.BufferedReader;

public class ChecksumProcedure {
	public static void execute(LevelAccessor world, Entity entity) {
		if (entity == null)
			return;
		double output = 0;
		boolean valid = false;
		boolean crusher_valid = false;
		boolean Grinder_valid = false;
		File file = new File("");
		com.google.gson.JsonObject main_obj = new com.google.gson.JsonObject();
		file = new File((FMLPaths.GAMEDIR.get().toString() + "/saves/" + (new Object() {
			public String getWorldName(LevelAccessor _world) {
				net.minecraft.server.MinecraftServer _server = _world instanceof ServerLevel _serverLevel ? _serverLevel.getServer() : ServerLifecycleHooks.getCurrentServer();
				return _server != null ? _server.getWorldData().getLevelName() : "";
			}
		}.getWorldName(world)) + "/serverconfig/"), File.separator + "palamod-configuration-custom.json");
		if (!file.exists()) {
			try {
				File _fmParentDir = file.getAbsoluteFile().getParentFile();
				if (_fmParentDir != null)
					_fmParentDir.mkdirs();
				file.createNewFile();
			} catch (IOException e) {
				PalamodMod.LOGGER.error("Failed to create file " + file, e);
			}
		}
		if (file.exists()) {
			{
				com.google.gson.JsonObject _fm_main_obj_read = new Object() {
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
				}.read(file);
				if (_fm_main_obj_read != null) {
					main_obj = _fm_main_obj_read;
					if (new Object() {
						public boolean get(com.google.gson.JsonObject _json, String _name) {
							try {
								return _json.get(_name).getAsBoolean();
							} catch (Exception e) {
								return false;
							}
						}
					}.get(main_obj, "Crusher-Custom")) {
						if (0 < new Object() {
							public double get(com.google.gson.JsonObject _json, String _name) {
								try {
									return _json.get(_name).getAsDouble();
								} catch (Exception e) {
									return 0;
								}
							}
						}.get(main_obj, "Crusher-amethyst-input") && 0 < new Object() {
							public double get(com.google.gson.JsonObject _json, String _name) {
								try {
									return _json.get(_name).getAsDouble();
								} catch (Exception e) {
									return 0;
								}
							}
						}.get(main_obj, "Crusher-titane-input") && 0 < new Object() {
							public double get(com.google.gson.JsonObject _json, String _name) {
								try {
									return _json.get(_name).getAsDouble();
								} catch (Exception e) {
									return 0;
								}
							}
						}.get(main_obj, "Crusher-paladium-input") && 0 < new Object() {
							public double get(com.google.gson.JsonObject _json, String _name) {
								try {
									return _json.get(_name).getAsDouble();
								} catch (Exception e) {
									return 0;
								}
							}
						}.get(main_obj, "Crusher-endium-input") && 0 <= new Object() {
							public double get(com.google.gson.JsonObject _json, String _name) {
								try {
									return _json.get(_name).getAsDouble();
								} catch (Exception e) {
									return 0;
								}
							}
						}.get(main_obj, "Crusher-amethyst-output") && 64 >= new Object() {
							public double get(com.google.gson.JsonObject _json, String _name) {
								try {
									return _json.get(_name).getAsDouble();
								} catch (Exception e) {
									return 0;
								}
							}
						}.get(main_obj, "Crusher-amethyst-output") && 0 <= new Object() {
							public double get(com.google.gson.JsonObject _json, String _name) {
								try {
									return _json.get(_name).getAsDouble();
								} catch (Exception e) {
									return 0;
								}
							}
						}.get(main_obj, "Crusher-titane-output") && 64 >= new Object() {
							public double get(com.google.gson.JsonObject _json, String _name) {
								try {
									return _json.get(_name).getAsDouble();
								} catch (Exception e) {
									return 0;
								}
							}
						}.get(main_obj, "Crusher-titane-output") && 0 <= new Object() {
							public double get(com.google.gson.JsonObject _json, String _name) {
								try {
									return _json.get(_name).getAsDouble();
								} catch (Exception e) {
									return 0;
								}
							}
						}.get(main_obj, "Crusher-paladium-output") && 64 >= new Object() {
							public double get(com.google.gson.JsonObject _json, String _name) {
								try {
									return _json.get(_name).getAsDouble();
								} catch (Exception e) {
									return 0;
								}
							}
						}.get(main_obj, "Crusher-paladium-output") && 0 <= new Object() {
							public double get(com.google.gson.JsonObject _json, String _name) {
								try {
									return _json.get(_name).getAsDouble();
								} catch (Exception e) {
									return 0;
								}
							}
						}.get(main_obj, "Crusher-endium-output") && 64 >= new Object() {
							public double get(com.google.gson.JsonObject _json, String _name) {
								try {
									return _json.get(_name).getAsDouble();
								} catch (Exception e) {
									return 0;
								}
							}
						}.get(main_obj, "Crusher-endium-output")) {
							crusher_valid = true;
						} else {
							crusher_valid = false;
						}
					} else {
						valid = true;
					}
					if (new Object() {
						public boolean get(com.google.gson.JsonObject _json, String _name) {
							try {
								return _json.get(_name).getAsBoolean();
							} catch (Exception e) {
								return false;
							}
						}
					}.get(main_obj, "Grinder-Custom")) {
						if (0 < new Object() {
							public double get(com.google.gson.JsonObject _json, String _name) {
								try {
									return _json.get(_name).getAsDouble();
								} catch (Exception e) {
									return 0;
								}
							}
						}.get(main_obj, "Grinder-Capacity") && 0 < new Object() {
							public double get(com.google.gson.JsonObject _json, String _name) {
								try {
									return _json.get(_name).getAsDouble();
								} catch (Exception e) {
									return 0;
								}
							}
						}.get(main_obj, "Grinder-loading_time1") && 0 < new Object() {
							public double get(com.google.gson.JsonObject _json, String _name) {
								try {
									return _json.get(_name).getAsDouble();
								} catch (Exception e) {
									return 0;
								}
							}
						}.get(main_obj, "Grinder-loading_time2") && 0 < new Object() {
							public double get(com.google.gson.JsonObject _json, String _name) {
								try {
									return _json.get(_name).getAsDouble();
								} catch (Exception e) {
									return 0;
								}
							}
						}.get(main_obj, "Grinder-loading_time3")) {
							Grinder_valid = true;
						} else {
							Grinder_valid = false;
						}
					} else {
						valid = true;
					}
					if (valid) {
						output = Math.round(Math.pow(new Object() {
							public double get(com.google.gson.JsonObject _json, String _name) {
								try {
									return _json.get(_name).getAsDouble();
								} catch (Exception e) {
									return 0;
								}
							}
						}.get(main_obj, "Grinder-loading_time1") + new Object() {
							public double get(com.google.gson.JsonObject _json, String _name) {
								try {
									return _json.get(_name).getAsDouble();
								} catch (Exception e) {
									return 0;
								}
							}
						}.get(main_obj, "Grinder-loading_time2") + new Object() {
							public double get(com.google.gson.JsonObject _json, String _name) {
								try {
									return _json.get(_name).getAsDouble();
								} catch (Exception e) {
									return 0;
								}
							}
						}.get(main_obj, "Grinder-loading_time3"), new Object() {
							public double get(com.google.gson.JsonObject _json, String _name) {
								try {
									return _json.get(_name).getAsDouble();
								} catch (Exception e) {
									return 0;
								}
							}
						}.get(main_obj, "Grinder-Capacity")) * ((Math.pow(new Object() {
							public double get(com.google.gson.JsonObject _json, String _name) {
								try {
									return _json.get(_name).getAsDouble();
								} catch (Exception e) {
									return 0;
								}
							}
						}.get(main_obj, "Crusher-amethyst-input"), new Object() {
							public double get(com.google.gson.JsonObject _json, String _name) {
								try {
									return _json.get(_name).getAsDouble();
								} catch (Exception e) {
									return 0;
								}
							}
						}.get(main_obj, "Crusher-titane-input")) + Math.pow(new Object() {
							public double get(com.google.gson.JsonObject _json, String _name) {
								try {
									return _json.get(_name).getAsDouble();
								} catch (Exception e) {
									return 0;
								}
							}
						}.get(main_obj, "Crusher-paladium-input"), new Object() {
							public double get(com.google.gson.JsonObject _json, String _name) {
								try {
									return _json.get(_name).getAsDouble();
								} catch (Exception e) {
									return 0;
								}
							}
						}.get(main_obj, "Crusher-endium-input"))) / Math.pow(new Object() {
							public double get(com.google.gson.JsonObject _json, String _name) {
								try {
									return _json.get(_name).getAsDouble();
								} catch (Exception e) {
									return 0;
								}
							}
						}.get(main_obj, "Crusher-paladium-output"), new Object() {
							public double get(com.google.gson.JsonObject _json, String _name) {
								try {
									return _json.get(_name).getAsDouble();
								} catch (Exception e) {
									return 0;
								}
							}
						}.get(main_obj, "Crusher-endium-output"))) * (new Object() {
							public double get(com.google.gson.JsonObject _json, String _name) {
								try {
									return _json.get(_name).getAsDouble();
								} catch (Exception e) {
									return 0;
								}
							}
						}.get(main_obj, "Crusher-titane-output") + new Object() {
							public double get(com.google.gson.JsonObject _json, String _name) {
								try {
									return _json.get(_name).getAsDouble();
								} catch (Exception e) {
									return 0;
								}
							}
						}.get(main_obj, "Crusher-amethyst-output")));
					}
					if (entity instanceof ServerPlayer _player)
						_player.sendSystemMessage(Component.literal(("Checksum :" + output)), false);
					if (entity instanceof ServerPlayer _player)
						_player.sendSystemMessage(Component.literal(("Valid value :" + valid)), false);
					if (entity instanceof ServerPlayer _player)
						_player.sendSystemMessage(Component.literal(("Crusher cheat : " + new Object() {
							public boolean get(com.google.gson.JsonObject _json, String _name) {
								try {
									return _json.get(_name).getAsBoolean();
								} catch (Exception e) {
									return false;
								}
							}
						}.get(main_obj, "Crusher-Custom"))), false);
					if (entity instanceof ServerPlayer _player)
						_player.sendSystemMessage(Component.literal(("Crusher :" + new Object() {
							public boolean get(com.google.gson.JsonObject _json, String _name) {
								try {
									return _json.get(_name).getAsBoolean();
								} catch (Exception e) {
									return false;
								}
							}
						}.get(main_obj, "Grinder-Custom"))), false);
				}
			}
		}
	}
}