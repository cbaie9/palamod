package palamod.procedures;

import palamod.init.PalamodModBlocks;

import palamod.PalamodMod;

import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.Vec2;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.Level;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.util.RandomSource;
import net.minecraft.util.Mth;
import net.minecraft.tags.TagKey;
import net.minecraft.server.permissions.Permissions;
import net.minecraft.server.permissions.LevelBasedPermissionSet;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.resources.Identifier;
import net.minecraft.network.chat.Component;
import net.minecraft.core.registries.Registries;
import net.minecraft.core.BlockPos;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.CommandSource;

public class RtpcommandProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
		if (entity == null)
			return;
		double xrandom = 0;
		double zrandom = 0;
		double yrandom = 0;
		if ((entity.level().dimension()) == Level.OVERWORLD) {
			if ((world.getBlockState(new BlockPos(0, 10, 0))).getBlock() == PalamodModBlocks.NBT_BLOCK.get()) {
				if (!(3 <= getBlockNBTNumber(world, new BlockPos(0, 10, 0), ("use_trp_overworld_" + entity.getStringUUID()))) || hasEntityPermissionLevel(entity, 2)) {
					while (!(1 < xrandom && 1000000 >= xrandom && 1 < zrandom && 1000000 >= xrandom)) {
						xrandom = Math.abs(Mth.nextInt(RandomSource.create(), 1, 1000000));
						zrandom = Math.abs(Mth.nextInt(RandomSource.create(), 1, 1000000));
					}
					if (!world.isClientSide()) {
						BlockPos _bp = new BlockPos(0, 10, 0);
						BlockEntity _blockEntity = world.getBlockEntity(_bp);
						BlockState _bs = world.getBlockState(_bp);
						if (_blockEntity != null) {
							_blockEntity.getPersistentData().putDouble(("use_trp_overworld_" + entity.getStringUUID()), (getBlockNBTNumber(world, new BlockPos(0, 10, 0), ("use_trp_overworld_" + entity.getStringUUID())) + 1));
						}
						if (world instanceof Level _level)
							_level.sendBlockUpdated(_bp, _bs, _bs, 3);
					}
					{
						Entity _ent = entity;
						double _tx = xrandom;
						double _ty = 256;
						double _tz = zrandom;
						_ent.teleportTo(_tx, _ty, _tz);
						if (_ent instanceof ServerPlayer _serverPlayer)
							_serverPlayer.connection.teleport(_tx, _ty, _tz, _ent.getYRot(), _ent.getXRot());
					}
					if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
						_entity.addEffect(new MobEffectInstance(MobEffects.SLOW_FALLING, 200, 1, false, false));
					if (world.getBiome(BlockPos.containing(xrandom, y, zrandom)).is(TagKey.create(Registries.BIOME, Identifier.parse("minecraft:ocean")))) {
						yrandom = world.getHeight(Heightmap.Types.OCEAN_FLOOR, (int) xrandom, (int) zrandom);
					} else {
						yrandom = world.getHeight(Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, (int) xrandom, (int) zrandom);
					}
					entity.getPersistentData().putDouble("tp_y_random", yrandom);
					entity.getPersistentData().putDouble("tp_z_random", zrandom);
					entity.getPersistentData().putDouble("tp_x_random", xrandom);
					PalamodMod.queueServerWork(100, () -> {
						{
							Entity _ent = entity;
							double _tx = (entity.getPersistentData().getDoubleOr("tp_x_random", 0));
							double _ty = (entity.getPersistentData().getDoubleOr("tp_y_random", 0));
							double _tz = (entity.getPersistentData().getDoubleOr("tp_z_random", 0));
							_ent.teleportTo(_tx, _ty, _tz);
							if (_ent instanceof ServerPlayer _serverPlayer)
								_serverPlayer.connection.teleport(_tx, _ty, _tz, _ent.getYRot(), _ent.getXRot());
						}
					});
				} else {
					if (world instanceof ServerLevel _level)
						_level.getServer().getCommands().performPrefixedCommand(
								new CommandSourceStack(CommandSource.NULL, new Vec3(x, y, z), Vec2.ZERO, _level, LevelBasedPermissionSet.OWNER, Component.literal(""), _level.getServer()).withSuppressedOutput(),
								"tellraw @p [\"\",{\"text\":\"[ palamod ]\",\"color\":\"dark_red\"},{\"text\":\" You already used 3/3 use of /rtp on this world Get a \",\"color\":\"gold\"},{\"text\":\"legendary stone of teleportation\",\"color\":\"gold\",\"hoverEvent\":{\"action\":\"show_text\",\"contents\":\"Can be obtainable via lucky block\"}},{\"text\":\" to get unlimited\",\"color\":\"gold\"}]");
				}
			} else {
				if (world instanceof ServerLevel _level)
					_level.getServer().getCommands().performPrefixedCommand(
							new CommandSourceStack(CommandSource.NULL, new Vec3(x, y, z), Vec2.ZERO, _level, LevelBasedPermissionSet.OWNER, Component.literal(""), _level.getServer()).withSuppressedOutput(),
							"tellraw @p [\"\",{\"text\":\"[ palamod ]\",\"color\":\"dark_red\"},{\"text\":\" A required service from \",\"color\":\"gold\"},{\"text\":\"/$setup\",\"color\":\"gold\",\"clickEvent\":{\"action\":\"suggest_command\",\"value\":\"/$setup\"},\"hoverEvent\":{\"action\":\"show_text\",\"contents\":\"Execute /$setup\"}},{\"text\":\" is not installed Contact your administrator to excute this command to \\\"unlock\\\" that feature\",\"color\":\"gold\"}]");
			}
		}
	}

	private static double getBlockNBTNumber(LevelAccessor world, BlockPos pos, String tag) {
		BlockEntity blockEntity = world.getBlockEntity(pos);
		if (blockEntity != null)
			return blockEntity.getPersistentData().getDoubleOr(tag, 0);
		return -1;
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