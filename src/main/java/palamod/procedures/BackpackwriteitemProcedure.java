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
import java.io.FileWriter;
import java.io.FileReader;
import java.io.File;
import java.io.BufferedReader;

public class BackpackwriteitemProcedure {
	public static void execute(LevelAccessor world, Entity entity) {
		if (entity == null)
			return;
		File backpack = new File("");
		File backpack_backup = new File("");
		File backpack_titane = new File("");
		File backpack_paladium = new File("");
		File backpack_endium = new File("");
		com.google.gson.JsonObject main_backpack = new com.google.gson.JsonObject();
		com.google.gson.JsonObject main_backup = new com.google.gson.JsonObject();
		com.google.gson.JsonObject main_backpack_titane = new com.google.gson.JsonObject();
		com.google.gson.JsonObject main_backpack_paladium = new com.google.gson.JsonObject();
		com.google.gson.JsonObject main_backpack_endium = new com.google.gson.JsonObject();
		double i = 0;
		double i2 = 0;
		double ifull_backup = 0;
		double i_backup = 0;
		boolean exit = false;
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
		if (backpack_backup.exists()) {
			{
				com.google.gson.JsonObject _fm_main_backup_read = new Object() {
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
				}.read(backpack_backup);
				if (_fm_main_backup_read != null) {
					main_backup = _fm_main_backup_read;
					if (main_backup.has("noSave")) {
						if (true == new Object() {
							public boolean get(com.google.gson.JsonObject _json, String _name) {
								try {
									return _json.get(_name).getAsBoolean();
								} catch (Exception e) {
									return false;
								}
							}
						}.get(main_backup, "noSave")) {
							main_backup.addProperty("noSave", false);
						} else {
							exit = false;
						}
					} else {
						exit = false;
					}
				}
			}
			if (!exit) {
				if (backpack.exists()) {
					if ((entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).is(ItemTags.create(Identifier.parse("palamod:backpack")))) {
						i2 = GetslotbackpackProcedure.execute(entity);
						i_backup = 1;
						for (int _i1 = 0; _i1 < 4; _i1++) {
							main_backup.addProperty(("backpack_backup" + Math.round(i_backup)), 0);
							i_backup = i_backup + 1;
						}
						for (int _i1 = 0; _i1 < (int) i2; _i1++) {
							if (i >= 0 && i <= 8) {
								main_backpack.addProperty(("backpack_inv_" + i),
										(BuiltInRegistries.ITEM
												.getKey((entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof PalamodModMenus.MenuAccessor _menu29 ? _menu29.getSlots().get((int) i).getItem() : ItemStack.EMPTY).getItem())
												.toString()));
								main_backpack.addProperty(("backpack_num_" + i), (getAmountInGUISlot(entity, (int) i)));
								main_backup.addProperty("backpack_backup1", (new Object() {
									public double get(com.google.gson.JsonObject _json, String _name) {
										try {
											return _json.get(_name).getAsDouble();
										} catch (Exception e) {
											return 0;
										}
									}
								}.get(main_backup, "backpack_backup1") + getAmountInGUISlot(entity, (int) i)));
							} else if (i >= 9 && i <= 26) {
								main_backpack_titane.addProperty(("backpack_inv_" + i),
										(BuiltInRegistries.ITEM
												.getKey((entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof PalamodModMenus.MenuAccessor _menu37 ? _menu37.getSlots().get((int) i).getItem() : ItemStack.EMPTY).getItem())
												.toString()));
								main_backpack_titane.addProperty(("backpack_num_" + i), (getAmountInGUISlot(entity, (int) i)));
								main_backup.addProperty("backpack_backup2", (new Object() {
									public double get(com.google.gson.JsonObject _json, String _name) {
										try {
											return _json.get(_name).getAsDouble();
										} catch (Exception e) {
											return 0;
										}
									}
								}.get(main_backup, "backpack_backup2") + getAmountInGUISlot(entity, (int) i)));
							} else if (i >= 27 && i <= 53) {
								main_backpack_paladium.addProperty(("backpack_inv_" + i),
										(BuiltInRegistries.ITEM
												.getKey((entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof PalamodModMenus.MenuAccessor _menu45 ? _menu45.getSlots().get((int) i).getItem() : ItemStack.EMPTY).getItem())
												.toString()));
								main_backpack_paladium.addProperty(("backpack_num_" + i), (getAmountInGUISlot(entity, (int) i)));
								main_backup.addProperty("backpack_backup3", (new Object() {
									public double get(com.google.gson.JsonObject _json, String _name) {
										try {
											return _json.get(_name).getAsDouble();
										} catch (Exception e) {
											return 0;
										}
									}
								}.get(main_backup, "backpack_backup3") + getAmountInGUISlot(entity, (int) i)));
							} else if (i >= 54 && i <= 81) {
								main_backpack_endium.addProperty(("backpack_inv_" + i),
										(BuiltInRegistries.ITEM
												.getKey((entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof PalamodModMenus.MenuAccessor _menu53 ? _menu53.getSlots().get((int) i).getItem() : ItemStack.EMPTY).getItem())
												.toString()));
								main_backpack_endium.addProperty(("backpack_num_" + i), (getAmountInGUISlot(entity, (int) i)));
								main_backup.addProperty("backpack_backup4", (new Object() {
									public double get(com.google.gson.JsonObject _json, String _name) {
										try {
											return _json.get(_name).getAsDouble();
										} catch (Exception e) {
											return 0;
										}
									}
								}.get(main_backup, "backpack_backup4") + getAmountInGUISlot(entity, (int) i)));
							}
							ifull_backup = ifull_backup + getAmountInGUISlot(entity, (int) i);
							if (entity instanceof Player _player && _player.containerMenu instanceof PalamodModMenus.MenuAccessor _menu) {
								_menu.getSlots().get((int) i).set(ItemStack.EMPTY);
								_player.containerMenu.broadcastChanges();
							}
							i = i + 1;
						}
						try (FileWriter _fmJsonWriter = new FileWriter(backpack, java.nio.charset.StandardCharsets.UTF_8)) {
							_fmJsonWriter.write(new com.google.gson.GsonBuilder().setPrettyPrinting().disableHtmlEscaping().create().toJson(main_backpack));
						} catch (IOException e) {
							PalamodMod.LOGGER.error("Failed to write JSON file " + backpack, e);
						}
						main_backup.addProperty("backpack_asOpened", 1);
						if (i2 >= 27) {
							try (FileWriter _fmJsonWriter = new FileWriter(backpack_titane, java.nio.charset.StandardCharsets.UTF_8)) {
								_fmJsonWriter.write(new com.google.gson.GsonBuilder().setPrettyPrinting().disableHtmlEscaping().create().toJson(main_backpack_titane));
							} catch (IOException e) {
								PalamodMod.LOGGER.error("Failed to write JSON file " + backpack_titane, e);
							}
							main_backup.addProperty("backpack_asOpened", 2);
						}
						if (i2 >= 55) {
							try (FileWriter _fmJsonWriter = new FileWriter(backpack_paladium, java.nio.charset.StandardCharsets.UTF_8)) {
								_fmJsonWriter.write(new com.google.gson.GsonBuilder().setPrettyPrinting().disableHtmlEscaping().create().toJson(main_backpack_paladium));
							} catch (IOException e) {
								PalamodMod.LOGGER.error("Failed to write JSON file " + backpack_paladium, e);
							}
							main_backup.addProperty("backpack_asOpened", 3);
						}
						if (i2 >= 82) {
							try (FileWriter _fmJsonWriter = new FileWriter(backpack_endium, java.nio.charset.StandardCharsets.UTF_8)) {
								_fmJsonWriter.write(new com.google.gson.GsonBuilder().setPrettyPrinting().disableHtmlEscaping().create().toJson(main_backpack_endium));
							} catch (IOException e) {
								PalamodMod.LOGGER.error("Failed to write JSON file " + backpack_endium, e);
							}
							main_backup.addProperty("backpack_asOpened", 4);
						}
						main_backup.addProperty("backpack_checksum_writen_slot", i2);
					}
				} else {
					BackpackcreatefileProcedure.execute(world, entity);
					BackpackwriteitemProcedure.execute(world, entity);
				}
			}
			try (FileWriter _fmJsonWriter = new FileWriter(backpack_backup, java.nio.charset.StandardCharsets.UTF_8)) {
				_fmJsonWriter.write(new com.google.gson.GsonBuilder().setPrettyPrinting().disableHtmlEscaping().create().toJson(main_backup));
			} catch (IOException e) {
				PalamodMod.LOGGER.error("Failed to write JSON file " + backpack_backup, e);
			}
		}
	}

	private static int getAmountInGUISlot(Entity entity, int sltid) {
		if (entity instanceof Player player && player.containerMenu instanceof PalamodModMenus.MenuAccessor menuAccessor) {
			ItemStack stack = menuAccessor.getSlots().get(sltid).getItem();
			if (stack != null)
				return stack.getCount();
		}
		return 0;
	}
}