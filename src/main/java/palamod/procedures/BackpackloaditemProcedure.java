package palamod.procedures;

import palamod.init.PalamodModMenus;

import palamod.PalamodMod;

import net.neoforged.neoforge.server.ServerLifecycleHooks;
import net.neoforged.fml.loading.FMLPaths;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.tags.ItemTags;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.resources.Identifier;
import net.minecraft.core.registries.BuiltInRegistries;

import java.io.IOException;
import java.io.FileReader;
import java.io.File;
import java.io.BufferedReader;

public class BackpackloaditemProcedure {
	public static void execute(LevelAccessor world, Entity entity) {
		if (entity == null)
			return;
		ItemStack item = ItemStack.EMPTY;
		double i2 = 0;
		double i = 0;
		double backpack_num = 0;
		double ifull_backup = 0;
		File backpack = new File("");
		File backpack_titane = new File("");
		File backpack_endium = new File("");
		File backpack_paladium = new File("");
		File backpack_backup = new File("");
		com.google.gson.JsonObject main = new com.google.gson.JsonObject();
		com.google.gson.JsonObject main_backpack_titane = new com.google.gson.JsonObject();
		com.google.gson.JsonObject main_backpack_paladium = new com.google.gson.JsonObject();
		com.google.gson.JsonObject main_backpack_endium = new com.google.gson.JsonObject();
		backpack = new File((FMLPaths.GAMEDIR.get().toString() + "\\saves\\" + (new Object() {
			public String getWorldName(LevelAccessor _world) {
				net.minecraft.server.MinecraftServer _server = _world instanceof ServerLevel _serverLevel ? _serverLevel.getServer() : ServerLifecycleHooks.getCurrentServer();
				return _server != null ? _server.getWorldData().getLevelName() : "";
			}
		}.getWorldName(world)) + "\\backpack\\" + entity.getStringUUID()), File.separator + "backpack_1.json");
		backpack_titane = new File((FMLPaths.GAMEDIR.get().toString() + "\\saves\\" + (new Object() {
			public String getWorldName(LevelAccessor _world) {
				net.minecraft.server.MinecraftServer _server = _world instanceof ServerLevel _serverLevel ? _serverLevel.getServer() : ServerLifecycleHooks.getCurrentServer();
				return _server != null ? _server.getWorldData().getLevelName() : "";
			}
		}.getWorldName(world)) + "\\backpack\\" + entity.getStringUUID()), File.separator + "backpack_2.json");
		backpack_paladium = new File((FMLPaths.GAMEDIR.get().toString() + "\\saves\\" + (new Object() {
			public String getWorldName(LevelAccessor _world) {
				net.minecraft.server.MinecraftServer _server = _world instanceof ServerLevel _serverLevel ? _serverLevel.getServer() : ServerLifecycleHooks.getCurrentServer();
				return _server != null ? _server.getWorldData().getLevelName() : "";
			}
		}.getWorldName(world)) + "\\backpack\\" + entity.getStringUUID()), File.separator + "backpack_3.json");
		backpack_endium = new File((FMLPaths.GAMEDIR.get().toString() + "\\saves\\" + (new Object() {
			public String getWorldName(LevelAccessor _world) {
				net.minecraft.server.MinecraftServer _server = _world instanceof ServerLevel _serverLevel ? _serverLevel.getServer() : ServerLifecycleHooks.getCurrentServer();
				return _server != null ? _server.getWorldData().getLevelName() : "";
			}
		}.getWorldName(world)) + "\\backpack\\" + entity.getStringUUID()), File.separator + "backpack_4.json");
		backpack_backup = new File((FMLPaths.GAMEDIR.get().toString() + "\\saves\\" + (new Object() {
			public String getWorldName(LevelAccessor _world) {
				net.minecraft.server.MinecraftServer _server = _world instanceof ServerLevel _serverLevel ? _serverLevel.getServer() : ServerLifecycleHooks.getCurrentServer();
				return _server != null ? _server.getWorldData().getLevelName() : "";
			}
		}.getWorldName(world)) + "\\backpack\\" + entity.getStringUUID()), File.separator + "backup.json");
		if (backpack.exists()) {
			if ((entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).is(ItemTags.create(Identifier.parse("palamod:backpack")))) {
				i2 = GetslotbackpackProcedure.execute(entity);
				i = 0;
				if (i2 >= 9) {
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
						}.read(backpack);
						if (_fm_main_read != null) {
							main = _fm_main_read;
							for (int _i1 = 0; _i1 < 9; _i1++) {
								if (entity instanceof Player _player && _player.containerMenu instanceof PalamodModMenus.MenuAccessor _menu) {
									ItemStack _setstack27 = new ItemStack(BuiltInRegistries.ITEM.getValue(Identifier.parse(((new Object() {
										public String get(com.google.gson.JsonObject _json, String _name) {
											try {
												return _json.get(_name).getAsString();
											} catch (Exception e) {
												return "";
											}
										}
									}.get(main, ("backpack_inv_" + i)))).toLowerCase(java.util.Locale.ENGLISH)))).copy();
									_setstack27.setCount((int) (64 < new Object() {
										public double get(com.google.gson.JsonObject _json, String _name) {
											try {
												return _json.get(_name).getAsDouble();
											} catch (Exception e) {
												return 0;
											}
										}
									}.get(main, ("backpack_num_" + i)) ? 64 : new Object() {
										public double get(com.google.gson.JsonObject _json, String _name) {
											try {
												return _json.get(_name).getAsDouble();
											} catch (Exception e) {
												return 0;
											}
										}
									}.get(main, ("backpack_num_" + i))));
									_menu.getSlots().get((int) i).set(_setstack27);
									_player.containerMenu.broadcastChanges();
								}
								i = i + 1;
							}
						}
					}
				}
				if (i2 >= 27) {
					{
						com.google.gson.JsonObject _fm_main_backpack_titane_read = new Object() {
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
						}.read(backpack_titane);
						if (_fm_main_backpack_titane_read != null) {
							main_backpack_titane = _fm_main_backpack_titane_read;
							for (int _i1 = 0; _i1 < 18; _i1++) {
								if (entity instanceof Player _player && _player.containerMenu instanceof PalamodModMenus.MenuAccessor _menu) {
									ItemStack _setstack33 = new ItemStack(BuiltInRegistries.ITEM.getValue(Identifier.parse(((new Object() {
										public String get(com.google.gson.JsonObject _json, String _name) {
											try {
												return _json.get(_name).getAsString();
											} catch (Exception e) {
												return "";
											}
										}
									}.get(main_backpack_titane, ("backpack_inv_" + i)))).toLowerCase(java.util.Locale.ENGLISH)))).copy();
									_setstack33.setCount((int) (64 < new Object() {
										public double get(com.google.gson.JsonObject _json, String _name) {
											try {
												return _json.get(_name).getAsDouble();
											} catch (Exception e) {
												return 0;
											}
										}
									}.get(main_backpack_titane, ("backpack_num_" + i)) ? 64 : new Object() {
										public double get(com.google.gson.JsonObject _json, String _name) {
											try {
												return _json.get(_name).getAsDouble();
											} catch (Exception e) {
												return 0;
											}
										}
									}.get(main_backpack_titane, ("backpack_num_" + i))));
									_menu.getSlots().get((int) i).set(_setstack33);
									_player.containerMenu.broadcastChanges();
								}
								i = i + 1;
							}
						}
					}
				}
				if (i2 >= 54) {
					{
						com.google.gson.JsonObject _fm_main_backpack_paladium_read = new Object() {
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
						}.read(backpack_paladium);
						if (_fm_main_backpack_paladium_read != null) {
							main_backpack_paladium = _fm_main_backpack_paladium_read;
							for (int _i1 = 0; _i1 < 27; _i1++) {
								if (entity instanceof Player _player && _player.containerMenu instanceof PalamodModMenus.MenuAccessor _menu) {
									ItemStack _setstack39 = new ItemStack(BuiltInRegistries.ITEM.getValue(Identifier.parse(((new Object() {
										public String get(com.google.gson.JsonObject _json, String _name) {
											try {
												return _json.get(_name).getAsString();
											} catch (Exception e) {
												return "";
											}
										}
									}.get(main_backpack_paladium, ("backpack_inv_" + i)))).toLowerCase(java.util.Locale.ENGLISH)))).copy();
									_setstack39.setCount((int) (64 < new Object() {
										public double get(com.google.gson.JsonObject _json, String _name) {
											try {
												return _json.get(_name).getAsDouble();
											} catch (Exception e) {
												return 0;
											}
										}
									}.get(main_backpack_paladium, ("backpack_num_" + i)) ? 64 : new Object() {
										public double get(com.google.gson.JsonObject _json, String _name) {
											try {
												return _json.get(_name).getAsDouble();
											} catch (Exception e) {
												return 0;
											}
										}
									}.get(main_backpack_paladium, ("backpack_num_" + i))));
									_menu.getSlots().get((int) i).set(_setstack39);
									_player.containerMenu.broadcastChanges();
								}
								i = i + 1;
							}
						}
					}
				}
				if (i2 >= 81) {
					{
						com.google.gson.JsonObject _fm_main_backpack_endium_read = new Object() {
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
						}.read(backpack_endium);
						if (_fm_main_backpack_endium_read != null) {
							main_backpack_endium = _fm_main_backpack_endium_read;
							for (int _i1 = 0; _i1 < 27; _i1++) {
								if (entity instanceof Player _player && _player.containerMenu instanceof PalamodModMenus.MenuAccessor _menu) {
									ItemStack _setstack45 = new ItemStack(BuiltInRegistries.ITEM.getValue(Identifier.parse(((new Object() {
										public String get(com.google.gson.JsonObject _json, String _name) {
											try {
												return _json.get(_name).getAsString();
											} catch (Exception e) {
												return "";
											}
										}
									}.get(main_backpack_endium, ("backpack_inv_" + i)))).toLowerCase(java.util.Locale.ENGLISH)))).copy();
									_setstack45.setCount((int) (64 < new Object() {
										public double get(com.google.gson.JsonObject _json, String _name) {
											try {
												return _json.get(_name).getAsDouble();
											} catch (Exception e) {
												return 0;
											}
										}
									}.get(main_backpack_endium, ("backpack_num_" + i)) ? 64 : new Object() {
										public double get(com.google.gson.JsonObject _json, String _name) {
											try {
												return _json.get(_name).getAsDouble();
											} catch (Exception e) {
												return 0;
											}
										}
									}.get(main_backpack_endium, ("backpack_num_" + i))));
									_menu.getSlots().get((int) i).set(_setstack45);
									_player.containerMenu.broadcastChanges();
								}
								i = i + 1;
							}
						}
					}
				}
			}
		} else {
			BackpackcreatefileProcedure.execute(world, entity);
			BackpackwriteitemProcedure.execute(world, entity);
		}
	}
}