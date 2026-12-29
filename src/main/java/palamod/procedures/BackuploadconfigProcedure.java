package palamod.procedures;

import palamod.PalamodMod;

import net.neoforged.fml.loading.FMLPaths;

import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.Entity;
import net.minecraft.server.permissions.Permissions;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.network.chat.Component;

import java.util.zip.ZipInputStream;
import java.util.zip.ZipEntry;
import java.util.Calendar;

import java.io.IOException;
import java.io.FileOutputStream;
import java.io.FileInputStream;
import java.io.File;

public class BackuploadconfigProcedure {
	public static void execute(Entity entity) {
		if (entity == null)
			return;
		com.google.gson.JsonObject main = new com.google.gson.JsonObject();
		double lvl = 0;
		File jobs = new File("");
		if (hasEntityPermissionLevel(entity, 4)) {
			jobs = new File((FMLPaths.GAMEDIR.get().toString() + "\\backup\\palamod\\config\\backup-" + new java.text.SimpleDateFormat("yyyy-MM-dd").format(Calendar.getInstance().getTime()) + ".zip"));
			try {
				new Object() {
					public void unzip(File _zipFile, File _destDir) throws IOException {
						File _dest = _destDir.getCanonicalFile();
						_dest.mkdirs();
						try (ZipInputStream _zipIn = new ZipInputStream(new FileInputStream(_zipFile))) {
							ZipEntry _entry;
							while ((_entry = _zipIn.getNextEntry()) != null) {
								File _out = new File(_dest, _entry.getName()).getCanonicalFile();
								if (!_out.toPath().startsWith(_dest.toPath())) {
									PalamodMod.LOGGER.warn("Skipping zip entry outside of the target directory: " + _entry.getName());
									continue;
								}
								if (_entry.isDirectory()) {
									_out.mkdirs();
								} else {
									File _parent = _out.getParentFile();
									if (_parent != null)
										_parent.mkdirs();
									try (FileOutputStream _fos = new FileOutputStream(_out)) {
										_zipIn.transferTo(_fos);
									}
								}
								_zipIn.closeEntry();
							}
						}
					}
				}.unzip(jobs, new File((FMLPaths.GAMEDIR.get().toString() + "\\serverconfig\\palamod\\")));
			} catch (IOException e) {
				PalamodMod.LOGGER.error("Failed to unzip file", e);
			}
			if (entity instanceof ServerPlayer _player)
				_player.sendSystemMessage(Component.literal(("The configuration had been loaded into the server ; Wrongfull configuration can cause mod to malfunction" + FMLPaths.GAMEDIR.get().toString() + "\\backup\\palamod\\config\\backup-"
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