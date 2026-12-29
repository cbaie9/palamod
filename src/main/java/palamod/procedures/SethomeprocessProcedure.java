package palamod.procedures;

import palamod.init.PalamodModGameRules;

import palamod.PalamodMod;

import net.neoforged.fml.loading.FMLPaths;

import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.Vec2;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.Entity;
import net.minecraft.server.permissions.LevelBasedPermissionSet;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.network.chat.Component;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.CommandSource;

import java.io.IOException;
import java.io.FileWriter;
import java.io.File;

import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.arguments.StringArgumentType;

public class SethomeprocessProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z, CommandContext<CommandSourceStack> arguments, Entity entity) {
		if (entity == null)
			return;
		com.google.gson.JsonObject main = new com.google.gson.JsonObject();
		File home = new File("");
		home = new File((FMLPaths.GAMEDIR.get().toString() + "/serverconfig/palamod/home/" + entity.getStringUUID()), File.separator + (StringArgumentType.getString(arguments, "home_name") + ".json"));
		if (home.exists()) {
			main.addProperty("home_x", x);
			main.addProperty("home_y", y);
			main.addProperty("home_z", z);
			main.addProperty("deleted", false);
			main.addProperty("dim_id", ("" + entity.level().dimension()));
			try (FileWriter _fmJsonWriter = new FileWriter(home, java.nio.charset.StandardCharsets.UTF_8)) {
				_fmJsonWriter.write(new com.google.gson.GsonBuilder().setPrettyPrinting().disableHtmlEscaping().create().toJson(main));
			} catch (IOException e) {
				PalamodMod.LOGGER.error("Failed to write JSON file " + home, e);
			}
			if (world instanceof ServerLevel _level)
				_level.getServer().getCommands().performPrefixedCommand(new CommandSourceStack(CommandSource.NULL, new Vec3(x, y, z), Vec2.ZERO, _level, LevelBasedPermissionSet.OWNER, Component.literal(""), _level.getServer()).withSuppressedOutput(),
						("tellraw @p [\"\",{\"text\":\"[ Palamod ] :\",\"color\":\"dark_red\"},{\"text\":\" The home " + "" + StringArgumentType.getString(arguments, "home_name")
								+ " has been created at your position\",\"color\":\"gold\"},{\"text\":\"\\n \"}]"));
			if (world instanceof ServerLevel _serverLevelGR14 && _serverLevelGR14.getGameRules().get(PalamodModGameRules.LOGSALL.get())) {
				PalamodMod.LOGGER.debug((((((((Component.translatable("palamod.procedure.home.run").getString()).replace("%6", "" + entity.level().dimension())).replace("%5", "" + z)).replace("%4", "" + y)).replace("%3", "" + x)).replace("%2",
						"'" + StringArgumentType.getString(arguments, "home_name") + "'")).replace("%1", entity.getDisplayName().getString())));
			}
		} else {
			try {
				File _fmParentDir = home.getAbsoluteFile().getParentFile();
				if (_fmParentDir != null)
					_fmParentDir.mkdirs();
				home.createNewFile();
			} catch (IOException e) {
				PalamodMod.LOGGER.error("Failed to create file " + home, e);
			}
			if (entity instanceof ServerPlayer _player)
				_player.sendSystemMessage(Component.literal(("Creating a file for saving home " + StringArgumentType.getString(arguments, "home_name") + ". . .")), false);
			if (world instanceof ServerLevel _serverLevelGR23 && _serverLevelGR23.getGameRules().get(PalamodModGameRules.LOGSALL.get())) {
				PalamodMod.LOGGER.debug(((((Component.translatable("palamod.procedure.home.createfile").getString()).replace("%3", entity.getDisplayName().getString())).replace("%2", "'" + StringArgumentType.getString(arguments, "home_name") + "'"))
						.replace("%1", "'" + home.getPath() + "'")));
			}
			SethomeprocessProcedure.execute(world, x, y, z, arguments, entity);
		}
	}
}