package palamod.procedures;

import palamod.init.PalamodModItems;

import palamod.PalamodMod;

import net.neoforged.neoforge.transfer.item.ItemUtil;
import net.neoforged.neoforge.transfer.item.ItemResource;
import net.neoforged.neoforge.transfer.ResourceHandler;
import net.neoforged.neoforge.common.extensions.ILevelExtension;
import net.neoforged.neoforge.capabilities.Capabilities;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.Level;
import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.tags.BlockTags;
import net.minecraft.sounds.SoundSource;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.Identifier;
import net.minecraft.network.chat.Component;
import net.minecraft.core.registries.Registries;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.BlockPos;

import java.io.IOException;
import java.io.FileWriter;
import java.io.FileReader;
import java.io.File;
import java.io.BufferedReader;

public class CobblebreakergivexpdiamondProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
		if (entity == null)
			return;
		double lvl = 0;
		double money_add = 0;
		File jobs = new File("");
		File money = new File("");
		boolean money_getadd = false;
		com.google.gson.JsonObject main = new com.google.gson.JsonObject();
		com.google.gson.JsonObject money_main = new com.google.gson.JsonObject();
		if (entity instanceof Player _player)
			_player.giveExperiencePoints(itemFromBlockInventory(world, BlockPos.containing(x, y, z), 3).getCount());
		if (world instanceof Level _level) {
			if (!_level.isClientSide()) {
				_level.playSound(null, BlockPos.containing(x, y, z), BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("entity.experience_orb.pickup")), SoundSource.BLOCKS, 1, 1);
			} else {
				_level.playLocalSound(x, y, z, BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("entity.experience_orb.pickup")), SoundSource.BLOCKS, 1, 1, false);
			}
		}
		if (IsgameclientsideProcedure.execute(world, x, y, z)) {
			jobs = GetjobsfileProcedure.execute(entity);
			if (jobs.exists()) {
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
					}.read(jobs);
					if (_fm_main_read != null) {
						main = _fm_main_read;
						lvl = new Object() {
							public double get(com.google.gson.JsonObject _json, String _name) {
								try {
									return _json.get(_name).getAsDouble();
								} catch (Exception e) {
									return 0;
								}
							}
						}.get(main, "lvl_miner");
						if (25 <= lvl) {
							if ((world instanceof Level _level5 ? _level5.getDefaultClockTime() : 0) > new Object() {
								public double get(com.google.gson.JsonObject _json, String _name) {
									try {
										return _json.get(_name).getAsDouble();
									} catch (Exception e) {
										return 0;
									}
								}
							}.get(main, "xpstreak_time_miner")) {
								main.addProperty("xpstreak_miner", 0);
							}
							if ((entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY)
									.getEnchantmentLevel(world.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(ResourceKey.create(Registries.ENCHANTMENT, Identifier.parse("palamod:botteled")))) != 0
									&& (0 == (entity instanceof LivingEntity _livEnt ? _livEnt.getOffhandItem() : ItemStack.EMPTY).getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag().getDoubleOr("jobs_type", 0)
											|| 1 == (entity instanceof LivingEntity _livEnt ? _livEnt.getOffhandItem() : ItemStack.EMPTY).getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag().getDoubleOr("jobs_type", 0))
									&& (entity instanceof LivingEntity _livEnt ? _livEnt.getOffhandItem() : ItemStack.EMPTY).getItem() == PalamodModItems.XP_BOTTLE.get()) {
								{
									final String _tagName = "xp_jobs";
									final double _tagValue = (8 * new Object() {
										public double get(com.google.gson.JsonObject _json, String _name) {
											try {
												return _json.get(_name).getAsDouble();
											} catch (Exception e) {
												return 0;
											}
										}
									}.get(main, "multi_exp") + (entity instanceof LivingEntity _livEnt ? _livEnt.getOffhandItem() : ItemStack.EMPTY).getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag().getDoubleOr("xp_jobs", 0));
									CustomData.update(DataComponents.CUSTOM_DATA, (entity instanceof LivingEntity _livEnt ? _livEnt.getOffhandItem() : ItemStack.EMPTY), tag -> tag.putDouble(_tagName, _tagValue));
								}
								{
									final String _tagName = "jobs_type";
									final double _tagValue = 1;
									CustomData.update(DataComponents.CUSTOM_DATA, (entity instanceof LivingEntity _livEnt ? _livEnt.getOffhandItem() : ItemStack.EMPTY), tag -> tag.putDouble(_tagName, _tagValue));
								}
							} else {
								main.addProperty("xp_miner", (8 * new Object() {
									public double get(com.google.gson.JsonObject _json, String _name) {
										try {
											return _json.get(_name).getAsDouble();
										} catch (Exception e) {
											return 0;
										}
									}
								}.get(main, "multi_exp") + new Object() {
									public double get(com.google.gson.JsonObject _json, String _name) {
										try {
											return _json.get(_name).getAsDouble();
										} catch (Exception e) {
											return 0;
										}
									}
								}.get(main, "xp_miner")));
							}
							main.addProperty("xpstreak_miner", (8 * new Object() {
								public double get(com.google.gson.JsonObject _json, String _name) {
									try {
										return _json.get(_name).getAsDouble();
									} catch (Exception e) {
										return 0;
									}
								}
							}.get(main, "multi_exp") + new Object() {
								public double get(com.google.gson.JsonObject _json, String _name) {
									try {
										return _json.get(_name).getAsDouble();
									} catch (Exception e) {
										return 0;
									}
								}
							}.get(main, "xpstreak_miner")));
							main.addProperty("xpstreak_time_miner", ((world instanceof Level _level29 ? _level29.getDefaultClockTime() : 0) + 80));
							if (entity instanceof ServerPlayer _player)
								_player.sendSystemMessage(Component.literal((Component.translatable("palamod.procedure.jobswin1").getString() + "" + (30 * new Object() {
									public double get(com.google.gson.JsonObject _json, String _name) {
										try {
											return _json.get(_name).getAsDouble();
										} catch (Exception e) {
											return 0;
										}
									}
								}.get(main, "multi_exp") + new Object() {
									public double get(com.google.gson.JsonObject _json, String _name) {
										try {
											return _json.get(_name).getAsDouble();
										} catch (Exception e) {
											return 0;
										}
									}
								}.get(main, "xpstreak_miner")) + Component.translatable("palamod.procedure.jobswin2").getString() + " "
										+ Component.translatable(((BuiltInRegistries.BLOCK.getKey((world.getBlockState(BlockPos.containing(x, y, z))).getBlock()).toString()).replace("minecraft:",
												(world.getBlockState(BlockPos.containing(x, y, z))).is(BlockTags.create(Identifier.parse("palamod:palablocks"))) ? "block.palamod." : "block.minecraft."))).getString())),
										true);
						}
					}
				}
				try (FileWriter _fmJsonWriter = new FileWriter(jobs, java.nio.charset.StandardCharsets.UTF_8)) {
					_fmJsonWriter.write(new com.google.gson.GsonBuilder().setPrettyPrinting().disableHtmlEscaping().create().toJson(main));
				} catch (IOException e) {
					PalamodMod.LOGGER.error("Failed to write JSON file " + jobs, e);
				}
				ChecklvlminerProcedure.execute(world, x, y, z, entity);
			}
		}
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