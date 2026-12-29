package palamod.procedures;

import palamod.init.PalamodModMenus;
import palamod.init.PalamodModGameRules;

import palamod.PalamodMod;

import net.neoforged.fml.loading.FMLPaths;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.Entity;
import net.minecraft.util.Prediction;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.network.chat.Component;

import java.io.IOException;
import java.io.FileWriter;
import java.io.FileReader;
import java.io.File;
import java.io.BufferedReader;

public class NewadminshopbuyprocessProcedure {
	public static void execute(LevelAccessor world, Entity entity) {
		if (entity == null)
			return;
		double n = 0;
		double fac_v = 0;
		ItemStack item = ItemStack.EMPTY;
		File money = new File("");
		com.google.gson.JsonObject main = new com.google.gson.JsonObject();
		n = Math.round(Math.abs(parseDouble((entity instanceof Player _entity0 && _entity0.containerMenu instanceof PalamodModMenus.MenuAccessor _menu0) ? _menu0.getMenuState(0, "number_buy", "") : "")));
		item = AdminshopgetitemProcedure.execute(entity).copy();
		fac_v = StockedbaseadminshopbuyProcedure.execute(item);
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
				if (n * fac_v <= new Object() {
					public double get(com.google.gson.JsonObject _json, String _name) {
						try {
							return _json.get(_name).getAsDouble();
						} catch (Exception e) {
							return 0;
						}
					}
				}.get(main, "money") && !(0 == n)) {
					main.addProperty("money", (new Object() {
						public double get(com.google.gson.JsonObject _json, String _name) {
							try {
								return _json.get(_name).getAsDouble();
							} catch (Exception e) {
								return 0;
							}
						}
					}.get(main, "money") - n * fac_v));
					if (entity instanceof Player _player) {
						ItemStack _setstack = item.copy();
						_setstack.setCount((int) n);
						_player.getInventory().placeItemBackInInventory(_setstack, Prediction.SERVER_ONLY);
					}
					if (entity instanceof Player _player)
						_player.closeContainer();
					if (entity instanceof ServerPlayer _player)
						_player.sendSystemMessage(Component.literal(
								(Component.translatable("palamod.adminshop_buy_1").getString() + " " + n + " " + item.getDisplayName().getString() + " " + Component.translatable("palamod.adminshop_buy_2").getString() + " " + n * fac_v + " $")),
								false);
					if (world instanceof ServerLevel _serverLevelGR14 && _serverLevelGR14.getGameRules().get(PalamodModGameRules.LOGSALL.get())) {
						PalamodMod.LOGGER.debug((entity.getDisplayName().getString() + " " + Component.translatable("palamod.adminshop_buy_3").getString() + " " + n + " " + item.getDisplayName().getString() + " "
								+ Component.translatable("palamod.adminshop_buy_2").getString() + " " + n * fac_v + " $"));
					}
				} else {
					if (entity instanceof Player _player)
						_player.closeContainer();
					if (0 == n) {
						if (entity instanceof ServerPlayer _player)
							_player.sendSystemMessage(Component.literal((Component.translatable("palamod.adminshop_logs0_player").getString())), false);
						if (world instanceof ServerLevel _serverLevelGR23 && _serverLevelGR23.getGameRules().get(PalamodModGameRules.LOGSALL.get())) {
							PalamodMod.LOGGER.debug((entity.getDisplayName().getString() + " " + Component.translatable("palamod.adminshop_logs0").getString() + " " + item.getDisplayName().getString()));
						}
					} else {
						if (1 < n) {
							if (entity instanceof ServerPlayer _player)
								_player.sendSystemMessage(Component.literal((Component.translatable("palamod.adminshop_buy_4").getString())), false);
						} else {
							if (entity instanceof ServerPlayer _player)
								_player.sendSystemMessage(Component.literal((Component.translatable("palamod.adminshop_buy_5").getString())), false);
						}
					}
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