package palamod.procedures;

import palamod.init.PalamodModItems;

import palamod.PalamodMod;

import net.neoforged.fml.loading.FMLPaths;

import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.Entity;
import net.minecraft.util.Prediction;
import net.minecraft.server.permissions.Permissions;

import java.io.IOException;
import java.io.FileWriter;
import java.io.FileReader;
import java.io.File;
import java.io.BufferedReader;

public class PalakitprocessProcedure {
	public static void execute(Entity entity) {
		if (entity == null)
			return;
		File money = new File("");
		com.google.gson.JsonObject main = new com.google.gson.JsonObject();
		boolean write = false;
		money = new File((FMLPaths.GAMEDIR.get().toString() + "/serverconfig/palamod/money/"), File.separator + (entity.getStringUUID() + ".json"));
		if (money.isFile()) {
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
				}.read(money);
				if (_fm_main_read != null) {
					main = _fm_main_read;
					if (entity.getPersistentData().getBooleanOr("take_palakit", false) == false || hasEntityPermissionLevel(entity, 2)) {
						main.addProperty("money", (new Object() {
							public double get(com.google.gson.JsonObject _json, String _name) {
								try {
									return _json.get(_name).getAsDouble();
								} catch (Exception e) {
									return 0;
								}
							}
						}.get(main, "money") + 500));
						if (entity instanceof Player _player) {
							ItemStack _setstack = new ItemStack(PalamodModItems.PALADIUM_ARMOR_HELMET.get()).copy();
							_setstack.setCount(1);
							_player.getInventory().placeItemBackInInventory(_setstack, Prediction.SERVER_ONLY);
						}
						if (entity instanceof Player _player) {
							ItemStack _setstack = new ItemStack(PalamodModItems.AMETHYST_ARMOR_CHESTPLATE.get()).copy();
							_setstack.setCount(1);
							_player.getInventory().placeItemBackInInventory(_setstack, Prediction.SERVER_ONLY);
						}
						if (entity instanceof Player _player) {
							ItemStack _setstack = new ItemStack(PalamodModItems.AMETHYST_ARMOR_LEGGINGS.get()).copy();
							_setstack.setCount(1);
							_player.getInventory().placeItemBackInInventory(_setstack, Prediction.SERVER_ONLY);
						}
						if (entity instanceof Player _player) {
							ItemStack _setstack = new ItemStack(PalamodModItems.AMETHYST_ARMOR_BOOTS.get()).copy();
							_setstack.setCount(1);
							_player.getInventory().placeItemBackInInventory(_setstack, Prediction.SERVER_ONLY);
						}
						if (entity instanceof Player _player) {
							ItemStack _setstack = new ItemStack(PalamodModItems.TITANE_PICKAXE.get()).copy();
							_setstack.setCount(1);
							_player.getInventory().placeItemBackInInventory(_setstack, Prediction.SERVER_ONLY);
						}
						if (entity instanceof Player _player) {
							ItemStack _setstack = new ItemStack(Items.COOKED_BEEF).copy();
							_setstack.setCount(64);
							_player.getInventory().placeItemBackInInventory(_setstack, Prediction.SERVER_ONLY);
						}
						if (entity instanceof Player _player) {
							ItemStack _setstack = new ItemStack(Blocks.OAK_LOG).copy();
							_setstack.setCount(20);
							_player.getInventory().placeItemBackInInventory(_setstack, Prediction.SERVER_ONLY);
						}
						entity.getPersistentData().putBoolean("take_palakit", true);
						write = true;
					}
				}
			}
			if (write) {
				try (FileWriter _fmJsonWriter = new FileWriter(money, java.nio.charset.StandardCharsets.UTF_8)) {
					_fmJsonWriter.write(new com.google.gson.GsonBuilder().setPrettyPrinting().disableHtmlEscaping().create().toJson(main));
				} catch (IOException e) {
					PalamodMod.LOGGER.error("Failed to write JSON file " + money, e);
				}
			}
		} else {
			if (entity.getPersistentData().getBooleanOr("take_palakit", false) == false || hasEntityPermissionLevel(entity, 2)) {
				if (entity instanceof Player _player) {
					ItemStack _setstack = new ItemStack(PalamodModItems.PALADIUM_ARMOR_HELMET.get()).copy();
					_setstack.setCount(1);
					_player.getInventory().placeItemBackInInventory(_setstack, Prediction.SERVER_ONLY);
				}
				if (entity instanceof Player _player) {
					ItemStack _setstack = new ItemStack(PalamodModItems.AMETHYST_ARMOR_CHESTPLATE.get()).copy();
					_setstack.setCount(1);
					_player.getInventory().placeItemBackInInventory(_setstack, Prediction.SERVER_ONLY);
				}
				if (entity instanceof Player _player) {
					ItemStack _setstack = new ItemStack(PalamodModItems.AMETHYST_ARMOR_LEGGINGS.get()).copy();
					_setstack.setCount(1);
					_player.getInventory().placeItemBackInInventory(_setstack, Prediction.SERVER_ONLY);
				}
				if (entity instanceof Player _player) {
					ItemStack _setstack = new ItemStack(PalamodModItems.AMETHYST_ARMOR_BOOTS.get()).copy();
					_setstack.setCount(1);
					_player.getInventory().placeItemBackInInventory(_setstack, Prediction.SERVER_ONLY);
				}
				if (entity instanceof Player _player) {
					ItemStack _setstack = new ItemStack(PalamodModItems.TITANE_PICKAXE.get()).copy();
					_setstack.setCount(1);
					_player.getInventory().placeItemBackInInventory(_setstack, Prediction.SERVER_ONLY);
				}
				if (entity instanceof Player _player) {
					ItemStack _setstack = new ItemStack(Items.COOKED_BEEF).copy();
					_setstack.setCount(64);
					_player.getInventory().placeItemBackInInventory(_setstack, Prediction.SERVER_ONLY);
				}
				if (entity instanceof Player _player) {
					ItemStack _setstack = new ItemStack(Blocks.OAK_LOG).copy();
					_setstack.setCount(20);
					_player.getInventory().placeItemBackInInventory(_setstack, Prediction.SERVER_ONLY);
				}
				entity.getPersistentData().putBoolean("take_palakit", true);
			}
		}
	}

	private static boolean hasEntityPermissionLevel(Entity entity, int permissionLevel) {
		if (entity instanceof Player _player) {
			return switch (permissionLevel) {
				case 0 -> true;
				case 1 -> _player.permissions().hasPermission(Permissions.COMMANDS_MODERATOR);
				case 2 -> _player.permissions().hasPermission(Permissions.COMMANDS_GAMEMASTER);
				case 3 -> _player.permissions().hasPermission(Permissions.COMMANDS_ADMIN);
				default -> _player.permissions().hasPermission(Permissions.COMMANDS_OWNER);
			};
		}
		return false;
	}
}