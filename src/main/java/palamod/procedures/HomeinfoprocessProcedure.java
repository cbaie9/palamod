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
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.CommandSource;

import java.io.IOException;
import java.io.FileReader;
import java.io.File;
import java.io.BufferedReader;

import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.arguments.StringArgumentType;

public class HomeinfoprocessProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z, CommandContext<CommandSourceStack> arguments, Entity entity) {
		if (entity == null)
			return;
		com.google.gson.JsonObject main = new com.google.gson.JsonObject();
		double cycle_loop = 0;
		File home = new File("");
		home = new File((FMLPaths.GAMEDIR.get().toString() + "/serverconfig/palamod/home/" + entity.getStringUUID()), File.separator + (StringArgumentType.getString(arguments, "home_name") + ".json"));
		if (home.exists()) {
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
				}.read(home);
				if (_fm_main_read != null) {
					main = _fm_main_read;
					if (main.has("home_x") && main.has("home_y") && main.has("home_z")) {
						if (world instanceof ServerLevel _level)
							_level.getServer().getCommands().performPrefixedCommand(
									new CommandSourceStack(CommandSource.NULL, new Vec3(x, y, z), Vec2.ZERO, _level, LevelBasedPermissionSet.OWNER, Component.literal(""), _level.getServer()).withSuppressedOutput(),
									("tellraw @p [\"\",{\"text\":\"----------------------\\n \\u0020 \\u0020 \",\"color\":\"dark_green\"},{\"text\":\"home : " + "" + StringArgumentType.getString(arguments, "home_name")
											+ "\",\"color\":\"gold\"},{\"text\":\"\\n\"},{\"text\":\"x : \",\"color\":\"dark_green\"},{\"text\":\"" + new Object() {
												public double get(com.google.gson.JsonObject _json, String _name) {
													try {
														return _json.get(_name).getAsDouble();
													} catch (Exception e) {
														return 0;
													}
												}
											}.get(main, "home_x") + "\",\"color\":\"aqua\"},{\"text\":\"\\n\"},{\"text\":\"y : \",\"color\":\"dark_green\"},{\"text\":\"" + new Object() {
												public double get(com.google.gson.JsonObject _json, String _name) {
													try {
														return _json.get(_name).getAsDouble();
													} catch (Exception e) {
														return 0;
													}
												}
											}.get(main, "home_y") + "\",\"color\":\"aqua\"},{\"text\":\"\\n\"},{\"text\":\"z : \",\"color\":\"dark_green\"},{\"text\":\"" + new Object() {
												public double get(com.google.gson.JsonObject _json, String _name) {
													try {
														return _json.get(_name).getAsDouble();
													} catch (Exception e) {
														return 0;
													}
												}
											}.get(main, "home_z") + "\",\"color\":\"aqua\"},{\"text\":\"\\n\\n\"},{\"text\":\"----------------------\",\"color\":\"dark_green\"}]"));
					} else {
						if (world instanceof ServerLevel _level)
							_level.getServer().getCommands().performPrefixedCommand(
									new CommandSourceStack(CommandSource.NULL, new Vec3(x, y, z), Vec2.ZERO, _level, LevelBasedPermissionSet.OWNER, Component.literal(""), _level.getServer()).withSuppressedOutput(),
									("tellraw @p [\"\",{\"text\":\"[ Palamod ] :\",\"color\":\"dark_red\"},{\"text\":\" The home " + "" + StringArgumentType.getString(arguments, "home_name")
											+ " witch you tried to teleported doesn't exist or has been deleted\",\"color\":\"gold\"}]"));
					}
				}
			}
		}
	}
}