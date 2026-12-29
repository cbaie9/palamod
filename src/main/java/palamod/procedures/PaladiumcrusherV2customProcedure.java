package palamod.procedures;

import palamod.init.PalamodModItems;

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
import java.io.FileReader;
import java.io.File;
import java.io.BufferedReader;

public class PaladiumcrusherV2customProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z) {
		File file = new File("");
		com.google.gson.JsonObject main_obj = new com.google.gson.JsonObject();
		file = new File((FMLPaths.GAMEDIR.get().toString() + "/serverconfig/palamod/defaultconfig/"), File.separator + "palamod-configuration-custom.json");
		if (!file.exists()) {
			try {
				File _fmParentDir = file.getAbsoluteFile().getParentFile();
				if (_fmParentDir != null)
					_fmParentDir.mkdirs();
				file.createNewFile();
			} catch (IOException e) {
				PalamodMod.LOGGER.error("Failed to create file " + file, e);
			}
		}
		if (file.exists()) {
			{
				com.google.gson.JsonObject _fm_main_obj_read = new Object() {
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
				}.read(file);
				if (_fm_main_obj_read != null) {
					main_obj = _fm_main_obj_read;
					if (new Object() {
						public boolean get(com.google.gson.JsonObject _json, String _name) {
							try {
								return _json.get(_name).getAsBoolean();
							} catch (Exception e) {
								return false;
							}
						}
					}.get(main_obj, "Crusher-Custom")) {
						if (!getBlockNBTLogic(world, BlockPos.containing(x, y, z), "crusher_setup")) {
							CrushernbtsetupProcedure.execute(world, x, y, z);
						}
						if ((itemFromBlockInventory(world, BlockPos.containing(x, y, z), 1).copy()).getItem() == PalamodModItems.PALADIUM_MIXED_CHARCOAL.get()
								&& (itemFromBlockInventory(world, BlockPos.containing(x, y, z), 0).copy()).getItem() == PalamodModItems.ORANGEBLUE.get() && getBlockNBTNumber(world, BlockPos.containing(x, y, z), "crusher_num_endium") < new Object() {
									public double get(com.google.gson.JsonObject _json, String _name) {
										try {
											return _json.get(_name).getAsDouble();
										} catch (Exception e) {
											return 0;
										}
									}
								}.get(main_obj, "Crusher-endium-input") && (itemFromBlockInventory(world, BlockPos.containing(x, y, z), 2).getCount() <= 64 - new Object() {
									public double get(com.google.gson.JsonObject _json, String _name) {
										try {
											return _json.get(_name).getAsDouble();
										} catch (Exception e) {
											return 0;
										}
									}
								}.get(main_obj, "Crusher-endium-output") || (itemFromBlockInventory(world, BlockPos.containing(x, y, z), 2).copy()).getItem() == PalamodModItems.ENDIUM_NUGGET.get()
										|| itemFromBlockInventory(world, BlockPos.containing(x, y, z), 2).getCount() == 0)) {
							if (!world.isClientSide()) {
								BlockPos _bp = BlockPos.containing(x, y, z);
								BlockEntity _blockEntity = world.getBlockEntity(_bp);
								BlockState _bs = world.getBlockState(_bp);
								if (_blockEntity != null) {
									_blockEntity.getPersistentData().putDouble("crusher_state_nofuel", (getBlockNBTNumber(world, BlockPos.containing(x, y, z), "crusher_state_nofuel") - 1));
									_blockEntity.getPersistentData().putBoolean("crusher_norequirement", false);
								}
								if (world instanceof Level _level)
									_level.sendBlockUpdated(_bp, _bs, _bs, 3);
							}
							if (getBlockNBTNumber(world, BlockPos.containing(x, y, z), "crusher_state") >= new Object() {
								public double get(com.google.gson.JsonObject _json, String _name) {
									try {
										return _json.get(_name).getAsDouble();
									} catch (Exception e) {
										return 0;
									}
								}
							}.get(main_obj, "Crusher-loading_time1")) {
								if (!world.isClientSide()) {
									BlockPos _bp = BlockPos.containing(x, y, z);
									BlockEntity _blockEntity = world.getBlockEntity(_bp);
									BlockState _bs = world.getBlockState(_bp);
									if (_blockEntity != null) {
										_blockEntity.getPersistentData().putDouble("crusher_state", 0);
									}
									if (world instanceof Level _level)
										_level.sendBlockUpdated(_bp, _bs, _bs, 3);
								}
								if (world instanceof ServerLevel _serverLevel) {
									BlockEntity _be = _serverLevel.getBlockEntity(BlockPos.containing(x, y, z));
									if (_be instanceof Container _container) {
										_container.removeItem(0, 1);
									}
								}
								if (world instanceof ServerLevel _serverLevel) {
									BlockEntity _be = _serverLevel.getBlockEntity(BlockPos.containing(x, y, z));
									if (_be instanceof Container _container) {
										_container.removeItem(1, 1);
									}
								}
								if (!world.isClientSide()) {
									BlockPos _bp = BlockPos.containing(x, y, z);
									BlockEntity _blockEntity = world.getBlockEntity(_bp);
									BlockState _bs = world.getBlockState(_bp);
									if (_blockEntity != null) {
										_blockEntity.getPersistentData().putDouble("crusher_num_endium", (getBlockNBTNumber(world, BlockPos.containing(x, y, z), "crusher_num_endium") + 1));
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
										_blockEntity.getPersistentData().putDouble("crusher_state", (getBlockNBTNumber(world, BlockPos.containing(x, y, z), "crusher_state") + 1));
									}
									if (world instanceof Level _level)
										_level.sendBlockUpdated(_bp, _bs, _bs, 3);
								}
							}
						} else {
							if (!world.isClientSide()) {
								BlockPos _bp = BlockPos.containing(x, y, z);
								BlockEntity _blockEntity = world.getBlockEntity(_bp);
								BlockState _bs = world.getBlockState(_bp);
								if (_blockEntity != null) {
									_blockEntity.getPersistentData().putBoolean("crusher_norequirement", true);
								}
								if (world instanceof Level _level)
									_level.sendBlockUpdated(_bp, _bs, _bs, 3);
							}
						}
						if ((itemFromBlockInventory(world, BlockPos.containing(x, y, z), 1).copy()).getItem() == PalamodModItems.TITANE_MIXED_COAL.get()
								&& (itemFromBlockInventory(world, BlockPos.containing(x, y, z), 0).copy()).getItem() == PalamodModItems.KIWANO.get() && getBlockNBTNumber(world, BlockPos.containing(x, y, z), "crusher_num_paladium") < new Object() {
									public double get(com.google.gson.JsonObject _json, String _name) {
										try {
											return _json.get(_name).getAsDouble();
										} catch (Exception e) {
											return 0;
										}
									}
								}.get(main_obj, "Crusher-paladium-input") && (itemFromBlockInventory(world, BlockPos.containing(x, y, z), 2).getCount() <= 64 - new Object() {
									public double get(com.google.gson.JsonObject _json, String _name) {
										try {
											return _json.get(_name).getAsDouble();
										} catch (Exception e) {
											return 0;
										}
									}
								}.get(main_obj, "Crusher-paladium-output") || (itemFromBlockInventory(world, BlockPos.containing(x, y, z), 2).copy()).getItem() == PalamodModItems.PALADIUM_INGOT.get()
										|| itemFromBlockInventory(world, BlockPos.containing(x, y, z), 2).getCount() == 0)) {
							if (!world.isClientSide()) {
								BlockPos _bp = BlockPos.containing(x, y, z);
								BlockEntity _blockEntity = world.getBlockEntity(_bp);
								BlockState _bs = world.getBlockState(_bp);
								if (_blockEntity != null) {
									_blockEntity.getPersistentData().putDouble("crusher_state_nofuel", (getBlockNBTNumber(world, BlockPos.containing(x, y, z), "crusher_state_nofuel") - 1));
									_blockEntity.getPersistentData().putBoolean("crusher_norequirement", false);
								}
								if (world instanceof Level _level)
									_level.sendBlockUpdated(_bp, _bs, _bs, 3);
							}
							if (getBlockNBTNumber(world, BlockPos.containing(x, y, z), "crusher_state") >= new Object() {
								public double get(com.google.gson.JsonObject _json, String _name) {
									try {
										return _json.get(_name).getAsDouble();
									} catch (Exception e) {
										return 0;
									}
								}
							}.get(main_obj, "Crusher-loading_time1")) {
								if (!world.isClientSide()) {
									BlockPos _bp = BlockPos.containing(x, y, z);
									BlockEntity _blockEntity = world.getBlockEntity(_bp);
									BlockState _bs = world.getBlockState(_bp);
									if (_blockEntity != null) {
										_blockEntity.getPersistentData().putDouble("crusher_state", 0);
									}
									if (world instanceof Level _level)
										_level.sendBlockUpdated(_bp, _bs, _bs, 3);
								}
								if (world instanceof ServerLevel _serverLevel) {
									BlockEntity _be = _serverLevel.getBlockEntity(BlockPos.containing(x, y, z));
									if (_be instanceof Container _container) {
										_container.removeItem(0, 1);
									}
								}
								if (world instanceof ServerLevel _serverLevel) {
									BlockEntity _be = _serverLevel.getBlockEntity(BlockPos.containing(x, y, z));
									if (_be instanceof Container _container) {
										_container.removeItem(1, 1);
									}
								}
								if (!world.isClientSide()) {
									BlockPos _bp = BlockPos.containing(x, y, z);
									BlockEntity _blockEntity = world.getBlockEntity(_bp);
									BlockState _bs = world.getBlockState(_bp);
									if (_blockEntity != null) {
										_blockEntity.getPersistentData().putDouble("crusher_num_paladium", (getBlockNBTNumber(world, BlockPos.containing(x, y, z), "crusher_num_paladium") + 1));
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
										_blockEntity.getPersistentData().putDouble("crusher_state", (getBlockNBTNumber(world, BlockPos.containing(x, y, z), "crusher_state") + 1));
									}
									if (world instanceof Level _level)
										_level.sendBlockUpdated(_bp, _bs, _bs, 3);
								}
							}
						} else {
							if (!world.isClientSide()) {
								BlockPos _bp = BlockPos.containing(x, y, z);
								BlockEntity _blockEntity = world.getBlockEntity(_bp);
								BlockState _bs = world.getBlockState(_bp);
								if (_blockEntity != null) {
									_blockEntity.getPersistentData().putBoolean("crusher_norequirement", true);
								}
								if (world instanceof Level _level)
									_level.sendBlockUpdated(_bp, _bs, _bs, 3);
							}
						}
						if ((itemFromBlockInventory(world, BlockPos.containing(x, y, z), 1).copy()).getItem() == PalamodModItems.AMETHYST_MIXEDCOAL.get()
								&& (itemFromBlockInventory(world, BlockPos.containing(x, y, z), 0).copy()).getItem() == PalamodModItems.CHERVIL.get() && getBlockNBTNumber(world, BlockPos.containing(x, y, z), "crusher_num_titane") < new Object() {
									public double get(com.google.gson.JsonObject _json, String _name) {
										try {
											return _json.get(_name).getAsDouble();
										} catch (Exception e) {
											return 0;
										}
									}
								}.get(main_obj, "Crusher-titane-input") && (itemFromBlockInventory(world, BlockPos.containing(x, y, z), 2).getCount() <= 64 - new Object() {
									public double get(com.google.gson.JsonObject _json, String _name) {
										try {
											return _json.get(_name).getAsDouble();
										} catch (Exception e) {
											return 0;
										}
									}
								}.get(main_obj, "Crusher-titane-output") || (itemFromBlockInventory(world, BlockPos.containing(x, y, z), 2).copy()).getItem() == PalamodModItems.TITANE_INGOT.get()
										|| itemFromBlockInventory(world, BlockPos.containing(x, y, z), 2).getCount() == 0)) {
							if (!world.isClientSide()) {
								BlockPos _bp = BlockPos.containing(x, y, z);
								BlockEntity _blockEntity = world.getBlockEntity(_bp);
								BlockState _bs = world.getBlockState(_bp);
								if (_blockEntity != null) {
									_blockEntity.getPersistentData().putDouble("crusher_state_nofuel", (getBlockNBTNumber(world, BlockPos.containing(x, y, z), "crusher_state_nofuel") - 1));
									_blockEntity.getPersistentData().putBoolean("crusher_norequirement", false);
								}
								if (world instanceof Level _level)
									_level.sendBlockUpdated(_bp, _bs, _bs, 3);
							}
							if (getBlockNBTNumber(world, BlockPos.containing(x, y, z), "crusher_state") >= new Object() {
								public double get(com.google.gson.JsonObject _json, String _name) {
									try {
										return _json.get(_name).getAsDouble();
									} catch (Exception e) {
										return 0;
									}
								}
							}.get(main_obj, "Crusher-loading_time1")) {
								if (!world.isClientSide()) {
									BlockPos _bp = BlockPos.containing(x, y, z);
									BlockEntity _blockEntity = world.getBlockEntity(_bp);
									BlockState _bs = world.getBlockState(_bp);
									if (_blockEntity != null) {
										_blockEntity.getPersistentData().putDouble("crusher_state", 0);
									}
									if (world instanceof Level _level)
										_level.sendBlockUpdated(_bp, _bs, _bs, 3);
								}
								if (world instanceof ServerLevel _serverLevel) {
									BlockEntity _be = _serverLevel.getBlockEntity(BlockPos.containing(x, y, z));
									if (_be instanceof Container _container) {
										_container.removeItem(0, 1);
									}
								}
								if (world instanceof ServerLevel _serverLevel) {
									BlockEntity _be = _serverLevel.getBlockEntity(BlockPos.containing(x, y, z));
									if (_be instanceof Container _container) {
										_container.removeItem(1, 1);
									}
								}
								if (!world.isClientSide()) {
									BlockPos _bp = BlockPos.containing(x, y, z);
									BlockEntity _blockEntity = world.getBlockEntity(_bp);
									BlockState _bs = world.getBlockState(_bp);
									if (_blockEntity != null) {
										_blockEntity.getPersistentData().putDouble("crusher_num_titane", (getBlockNBTNumber(world, BlockPos.containing(x, y, z), "crusher_num_titane") + 1));
										_blockEntity.getPersistentData().putBoolean("crusher_norequirement", false);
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
										_blockEntity.getPersistentData().putDouble("crusher_state", (getBlockNBTNumber(world, BlockPos.containing(x, y, z), "crusher_state") + 1));
									}
									if (world instanceof Level _level)
										_level.sendBlockUpdated(_bp, _bs, _bs, 3);
								}
							}
						} else {
							if (!world.isClientSide()) {
								BlockPos _bp = BlockPos.containing(x, y, z);
								BlockEntity _blockEntity = world.getBlockEntity(_bp);
								BlockState _bs = world.getBlockState(_bp);
								if (_blockEntity != null) {
									_blockEntity.getPersistentData().putBoolean("crusher_norequirement", true);
								}
								if (world instanceof Level _level)
									_level.sendBlockUpdated(_bp, _bs, _bs, 3);
							}
						}
						if ((itemFromBlockInventory(world, BlockPos.containing(x, y, z), 1).copy()).getItem() == PalamodModItems.GOLD_MIXEDCOAL.get()
								&& (itemFromBlockInventory(world, BlockPos.containing(x, y, z), 0).copy()).getItem() == PalamodModItems.EGGPLANT.get() && getBlockNBTNumber(world, BlockPos.containing(x, y, z), "crusher_num_amethyst") < new Object() {
									public double get(com.google.gson.JsonObject _json, String _name) {
										try {
											return _json.get(_name).getAsDouble();
										} catch (Exception e) {
											return 0;
										}
									}
								}.get(main_obj, "Crusher-amethyst-input") && (itemFromBlockInventory(world, BlockPos.containing(x, y, z), 2).getCount() <= 64 - new Object() {
									public double get(com.google.gson.JsonObject _json, String _name) {
										try {
											return _json.get(_name).getAsDouble();
										} catch (Exception e) {
											return 0;
										}
									}
								}.get(main_obj, "Crusher-amethyst-output") || (itemFromBlockInventory(world, BlockPos.containing(x, y, z), 2).copy()).getItem() == PalamodModItems.AMETHYST_INGOT.get()
										|| itemFromBlockInventory(world, BlockPos.containing(x, y, z), 2).getCount() == 0)) {
							if (!world.isClientSide()) {
								BlockPos _bp = BlockPos.containing(x, y, z);
								BlockEntity _blockEntity = world.getBlockEntity(_bp);
								BlockState _bs = world.getBlockState(_bp);
								if (_blockEntity != null) {
									_blockEntity.getPersistentData().putDouble("crusher_state_nofuel", (getBlockNBTNumber(world, BlockPos.containing(x, y, z), "crusher_state_nofuel") - 1));
									_blockEntity.getPersistentData().putBoolean("crusher_norequirement", false);
								}
								if (world instanceof Level _level)
									_level.sendBlockUpdated(_bp, _bs, _bs, 3);
							}
							if (getBlockNBTNumber(world, BlockPos.containing(x, y, z), "crusher_state") >= new Object() {
								public double get(com.google.gson.JsonObject _json, String _name) {
									try {
										return _json.get(_name).getAsDouble();
									} catch (Exception e) {
										return 0;
									}
								}
							}.get(main_obj, "Crusher-loading_time1")) {
								if (!world.isClientSide()) {
									BlockPos _bp = BlockPos.containing(x, y, z);
									BlockEntity _blockEntity = world.getBlockEntity(_bp);
									BlockState _bs = world.getBlockState(_bp);
									if (_blockEntity != null) {
										_blockEntity.getPersistentData().putDouble("crusher_state", 0);
									}
									if (world instanceof Level _level)
										_level.sendBlockUpdated(_bp, _bs, _bs, 3);
								}
								if (world instanceof ServerLevel _serverLevel) {
									BlockEntity _be = _serverLevel.getBlockEntity(BlockPos.containing(x, y, z));
									if (_be instanceof Container _container) {
										_container.removeItem(0, 1);
									}
								}
								if (world instanceof ServerLevel _serverLevel) {
									BlockEntity _be = _serverLevel.getBlockEntity(BlockPos.containing(x, y, z));
									if (_be instanceof Container _container) {
										_container.removeItem(1, 1);
									}
								}
								if (!world.isClientSide()) {
									BlockPos _bp = BlockPos.containing(x, y, z);
									BlockEntity _blockEntity = world.getBlockEntity(_bp);
									BlockState _bs = world.getBlockState(_bp);
									if (_blockEntity != null) {
										_blockEntity.getPersistentData().putDouble("crusher_num_amethyst", (getBlockNBTNumber(world, BlockPos.containing(x, y, z), "crusher_num_amethyst") + 1));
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
										_blockEntity.getPersistentData().putDouble("crusher_state", (getBlockNBTNumber(world, BlockPos.containing(x, y, z), "crusher_state") + 1));
									}
									if (world instanceof Level _level)
										_level.sendBlockUpdated(_bp, _bs, _bs, 3);
								}
							}
						} else {
							if (!world.isClientSide()) {
								BlockPos _bp = BlockPos.containing(x, y, z);
								BlockEntity _blockEntity = world.getBlockEntity(_bp);
								BlockState _bs = world.getBlockState(_bp);
								if (_blockEntity != null) {
									_blockEntity.getPersistentData().putBoolean("crusher_norequirement", true);
								}
								if (world instanceof Level _level)
									_level.sendBlockUpdated(_bp, _bs, _bs, 3);
							}
						}
						if (getBlockNBTNumber(world, BlockPos.containing(x, y, z), "crusher_state") > 0 && getBlockNBTLogic(world, BlockPos.containing(x, y, z), "crusher_norequirement")) {
							if (getBlockNBTNumber(world, BlockPos.containing(x, y, z), "crusher_state_nofuel") > 5) {
								if (!world.isClientSide()) {
									BlockPos _bp = BlockPos.containing(x, y, z);
									BlockEntity _blockEntity = world.getBlockEntity(_bp);
									BlockState _bs = world.getBlockState(_bp);
									if (_blockEntity != null) {
										_blockEntity.getPersistentData().putDouble("crusher_state", (getBlockNBTNumber(world, BlockPos.containing(x, y, z), "crusher_state") - 1));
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
										_blockEntity.getPersistentData().putDouble("crusher_state_nofuel", (getBlockNBTNumber(world, BlockPos.containing(x, y, z), "crusher_state_nofuel") + 1));
									}
									if (world instanceof Level _level)
										_level.sendBlockUpdated(_bp, _bs, _bs, 3);
								}
							}
						}
					}
				}
			}
		}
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

	private static double getBlockNBTNumber(LevelAccessor world, BlockPos pos, String tag) {
		BlockEntity blockEntity = world.getBlockEntity(pos);
		if (blockEntity != null)
			return blockEntity.getPersistentData().getDoubleOr(tag, 0);
		return -1;
	}
}