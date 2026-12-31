package palamod.procedures;

import palamod.PalamodMod;

import net.neoforged.fml.loading.FMLPaths;

import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.Entity;
import net.minecraft.server.permissions.Permissions;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.network.chat.Component;

import java.util.zip.ZipOutputStream;
import java.util.zip.ZipEntry;
import java.util.Calendar;

import java.io.IOException;
import java.io.FileOutputStream;
import java.io.FileInputStream;
import java.io.File;

public class BackupconfigProcedure {
	public static void execute(Entity entity) {
		if (entity == null)
			return;
		com.google.gson.JsonObject main = new com.google.gson.JsonObject();
		double lvl = 0;
		File jobs = new File("");
		if (hasEntityPermissionLevel(entity, 4)) {
			jobs = GetjobsfileProcedure.execute(entity);
			if (jobs.isDirectory()) {
				File _fmZipDest = new File((FMLPaths.GAMEDIR.get().toString() + "\\backup\\palamod\\config\\backup-" + new java.text.SimpleDateFormat("yyyy-MM-dd").format(Calendar.getInstance().getTime()) + ".zip"));
				try (ZipOutputStream _fmZipOut = new ZipOutputStream(new FileOutputStream(_fmZipDest))) {
					new Object() {
						public void zip(File _file, String _name, File _dest, ZipOutputStream _zipOut) throws IOException {
							if (_file.isDirectory()) {
								String _dirName = _name.endsWith("/") ? _name : _name + "/";
								_zipOut.putNextEntry(new ZipEntry(_dirName));
								_zipOut.closeEntry();
								File[] _children = _file.listFiles();
								if (_children != null) {
									for (File _child : _children) {
										if (!_child.isHidden() && !_child.getCanonicalFile().equals(_dest))
											zip(_child, _dirName + _child.getName(), _dest, _zipOut);
									}
								}
								return;
							}
							try (FileInputStream _fis = new FileInputStream(_file)) {
								_zipOut.putNextEntry(new ZipEntry(_name));
								_fis.transferTo(_zipOut);
								_zipOut.closeEntry();
							}
						}
					}.zip(jobs, jobs.getName(), _fmZipDest.getCanonicalFile(), _fmZipOut);
				} catch (IOException e) {
					PalamodMod.LOGGER.error("Failed to zip folder " + jobs, e);
				}
			}
			if (entity instanceof ServerPlayer _player)
				_player.sendSystemMessage(Component.literal(("The configuration had been archived at the following location on the server :" + FMLPaths.GAMEDIR.get().toString() + "\\backup\\palamod\\config\\backup-"
						+ new java.text.SimpleDateFormat("yyyy-MM-dd").format(Calendar.getInstance().getTime()) + ".zip")), false);
		} else {
			if (entity instanceof ServerPlayer _player)
				_player.sendSystemMessage(Component.literal("You do not have the required permission to do that command, please call your administrator if you want go further"), false);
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