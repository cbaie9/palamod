package palamod.procedures;

import palamod.world.inventory.Palaerror0005Menu;

import palamod.init.PalamodModGameRules;

import palamod.PalamodMod;

import net.neoforged.fml.loading.FMLPaths;

import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.Vec2;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.MenuProvider;
import net.minecraft.server.permissions.Permissions;
import net.minecraft.server.permissions.LevelBasedPermissionSet;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.network.chat.Component;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.core.BlockPos;
import net.minecraft.commands.arguments.EntityArgument;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.CommandSource;

import java.io.IOException;
import java.io.FileWriter;
import java.io.FileReader;
import java.io.File;
import java.io.BufferedReader;

import io.netty.buffer.Unpooled;

import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.arguments.DoubleArgumentType;

public class MoneyaddprocessProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z, CommandContext<CommandSourceStack> arguments, Entity entity) {
		if (entity == null)
			return;
		File money = new File("");
		com.google.gson.JsonObject money_main = new com.google.gson.JsonObject();
		if (!(world instanceof ServerLevel _serverLevelGR0 && _serverLevelGR0.getGameRules().get(PalamodModGameRules.DISABLEMONEYGAMERULE.get()))) {
			money = new File((FMLPaths.GAMEDIR.get().toString() + "/serverconfig/palamod/money/"), File.separator + ((commandParameterEntity(arguments, "player")).getStringUUID() + ".json"));
			if (hasEntityPermissionLevel(entity, 4)) {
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
						money_main.addProperty("money", (new Object() {
							public double get(com.google.gson.JsonObject _json, String _name) {
								try {
									return _json.get(_name).getAsDouble();
								} catch (Exception e) {
									return 0;
								}
							}
						}.get(money_main, "money") + DoubleArgumentType.getDouble(arguments, "money")));
					}
				}
				try (FileWriter _fmJsonWriter = new FileWriter(money, java.nio.charset.StandardCharsets.UTF_8)) {
					_fmJsonWriter.write(new com.google.gson.GsonBuilder().setPrettyPrinting().disableHtmlEscaping().create().toJson(money_main));
				} catch (IOException e) {
					PalamodMod.LOGGER.error("Failed to write JSON file " + money, e);
				}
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
						if (world instanceof ServerLevel _level)
							_level.getServer().getCommands()
									.performPrefixedCommand(new CommandSourceStack(CommandSource.NULL, new Vec3(x, y, z), Vec2.ZERO, _level, LevelBasedPermissionSet.OWNER, Component.literal(""), _level.getServer()).withSuppressedOutput(), ("tellraw "
											+ entity.getDisplayName().getString() + " [\"\",{\"text\":\"[ Palamod ] : \",\"color\":\"dark_red\"},{\"text\":\"" + Component.translatable("palamod.procedure.money_current").getString() + new Object() {
												public double get(com.google.gson.JsonObject _json, String _name) {
													try {
														return _json.get(_name).getAsDouble();
													} catch (Exception e) {
														return 0;
													}
												}
											}.get(money_main, "money") + "$\",\"color\":\"gold\"}]"));
					}
				}
			} else {
				if (entity instanceof ServerPlayer _ent) {
					BlockPos _bpos = BlockPos.containing(x, y, z);
					_ent.openMenu(new MenuProvider() {
						@Override
						public Component getDisplayName() {
							return Component.literal("Palaerror0005");
						}

						@Override
						public boolean shouldTriggerClientSideContainerClosingOnOpen() {
							return false;
						}

						@Override
						public AbstractContainerMenu createMenu(int id, Inventory inventory, Player player) {
							return new Palaerror0005Menu(id, inventory, new FriendlyByteBuf(Unpooled.buffer()).writeBlockPos(_bpos));
						}
					}, _bpos);
				}
			}
		} else {
			MsgtellrawautosendProcedure.execute(world, x, y, z, entity, Component.translatable("palamod.procedure.gamerule_disable_money").getString());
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