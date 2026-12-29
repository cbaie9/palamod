package palamod.procedures;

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

public class PayprocessProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z, CommandContext<CommandSourceStack> arguments, Entity entity) {
		if (entity == null)
			return;
		File money = new File("");
		File file_player2 = new File("");
		com.google.gson.JsonObject main_money = new com.google.gson.JsonObject();
		com.google.gson.JsonObject main_player2 = new com.google.gson.JsonObject();
		double money_pl1 = 0;
		double money_player2 = 0;
		money = new File((FMLPaths.GAMEDIR.get().toString() + "/serverconfig/palamod/money/"), File.separator + ((commandParameterEntity(arguments, "player")).getStringUUID() + ".json"));
		file_player2 = new File((FMLPaths.GAMEDIR.get().toString() + "/serverconfig/palamod/money/"), File.separator + (entity.getStringUUID() + ".json"));
		{
			com.google.gson.JsonObject _fm_main_money_read = new Object() {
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
			if (_fm_main_money_read != null) {
				main_money = _fm_main_money_read;
				money_pl1 = new Object() {
					public double get(com.google.gson.JsonObject _json, String _name) {
						try {
							return _json.get(_name).getAsDouble();
						} catch (Exception e) {
							return 0;
						}
					}
				}.get(main_money, "money");
			}
		}
		{
			com.google.gson.JsonObject _fm_main_player2_read = new Object() {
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
			}.read(file_player2);
			if (_fm_main_player2_read != null) {
				main_player2 = _fm_main_player2_read;
				money_player2 = new Object() {
					public double get(com.google.gson.JsonObject _json, String _name) {
						try {
							return _json.get(_name).getAsDouble();
						} catch (Exception e) {
							return 0;
						}
					}
				}.get(main_player2, "money");
			}
		}
		if (money_player2 > DoubleArgumentType.getDouble(arguments, "money")) {
			main_money.addProperty("money", (money_pl1 + DoubleArgumentType.getDouble(arguments, "money")));
			main_money.addProperty("money", (money_player2 - DoubleArgumentType.getDouble(arguments, "money")));
			try (FileWriter _fmJsonWriter = new FileWriter(money, java.nio.charset.StandardCharsets.UTF_8)) {
				_fmJsonWriter.write(new com.google.gson.GsonBuilder().setPrettyPrinting().disableHtmlEscaping().create().toJson(main_money));
			} catch (IOException e) {
				PalamodMod.LOGGER.error("Failed to write JSON file " + money, e);
			}
			try (FileWriter _fmJsonWriter = new FileWriter(file_player2, java.nio.charset.StandardCharsets.UTF_8)) {
				_fmJsonWriter.write(new com.google.gson.GsonBuilder().setPrettyPrinting().disableHtmlEscaping().create().toJson(main_player2));
			} catch (IOException e) {
				PalamodMod.LOGGER.error("Failed to write JSON file " + file_player2, e);
			}
			if (world instanceof ServerLevel _level)
				_level.getServer().getCommands().performPrefixedCommand(new CommandSourceStack(CommandSource.NULL, new Vec3(x, y, z), Vec2.ZERO, _level, LevelBasedPermissionSet.OWNER, Component.literal(""), _level.getServer()).withSuppressedOutput(),
						("tellraw " + entity + " {\"text\":\"" + Component.translatable("palamod.procedure.pay1").getString() + DoubleArgumentType.getDouble(arguments, "money") + "$ " + Component.translatable("palamod.procedure.pay2").getString()
								+ " " + (commandParameterEntity(arguments, "player")).getDisplayName().getString() + "\",\"color\":\"green\"}"));
			if (world instanceof ServerLevel _level)
				_level.getServer().getCommands().performPrefixedCommand(new CommandSourceStack(CommandSource.NULL, new Vec3(x, y, z), Vec2.ZERO, _level, LevelBasedPermissionSet.OWNER, Component.literal(""), _level.getServer()).withSuppressedOutput(),
						("tellraw " + commandParameterEntity(arguments, "player") + " {\"text\":\"" + Component.translatable("palamod.procedure.pay3").getString() + " " + DoubleArgumentType.getDouble(arguments, "money") + "$ "
								+ Component.translatable("palamod.procedure.pay4").getString() + entity + ", " + Component.translatable("palamod.procedure.pay5").getString() + " " + StringArgumentType.getString(arguments, "reason")
								+ "\",\"color\":\"green\"}"));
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