package palamod.procedures;

import palamod.init.PalamodModGameRules;
import palamod.init.PalamodModBlocks;

import palamod.PalamodMod;

import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.item.crafting.SingleRecipeInput;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.tags.ItemTags;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.Identifier;
import net.minecraft.core.registries.Registries;
import net.minecraft.core.registries.BuiltInRegistries;

import java.io.IOException;
import java.io.FileReader;
import java.io.File;
import java.io.BufferedReader;

public class GetxpminerbreakblockProcedure {
	public static double execute(LevelAccessor world, BlockState palahelpBlock, Entity entity, boolean palahelpOverride, double level_miner) {
		if (entity == null)
			return 0;
		double output = 0;
		double blockstate_value = 0;
		double nloop = 0;
		double lvl = 0;
		File cache = new File("");
		File jobs = new File("");
		BlockState block = Blocks.AIR.defaultBlockState();
		com.google.gson.JsonObject jobs_main = new com.google.gson.JsonObject();
		com.google.gson.JsonObject cache_main = new com.google.gson.JsonObject();
		cache = ReadcacheProcedure.execute(entity);
		lvl = level_miner;
		if (cache.exists()) {
			{
				com.google.gson.JsonObject _fm_cache_main_read = new Object() {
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
				}.read(cache);
				if (_fm_cache_main_read != null) {
					cache_main = _fm_cache_main_read;
					if ((entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).is(ItemTags.create(Identifier.parse("palamod:hammer_smt"))) && !palahelpOverride) {
						for (int _i1 = 0; _i1 < 9; _i1++) {
							block = BuiltInRegistries.BLOCK.getValue(Identifier.parse(((new Object() {
								public String get(com.google.gson.JsonObject _json, String _name) {
									try {
										return _json.get(_name).getAsString();
									} catch (Exception e) {
										return "";
									}
								}
							}.get(cache_main, (8 == nloop ? "block" : "block_hammer_cache_" + nloop)))).toLowerCase(java.util.Locale.ENGLISH))).defaultBlockState();
							if (block.getBlock() == Blocks.DEEPSLATE || block.getBlock() == Blocks.STONE) {
								output = output + 0.5;
							} else if (block.getBlock() == Blocks.DIORITE) {
								output = output + 3;
							} else if (block.getBlock() == Blocks.GRANITE) {
								output = output + 3;
							} else if (block.getBlock() == Blocks.ANDESITE) {
								output = output + 3;
							} else if (block.getBlock() == Blocks.COAL_ORE || block.getBlock() == Blocks.COAL_ORE || block.getBlock() == PalamodModBlocks.SOFTENED_COAL_ORE.get()) {
								output = output + 4;
							} else if (block.getBlock() == Blocks.NETHER_QUARTZ_ORE) {
								output = output + 6;
							} else if (block.getBlock() == Blocks.OBSIDIAN) {
								output = output + 6;
							} else if (block.getBlock() == Blocks.REDSTONE_ORE || block.getBlock() == PalamodModBlocks.SOFTENED_REDSTONE_ORE.get() || block.getBlock() == Blocks.DEEPSLATE_REDSTONE_ORE) {
								output = output + 15;
							} else if (block.getBlock() == Blocks.EMERALD_ORE || block.getBlock() == Blocks.DEEPSLATE_EMERALD_ORE) {
								output = output + 50;
							} else if (block.getBlock() == Blocks.DIAMOND_ORE || block.getBlock() == PalamodModBlocks.SOFTENED_DIAMOND_ORE.get() || block.getBlock() == Blocks.DEEPSLATE_DIAMOND_ORE) {
								if (10 <= lvl) {
									output = output + 25;
								}
							} else if ((entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY)
									.getEnchantmentLevel(world.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(ResourceKey.create(Registries.ENCHANTMENT, Identifier.parse("palamod:smelt")))) != 0) {
								output = output + GetXpcraftjobsProcedure.execute(getItemStackSmeltingResult(world, (new ItemStack(block.getBlock()))), 0, 0, 0, level_miner, "smelt");
							}
							if ((entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).is(ItemTags.create(Identifier.parse("palamod:hammer_smt")))) {
								nloop = nloop + 1;
							} else {
								break;
							}
							if (world instanceof ServerLevel _serverLevelGR29 && _serverLevelGR29.getGameRules().get(PalamodModGameRules.PALAMODDEBUGLOG.get())) {
								PalamodMod.LOGGER
										.debug(((("[GetXpminerbreakblock] Loop %1 - block : %2 - actual count  : %3".replace("%3", "" + output)).replace("%2", BuiltInRegistries.BLOCK.getKey(block.getBlock()).toString())).replace("%1", "" + nloop)));
							}
						}
					} else {
						block = (palahelpOverride ? palahelpBlock : BuiltInRegistries.BLOCK.getValue(Identifier.parse(((new Object() {
							public String get(com.google.gson.JsonObject _json, String _name) {
								try {
									return _json.get(_name).getAsString();
								} catch (Exception e) {
									return "";
								}
							}
						}.get(cache_main, "block"))).toLowerCase(java.util.Locale.ENGLISH))).defaultBlockState());
						if (!((entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY)
								.getEnchantmentLevel(world.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(ResourceKey.create(Registries.ENCHANTMENT, Identifier.parse("palamod:smelt")))) != 0)) {
							if (block.getBlock() == Blocks.DEEPSLATE || block.getBlock() == Blocks.STONE) {
								output = output + 0.5;
							} else if (block.getBlock() == Blocks.DIORITE) {
								output = output + 3;
							} else if (block.getBlock() == Blocks.GRANITE) {
								output = output + 3;
							} else if (block.getBlock() == Blocks.ANDESITE) {
								output = output + 3;
							} else if (block.getBlock() == Blocks.COAL_ORE || block.getBlock() == PalamodModBlocks.SOFTENED_COAL_ORE.get() || block.getBlock() == Blocks.DEEPSLATE_COAL_ORE) {
								output = output + 4;
							} else if (block.getBlock() == Blocks.NETHER_QUARTZ_ORE) {
								output = output + 6;
							} else if (block.getBlock() == Blocks.OBSIDIAN) {
								output = output + 6;
							} else if (block.getBlock() == Blocks.REDSTONE_ORE || block.getBlock() == PalamodModBlocks.SOFTENED_REDSTONE_ORE.get() || block.getBlock() == Blocks.DEEPSLATE_REDSTONE_ORE) {
								output = output + 15;
							} else if (block.getBlock() == Blocks.EMERALD_ORE || block.getBlock() == Blocks.DEEPSLATE_EMERALD_ORE) {
								output = output + 50;
							} else if (block.getBlock() == Blocks.DIAMOND_ORE || block.getBlock() == PalamodModBlocks.SOFTENED_DIAMOND_ORE.get() || block.getBlock() == Blocks.DEEPSLATE_DIAMOND_ORE) {
								if (10 < lvl) {
									output = output + 25;
								}
							}
						} else {
							output = GetXpcraftjobsProcedure.execute(getItemStackSmeltingResult(world, (new ItemStack(block.getBlock()))), 0, 0, 0, level_miner, "smelt");
						}
					}
				}
			}
		}
		return output;
	}

	private static ItemStack getItemStackSmeltingResult(LevelAccessor level, ItemStack input) {
		SingleRecipeInput recipeInput = new SingleRecipeInput(input);
		if (level instanceof ServerLevel serverLevel) {
			return serverLevel.recipeAccess().getRecipeFor(RecipeType.SMELTING, recipeInput, serverLevel).map(recipe -> recipe.value().assemble(recipeInput).copy()).orElse(ItemStack.EMPTY);
		}
		return ItemStack.EMPTY;
	}
}