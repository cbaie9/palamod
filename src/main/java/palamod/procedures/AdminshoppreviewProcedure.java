package palamod.procedures;

import palamod.init.PalamodModMenus;

import palamod.PalamodMod;

import net.neoforged.fml.loading.FMLPaths;

import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.Entity;
import net.minecraft.network.chat.Component;

import java.io.IOException;
import java.io.FileReader;
import java.io.File;
import java.io.BufferedReader;

public class AdminshoppreviewProcedure {
	public static String execute(Entity entity) {
		if (entity == null)
			return "";
		double n2 = 0;
		double fac_v = 0;
		double buy = 0;
		double n = 0;
		File money = new File("");
		com.google.gson.JsonObject main = new com.google.gson.JsonObject();
		String buy_out = "";
		String output = "";
		fac_v = StockedbaseadminshopbuyProcedure.execute(AdminshopgetitemProcedure.execute(entity));
		n2 = StockedbaseadminshopsellProcedure.execute(AdminshopgetitemProcedure.execute(entity));
		n = Math.round(Math.abs(parseDouble((entity instanceof Player _entity0 && _entity0.containerMenu instanceof PalamodModMenus.MenuAccessor _menu0) ? _menu0.getMenuState(0, "number_buy", "") : "")));
		buy = n * fac_v;
		money = new File((FMLPaths.GAMEDIR.get().toString() + "/serverconfig/palamod/money/"), File.separator + (entity.getStringUUID() + ".json"));
		if (money.exists()) {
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
					if (buy > new Object() {
						public double get(com.google.gson.JsonObject _json, String _name) {
							try {
								return _json.get(_name).getAsDouble();
							} catch (Exception e) {
								return 0;
							}
						}
					}.get(main, "money")) {
						buy_out = Component.translatable("palamod.adminshop.preview_not_enough_money").getString();
					} else {
						buy_out = "" + Math.round(buy);
					}
					if (n != 0) {
						output = Component.translatable("palamod.adminshop.preview_1").getString() + " " + buy_out + " / " + Component.translatable("palamod.adminshop.preview_2").getString() + " : " + Math.round(n2 * n);
					}
				}
			}
		} else {
			output = Component.translatable("palamod.adminshop.preview_base").getString();
		}
		return output;
	}

	private static double parseDouble(String s) {
		try {
			return Double.parseDouble(s.trim());
		} catch (Exception e) {
			return 0;
		}
	}
}