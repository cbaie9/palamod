package palamod.procedures;

import palamod.init.PalamodModGameRules;

import palamod.PalamodMod;

import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.Vec2;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.Entity;
import net.minecraft.server.permissions.LevelBasedPermissionSet;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.network.chat.Component;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.CommandSource;

import java.io.IOException;
import java.io.FileReader;
import java.io.File;
import java.io.BufferedReader;

public class BalltopShowProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
		if (entity == null)
			return;
		double money_amount = 0;
		File money = new File("");
		File balltop = new File("");
		com.google.gson.JsonObject main = new com.google.gson.JsonObject();
		com.google.gson.JsonObject money_main = new com.google.gson.JsonObject();
		balltop = ReadBalltopProcedure.execute();
		money = ReadMoneyFileProcedure.execute(entity);
		if (!(world instanceof ServerLevel _serverLevelGR0 && _serverLevelGR0.getGameRules().get(PalamodModGameRules.DISABLEMONEYGAMERULE.get())) || balltop.exists() || money.exists()) {
			{
				com.google.gson.JsonObject _fm_money_main_read = new Object() {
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
				if (_fm_money_main_read != null) {
					money_main = _fm_money_main_read;
					money_amount = new Object() {
						public double get(com.google.gson.JsonObject _json, String _name) {
							try {
								return _json.get(_name).getAsDouble();
							} catch (Exception e) {
								return 0;
							}
						}
					}.get(money_main, "money");
				}
			}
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
				}.read(balltop);
				if (_fm_main_read != null) {
					main = _fm_main_read;
					if (world instanceof ServerLevel _level)
						_level.getServer().getCommands().performPrefixedCommand(
								new CommandSourceStack(CommandSource.NULL, new Vec3(x, y, z), Vec2.ZERO, _level, LevelBasedPermissionSet.OWNER, Component.literal(""), _level.getServer()).withSuppressedOutput(),
								(((((((((((((((((("tellraw @p [\"\",{\"text\":\"[ Palamod ] : Balltop\\n\"},{\"text\":\"--------------------------------\",\"color\":\"dark_green\"},{\"text\":\"\\n%i1 | \"},{\"text\":\"%1 : %2\",\"color\":\"gold\"},{\"text\":\"\\n%i2 | \"},{\"text\":\"%3 : %4\",\"color\":\"gold\"},{\"text\":\"\\n\"},{\"text\":\"%i3 |\",\"color\":\"white\"},{\"text\":\" %5 : %6\",\"color\":\"gold\"},{\"text\":\"\\n%i4 | \"},{\"text\":\"%7 : %8\",\"color\":\"gold\"},{\"text\":\"\\n%i5 | \"},{\"text\":\"%9 : %a\",\"color\":\"gold\"},{\"text\":\"\\n\\n\"},{\"text\":\"%b : %c  %d \",\"color\":\"blue\"},{\"text\":\"\\n\"},{\"text\":\"--------------------------------\",\"color\":\"dark_green\"}]"
										.replace("%i5", Component.translatable("palamod.procedure.balltop.5rd").getString())).replace("%i4", Component.translatable("palamod.procedure.balltop.4rd").getString()))
										.replace("%i3", Component.translatable("palamod.procedure.balltop.3rd").getString())).replace("%i2", Component.translatable("palamod.procedure.balltop.2nd").getString()))
										.replace("%i1", Component.translatable("palamod.procedure.balltop.1st").getString())).replace("%d", 100 * (money_amount / (0 == new Object() {
											public double get(com.google.gson.JsonObject _json, String _name) {
												try {
													return _json.get(_name).getAsDouble();
												} catch (Exception e) {
													return 0;
												}
											}
										}.get(main, "n1money") ? new Object() {
											public double get(com.google.gson.JsonObject _json, String _name) {
												try {
													return _json.get(_name).getAsDouble();
												} catch (Exception e) {
													return 0;
												}
											}
										}.get(main, "n1money") + 0.01 : new Object() {
											public double get(com.google.gson.JsonObject _json, String _name) {
												try {
													return _json.get(_name).getAsDouble();
												} catch (Exception e) {
													return 0;
												}
											}
										}.get(main, "n1money"))) + "%")).replace("%c", "" + money_amount)).replace("%b", entity.getDisplayName().getString())).replace("%a", "" + new Object() {
											public double get(com.google.gson.JsonObject _json, String _name) {
												try {
													return _json.get(_name).getAsDouble();
												} catch (Exception e) {
													return 0;
												}
											}
										}.get(main, "n5money"))).replace("%9", new Object() {
											public String get(com.google.gson.JsonObject _json, String _name) {
												try {
													return _json.get(_name).getAsString();
												} catch (Exception e) {
													return "";
												}
											}
										}.get(main, "n5player"))).replace("%8", "" + new Object() {
											public double get(com.google.gson.JsonObject _json, String _name) {
												try {
													return _json.get(_name).getAsDouble();
												} catch (Exception e) {
													return 0;
												}
											}
										}.get(main, "n4money"))).replace("%7", new Object() {
											public String get(com.google.gson.JsonObject _json, String _name) {
												try {
													return _json.get(_name).getAsString();
												} catch (Exception e) {
													return "";
												}
											}
										}.get(main, "n4player"))).replace("%6", "" + new Object() {
											public double get(com.google.gson.JsonObject _json, String _name) {
												try {
													return _json.get(_name).getAsDouble();
												} catch (Exception e) {
													return 0;
												}
											}
										}.get(main, "n3money"))).replace("%5", new Object() {
											public String get(com.google.gson.JsonObject _json, String _name) {
												try {
													return _json.get(_name).getAsString();
												} catch (Exception e) {
													return "";
												}
											}
										}.get(main, "n3player"))).replace("%4", "" + new Object() {
											public double get(com.google.gson.JsonObject _json, String _name) {
												try {
													return _json.get(_name).getAsDouble();
												} catch (Exception e) {
													return 0;
												}
											}
										}.get(main, "n2money"))).replace("%3", new Object() {
											public String get(com.google.gson.JsonObject _json, String _name) {
												try {
													return _json.get(_name).getAsString();
												} catch (Exception e) {
													return "";
												}
											}
										}.get(main, "n2player"))).replace("%2", "" + new Object() {
											public double get(com.google.gson.JsonObject _json, String _name) {
												try {
													return _json.get(_name).getAsDouble();
												} catch (Exception e) {
													return 0;
												}
											}
										}.get(main, "n1money"))).replace("%1", new Object() {
											public String get(com.google.gson.JsonObject _json, String _name) {
												try {
													return _json.get(_name).getAsString();
												} catch (Exception e) {
													return "";
												}
											}
										}.get(main, "n1player"))));
				}
			}
		}
	}
}