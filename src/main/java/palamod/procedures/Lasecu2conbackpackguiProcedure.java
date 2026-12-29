package palamod.procedures;

import palamod.world.inventory.BackpacktitaneMenu;
import palamod.world.inventory.BackpackpaladiumMenu;
import palamod.world.inventory.BackpackendiumMenu;
import palamod.world.inventory.BackpackamethystguiMenu;

import palamod.init.PalamodModMenus;
import palamod.init.PalamodModItems;

import palamod.PalamodMod;

import net.neoforged.neoforge.server.ServerLifecycleHooks;
import net.neoforged.fml.loading.FMLPaths;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.util.Prediction;
import net.minecraft.server.level.ServerLevel;

import java.io.IOException;
import java.io.FileWriter;
import java.io.FileReader;
import java.io.File;
import java.io.BufferedReader;

public class Lasecu2conbackpackguiProcedure {
	public static void execute(LevelAccessor world, Entity entity) {
		if (entity == null)
			return;
		double i2 = 0;
		double i = 0;
		File backpack_titane = new File("");
		File backpack_endium = new File("");
		File backpack = new File("");
		File backpack_paladium = new File("");
		File backpack_backup = new File("");
		com.google.gson.JsonObject main_backpack_ame = new com.google.gson.JsonObject();
		com.google.gson.JsonObject main_backpack_titane = new com.google.gson.JsonObject();
		com.google.gson.JsonObject main_backpack_pala = new com.google.gson.JsonObject();
		com.google.gson.JsonObject main_backpack_endium = new com.google.gson.JsonObject();
		com.google.gson.JsonObject main_backpack_backup = new com.google.gson.JsonObject();
		if (entity instanceof Player _plr0 && _plr0.containerMenu instanceof BackpackamethystguiMenu && !((entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem() == PalamodModItems.AMETHYST_BACKPACK.get())
				|| entity instanceof Player _plr3 && _plr3.containerMenu instanceof BackpacktitaneMenu && !((entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem() == PalamodModItems.TITANE_BACKPACK.get())
				|| entity instanceof Player _plr6 && _plr6.containerMenu instanceof BackpackpaladiumMenu && !((entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem() == PalamodModItems.PALADUM_BACKPACK.get())
				|| entity instanceof Player _plr9 && _plr9.containerMenu instanceof BackpackendiumMenu && !((entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem() == PalamodModItems.ENDIUM_BACKPACK.get())) {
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
				if (entity instanceof Player _plr33 && _plr33.containerMenu instanceof BackpackamethystguiMenu
						&& !((entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem() == PalamodModItems.AMETHYST_BACKPACK.get())) {
					i2 = 9;
				} else if (entity instanceof Player _plr36 && _plr36.containerMenu instanceof BackpacktitaneMenu
						&& !((entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem() == PalamodModItems.TITANE_BACKPACK.get())) {
					i2 = 27;
				} else if (entity instanceof Player _plr39 && _plr39.containerMenu instanceof BackpackpaladiumMenu
						&& !((entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem() == PalamodModItems.PALADUM_BACKPACK.get())) {
					i2 = 54;
				} else if (entity instanceof Player _plr42 && _plr42.containerMenu instanceof BackpackendiumMenu
						&& !((entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem() == PalamodModItems.ENDIUM_BACKPACK.get())) {
					i2 = 81;
				}
				i = 0;
				if (i2 >= 0) {
					for (int _i1 = 0; _i1 < 9; _i1++) {
						if (entity instanceof Player _player) {
							ItemStack _setstack = (entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof PalamodModMenus.MenuAccessor _menu45 ? _menu45.getSlots().get((int) i).getItem() : ItemStack.EMPTY).copy();
							_setstack.setCount(getAmountInGUISlot(entity, (int) i));
							_player.getInventory().placeItemBackInInventory(_setstack, Prediction.SERVER_ONLY);
						}
						if (entity instanceof Player _player && _player.containerMenu instanceof PalamodModMenus.MenuAccessor _menu) {
							_menu.getSlots().get((int) i).set(ItemStack.EMPTY);
							_player.containerMenu.broadcastChanges();
						}
						i = i + 1;
					}
				}
				if (i2 >= 9) {
					for (int _i1 = 0; _i1 < 18; _i1++) {
						if (entity instanceof Player _player) {
							ItemStack _setstack = (entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof PalamodModMenus.MenuAccessor _menu49 ? _menu49.getSlots().get((int) i).getItem() : ItemStack.EMPTY).copy();
							_setstack.setCount(getAmountInGUISlot(entity, (int) i));
							_player.getInventory().placeItemBackInInventory(_setstack, Prediction.SERVER_ONLY);
						}
						if (entity instanceof Player _player && _player.containerMenu instanceof PalamodModMenus.MenuAccessor _menu) {
							_menu.getSlots().get((int) i).set(ItemStack.EMPTY);
							_player.containerMenu.broadcastChanges();
						}
						i = i + 1;
					}
				}
				if (i2 >= 27) {
					for (int _i1 = 0; _i1 < 18; _i1++) {
						if (entity instanceof Player _player) {
							ItemStack _setstack = (entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof PalamodModMenus.MenuAccessor _menu53 ? _menu53.getSlots().get((int) i).getItem() : ItemStack.EMPTY).copy();
							_setstack.setCount(getAmountInGUISlot(entity, (int) i));
							_player.getInventory().placeItemBackInInventory(_setstack, Prediction.SERVER_ONLY);
						}
						if (entity instanceof Player _player && _player.containerMenu instanceof PalamodModMenus.MenuAccessor _menu) {
							_menu.getSlots().get((int) i).set(ItemStack.EMPTY);
							_player.containerMenu.broadcastChanges();
						}
						i = i + 1;
					}
				}
				if (i2 >= 55) {
					for (int _i1 = 0; _i1 < 18; _i1++) {
						i = i + 1;
						if (entity instanceof Player _player && _player.containerMenu instanceof PalamodModMenus.MenuAccessor _menu) {
							_menu.getSlots().get((int) i).set(ItemStack.EMPTY);
							_player.containerMenu.broadcastChanges();
						}
						if (entity instanceof Player _player) {
							ItemStack _setstack = (entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof PalamodModMenus.MenuAccessor _menu58 ? _menu58.getSlots().get((int) i).getItem() : ItemStack.EMPTY).copy();
							_setstack.setCount(getAmountInGUISlot(entity, (int) i));
							_player.getInventory().placeItemBackInInventory(_setstack, Prediction.SERVER_ONLY);
						}
					}
				}
				{
					com.google.gson.JsonObject _fm_main_backpack_ame_read = new Object() {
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
					if (_fm_main_backpack_ame_read != null) {
						main_backpack_ame = _fm_main_backpack_ame_read;
						main_backpack_backup.addProperty("noSave", true);
					}
				}
				try (FileWriter _fmJsonWriter = new FileWriter(backpack_backup, java.nio.charset.StandardCharsets.UTF_8)) {
					_fmJsonWriter.write(new com.google.gson.GsonBuilder().setPrettyPrinting().disableHtmlEscaping().create().toJson(main_backpack_backup));
				} catch (IOException e) {
					PalamodMod.LOGGER.error("Failed to write JSON file " + backpack_backup, e);
				}
				if (entity instanceof Player _player)
					_player.closeContainer();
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