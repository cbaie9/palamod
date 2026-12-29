package palamod.procedures;

import palamod.init.PalamodModMenus;

import palamod.PalamodMod;

import net.neoforged.neoforge.transfer.item.ItemUtil;
import net.neoforged.neoforge.transfer.item.ItemResource;
import net.neoforged.neoforge.transfer.ResourceHandler;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.fml.loading.FMLPaths;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.Entity;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.network.chat.Component;

import java.io.IOException;
import java.io.FileWriter;
import java.io.FileReader;
import java.io.File;
import java.io.BufferedReader;

public class NewadminshopsellProcedure {
	public static void execute(LevelAccessor world, Entity entity) {
		if (entity == null)
			return;
		ItemStack item = ItemStack.EMPTY;
		double fac_v = 0;
		double n = 0;
		double n2 = 0;
		File money = new File("");
		com.google.gson.JsonObject main = new com.google.gson.JsonObject();
		item = AdminshopgetitemProcedure.execute(entity).copy();
		fac_v = StockedbaseadminshopsellProcedure.execute(item);
		n = Math.round(Math.abs(parseDouble((entity instanceof Player _entity0 && _entity0.containerMenu instanceof PalamodModMenus.MenuAccessor _menu0) ? _menu0.getMenuState(0, "number_buy", "") : "")));
		main = new Object() {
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
		}.parse("{}");
		money = new File((FMLPaths.GAMEDIR.get().toString() + "/serverconfig/palamod/money/"), File.separator + (entity.getStringUUID() + ".json"));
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
				if (n == 0) {
					if (entity instanceof Player _player)
						_player.closeContainer();
					if (entity instanceof ServerPlayer _player)
						_player.sendSystemMessage(Component.literal((Component.translatable("palamod.adminshop_sell_1").getString())), false);
				}
				if (entity.getCapability(Capabilities.Item.ENTITY, null) instanceof ResourceHandler<ItemResource> _resourceHandlerIter) {
					for (int _idx = 0; _idx < _resourceHandlerIter.size(); _idx++) {
						ItemStack itemstackiterator = ItemUtil.getStack(_resourceHandlerIter, _idx);
						if (itemstackiterator.getItem() == item.getItem()) {
							n2 = n2 + itemstackiterator.getCount();
						}
					}
				}
				if (((entity instanceof Player _entity13 && _entity13.containerMenu instanceof PalamodModMenus.MenuAccessor _menu13) ? _menu13.getMenuState(0, "number_buy", "") : "").toLowerCase().contains("max")) {
					if (entity instanceof Player _player) {
						ItemStack _stktoremove = item;
						_player.getInventory().clearOrCountMatchingItems(p -> _stktoremove.getItem() == p.getItem(), false, (int) n2, _player.inventoryMenu.getCraftSlots());
					}
					main.addProperty("money", (new Object() {
						public double get(com.google.gson.JsonObject _json, String _name) {
							try {
								return _json.get(_name).getAsDouble();
							} catch (Exception e) {
								return 0;
							}
						}
					}.get(main, "money") + n2 * fac_v));
					if (entity instanceof ServerPlayer _player)
						_player.sendSystemMessage(Component.literal((Component.translatable("palamod.adminshop_sell_2").getString() + " " + n2 + " " + Component.translatable("palamod.adminshop_sell_3").getString())), false);
				} else if (n <= n2) {
					main.addProperty("money", (new Object() {
						public double get(com.google.gson.JsonObject _json, String _name) {
							try {
								return _json.get(_name).getAsDouble();
							} catch (Exception e) {
								return 0;
							}
						}
					}.get(main, "money") + n * fac_v));
					if (entity instanceof Player _player) {
						ItemStack _stktoremove = item;
						_player.getInventory().clearOrCountMatchingItems(p -> _stktoremove.getItem() == p.getItem(), false, (int) n, _player.inventoryMenu.getCraftSlots());
					}
					if (entity instanceof ServerPlayer _player)
						_player.sendSystemMessage(Component.literal((Component.translatable("palamod.adminshop_sell_2").getString() + " " + n + " " + Component.translatable("palamod.adminshop_sell_3").getString())), false);
				} else {
					if (entity instanceof Player _player)
						_player.closeContainer();
					if (entity instanceof ServerPlayer _player)
						_player.sendSystemMessage(Component.literal((Component.translatable("palamod.adminshop_sell_4").getString())), false);
				}
			}
		}
		try (FileWriter _fmJsonWriter = new FileWriter(money, java.nio.charset.StandardCharsets.UTF_8)) {
			_fmJsonWriter.write(new com.google.gson.GsonBuilder().setPrettyPrinting().disableHtmlEscaping().create().toJson(main));
		} catch (IOException e) {
			PalamodMod.LOGGER.error("Failed to write JSON file " + money, e);
		}
	}

	private static double parseDouble(String s) {
		try {
			return Double.parseDouble(s.trim());
		} catch (Exception e) {
			return 0;
		}
	}
}