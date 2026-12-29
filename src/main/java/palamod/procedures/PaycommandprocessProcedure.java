package palamod.procedures;

import palamod.init.PalamodModGameRules;

import palamod.PalamodMod;

import net.neoforged.fml.loading.FMLPaths;

import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.Vec2;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.Entity;
import net.minecraft.server.permissions.LevelBasedPermissionSet;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.network.chat.Component;
import net.minecraft.commands.arguments.EntityArgument;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.CommandSource;

import java.io.IOException;
import java.io.FileWriter;
import java.io.FileReader;
import java.io.File;
import java.io.BufferedReader;

import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.arguments.DoubleArgumentType;

public class PaycommandprocessProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z, CommandContext<CommandSourceStack> arguments, Entity entity) {
		if (entity == null)
			return;
		com.google.gson.JsonObject main_p1 = new com.google.gson.JsonObject();
		com.google.gson.JsonObject main_p2 = new com.google.gson.JsonObject();
		File money_p1 = new File("");
		File money_p2 = new File("");
		double money_count_p1 = 0;
		double money_count_p2 = 0;
		if (!(world instanceof ServerLevel _serverLevelGR0 && _serverLevelGR0.getGameRules().get(PalamodModGameRules.DISABLEMONEYGAMERULE.get()))) {
			if (!((null) == (commandParameterEntity(arguments, "player2")))) {
				money_p1 = new File((FMLPaths.GAMEDIR.get().toString() + "/serverconfig/palamod/money/"), File.separator + (entity.getStringUUID() + ".json"));
				money_p2 = new File((FMLPaths.GAMEDIR.get().toString() + "/serverconfig/palamod/money/"), File.separator + ((commandParameterEntity(arguments, "player2")).getStringUUID() + ".json"));
				{
					com.google.gson.JsonObject _fm_main_p1_read = new Object() {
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
					}.read(money_p1);
					if (_fm_main_p1_read != null) {
						main_p1 = _fm_main_p1_read;
						money_count_p1 = new Object() {
							public double get(com.google.gson.JsonObject _json, String _name) {
								try {
									return _json.get(_name).getAsDouble();
								} catch (Exception e) {
									return 0;
								}
							}
						}.get(main_p1, "money");
					}
				}
				{
					com.google.gson.JsonObject _fm_main_p2_read = new Object() {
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
					}.read(money_p2);
					if (_fm_main_p2_read != null) {
						main_p2 = _fm_main_p2_read;
						money_count_p2 = new Object() {
							public double get(com.google.gson.JsonObject _json, String _name) {
								try {
									return _json.get(_name).getAsDouble();
								} catch (Exception e) {
									return 0;
								}
							}
						}.get(main_p2, "money");
					}
				}
				if (money_count_p1 >= DoubleArgumentType.getDouble(arguments, "amount")) {
					main_p1.addProperty("money", (money_count_p1 - DoubleArgumentType.getDouble(arguments, "amount")));
					main_p2.addProperty("money", (money_count_p2 + DoubleArgumentType.getDouble(arguments, "amount")));
					try (FileWriter _fmJsonWriter = new FileWriter(money_p1, java.nio.charset.StandardCharsets.UTF_8)) {
						_fmJsonWriter.write(new com.google.gson.GsonBuilder().setPrettyPrinting().disableHtmlEscaping().create().toJson(main_p1));
					} catch (IOException e) {
						PalamodMod.LOGGER.error("Failed to write JSON file " + money_p1, e);
					}
					try (FileWriter _fmJsonWriter = new FileWriter(money_p2, java.nio.charset.StandardCharsets.UTF_8)) {
						_fmJsonWriter.write(new com.google.gson.GsonBuilder().setPrettyPrinting().disableHtmlEscaping().create().toJson(main_p2));
					} catch (IOException e) {
						PalamodMod.LOGGER.error("Failed to write JSON file " + money_p2, e);
					}
					MsgtellrawautosendProcedure.execute(world, x, y, z, Component.translatable("palamod.procedure.pay1").getString() + "" + DoubleArgumentType.getDouble(arguments, "amount") + "$ "
							+ Component.translatable("palamod.procedure.pay2").getString() + " " + (commandParameterEntity(arguments, "player2")).getDisplayName().getString());
					if (world instanceof ServerLevel _level)
						_level.getServer().getCommands().performPrefixedCommand(
								new CommandSourceStack(CommandSource.NULL, new Vec3(x, y, z), Vec2.ZERO, _level, LevelBasedPermissionSet.OWNER, Component.literal(""), _level.getServer()).withSuppressedOutput(),
								("tellraw " + commandParameterEntity(arguments, "player2") + " {\"text\":\"" + Component.translatable("palamod.procedure.pay3").getString() + " " + DoubleArgumentType.getDouble(arguments, "amount") + "$ "
										+ Component.translatable("palamod.procedure.pay4").getString() + entity + ", " + Component.translatable("palamod.procedure.pay5").getString() + " " + StringArgumentType.getString(arguments, "reason")
										+ "\",\"color\":\"green\"}"));
				} else {
					MsgtellrawautosendProcedure.execute(world, x, y, z, Component.translatable("palamod.procedure.pay_not_enough_money").getString());
				}
			} else {
				MsgtellrawautosendProcedure.execute(world, x, y, z, Component.translatable("palamod.procedure.pay_entity_null").getString());
			}
		} else {
			MsgtellrawautosendProcedure.execute(world, x, y, z, Component.translatable("palamod.procedure.gamerule_disable_money").getString());
		}
	}

	private static Entity commandParameterEntity(CommandContext<CommandSourceStack> arguments, String parameter) {
		try {
			return EntityArgument.getEntity(arguments, parameter);
		} catch (CommandSyntaxException e) {
			e.printStackTrace();
			return null;
		}
	}
}