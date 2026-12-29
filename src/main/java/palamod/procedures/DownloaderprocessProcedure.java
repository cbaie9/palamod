package palamod.procedures;

import palamod.PalamodMod;

import net.neoforged.neoforge.transfer.item.ItemUtil;
import net.neoforged.neoforge.transfer.item.ItemResource;
import net.neoforged.neoforge.transfer.ResourceHandler;
import net.neoforged.neoforge.common.extensions.ILevelExtension;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.fml.loading.FMLPaths;

import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.Level;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.Container;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.core.BlockPos;

import java.io.IOException;
import java.io.FileWriter;
import java.io.FileReader;
import java.io.File;
import java.io.BufferedReader;

public class DownloaderprocessProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z) {
		File money = new File("");
		com.google.gson.JsonObject main = new com.google.gson.JsonObject();
		money = new File((FMLPaths.GAMEDIR.get().toString() + "/serverconfig/palamod/money/"), File.separator + (getBlockNBTString(world, BlockPos.containing(x, y, z), "downloader_linked_account_uuid") + ".json"));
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
			}.read(money);
			if (_fm_main_read != null) {
				main = _fm_main_read;
				if (getBlockNBTLogic(world, BlockPos.containing(x, y, z), "downloader_filter") && getBlockNBTLogic(world, BlockPos.containing(x, y, z), "downloader_state")
						&& getBlockNBTLogic(world, BlockPos.containing(x, y, z), "downloader_linked")) {
					if (new Object() {
						public double get(com.google.gson.JsonObject _json, String _name) {
							try {
								return _json.get(_name).getAsDouble();
							} catch (Exception e) {
								return 0;
							}
						}
					}.get(main, "money") >= StockedbaseadminshopbuyProcedure.execute(itemFromBlockInventory(world, BlockPos.containing(x, y, z), 3).copy())
							&& (itemFromBlockInventory(world, BlockPos.containing(x, y, z), 1).getCount() == 0 || itemFromBlockInventory(world, BlockPos.containing(x, y, z), 1).getCount() < 64
									&& (itemFromBlockInventory(world, BlockPos.containing(x, y, z), 3).copy()).getItem() == (itemFromBlockInventory(world, BlockPos.containing(x, y, z), 1).copy()).getItem())) {
						if (world instanceof ServerLevel _serverLevel) {
							BlockEntity _be = _serverLevel.getBlockEntity(BlockPos.containing(x, y, z));
							if (_be instanceof Container _container) {
								ItemStack _setstack = (itemFromBlockInventory(world, BlockPos.containing(x, y, z), 3).copy()).copy();
								_setstack.setCount(1 + itemFromBlockInventory(world, BlockPos.containing(x, y, z), 1).getCount());
								_container.setItem(1, _setstack);
							}
						}
						main.addProperty("money", (new Object() {
							public double get(com.google.gson.JsonObject _json, String _name) {
								try {
									return _json.get(_name).getAsDouble();
								} catch (Exception e) {
									return 0;
								}
							}
						}.get(main, "money") - StockedbaseadminshopbuyProcedure.execute(itemFromBlockInventory(world, BlockPos.containing(x, y, z), 3).copy())));
						if (!world.isClientSide()) {
							BlockPos _bp = BlockPos.containing(x, y, z);
							BlockEntity _blockEntity = world.getBlockEntity(_bp);
							BlockState _bs = world.getBlockState(_bp);
							if (_blockEntity != null) {
								_blockEntity.getPersistentData().putBoolean("Has_money", true);
							}
							if (world instanceof Level _level)
								_level.sendBlockUpdated(_bp, _bs, _bs, 3);
						}
					} else {
						if (!world.isClientSide()) {
							BlockPos _bp = BlockPos.containing(x, y, z);
							BlockEntity _blockEntity = world.getBlockEntity(_bp);
							BlockState _bs = world.getBlockState(_bp);
							if (_blockEntity != null) {
								_blockEntity.getPersistentData().putBoolean("Has_money", false);
							}
							if (world instanceof Level _level)
								_level.sendBlockUpdated(_bp, _bs, _bs, 3);
						}
					}
				}
			}
		}
		try (FileWriter _fmJsonWriter = new FileWriter(money, java.nio.charset.StandardCharsets.UTF_8)) {
			_fmJsonWriter.write(new com.google.gson.GsonBuilder().setPrettyPrinting().disableHtmlEscaping().create().toJson(main));
		} catch (IOException e) {
			PalamodMod.LOGGER.error("Failed to write JSON file " + money, e);
		}
	}

	private static String getBlockNBTString(LevelAccessor world, BlockPos pos, String tag) {
		BlockEntity blockEntity = world.getBlockEntity(pos);
		if (blockEntity != null)
			return blockEntity.getPersistentData().getStringOr(tag, "");
		return "";
	}

	private static boolean getBlockNBTLogic(LevelAccessor world, BlockPos pos, String tag) {
		BlockEntity blockEntity = world.getBlockEntity(pos);
		if (blockEntity != null)
			return blockEntity.getPersistentData().getBooleanOr(tag, false);
		return false;
	}

	private static ItemStack itemFromBlockInventory(LevelAccessor world, BlockPos pos, int slot) {
		if (world instanceof ILevelExtension ext) {
			ResourceHandler<ItemResource> itemHandler = ext.getCapability(Capabilities.Item.BLOCK, pos, null);
			if (itemHandler != null)
				return ItemUtil.getStack(itemHandler, slot);
		}
		return ItemStack.EMPTY;
	}
}