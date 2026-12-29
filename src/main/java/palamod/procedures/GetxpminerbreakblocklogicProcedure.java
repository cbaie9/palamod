package palamod.procedures;

import palamod.PalamodMod;

import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.BlockTags;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.Identifier;
import net.minecraft.core.registries.Registries;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.BlockPos;

import java.io.IOException;
import java.io.FileReader;
import java.io.File;
import java.io.BufferedReader;

public class GetxpminerbreakblocklogicProcedure {
	public static boolean execute(LevelAccessor world, double x, double y, double z, Entity entity) {
		if (entity == null)
			return false;
		boolean output = false;
		BlockState block1 = Blocks.AIR.defaultBlockState();
		com.google.gson.JsonObject main = new com.google.gson.JsonObject();
		File jobs = new File("");
		double nloop = 0;
		jobs = ReadcacheProcedure.execute(entity);
		if (jobs.exists() && (entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).is(ItemTags.create(Identifier.parse("palamod:hammer_smt")))
				&& (entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY)
						.getEnchantmentLevel(world.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(ResourceKey.create(Registries.ENCHANTMENT, Identifier.parse("palamod:smelt")))) != 0) {
			for (int _i1 = 0; _i1 < 9; _i1++) {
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
						if (BuiltInRegistries.BLOCK.getValue(Identifier.parse(((new Object() {
							public String get(com.google.gson.JsonObject _json, String _name) {
								try {
									return _json.get(_name).getAsString();
								} catch (Exception e) {
									return "";
								}
							}
						}.get(main, (8 == nloop ? "block" : "block_hammer_cache_" + nloop)))).toLowerCase(java.util.Locale.ENGLISH))).defaultBlockState().is(BlockTags.create(Identifier.parse("palamod:miner_dx_xp")))) {
							output = true;
							break;
						}
						nloop = nloop + 1;
					}
				}
			}
		} else {
			if ((world.getBlockState(BlockPos.containing(x, y, z))).is(BlockTags.create(Identifier.parse("palamod:miner_dx_xp")))) {
				output = true;
			} else {
				output = false;
			}
		}
		return output;
	}
}