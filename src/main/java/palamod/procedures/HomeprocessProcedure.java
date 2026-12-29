package palamod.procedures;

import palamod.init.PalamodModAttributes;

import palamod.PalamodMod;

import net.neoforged.fml.loading.FMLPaths;

import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.Vec2;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.Level;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.server.permissions.LevelBasedPermissionSet;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.resources.ResourceKey;
import net.minecraft.network.protocol.game.ClientboundUpdateMobEffectPacket;
import net.minecraft.network.protocol.game.ClientboundPlayerAbilitiesPacket;
import net.minecraft.network.protocol.game.ClientboundLevelEventPacket;
import net.minecraft.network.protocol.game.ClientboundGameEventPacket;
import net.minecraft.network.chat.Component;
import net.minecraft.core.BlockPos;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.CommandSource;

import java.util.Set;

import java.io.IOException;
import java.io.FileReader;
import java.io.File;
import java.io.BufferedReader;

import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.arguments.StringArgumentType;

public class HomeprocessProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z, CommandContext<CommandSourceStack> arguments, Entity entity) {
		if (entity == null)
			return;
		com.google.gson.JsonObject main = new com.google.gson.JsonObject();
		double cycle_loop = 0;
		File home = new File("");
		boolean dim_check = false;
		home = new File((FMLPaths.GAMEDIR.get().toString() + "/serverconfig/palamod/home/" + entity.getStringUUID()), File.separator + (StringArgumentType.getString(arguments, "home_name") + ".json"));
		if (0 == (entity instanceof LivingEntity _livingEntity4 && _livingEntity4.getAttributes().hasAttribute(PalamodModAttributes.IS_FIGHTING) ? _livingEntity4.getAttribute(PalamodModAttributes.IS_FIGHTING).getBaseValue() : 0)) {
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
						if (main.has("deleted")) {
							if (main.has("home_x") && main.has("home_y") && main.has("dim_id") && !new Object() {
								public boolean get(com.google.gson.JsonObject _json, String _name) {
									try {
										return _json.get(_name).getAsBoolean();
									} catch (Exception e) {
										return false;
									}
								}
							}.get(main, "deleted") && main.has("home_z")) {
								if (!(new Object() {
									public String get(com.google.gson.JsonObject _json, String _name) {
										try {
											return _json.get(_name).getAsString();
										} catch (Exception e) {
											return "";
										}
									}
								}.get(main, "dim_id")).equals("" + entity.level().dimension())) {
									if (("" + Level.OVERWORLD).equals(new Object() {
										public String get(com.google.gson.JsonObject _json, String _name) {
											try {
												return _json.get(_name).getAsString();
											} catch (Exception e) {
												return "";
											}
										}
									}.get(main, "dim_id"))) {
										if (entity instanceof ServerPlayer _player && _player.level() instanceof ServerLevel _serverLevel) {
											ResourceKey<Level> destinationType = Level.OVERWORLD;
											if (_player.level().dimension() == destinationType)
												return;
											ServerLevel nextLevel = _serverLevel.getServer().getLevel(destinationType);
											if (nextLevel != null) {
												_player.connection.send(new ClientboundGameEventPacket(ClientboundGameEventPacket.WIN_GAME, 0));
												_player.teleportTo(nextLevel, _player.getX(), _player.getY(), _player.getZ(), Set.of(), _player.getYRot(), _player.getXRot(), true);
												_player.connection.send(new ClientboundPlayerAbilitiesPacket(_player.getAbilities()));
												for (MobEffectInstance _effectinstance : _player.getActiveEffects())
													_player.connection.send(new ClientboundUpdateMobEffectPacket(_player.getId(), _effectinstance, false));
												_player.connection.send(new ClientboundLevelEventPacket(1032, BlockPos.ZERO, 0, false));
											}
										}
										dim_check = true;
									} else if (("" + Level.NETHER).equals(new Object() {
										public String get(com.google.gson.JsonObject _json, String _name) {
											try {
												return _json.get(_name).getAsString();
											} catch (Exception e) {
												return "";
											}
										}
									}.get(main, "dim_id"))) {
										if (entity instanceof ServerPlayer _player && _player.level() instanceof ServerLevel _serverLevel) {
											ResourceKey<Level> destinationType = Level.NETHER;
											if (_player.level().dimension() == destinationType)
												return;
											ServerLevel nextLevel = _serverLevel.getServer().getLevel(destinationType);
											if (nextLevel != null) {
												_player.connection.send(new ClientboundGameEventPacket(ClientboundGameEventPacket.WIN_GAME, 0));
												_player.teleportTo(nextLevel, _player.getX(), _player.getY(), _player.getZ(), Set.of(), _player.getYRot(), _player.getXRot(), true);
												_player.connection.send(new ClientboundPlayerAbilitiesPacket(_player.getAbilities()));
												for (MobEffectInstance _effectinstance : _player.getActiveEffects())
													_player.connection.send(new ClientboundUpdateMobEffectPacket(_player.getId(), _effectinstance, false));
												_player.connection.send(new ClientboundLevelEventPacket(1032, BlockPos.ZERO, 0, false));
											}
										}
										dim_check = true;
									} else if (("" + Level.END).equals(new Object() {
										public String get(com.google.gson.JsonObject _json, String _name) {
											try {
												return _json.get(_name).getAsString();
											} catch (Exception e) {
												return "";
											}
										}
									}.get(main, "dim_id"))) {
										if (entity instanceof ServerPlayer _player && _player.level() instanceof ServerLevel _serverLevel) {
											ResourceKey<Level> destinationType = Level.END;
											if (_player.level().dimension() == destinationType)
												return;
											ServerLevel nextLevel = _serverLevel.getServer().getLevel(destinationType);
											if (nextLevel != null) {
												_player.connection.send(new ClientboundGameEventPacket(ClientboundGameEventPacket.WIN_GAME, 0));
												_player.teleportTo(nextLevel, _player.getX(), _player.getY(), _player.getZ(), Set.of(), _player.getYRot(), _player.getXRot(), true);
												_player.connection.send(new ClientboundPlayerAbilitiesPacket(_player.getAbilities()));
												for (MobEffectInstance _effectinstance : _player.getActiveEffects())
													_player.connection.send(new ClientboundUpdateMobEffectPacket(_player.getId(), _effectinstance, false));
												_player.connection.send(new ClientboundLevelEventPacket(1032, BlockPos.ZERO, 0, false));
											}
										}
										dim_check = true;
									} else {
										dim_check = false;
									}
								} else {
									dim_check = true;
								}
								if (dim_check) {
									BacklogOnCustomTpProcedure.execute(x, y, z, entity);
									{
										Entity _ent = entity;
										double _tx = (new Object() {
											public double get(com.google.gson.JsonObject _json, String _name) {
												try {
													return _json.get(_name).getAsDouble();
												} catch (Exception e) {
													return 0;
												}
											}
										}.get(main, "home_x"));
										double _ty = (new Object() {
											public double get(com.google.gson.JsonObject _json, String _name) {
												try {
													return _json.get(_name).getAsDouble();
												} catch (Exception e) {
													return 0;
												}
											}
										}.get(main, "home_y"));
										double _tz = (new Object() {
											public double get(com.google.gson.JsonObject _json, String _name) {
												try {
													return _json.get(_name).getAsDouble();
												} catch (Exception e) {
													return 0;
												}
											}
										}.get(main, "home_z"));
										_ent.teleportTo(_tx, _ty, _tz);
										if (_ent instanceof ServerPlayer _serverPlayer)
											_serverPlayer.connection.teleport(_tx, _ty, _tz, _ent.getYRot(), _ent.getXRot());
									}
									if (world instanceof ServerLevel _level)
										_level.getServer().getCommands().performPrefixedCommand(
												new CommandSourceStack(CommandSource.NULL, new Vec3(x, y, z), Vec2.ZERO, _level, LevelBasedPermissionSet.OWNER, Component.literal(""), _level.getServer()).withSuppressedOutput(),
												("tellraw @p [\"\",{\"text\":\"[ Palamod ] :\",\"color\":\"dark_red\"},{\"text\":\" You have been teleported to your home " + "" + StringArgumentType.getString(arguments, "home_name")
														+ "\",\"color\":\"gold\"}]"));
								} else {
									if (world instanceof ServerLevel _level)
										_level.getServer().getCommands().performPrefixedCommand(
												new CommandSourceStack(CommandSource.NULL, new Vec3(x, y, z), Vec2.ZERO, _level, LevelBasedPermissionSet.OWNER, Component.literal(""), _level.getServer()).withSuppressedOutput(),
												"tellraw @p [\"\",{\"text\":\"[ \",\"color\":\"dark_red\"},{\"text\":\"Palamod\",\"color\":\"gold\"},{\"text\":\" ]\",\"color\":\"dark_red\"},{\"text\":\" : The dimension where the home is doesn't support switching dimension, if this is a problem report to your adminstrator\",\"color\":\"gold\"}]");
								}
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
		} else {
			MsgtellrawautosendProcedure.execute(world, x, y, z, Component.translatable("palamod.procedure.spawn.fightplayermsg").getString());
		}
	}
}