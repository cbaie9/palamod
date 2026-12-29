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

public class HomelistProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
		if (entity == null)
			return;
		com.google.gson.JsonObject main = new com.google.gson.JsonObject();
		File home = new File("");
		String folder = "";
		double cycle_loop = 0;
		double lvl = 0;
		folder = FMLPaths.GAMEDIR.get().toString() + "/serverconfig/palamod/home/" + entity.getStringUUID();
		if (!("null").equals(folder)) {
			if (world instanceof ServerLevel _level)
				_level.getServer().getCommands().performPrefixedCommand(new CommandSourceStack(CommandSource.NULL, new Vec3(x, y, z), Vec2.ZERO, _level, LevelBasedPermissionSet.OWNER, Component.literal(""), _level.getServer()).withSuppressedOutput(),
						"tellraw @p [{\"text\":\"[ Palamod ] :\",\"color\":\"dark_red\"},{\"text\":\" Home list\",\"color\":\"dark_green\"}]");
			if (world instanceof ServerLevel _level)
				_level.getServer().getCommands().performPrefixedCommand(new CommandSourceStack(CommandSource.NULL, new Vec3(x, y, z), Vec2.ZERO, _level, LevelBasedPermissionSet.OWNER, Component.literal(""), _level.getServer()).withSuppressedOutput(),
						"tellraw @p [\"\",{\"text\":\"-------------------------------\",\"color\":\"dark_green\"},{\"text\":\"\"}]");
			{
				File[] _fmDirFiles = new File(folder).listFiles();
				if (_fmDirFiles != null) {
					for (File _fmDirFile : _fmDirFiles) {
						String stringiterator = _fmDirFile.getPath();
						home = new File(stringiterator);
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
								if (main.has("deleted")) {
									if (!new Object() {
										public boolean get(com.google.gson.JsonObject _json, String _name) {
											try {
												return _json.get(_name).getAsBoolean();
											} catch (Exception e) {
												return false;
											}
										}
									}.get(main, "deleted")) {
										cycle_loop = cycle_loop + 1;
										if (world instanceof ServerLevel _level)
											_level.getServer().getCommands().performPrefixedCommand(
													new CommandSourceStack(CommandSource.NULL, new Vec3(x, y, z), Vec2.ZERO, _level, LevelBasedPermissionSet.OWNER, Component.literal(""), _level.getServer()).withSuppressedOutput(),
													("tellraw @p [\"\",{\"text\":\"Home N\u00B0" + "" + Math.round(cycle_loop) + " - \\u0020\",\"color\":\"aqua\"},{\"text\":\"" + home.getName().replace(".json", "")
															+ " \\u0020 \\u0020\",\"color\":\"dark_green\"},{\"text\":\"[TP]\",\"color\":\"gold\",\"clickEvent\":{\"action\":\"suggest_command\",\"value\":\"/home " + home.getName().replace(".json", "")
															+ "\"}},{\"text\":\" \",\"color\":\"gold\"},{\"text\":\"[INFO]\",\"color\":\"gold\",\"clickEvent\":{\"action\":\"suggest_command\",\"value\":\"/home info "
															+ home.getName().replace(".json", "")
															+ "\"}},{\"text\":\" \",\"color\":\"gold\"},{\"text\":\"[DELETE]\",\"color\":\"gold\",\"clickEvent\":{\"action\":\"suggest_command\",\"value\":\"/delhome "
															+ home.getName().replace(".json", "") + "\"}}]"));
									}
								}
							}
						}
					}
				}
			}
			if (world instanceof ServerLevel _level)
				_level.getServer().getCommands().performPrefixedCommand(new CommandSourceStack(CommandSource.NULL, new Vec3(x, y, z), Vec2.ZERO, _level, LevelBasedPermissionSet.OWNER, Component.literal(""), _level.getServer()).withSuppressedOutput(),
						("tellraw @p [{\"text\":\"" + "" + Math.round(cycle_loop) + "\",\"color\":\"dark_green\"},{\"text\":\" were home found\",\"color\":\"aqua\"},{\"text\":\"\"}]"));
			if (world instanceof ServerLevel _level)
				_level.getServer().getCommands().performPrefixedCommand(new CommandSourceStack(CommandSource.NULL, new Vec3(x, y, z), Vec2.ZERO, _level, LevelBasedPermissionSet.OWNER, Component.literal(""), _level.getServer()).withSuppressedOutput(),
						"tellraw @p [\"\",{\"text\":\"-------------------------------\",\"color\":\"dark_green\"},{\"text\":\"\"}]");
		} else {
			if (world instanceof ServerLevel _level)
				_level.getServer().getCommands().performPrefixedCommand(new CommandSourceStack(CommandSource.NULL, new Vec3(x, y, z), Vec2.ZERO, _level, LevelBasedPermissionSet.OWNER, Component.literal(""), _level.getServer()).withSuppressedOutput(),
						"tellraw @p [\"\",{\"text\":\"An exepected error has happened, please report this to Palamod Renew developper\",\"color\":\"dark_green\"},{\"text\":\"\"}]");
		}
	}
}