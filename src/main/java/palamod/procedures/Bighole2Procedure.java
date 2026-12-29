package palamod.procedures;

import palamod.PalamodMod;

import net.neoforged.fml.loading.FMLPaths;

import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.Entity;
import net.minecraft.tags.BlockTags;
import net.minecraft.resources.Identifier;
import net.minecraft.core.Direction;
import net.minecraft.core.BlockPos;

import java.io.IOException;
import java.io.FileWriter;
import java.io.FileReader;
import java.io.File;
import java.io.BufferedReader;

public class Bighole2Procedure {
	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
		if (entity == null)
			return;
		double lvl = 0;
		File jobs = new File("");
		com.google.gson.JsonObject main = new com.google.gson.JsonObject();
		jobs = new File((FMLPaths.GAMEDIR.get().toString() + "/serverconfig/palamod/jobs/"), File.separator + (entity.getStringUUID() + ".json"));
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
					if (entity.getXRot() > 40 || entity.getXRot() < -40) {
						if ((world.getBlockState(BlockPos.containing(x + 1, y, z))).is(BlockTags.create(Identifier.parse("minecraft:mineable/pickaxe"))) && !((world.getBlockState(BlockPos.containing(x + 1, y, z))).getBlock() == Blocks.BEDROCK)) {
							{
								BlockPos _pos = BlockPos.containing(x + 1, y, z);
								Block.dropResources(world.getBlockState(_pos), world, BlockPos.containing(x, y, z), null);
								world.destroyBlock(_pos, false);
							}
						}
						if ((world.getBlockState(BlockPos.containing(x - 1, y, z))).is(BlockTags.create(Identifier.parse("minecraft:mineable/pickaxe"))) && !((world.getBlockState(BlockPos.containing(x - 1, y, z))).getBlock() == Blocks.BEDROCK)) {
							{
								BlockPos _pos = BlockPos.containing(x - 1, y, z);
								Block.dropResources(world.getBlockState(_pos), world, BlockPos.containing(x, y, z), null);
								world.destroyBlock(_pos, false);
							}
						}
						if ((world.getBlockState(BlockPos.containing(x + 1, y, z + 1))).is(BlockTags.create(Identifier.parse("minecraft:mineable/pickaxe")))
								&& !((world.getBlockState(BlockPos.containing(x + 1, y, z + 1))).getBlock() == Blocks.BEDROCK)) {
							{
								BlockPos _pos = BlockPos.containing(x + 1, y, z + 1);
								Block.dropResources(world.getBlockState(_pos), world, BlockPos.containing(x, y, z), null);
								world.destroyBlock(_pos, false);
							}
						}
						if ((world.getBlockState(BlockPos.containing(x + 1, y, z - 1))).is(BlockTags.create(Identifier.parse("minecraft:mineable/pickaxe")))
								&& !((world.getBlockState(BlockPos.containing(x + 1, y, z - 1))).getBlock() == Blocks.BEDROCK)) {
							{
								BlockPos _pos = BlockPos.containing(x + 1, y, z - 1);
								Block.dropResources(world.getBlockState(_pos), world, BlockPos.containing(x, y, z), null);
								world.destroyBlock(_pos, false);
							}
						}
						if ((world.getBlockState(BlockPos.containing(x - 1, y, z - 1))).is(BlockTags.create(Identifier.parse("minecraft:mineable/pickaxe")))
								&& !((world.getBlockState(BlockPos.containing(x - 1, y, z - 1))).getBlock() == Blocks.BEDROCK)) {
							{
								BlockPos _pos = BlockPos.containing(x - 1, y, z - 1);
								Block.dropResources(world.getBlockState(_pos), world, BlockPos.containing(x, y, z), null);
								world.destroyBlock(_pos, false);
							}
						}
						if ((world.getBlockState(BlockPos.containing(x - 1, y, z + 1))).is(BlockTags.create(Identifier.parse("minecraft:mineable/pickaxe")))
								&& !((world.getBlockState(BlockPos.containing(x - 1, y, z + 1))).getBlock() == Blocks.BEDROCK)) {
							{
								BlockPos _pos = BlockPos.containing(x - 1, y, z + 1);
								Block.dropResources(world.getBlockState(_pos), world, BlockPos.containing(x, y, z), null);
								world.destroyBlock(_pos, false);
							}
						}
						if ((world.getBlockState(BlockPos.containing(x, y, z + 1))).is(BlockTags.create(Identifier.parse("minecraft:mineable/pickaxe"))) && !((world.getBlockState(BlockPos.containing(x, y, z + 1))).getBlock() == Blocks.BEDROCK)) {
							{
								BlockPos _pos = BlockPos.containing(x, y, z + 1);
								Block.dropResources(world.getBlockState(_pos), world, BlockPos.containing(x, y, z), null);
								world.destroyBlock(_pos, false);
							}
						}
						if ((world.getBlockState(BlockPos.containing(x, y, z - 1))).is(BlockTags.create(Identifier.parse("minecraft:mineable/pickaxe"))) && !((world.getBlockState(BlockPos.containing(x, y, z - 1))).getBlock() == Blocks.BEDROCK)) {
							{
								BlockPos _pos = BlockPos.containing(x, y, z - 1);
								Block.dropResources(world.getBlockState(_pos), world, BlockPos.containing(x, y, z), null);
								world.destroyBlock(_pos, false);
							}
						}
						if ((world.getBlockState(BlockPos.containing(x, y, z - 2))).is(BlockTags.create(Identifier.parse("minecraft:mineable/pickaxe"))) && !((world.getBlockState(BlockPos.containing(x, y, z - 2))).getBlock() == Blocks.BEDROCK)) {
							{
								BlockPos _pos = BlockPos.containing(x, y, z - 2);
								Block.dropResources(world.getBlockState(_pos), world, BlockPos.containing(x, y, z), null);
								world.destroyBlock(_pos, false);
							}
						}
						if ((world.getBlockState(BlockPos.containing(x, y, z + 2))).is(BlockTags.create(Identifier.parse("minecraft:mineable/pickaxe"))) && !((world.getBlockState(BlockPos.containing(x, y, z + 2))).getBlock() == Blocks.BEDROCK)) {
							{
								BlockPos _pos = BlockPos.containing(x, y, z + 2);
								Block.dropResources(world.getBlockState(_pos), world, BlockPos.containing(x, y, z), null);
								world.destroyBlock(_pos, false);
							}
						}
						if ((world.getBlockState(BlockPos.containing(x + 2, y, z - 1))).is(BlockTags.create(Identifier.parse("minecraft:mineable/pickaxe")))
								&& !((world.getBlockState(BlockPos.containing(x + 2, y, z - 1))).getBlock() == Blocks.BEDROCK)) {
							{
								BlockPos _pos = BlockPos.containing(x + 2, y, z - 1);
								Block.dropResources(world.getBlockState(_pos), world, BlockPos.containing(x, y, z), null);
								world.destroyBlock(_pos, false);
							}
						}
						if ((world.getBlockState(BlockPos.containing(x + 2, y, z + 1))).is(BlockTags.create(Identifier.parse("minecraft:mineable/pickaxe")))
								&& !((world.getBlockState(BlockPos.containing(x + 2, y, z + 1))).getBlock() == Blocks.BEDROCK)) {
							{
								BlockPos _pos = BlockPos.containing(x + 2, y, z + 1);
								Block.dropResources(world.getBlockState(_pos), world, BlockPos.containing(x, y, z), null);
								world.destroyBlock(_pos, false);
							}
						}
						if ((world.getBlockState(BlockPos.containing(x + 3, y, z + 1))).is(BlockTags.create(Identifier.parse("minecraft:mineable/pickaxe")))
								&& !((world.getBlockState(BlockPos.containing(x + 3, y, z + 1))).getBlock() == Blocks.BEDROCK)) {
							{
								BlockPos _pos = BlockPos.containing(x + 3, y, z + 1);
								Block.dropResources(world.getBlockState(_pos), world, BlockPos.containing(x, y, z), null);
								world.destroyBlock(_pos, false);
							}
						}
						if ((world.getBlockState(BlockPos.containing(x + 3, y, z - 1))).is(BlockTags.create(Identifier.parse("minecraft:mineable/pickaxe")))
								&& !((world.getBlockState(BlockPos.containing(x + 3, y, z - 1))).getBlock() == Blocks.BEDROCK)) {
							{
								BlockPos _pos = BlockPos.containing(x + 3, y, z - 1);
								Block.dropResources(world.getBlockState(_pos), world, BlockPos.containing(x, y, z), null);
								world.destroyBlock(_pos, false);
							}
						}
						if ((world.getBlockState(BlockPos.containing(x + 3, y, z - 2))).is(BlockTags.create(Identifier.parse("minecraft:mineable/pickaxe")))
								&& !((world.getBlockState(BlockPos.containing(x + 3, y, z - 2))).getBlock() == Blocks.BEDROCK)) {
							{
								BlockPos _pos = BlockPos.containing(x + 3, y, z - 2);
								Block.dropResources(world.getBlockState(_pos), world, BlockPos.containing(x, y, z), null);
								world.destroyBlock(_pos, false);
							}
						}
						if ((world.getBlockState(BlockPos.containing(x + 3, y, z + 2))).is(BlockTags.create(Identifier.parse("minecraft:mineable/pickaxe")))
								&& !((world.getBlockState(BlockPos.containing(x + 3, y, z + 2))).getBlock() == Blocks.BEDROCK)) {
							{
								BlockPos _pos = BlockPos.containing(x + 3, y, z + 2);
								Block.dropResources(world.getBlockState(_pos), world, BlockPos.containing(x, y, z), null);
								world.destroyBlock(_pos, false);
							}
						}
						if ((world.getBlockState(BlockPos.containing(x + 2, y, z + 2))).is(BlockTags.create(Identifier.parse("minecraft:mineable/pickaxe")))
								&& !((world.getBlockState(BlockPos.containing(x + 2, y, z + 2))).getBlock() == Blocks.BEDROCK)) {
							{
								BlockPos _pos = BlockPos.containing(x + 2, y, z + 2);
								Block.dropResources(world.getBlockState(_pos), world, BlockPos.containing(x, y, z), null);
								world.destroyBlock(_pos, false);
							}
						}
						if ((world.getBlockState(BlockPos.containing(x + 2, y, z - 2))).is(BlockTags.create(Identifier.parse("minecraft:mineable/pickaxe")))
								&& !((world.getBlockState(BlockPos.containing(x + 2, y, z - 2))).getBlock() == Blocks.BEDROCK)) {
							{
								BlockPos _pos = BlockPos.containing(x + 2, y, z - 2);
								Block.dropResources(world.getBlockState(_pos), world, BlockPos.containing(x, y, z), null);
								world.destroyBlock(_pos, false);
							}
						}
						if ((world.getBlockState(BlockPos.containing(x + 1, y, z - 2))).is(BlockTags.create(Identifier.parse("minecraft:mineable/pickaxe")))
								&& !((world.getBlockState(BlockPos.containing(x + 1, y, z - 2))).getBlock() == Blocks.BEDROCK)) {
							{
								BlockPos _pos = BlockPos.containing(x + 1, y, z - 2);
								Block.dropResources(world.getBlockState(_pos), world, BlockPos.containing(x, y, z), null);
								world.destroyBlock(_pos, false);
							}
						}
						if ((world.getBlockState(BlockPos.containing(x + 1, y, z + 2))).is(BlockTags.create(Identifier.parse("minecraft:mineable/pickaxe")))
								&& !((world.getBlockState(BlockPos.containing(x + 1, y, z + 2))).getBlock() == Blocks.BEDROCK)) {
							{
								BlockPos _pos = BlockPos.containing(x + 1, y, z + 2);
								Block.dropResources(world.getBlockState(_pos), world, BlockPos.containing(x, y, z), null);
								world.destroyBlock(_pos, false);
							}
						}
						if ((world.getBlockState(BlockPos.containing(x - 1, y, z - 2))).is(BlockTags.create(Identifier.parse("minecraft:mineable/pickaxe")))
								&& !((world.getBlockState(BlockPos.containing(x - 1, y, z - 2))).getBlock() == Blocks.BEDROCK)) {
							{
								BlockPos _pos = BlockPos.containing(x - 1, y, z - 2);
								Block.dropResources(world.getBlockState(_pos), world, BlockPos.containing(x, y, z), null);
								world.destroyBlock(_pos, false);
							}
						}
						if ((world.getBlockState(BlockPos.containing(x - 1, y, z + 2))).is(BlockTags.create(Identifier.parse("minecraft:mineable/pickaxe")))
								&& !((world.getBlockState(BlockPos.containing(x - 1, y, z + 2))).getBlock() == Blocks.BEDROCK)) {
							{
								BlockPos _pos = BlockPos.containing(x - 1, y, z + 2);
								Block.dropResources(world.getBlockState(_pos), world, BlockPos.containing(x, y, z), null);
								world.destroyBlock(_pos, false);
							}
						}
						if ((world.getBlockState(BlockPos.containing(x, y, z + 2))).is(BlockTags.create(Identifier.parse("minecraft:mineable/pickaxe"))) && !((world.getBlockState(BlockPos.containing(x, y, z + 2))).getBlock() == Blocks.BEDROCK)) {
							{
								BlockPos _pos = BlockPos.containing(x, y, z + 2);
								Block.dropResources(world.getBlockState(_pos), world, BlockPos.containing(x, y, z), null);
								world.destroyBlock(_pos, false);
							}
						}
						if ((world.getBlockState(BlockPos.containing(x, y, z - 2))).is(BlockTags.create(Identifier.parse("minecraft:mineable/pickaxe"))) && !((world.getBlockState(BlockPos.containing(x, y, z - 2))).getBlock() == Blocks.BEDROCK)) {
							{
								BlockPos _pos = BlockPos.containing(x, y, z - 2);
								Block.dropResources(world.getBlockState(_pos), world, BlockPos.containing(x, y, z), null);
								world.destroyBlock(_pos, false);
							}
						}
						if ((world.getBlockState(BlockPos.containing(x + 2, y, z))).is(BlockTags.create(Identifier.parse("minecraft:mineable/pickaxe"))) && !((world.getBlockState(BlockPos.containing(x + 2, y, z))).getBlock() == Blocks.BEDROCK)) {
							{
								BlockPos _pos = BlockPos.containing(x + 2, y, z);
								Block.dropResources(world.getBlockState(_pos), world, BlockPos.containing(x, y, z), null);
								world.destroyBlock(_pos, false);
							}
						}
						if ((world.getBlockState(BlockPos.containing(x + 3, y, z))).is(BlockTags.create(Identifier.parse("minecraft:mineable/pickaxe"))) && !((world.getBlockState(BlockPos.containing(x + 3, y, z))).getBlock() == Blocks.BEDROCK)) {
							{
								BlockPos _pos = BlockPos.containing(x + 3, y, z);
								Block.dropResources(world.getBlockState(_pos), world, BlockPos.containing(x, y, z), null);
								world.destroyBlock(_pos, false);
							}
						}
					} else if ((entity.getDirection()) == Direction.NORTH || (entity.getDirection()) == Direction.SOUTH) {
						if ((world.getBlockState(BlockPos.containing(x + 1, y, z))).is(BlockTags.create(Identifier.parse("minecraft:mineable/pickaxe"))) && !((world.getBlockState(BlockPos.containing(x + 1, y, z))).getBlock() == Blocks.BEDROCK)) {
							{
								BlockPos _pos = BlockPos.containing(x + 1, y, z);
								Block.dropResources(world.getBlockState(_pos), world, BlockPos.containing(x, y, z), null);
								world.destroyBlock(_pos, false);
							}
						}
						if ((world.getBlockState(BlockPos.containing(x - 1, y, z))).is(BlockTags.create(Identifier.parse("minecraft:mineable/pickaxe"))) && !((world.getBlockState(BlockPos.containing(x - 1, y, z))).getBlock() == Blocks.BEDROCK)) {
							{
								BlockPos _pos = BlockPos.containing(x - 1, y, z);
								Block.dropResources(world.getBlockState(_pos), world, BlockPos.containing(x, y, z), null);
								world.destroyBlock(_pos, false);
							}
						}
						if ((world.getBlockState(BlockPos.containing(x + 1, y + 1, z))).is(BlockTags.create(Identifier.parse("minecraft:mineable/pickaxe")))
								&& !((world.getBlockState(BlockPos.containing(x + 1, y + 1, z))).getBlock() == Blocks.BEDROCK)) {
							{
								BlockPos _pos = BlockPos.containing(x + 1, y + 1, z);
								Block.dropResources(world.getBlockState(_pos), world, BlockPos.containing(x, y, z), null);
								world.destroyBlock(_pos, false);
							}
						}
						if ((world.getBlockState(BlockPos.containing(x + 1, y - 1, z))).is(BlockTags.create(Identifier.parse("minecraft:mineable/pickaxe")))
								&& !((world.getBlockState(BlockPos.containing(x + 1, y - 1, z))).getBlock() == Blocks.BEDROCK)) {
							{
								BlockPos _pos = BlockPos.containing(x + 1, y - 1, z);
								Block.dropResources(world.getBlockState(_pos), world, BlockPos.containing(x, y, z), null);
								world.destroyBlock(_pos, false);
							}
						}
						if ((world.getBlockState(BlockPos.containing(x - 1, y - 1, z))).is(BlockTags.create(Identifier.parse("minecraft:mineable/pickaxe")))
								&& !((world.getBlockState(BlockPos.containing(x - 1, y - 1, z))).getBlock() == Blocks.BEDROCK)) {
							{
								BlockPos _pos = BlockPos.containing(x - 1, y - 1, z);
								Block.dropResources(world.getBlockState(_pos), world, BlockPos.containing(x, y, z), null);
								world.destroyBlock(_pos, false);
							}
						}
						if ((world.getBlockState(BlockPos.containing(x - 1, y + 1, z))).is(BlockTags.create(Identifier.parse("minecraft:mineable/pickaxe")))
								&& !((world.getBlockState(BlockPos.containing(x - 1, y + 1, z))).getBlock() == Blocks.BEDROCK)) {
							{
								BlockPos _pos = BlockPos.containing(x - 1, y + 1, z);
								Block.dropResources(world.getBlockState(_pos), world, BlockPos.containing(x, y, z), null);
								world.destroyBlock(_pos, false);
							}
						}
						if ((world.getBlockState(BlockPos.containing(x, y + 1, z))).is(BlockTags.create(Identifier.parse("minecraft:mineable/pickaxe"))) && !((world.getBlockState(BlockPos.containing(x, y + 1, z))).getBlock() == Blocks.BEDROCK)) {
							{
								BlockPos _pos = BlockPos.containing(x, y + 1, z);
								Block.dropResources(world.getBlockState(_pos), world, BlockPos.containing(x, y, z), null);
								world.destroyBlock(_pos, false);
							}
						}
						if ((world.getBlockState(BlockPos.containing(x, y - 1, z))).is(BlockTags.create(Identifier.parse("minecraft:mineable/pickaxe"))) && !((world.getBlockState(BlockPos.containing(x, y - 1, z))).getBlock() == Blocks.BEDROCK)) {
							{
								BlockPos _pos = BlockPos.containing(x, y - 1, z);
								Block.dropResources(world.getBlockState(_pos), world, BlockPos.containing(x, y, z), null);
								world.destroyBlock(_pos, false);
							}
						}
						if ((world.getBlockState(BlockPos.containing(x, y + 2, z))).is(BlockTags.create(Identifier.parse("minecraft:mineable/pickaxe"))) && !((world.getBlockState(BlockPos.containing(x, y + 2, z))).getBlock() == Blocks.BEDROCK)) {
							{
								BlockPos _pos = BlockPos.containing(x, y + 2, z);
								Block.dropResources(world.getBlockState(_pos), world, BlockPos.containing(x, y, z), null);
								world.destroyBlock(_pos, false);
							}
						}
						if ((world.getBlockState(BlockPos.containing(x, y + 3, z))).is(BlockTags.create(Identifier.parse("minecraft:mineable/pickaxe"))) && !((world.getBlockState(BlockPos.containing(x, y + 3, z))).getBlock() == Blocks.BEDROCK)) {
							{
								BlockPos _pos = BlockPos.containing(x, y + 3, z);
								Block.dropResources(world.getBlockState(_pos), world, BlockPos.containing(x, y, z), null);
								world.destroyBlock(_pos, false);
							}
						}
						if ((world.getBlockState(BlockPos.containing(x + 2, y + 3, z))).is(BlockTags.create(Identifier.parse("minecraft:mineable/pickaxe")))
								&& !((world.getBlockState(BlockPos.containing(x + 2, y + 3, z))).getBlock() == Blocks.BEDROCK)) {
							{
								BlockPos _pos = BlockPos.containing(x + 2, y + 3, z);
								Block.dropResources(world.getBlockState(_pos), world, BlockPos.containing(x, y, z), null);
								world.destroyBlock(_pos, false);
							}
						}
						if ((world.getBlockState(BlockPos.containing(x + 1, y + 3, z))).is(BlockTags.create(Identifier.parse("minecraft:mineable/pickaxe")))
								&& !((world.getBlockState(BlockPos.containing(x + 1, y + 3, z))).getBlock() == Blocks.BEDROCK)) {
							{
								BlockPos _pos = BlockPos.containing(x + 1, y + 3, z);
								Block.dropResources(world.getBlockState(_pos), world, BlockPos.containing(x, y, z), null);
								world.destroyBlock(_pos, false);
							}
						}
						if ((world.getBlockState(BlockPos.containing(x - 1, y + 3, z))).is(BlockTags.create(Identifier.parse("minecraft:mineable/pickaxe")))
								&& !((world.getBlockState(BlockPos.containing(x - 1, y + 3, z))).getBlock() == Blocks.BEDROCK)) {
							{
								BlockPos _pos = BlockPos.containing(x - 1, y + 3, z);
								Block.dropResources(world.getBlockState(_pos), world, BlockPos.containing(x, y, z), null);
								world.destroyBlock(_pos, false);
							}
						}
						if ((world.getBlockState(BlockPos.containing(x - 2, y + 3, z))).is(BlockTags.create(Identifier.parse("minecraft:mineable/pickaxe")))
								&& !((world.getBlockState(BlockPos.containing(x - 2, y + 3, z))).getBlock() == Blocks.BEDROCK)) {
							{
								BlockPos _pos = BlockPos.containing(x - 2, y + 3, z);
								Block.dropResources(world.getBlockState(_pos), world, BlockPos.containing(x, y, z), null);
								world.destroyBlock(_pos, false);
							}
						}
						if ((world.getBlockState(BlockPos.containing(x - 2, y + 2, z))).is(BlockTags.create(Identifier.parse("minecraft:mineable/pickaxe")))
								&& !((world.getBlockState(BlockPos.containing(x - 2, y + 2, z))).getBlock() == Blocks.BEDROCK)) {
							{
								BlockPos _pos = BlockPos.containing(x - 2, y + 2, z);
								Block.dropResources(world.getBlockState(_pos), world, BlockPos.containing(x, y, z), null);
								world.destroyBlock(_pos, false);
							}
						}
						if ((world.getBlockState(BlockPos.containing(x + 2, y + 2, z))).is(BlockTags.create(Identifier.parse("minecraft:mineable/pickaxe")))
								&& !((world.getBlockState(BlockPos.containing(x + 2, y + 2, z))).getBlock() == Blocks.BEDROCK)) {
							{
								BlockPos _pos = BlockPos.containing(x + 2, y + 2, z);
								Block.dropResources(world.getBlockState(_pos), world, BlockPos.containing(x, y, z), null);
								world.destroyBlock(_pos, false);
							}
						}
						if ((world.getBlockState(BlockPos.containing(x + 1, y + 2, z))).is(BlockTags.create(Identifier.parse("minecraft:mineable/pickaxe")))
								&& !((world.getBlockState(BlockPos.containing(x + 1, y + 2, z))).getBlock() == Blocks.BEDROCK)) {
							{
								BlockPos _pos = BlockPos.containing(x + 1, y + 2, z);
								Block.dropResources(world.getBlockState(_pos), world, BlockPos.containing(x, y, z), null);
								world.destroyBlock(_pos, false);
							}
						}
						if ((world.getBlockState(BlockPos.containing(x - 1, y + 2, z))).is(BlockTags.create(Identifier.parse("minecraft:mineable/pickaxe")))
								&& !((world.getBlockState(BlockPos.containing(x - 1, y + 2, z))).getBlock() == Blocks.BEDROCK)) {
							{
								BlockPos _pos = BlockPos.containing(x - 1, y + 2, z);
								Block.dropResources(world.getBlockState(_pos), world, BlockPos.containing(x, y, z), null);
								world.destroyBlock(_pos, false);
							}
						}
						if ((world.getBlockState(BlockPos.containing(x - 2, y + 1, z))).is(BlockTags.create(Identifier.parse("minecraft:mineable/pickaxe")))
								&& !((world.getBlockState(BlockPos.containing(x - 2, y + 1, z))).getBlock() == Blocks.BEDROCK)) {
							{
								BlockPos _pos = BlockPos.containing(x - 2, y + 1, z);
								Block.dropResources(world.getBlockState(_pos), world, BlockPos.containing(x, y, z), null);
								world.destroyBlock(_pos, false);
							}
						}
						if ((world.getBlockState(BlockPos.containing(x - 2, y + 1, z))).is(BlockTags.create(Identifier.parse("minecraft:mineable/pickaxe")))
								&& !((world.getBlockState(BlockPos.containing(x - 2, y + 1, z))).getBlock() == Blocks.BEDROCK)) {
							{
								BlockPos _pos = BlockPos.containing(x - 2, y + 1, z);
								Block.dropResources(world.getBlockState(_pos), world, BlockPos.containing(x, y, z), null);
								world.destroyBlock(_pos, false);
							}
						}
						if ((world.getBlockState(BlockPos.containing(x + 2, y + 1, z))).is(BlockTags.create(Identifier.parse("minecraft:mineable/pickaxe")))
								&& !((world.getBlockState(BlockPos.containing(x + 2, y + 1, z))).getBlock() == Blocks.BEDROCK)) {
							{
								BlockPos _pos = BlockPos.containing(x + 2, y + 1, z);
								Block.dropResources(world.getBlockState(_pos), world, BlockPos.containing(x, y, z), null);
								world.destroyBlock(_pos, false);
							}
						}
						if ((world.getBlockState(BlockPos.containing(x + 2, y - 1, z))).is(BlockTags.create(Identifier.parse("minecraft:mineable/pickaxe")))
								&& !((world.getBlockState(BlockPos.containing(x + 2, y - 1, z))).getBlock() == Blocks.BEDROCK)) {
							{
								BlockPos _pos = BlockPos.containing(x + 2, y - 1, z);
								Block.dropResources(world.getBlockState(_pos), world, BlockPos.containing(x, y, z), null);
								world.destroyBlock(_pos, false);
							}
						}
						if ((world.getBlockState(BlockPos.containing(x - 2, y - 1, z))).is(BlockTags.create(Identifier.parse("minecraft:mineable/pickaxe")))
								&& !((world.getBlockState(BlockPos.containing(x - 2, y - 1, z))).getBlock() == Blocks.BEDROCK)) {
							{
								BlockPos _pos = BlockPos.containing(x - 2, y - 1, z);
								Block.dropResources(world.getBlockState(_pos), world, BlockPos.containing(x, y, z), null);
								world.destroyBlock(_pos, false);
							}
						}
						if ((world.getBlockState(BlockPos.containing(x - 2, y, z))).is(BlockTags.create(Identifier.parse("minecraft:mineable/pickaxe"))) && !((world.getBlockState(BlockPos.containing(x - 2, y, z))).getBlock() == Blocks.BEDROCK)) {
							{
								BlockPos _pos = BlockPos.containing(x - 2, y, z);
								Block.dropResources(world.getBlockState(_pos), world, BlockPos.containing(x, y, z), null);
								world.destroyBlock(_pos, false);
							}
						}
						if ((world.getBlockState(BlockPos.containing(x + 2, y, z))).is(BlockTags.create(Identifier.parse("minecraft:mineable/pickaxe"))) && !((world.getBlockState(BlockPos.containing(x + 2, y, z))).getBlock() == Blocks.BEDROCK)) {
							{
								BlockPos _pos = BlockPos.containing(x + 2, y, z);
								Block.dropResources(world.getBlockState(_pos), world, BlockPos.containing(x, y, z), null);
								world.destroyBlock(_pos, false);
							}
						}
					} else if ((entity.getDirection()) == Direction.WEST || (entity.getDirection()) == Direction.EAST) {
						if ((world.getBlockState(BlockPos.containing(x, y, z + 1))).is(BlockTags.create(Identifier.parse("minecraft:mineable/pickaxe"))) && !((world.getBlockState(BlockPos.containing(x, y, z + 1))).getBlock() == Blocks.BEDROCK)) {
							{
								BlockPos _pos = BlockPos.containing(x, y, z + 1);
								Block.dropResources(world.getBlockState(_pos), world, BlockPos.containing(x, y, z), null);
								world.destroyBlock(_pos, false);
							}
						}
						if ((world.getBlockState(BlockPos.containing(x, y, z - 1))).is(BlockTags.create(Identifier.parse("minecraft:mineable/pickaxe"))) && !((world.getBlockState(BlockPos.containing(x, y, z - 1))).getBlock() == Blocks.BEDROCK)) {
							{
								BlockPos _pos = BlockPos.containing(x, y, z - 1);
								Block.dropResources(world.getBlockState(_pos), world, BlockPos.containing(x, y, z), null);
								world.destroyBlock(_pos, false);
							}
						}
						if ((world.getBlockState(BlockPos.containing(x, y + 1, z + 1))).is(BlockTags.create(Identifier.parse("minecraft:mineable/pickaxe")))
								&& !((world.getBlockState(BlockPos.containing(x, y + 1, z + 1))).getBlock() == Blocks.BEDROCK)) {
							{
								BlockPos _pos = BlockPos.containing(x, y + 1, z + 1);
								Block.dropResources(world.getBlockState(_pos), world, BlockPos.containing(x, y, z), null);
								world.destroyBlock(_pos, false);
							}
						}
						if ((world.getBlockState(BlockPos.containing(x, y - 1, z + 1))).is(BlockTags.create(Identifier.parse("minecraft:mineable/pickaxe")))
								&& !((world.getBlockState(BlockPos.containing(x, y - 1, z + 1))).getBlock() == Blocks.BEDROCK)) {
							{
								BlockPos _pos = BlockPos.containing(x, y - 1, z + 1);
								Block.dropResources(world.getBlockState(_pos), world, BlockPos.containing(x, y, z), null);
								world.destroyBlock(_pos, false);
							}
						}
						if ((world.getBlockState(BlockPos.containing(x, y - 1, z - 1))).is(BlockTags.create(Identifier.parse("minecraft:mineable/pickaxe")))
								&& !((world.getBlockState(BlockPos.containing(x, y - 1, z - 1))).getBlock() == Blocks.BEDROCK)) {
							{
								BlockPos _pos = BlockPos.containing(x, y - 1, z - 1);
								Block.dropResources(world.getBlockState(_pos), world, BlockPos.containing(x, y, z), null);
								world.destroyBlock(_pos, false);
							}
						}
						if ((world.getBlockState(BlockPos.containing(x, y + 1, z - 1))).is(BlockTags.create(Identifier.parse("minecraft:mineable/pickaxe")))
								&& !((world.getBlockState(BlockPos.containing(x, y + 1, z - 1))).getBlock() == Blocks.BEDROCK)) {
							{
								BlockPos _pos = BlockPos.containing(x, y + 1, z - 1);
								Block.dropResources(world.getBlockState(_pos), world, BlockPos.containing(x, y, z), null);
								world.destroyBlock(_pos, false);
							}
						}
						if ((world.getBlockState(BlockPos.containing(x, y + 1, z))).is(BlockTags.create(Identifier.parse("minecraft:mineable/pickaxe"))) && !((world.getBlockState(BlockPos.containing(x, y + 1, z))).getBlock() == Blocks.BEDROCK)) {
							{
								BlockPos _pos = BlockPos.containing(x, y + 1, z);
								Block.dropResources(world.getBlockState(_pos), world, BlockPos.containing(x, y, z), null);
								world.destroyBlock(_pos, false);
							}
						}
						if ((world.getBlockState(BlockPos.containing(x, y - 1, z))).is(BlockTags.create(Identifier.parse("minecraft:mineable/pickaxe"))) && !((world.getBlockState(BlockPos.containing(x, y - 1, z))).getBlock() == Blocks.BEDROCK)) {
							{
								BlockPos _pos = BlockPos.containing(x, y - 1, z);
								Block.dropResources(world.getBlockState(_pos), world, BlockPos.containing(x, y, z), null);
								world.destroyBlock(_pos, false);
							}
						}
						if ((world.getBlockState(BlockPos.containing(x, y + 2, z))).is(BlockTags.create(Identifier.parse("minecraft:mineable/pickaxe"))) && !((world.getBlockState(BlockPos.containing(x, y + 2, z))).getBlock() == Blocks.BEDROCK)) {
							{
								BlockPos _pos = BlockPos.containing(x, y + 2, z);
								Block.dropResources(world.getBlockState(_pos), world, BlockPos.containing(x, y, z), null);
								world.destroyBlock(_pos, false);
							}
						}
						if ((world.getBlockState(BlockPos.containing(x, y + 3, z))).is(BlockTags.create(Identifier.parse("minecraft:mineable/pickaxe"))) && !((world.getBlockState(BlockPos.containing(x, y + 3, z))).getBlock() == Blocks.BEDROCK)) {
							{
								BlockPos _pos = BlockPos.containing(x, y + 3, z);
								Block.dropResources(world.getBlockState(_pos), world, BlockPos.containing(x, y, z), null);
								world.destroyBlock(_pos, false);
							}
						}
						if ((world.getBlockState(BlockPos.containing(x, y + 2, z - 1))).is(BlockTags.create(Identifier.parse("minecraft:mineable/pickaxe")))
								&& !((world.getBlockState(BlockPos.containing(x, y + 2, z - 1))).getBlock() == Blocks.BEDROCK)) {
							{
								BlockPos _pos = BlockPos.containing(x, y + 2, z - 1);
								Block.dropResources(world.getBlockState(_pos), world, BlockPos.containing(x, y, z), null);
								world.destroyBlock(_pos, false);
							}
						}
						if ((world.getBlockState(BlockPos.containing(x, y + 2, z + 1))).is(BlockTags.create(Identifier.parse("minecraft:mineable/pickaxe")))
								&& !((world.getBlockState(BlockPos.containing(x, y + 2, z + 1))).getBlock() == Blocks.BEDROCK)) {
							{
								BlockPos _pos = BlockPos.containing(x, y + 2, z + 1);
								Block.dropResources(world.getBlockState(_pos), world, BlockPos.containing(x, y, z), null);
								world.destroyBlock(_pos, false);
							}
						}
						if ((world.getBlockState(BlockPos.containing(x, y + 3, z + 1))).is(BlockTags.create(Identifier.parse("minecraft:mineable/pickaxe")))
								&& !((world.getBlockState(BlockPos.containing(x, y + 3, z + 1))).getBlock() == Blocks.BEDROCK)) {
							{
								BlockPos _pos = BlockPos.containing(x, y + 3, z + 1);
								Block.dropResources(world.getBlockState(_pos), world, BlockPos.containing(x, y, z), null);
								world.destroyBlock(_pos, false);
							}
						}
						if ((world.getBlockState(BlockPos.containing(x, y + 3, z - 1))).is(BlockTags.create(Identifier.parse("minecraft:mineable/pickaxe")))
								&& !((world.getBlockState(BlockPos.containing(x, y + 3, z - 1))).getBlock() == Blocks.BEDROCK)) {
							{
								BlockPos _pos = BlockPos.containing(x, y + 3, z - 1);
								Block.dropResources(world.getBlockState(_pos), world, BlockPos.containing(x, y, z), null);
								world.destroyBlock(_pos, false);
							}
						}
						if ((world.getBlockState(BlockPos.containing(x, y, z + 2))).is(BlockTags.create(Identifier.parse("minecraft:mineable/pickaxe"))) && !((world.getBlockState(BlockPos.containing(x, y, z + 2))).getBlock() == Blocks.BEDROCK)) {
							{
								BlockPos _pos = BlockPos.containing(x, y, z + 2);
								Block.dropResources(world.getBlockState(_pos), world, BlockPos.containing(x, y, z), null);
								world.destroyBlock(_pos, false);
							}
						}
						if ((world.getBlockState(BlockPos.containing(x, y, z - 2))).is(BlockTags.create(Identifier.parse("minecraft:mineable/pickaxe"))) && !((world.getBlockState(BlockPos.containing(x, y, z - 2))).getBlock() == Blocks.BEDROCK)) {
							{
								BlockPos _pos = BlockPos.containing(x, y, z - 2);
								Block.dropResources(world.getBlockState(_pos), world, BlockPos.containing(x, y, z), null);
								world.destroyBlock(_pos, false);
							}
						}
						if ((world.getBlockState(BlockPos.containing(x, y + 3, z - 2))).is(BlockTags.create(Identifier.parse("minecraft:mineable/pickaxe")))
								&& !((world.getBlockState(BlockPos.containing(x, y + 3, z - 2))).getBlock() == Blocks.BEDROCK)) {
							{
								BlockPos _pos = BlockPos.containing(x, y + 3, z - 2);
								Block.dropResources(world.getBlockState(_pos), world, BlockPos.containing(x, y, z), null);
								world.destroyBlock(_pos, false);
							}
						}
						if ((world.getBlockState(BlockPos.containing(x, y + 2, z - 2))).is(BlockTags.create(Identifier.parse("minecraft:mineable/pickaxe")))
								&& !((world.getBlockState(BlockPos.containing(x, y + 2, z - 2))).getBlock() == Blocks.BEDROCK)) {
							{
								BlockPos _pos = BlockPos.containing(x, y + 2, z - 2);
								Block.dropResources(world.getBlockState(_pos), world, BlockPos.containing(x, y, z), null);
								world.destroyBlock(_pos, false);
							}
						}
						if ((world.getBlockState(BlockPos.containing(x, y + 1, z - 2))).is(BlockTags.create(Identifier.parse("minecraft:mineable/pickaxe")))
								&& !((world.getBlockState(BlockPos.containing(x, y + 1, z - 2))).getBlock() == Blocks.BEDROCK)) {
							{
								BlockPos _pos = BlockPos.containing(x, y + 1, z - 2);
								Block.dropResources(world.getBlockState(_pos), world, BlockPos.containing(x, y, z), null);
								world.destroyBlock(_pos, false);
							}
						}
						if ((world.getBlockState(BlockPos.containing(x, y - 1, z - 2))).is(BlockTags.create(Identifier.parse("minecraft:mineable/pickaxe")))
								&& !((world.getBlockState(BlockPos.containing(x, y - 1, z - 2))).getBlock() == Blocks.BEDROCK)) {
							{
								BlockPos _pos = BlockPos.containing(x, y - 1, z - 2);
								Block.dropResources(world.getBlockState(_pos), world, BlockPos.containing(x, y, z), null);
								world.destroyBlock(_pos, false);
							}
						}
						if ((world.getBlockState(BlockPos.containing(x, y - 1, z + 2))).is(BlockTags.create(Identifier.parse("minecraft:mineable/pickaxe")))
								&& !((world.getBlockState(BlockPos.containing(x, y - 1, z + 2))).getBlock() == Blocks.BEDROCK)) {
							{
								BlockPos _pos = BlockPos.containing(x, y - 1, z + 2);
								Block.dropResources(world.getBlockState(_pos), world, BlockPos.containing(x, y, z), null);
								world.destroyBlock(_pos, false);
							}
						}
						if ((world.getBlockState(BlockPos.containing(x, y + 1, z + 2))).is(BlockTags.create(Identifier.parse("minecraft:mineable/pickaxe")))
								&& !((world.getBlockState(BlockPos.containing(x, y + 1, z + 2))).getBlock() == Blocks.BEDROCK)) {
							{
								BlockPos _pos = BlockPos.containing(x, y + 1, z + 2);
								Block.dropResources(world.getBlockState(_pos), world, BlockPos.containing(x, y, z), null);
								world.destroyBlock(_pos, false);
							}
						}
						if ((world.getBlockState(BlockPos.containing(x, y + 2, z + 2))).is(BlockTags.create(Identifier.parse("minecraft:mineable/pickaxe")))
								&& !((world.getBlockState(BlockPos.containing(x, y + 2, z + 2))).getBlock() == Blocks.BEDROCK)) {
							{
								BlockPos _pos = BlockPos.containing(x, y + 2, z + 2);
								Block.dropResources(world.getBlockState(_pos), world, BlockPos.containing(x, y, z), null);
								world.destroyBlock(_pos, false);
							}
						}
						if ((world.getBlockState(BlockPos.containing(x, y + 3, z + 2))).is(BlockTags.create(Identifier.parse("minecraft:mineable/pickaxe")))
								&& !((world.getBlockState(BlockPos.containing(x, y + 3, z + 2))).getBlock() == Blocks.BEDROCK)) {
							{
								BlockPos _pos = BlockPos.containing(x, y + 3, z + 2);
								Block.dropResources(world.getBlockState(_pos), world, BlockPos.containing(x, y, z), null);
								world.destroyBlock(_pos, false);
							}
						}
					}
				}
			}
			try (FileWriter _fmJsonWriter = new FileWriter(jobs, java.nio.charset.StandardCharsets.UTF_8)) {
				_fmJsonWriter.write(new com.google.gson.GsonBuilder().setPrettyPrinting().disableHtmlEscaping().create().toJson(main));
			} catch (IOException e) {
				PalamodMod.LOGGER.error("Failed to write JSON file " + jobs, e);
			}
		} else {
			if (entity.getXRot() > 40 || entity.getXRot() < -40) {
				if ((world.getBlockState(BlockPos.containing(x + 1, y, z))).is(BlockTags.create(Identifier.parse("minecraft:mineable/pickaxe"))) && !((world.getBlockState(BlockPos.containing(x + 1, y, z))).getBlock() == Blocks.BEDROCK)) {
					{
						BlockPos _pos = BlockPos.containing(x + 1, y, z);
						Block.dropResources(world.getBlockState(_pos), world, BlockPos.containing(x, y, z), null);
						world.destroyBlock(_pos, false);
					}
				}
				if ((world.getBlockState(BlockPos.containing(x - 1, y, z))).is(BlockTags.create(Identifier.parse("minecraft:mineable/pickaxe"))) && !((world.getBlockState(BlockPos.containing(x - 1, y, z))).getBlock() == Blocks.BEDROCK)) {
					{
						BlockPos _pos = BlockPos.containing(x - 1, y, z);
						Block.dropResources(world.getBlockState(_pos), world, BlockPos.containing(x, y, z), null);
						world.destroyBlock(_pos, false);
					}
				}
				if ((world.getBlockState(BlockPos.containing(x + 1, y, z + 1))).is(BlockTags.create(Identifier.parse("minecraft:mineable/pickaxe"))) && !((world.getBlockState(BlockPos.containing(x + 1, y, z + 1))).getBlock() == Blocks.BEDROCK)) {
					{
						BlockPos _pos = BlockPos.containing(x + 1, y, z + 1);
						Block.dropResources(world.getBlockState(_pos), world, BlockPos.containing(x, y, z), null);
						world.destroyBlock(_pos, false);
					}
				}
				if ((world.getBlockState(BlockPos.containing(x + 1, y, z - 1))).is(BlockTags.create(Identifier.parse("minecraft:mineable/pickaxe"))) && !((world.getBlockState(BlockPos.containing(x + 1, y, z - 1))).getBlock() == Blocks.BEDROCK)) {
					{
						BlockPos _pos = BlockPos.containing(x + 1, y, z - 1);
						Block.dropResources(world.getBlockState(_pos), world, BlockPos.containing(x, y, z), null);
						world.destroyBlock(_pos, false);
					}
				}
				if ((world.getBlockState(BlockPos.containing(x - 1, y, z - 1))).is(BlockTags.create(Identifier.parse("minecraft:mineable/pickaxe"))) && !((world.getBlockState(BlockPos.containing(x - 1, y, z - 1))).getBlock() == Blocks.BEDROCK)) {
					{
						BlockPos _pos = BlockPos.containing(x - 1, y, z - 1);
						Block.dropResources(world.getBlockState(_pos), world, BlockPos.containing(x, y, z), null);
						world.destroyBlock(_pos, false);
					}
				}
				if ((world.getBlockState(BlockPos.containing(x - 1, y, z + 1))).is(BlockTags.create(Identifier.parse("minecraft:mineable/pickaxe"))) && !((world.getBlockState(BlockPos.containing(x - 1, y, z + 1))).getBlock() == Blocks.BEDROCK)) {
					{
						BlockPos _pos = BlockPos.containing(x - 1, y, z + 1);
						Block.dropResources(world.getBlockState(_pos), world, BlockPos.containing(x, y, z), null);
						world.destroyBlock(_pos, false);
					}
				}
				if ((world.getBlockState(BlockPos.containing(x, y, z + 1))).is(BlockTags.create(Identifier.parse("minecraft:mineable/pickaxe"))) && !((world.getBlockState(BlockPos.containing(x, y, z + 1))).getBlock() == Blocks.BEDROCK)) {
					{
						BlockPos _pos = BlockPos.containing(x, y, z + 1);
						Block.dropResources(world.getBlockState(_pos), world, BlockPos.containing(x, y, z), null);
						world.destroyBlock(_pos, false);
					}
				}
				if ((world.getBlockState(BlockPos.containing(x, y, z - 1))).is(BlockTags.create(Identifier.parse("minecraft:mineable/pickaxe"))) && !((world.getBlockState(BlockPos.containing(x, y, z - 1))).getBlock() == Blocks.BEDROCK)) {
					{
						BlockPos _pos = BlockPos.containing(x, y, z - 1);
						Block.dropResources(world.getBlockState(_pos), world, BlockPos.containing(x, y, z), null);
						world.destroyBlock(_pos, false);
					}
				}
				if ((world.getBlockState(BlockPos.containing(x, y, z - 2))).is(BlockTags.create(Identifier.parse("minecraft:mineable/pickaxe"))) && !((world.getBlockState(BlockPos.containing(x, y, z - 2))).getBlock() == Blocks.BEDROCK)) {
					{
						BlockPos _pos = BlockPos.containing(x, y, z - 2);
						Block.dropResources(world.getBlockState(_pos), world, BlockPos.containing(x, y, z), null);
						world.destroyBlock(_pos, false);
					}
				}
				if ((world.getBlockState(BlockPos.containing(x, y, z + 2))).is(BlockTags.create(Identifier.parse("minecraft:mineable/pickaxe"))) && !((world.getBlockState(BlockPos.containing(x, y, z + 2))).getBlock() == Blocks.BEDROCK)) {
					{
						BlockPos _pos = BlockPos.containing(x, y, z + 2);
						Block.dropResources(world.getBlockState(_pos), world, BlockPos.containing(x, y, z), null);
						world.destroyBlock(_pos, false);
					}
				}
				if ((world.getBlockState(BlockPos.containing(x + 2, y, z - 1))).is(BlockTags.create(Identifier.parse("minecraft:mineable/pickaxe"))) && !((world.getBlockState(BlockPos.containing(x + 2, y, z - 1))).getBlock() == Blocks.BEDROCK)) {
					{
						BlockPos _pos = BlockPos.containing(x + 2, y, z - 1);
						Block.dropResources(world.getBlockState(_pos), world, BlockPos.containing(x, y, z), null);
						world.destroyBlock(_pos, false);
					}
				}
				if ((world.getBlockState(BlockPos.containing(x + 2, y, z + 1))).is(BlockTags.create(Identifier.parse("minecraft:mineable/pickaxe"))) && !((world.getBlockState(BlockPos.containing(x + 2, y, z + 1))).getBlock() == Blocks.BEDROCK)) {
					{
						BlockPos _pos = BlockPos.containing(x + 2, y, z + 1);
						Block.dropResources(world.getBlockState(_pos), world, BlockPos.containing(x, y, z), null);
						world.destroyBlock(_pos, false);
					}
				}
				if ((world.getBlockState(BlockPos.containing(x + 3, y, z + 1))).is(BlockTags.create(Identifier.parse("minecraft:mineable/pickaxe"))) && !((world.getBlockState(BlockPos.containing(x + 3, y, z + 1))).getBlock() == Blocks.BEDROCK)) {
					{
						BlockPos _pos = BlockPos.containing(x + 3, y, z + 1);
						Block.dropResources(world.getBlockState(_pos), world, BlockPos.containing(x, y, z), null);
						world.destroyBlock(_pos, false);
					}
				}
				if ((world.getBlockState(BlockPos.containing(x + 3, y, z - 1))).is(BlockTags.create(Identifier.parse("minecraft:mineable/pickaxe"))) && !((world.getBlockState(BlockPos.containing(x + 3, y, z - 1))).getBlock() == Blocks.BEDROCK)) {
					{
						BlockPos _pos = BlockPos.containing(x + 3, y, z - 1);
						Block.dropResources(world.getBlockState(_pos), world, BlockPos.containing(x, y, z), null);
						world.destroyBlock(_pos, false);
					}
				}
				if ((world.getBlockState(BlockPos.containing(x + 3, y, z - 2))).is(BlockTags.create(Identifier.parse("minecraft:mineable/pickaxe"))) && !((world.getBlockState(BlockPos.containing(x + 3, y, z - 2))).getBlock() == Blocks.BEDROCK)) {
					{
						BlockPos _pos = BlockPos.containing(x + 3, y, z - 2);
						Block.dropResources(world.getBlockState(_pos), world, BlockPos.containing(x, y, z), null);
						world.destroyBlock(_pos, false);
					}
				}
				if ((world.getBlockState(BlockPos.containing(x + 3, y, z + 2))).is(BlockTags.create(Identifier.parse("minecraft:mineable/pickaxe"))) && !((world.getBlockState(BlockPos.containing(x + 3, y, z + 2))).getBlock() == Blocks.BEDROCK)) {
					{
						BlockPos _pos = BlockPos.containing(x + 3, y, z + 2);
						Block.dropResources(world.getBlockState(_pos), world, BlockPos.containing(x, y, z), null);
						world.destroyBlock(_pos, false);
					}
				}
				if ((world.getBlockState(BlockPos.containing(x + 2, y, z + 2))).is(BlockTags.create(Identifier.parse("minecraft:mineable/pickaxe"))) && !((world.getBlockState(BlockPos.containing(x + 2, y, z + 2))).getBlock() == Blocks.BEDROCK)) {
					{
						BlockPos _pos = BlockPos.containing(x + 2, y, z + 2);
						Block.dropResources(world.getBlockState(_pos), world, BlockPos.containing(x, y, z), null);
						world.destroyBlock(_pos, false);
					}
				}
				if ((world.getBlockState(BlockPos.containing(x + 2, y, z - 2))).is(BlockTags.create(Identifier.parse("minecraft:mineable/pickaxe"))) && !((world.getBlockState(BlockPos.containing(x + 2, y, z - 2))).getBlock() == Blocks.BEDROCK)) {
					{
						BlockPos _pos = BlockPos.containing(x + 2, y, z - 2);
						Block.dropResources(world.getBlockState(_pos), world, BlockPos.containing(x, y, z), null);
						world.destroyBlock(_pos, false);
					}
				}
				if ((world.getBlockState(BlockPos.containing(x + 1, y, z - 2))).is(BlockTags.create(Identifier.parse("minecraft:mineable/pickaxe"))) && !((world.getBlockState(BlockPos.containing(x + 1, y, z - 2))).getBlock() == Blocks.BEDROCK)) {
					{
						BlockPos _pos = BlockPos.containing(x + 1, y, z - 2);
						Block.dropResources(world.getBlockState(_pos), world, BlockPos.containing(x, y, z), null);
						world.destroyBlock(_pos, false);
					}
				}
				if ((world.getBlockState(BlockPos.containing(x + 1, y, z + 2))).is(BlockTags.create(Identifier.parse("minecraft:mineable/pickaxe"))) && !((world.getBlockState(BlockPos.containing(x + 1, y, z + 2))).getBlock() == Blocks.BEDROCK)) {
					{
						BlockPos _pos = BlockPos.containing(x + 1, y, z + 2);
						Block.dropResources(world.getBlockState(_pos), world, BlockPos.containing(x, y, z), null);
						world.destroyBlock(_pos, false);
					}
				}
				if ((world.getBlockState(BlockPos.containing(x - 1, y, z - 2))).is(BlockTags.create(Identifier.parse("minecraft:mineable/pickaxe"))) && !((world.getBlockState(BlockPos.containing(x - 1, y, z - 2))).getBlock() == Blocks.BEDROCK)) {
					{
						BlockPos _pos = BlockPos.containing(x - 1, y, z - 2);
						Block.dropResources(world.getBlockState(_pos), world, BlockPos.containing(x, y, z), null);
						world.destroyBlock(_pos, false);
					}
				}
				if ((world.getBlockState(BlockPos.containing(x - 1, y, z + 2))).is(BlockTags.create(Identifier.parse("minecraft:mineable/pickaxe"))) && !((world.getBlockState(BlockPos.containing(x - 1, y, z + 2))).getBlock() == Blocks.BEDROCK)) {
					{
						BlockPos _pos = BlockPos.containing(x - 1, y, z + 2);
						Block.dropResources(world.getBlockState(_pos), world, BlockPos.containing(x, y, z), null);
						world.destroyBlock(_pos, false);
					}
				}
				if ((world.getBlockState(BlockPos.containing(x, y, z + 2))).is(BlockTags.create(Identifier.parse("minecraft:mineable/pickaxe"))) && !((world.getBlockState(BlockPos.containing(x, y, z + 2))).getBlock() == Blocks.BEDROCK)) {
					{
						BlockPos _pos = BlockPos.containing(x, y, z + 2);
						Block.dropResources(world.getBlockState(_pos), world, BlockPos.containing(x, y, z), null);
						world.destroyBlock(_pos, false);
					}
				}
				if ((world.getBlockState(BlockPos.containing(x, y, z - 2))).is(BlockTags.create(Identifier.parse("minecraft:mineable/pickaxe"))) && !((world.getBlockState(BlockPos.containing(x, y, z - 2))).getBlock() == Blocks.BEDROCK)) {
					{
						BlockPos _pos = BlockPos.containing(x, y, z - 2);
						Block.dropResources(world.getBlockState(_pos), world, BlockPos.containing(x, y, z), null);
						world.destroyBlock(_pos, false);
					}
				}
				if ((world.getBlockState(BlockPos.containing(x + 2, y, z))).is(BlockTags.create(Identifier.parse("minecraft:mineable/pickaxe"))) && !((world.getBlockState(BlockPos.containing(x + 2, y, z))).getBlock() == Blocks.BEDROCK)) {
					{
						BlockPos _pos = BlockPos.containing(x + 2, y, z);
						Block.dropResources(world.getBlockState(_pos), world, BlockPos.containing(x, y, z), null);
						world.destroyBlock(_pos, false);
					}
				}
				if ((world.getBlockState(BlockPos.containing(x + 3, y, z))).is(BlockTags.create(Identifier.parse("minecraft:mineable/pickaxe"))) && !((world.getBlockState(BlockPos.containing(x + 3, y, z))).getBlock() == Blocks.BEDROCK)) {
					{
						BlockPos _pos = BlockPos.containing(x + 3, y, z);
						Block.dropResources(world.getBlockState(_pos), world, BlockPos.containing(x, y, z), null);
						world.destroyBlock(_pos, false);
					}
				}
			} else if ((entity.getDirection()) == Direction.NORTH || (entity.getDirection()) == Direction.SOUTH) {
				if ((world.getBlockState(BlockPos.containing(x + 1, y, z))).is(BlockTags.create(Identifier.parse("minecraft:mineable/pickaxe"))) && !((world.getBlockState(BlockPos.containing(x + 1, y, z))).getBlock() == Blocks.BEDROCK)) {
					{
						BlockPos _pos = BlockPos.containing(x + 1, y, z);
						Block.dropResources(world.getBlockState(_pos), world, BlockPos.containing(x, y, z), null);
						world.destroyBlock(_pos, false);
					}
				}
				if ((world.getBlockState(BlockPos.containing(x - 1, y, z))).is(BlockTags.create(Identifier.parse("minecraft:mineable/pickaxe"))) && !((world.getBlockState(BlockPos.containing(x - 1, y, z))).getBlock() == Blocks.BEDROCK)) {
					{
						BlockPos _pos = BlockPos.containing(x - 1, y, z);
						Block.dropResources(world.getBlockState(_pos), world, BlockPos.containing(x, y, z), null);
						world.destroyBlock(_pos, false);
					}
				}
				if ((world.getBlockState(BlockPos.containing(x + 1, y + 1, z))).is(BlockTags.create(Identifier.parse("minecraft:mineable/pickaxe"))) && !((world.getBlockState(BlockPos.containing(x + 1, y + 1, z))).getBlock() == Blocks.BEDROCK)) {
					{
						BlockPos _pos = BlockPos.containing(x + 1, y + 1, z);
						Block.dropResources(world.getBlockState(_pos), world, BlockPos.containing(x, y, z), null);
						world.destroyBlock(_pos, false);
					}
				}
				if ((world.getBlockState(BlockPos.containing(x + 1, y - 1, z))).is(BlockTags.create(Identifier.parse("minecraft:mineable/pickaxe"))) && !((world.getBlockState(BlockPos.containing(x + 1, y - 1, z))).getBlock() == Blocks.BEDROCK)) {
					{
						BlockPos _pos = BlockPos.containing(x + 1, y - 1, z);
						Block.dropResources(world.getBlockState(_pos), world, BlockPos.containing(x, y, z), null);
						world.destroyBlock(_pos, false);
					}
				}
				if ((world.getBlockState(BlockPos.containing(x - 1, y - 1, z))).is(BlockTags.create(Identifier.parse("minecraft:mineable/pickaxe"))) && !((world.getBlockState(BlockPos.containing(x - 1, y - 1, z))).getBlock() == Blocks.BEDROCK)) {
					{
						BlockPos _pos = BlockPos.containing(x - 1, y - 1, z);
						Block.dropResources(world.getBlockState(_pos), world, BlockPos.containing(x, y, z), null);
						world.destroyBlock(_pos, false);
					}
				}
				if ((world.getBlockState(BlockPos.containing(x - 1, y + 1, z))).is(BlockTags.create(Identifier.parse("minecraft:mineable/pickaxe"))) && !((world.getBlockState(BlockPos.containing(x - 1, y + 1, z))).getBlock() == Blocks.BEDROCK)) {
					{
						BlockPos _pos = BlockPos.containing(x - 1, y + 1, z);
						Block.dropResources(world.getBlockState(_pos), world, BlockPos.containing(x, y, z), null);
						world.destroyBlock(_pos, false);
					}
				}
				if ((world.getBlockState(BlockPos.containing(x, y + 1, z))).is(BlockTags.create(Identifier.parse("minecraft:mineable/pickaxe"))) && !((world.getBlockState(BlockPos.containing(x, y + 1, z))).getBlock() == Blocks.BEDROCK)) {
					{
						BlockPos _pos = BlockPos.containing(x, y + 1, z);
						Block.dropResources(world.getBlockState(_pos), world, BlockPos.containing(x, y, z), null);
						world.destroyBlock(_pos, false);
					}
				}
				if ((world.getBlockState(BlockPos.containing(x, y - 1, z))).is(BlockTags.create(Identifier.parse("minecraft:mineable/pickaxe"))) && !((world.getBlockState(BlockPos.containing(x, y - 1, z))).getBlock() == Blocks.BEDROCK)) {
					{
						BlockPos _pos = BlockPos.containing(x, y - 1, z);
						Block.dropResources(world.getBlockState(_pos), world, BlockPos.containing(x, y, z), null);
						world.destroyBlock(_pos, false);
					}
				}
				if ((world.getBlockState(BlockPos.containing(x, y + 2, z))).is(BlockTags.create(Identifier.parse("minecraft:mineable/pickaxe"))) && !((world.getBlockState(BlockPos.containing(x, y + 2, z))).getBlock() == Blocks.BEDROCK)) {
					{
						BlockPos _pos = BlockPos.containing(x, y + 2, z);
						Block.dropResources(world.getBlockState(_pos), world, BlockPos.containing(x, y, z), null);
						world.destroyBlock(_pos, false);
					}
				}
				if ((world.getBlockState(BlockPos.containing(x, y + 3, z))).is(BlockTags.create(Identifier.parse("minecraft:mineable/pickaxe"))) && !((world.getBlockState(BlockPos.containing(x, y + 3, z))).getBlock() == Blocks.BEDROCK)) {
					{
						BlockPos _pos = BlockPos.containing(x, y + 3, z);
						Block.dropResources(world.getBlockState(_pos), world, BlockPos.containing(x, y, z), null);
						world.destroyBlock(_pos, false);
					}
				}
				if ((world.getBlockState(BlockPos.containing(x + 2, y + 3, z))).is(BlockTags.create(Identifier.parse("minecraft:mineable/pickaxe"))) && !((world.getBlockState(BlockPos.containing(x + 2, y + 3, z))).getBlock() == Blocks.BEDROCK)) {
					{
						BlockPos _pos = BlockPos.containing(x + 2, y + 3, z);
						Block.dropResources(world.getBlockState(_pos), world, BlockPos.containing(x, y, z), null);
						world.destroyBlock(_pos, false);
					}
				}
				if ((world.getBlockState(BlockPos.containing(x + 1, y + 3, z))).is(BlockTags.create(Identifier.parse("minecraft:mineable/pickaxe"))) && !((world.getBlockState(BlockPos.containing(x + 1, y + 3, z))).getBlock() == Blocks.BEDROCK)) {
					{
						BlockPos _pos = BlockPos.containing(x + 1, y + 3, z);
						Block.dropResources(world.getBlockState(_pos), world, BlockPos.containing(x, y, z), null);
						world.destroyBlock(_pos, false);
					}
				}
				if ((world.getBlockState(BlockPos.containing(x - 1, y + 3, z))).is(BlockTags.create(Identifier.parse("minecraft:mineable/pickaxe"))) && !((world.getBlockState(BlockPos.containing(x - 1, y + 3, z))).getBlock() == Blocks.BEDROCK)) {
					{
						BlockPos _pos = BlockPos.containing(x - 1, y + 3, z);
						Block.dropResources(world.getBlockState(_pos), world, BlockPos.containing(x, y, z), null);
						world.destroyBlock(_pos, false);
					}
				}
				if ((world.getBlockState(BlockPos.containing(x - 2, y + 3, z))).is(BlockTags.create(Identifier.parse("minecraft:mineable/pickaxe"))) && !((world.getBlockState(BlockPos.containing(x - 2, y + 3, z))).getBlock() == Blocks.BEDROCK)) {
					{
						BlockPos _pos = BlockPos.containing(x - 2, y + 3, z);
						Block.dropResources(world.getBlockState(_pos), world, BlockPos.containing(x, y, z), null);
						world.destroyBlock(_pos, false);
					}
				}
				if ((world.getBlockState(BlockPos.containing(x - 2, y + 2, z))).is(BlockTags.create(Identifier.parse("minecraft:mineable/pickaxe"))) && !((world.getBlockState(BlockPos.containing(x - 2, y + 2, z))).getBlock() == Blocks.BEDROCK)) {
					{
						BlockPos _pos = BlockPos.containing(x - 2, y + 2, z);
						Block.dropResources(world.getBlockState(_pos), world, BlockPos.containing(x, y, z), null);
						world.destroyBlock(_pos, false);
					}
				}
				if ((world.getBlockState(BlockPos.containing(x + 2, y + 2, z))).is(BlockTags.create(Identifier.parse("minecraft:mineable/pickaxe"))) && !((world.getBlockState(BlockPos.containing(x + 2, y + 2, z))).getBlock() == Blocks.BEDROCK)) {
					{
						BlockPos _pos = BlockPos.containing(x + 2, y + 2, z);
						Block.dropResources(world.getBlockState(_pos), world, BlockPos.containing(x, y, z), null);
						world.destroyBlock(_pos, false);
					}
				}
				if ((world.getBlockState(BlockPos.containing(x + 1, y + 2, z))).is(BlockTags.create(Identifier.parse("minecraft:mineable/pickaxe"))) && !((world.getBlockState(BlockPos.containing(x + 1, y + 2, z))).getBlock() == Blocks.BEDROCK)) {
					{
						BlockPos _pos = BlockPos.containing(x + 1, y + 2, z);
						Block.dropResources(world.getBlockState(_pos), world, BlockPos.containing(x, y, z), null);
						world.destroyBlock(_pos, false);
					}
				}
				if ((world.getBlockState(BlockPos.containing(x - 1, y + 2, z))).is(BlockTags.create(Identifier.parse("minecraft:mineable/pickaxe"))) && !((world.getBlockState(BlockPos.containing(x - 1, y + 2, z))).getBlock() == Blocks.BEDROCK)) {
					{
						BlockPos _pos = BlockPos.containing(x - 1, y + 2, z);
						Block.dropResources(world.getBlockState(_pos), world, BlockPos.containing(x, y, z), null);
						world.destroyBlock(_pos, false);
					}
				}
				if ((world.getBlockState(BlockPos.containing(x - 2, y + 1, z))).is(BlockTags.create(Identifier.parse("minecraft:mineable/pickaxe"))) && !((world.getBlockState(BlockPos.containing(x - 2, y + 1, z))).getBlock() == Blocks.BEDROCK)) {
					{
						BlockPos _pos = BlockPos.containing(x - 2, y + 1, z);
						Block.dropResources(world.getBlockState(_pos), world, BlockPos.containing(x, y, z), null);
						world.destroyBlock(_pos, false);
					}
				}
				if ((world.getBlockState(BlockPos.containing(x - 2, y + 1, z))).is(BlockTags.create(Identifier.parse("minecraft:mineable/pickaxe"))) && !((world.getBlockState(BlockPos.containing(x - 2, y + 1, z))).getBlock() == Blocks.BEDROCK)) {
					{
						BlockPos _pos = BlockPos.containing(x - 2, y + 1, z);
						Block.dropResources(world.getBlockState(_pos), world, BlockPos.containing(x, y, z), null);
						world.destroyBlock(_pos, false);
					}
				}
				if ((world.getBlockState(BlockPos.containing(x + 2, y + 1, z))).is(BlockTags.create(Identifier.parse("minecraft:mineable/pickaxe"))) && !((world.getBlockState(BlockPos.containing(x + 2, y + 1, z))).getBlock() == Blocks.BEDROCK)) {
					{
						BlockPos _pos = BlockPos.containing(x + 2, y + 1, z);
						Block.dropResources(world.getBlockState(_pos), world, BlockPos.containing(x, y, z), null);
						world.destroyBlock(_pos, false);
					}
				}
				if ((world.getBlockState(BlockPos.containing(x + 2, y - 1, z))).is(BlockTags.create(Identifier.parse("minecraft:mineable/pickaxe"))) && !((world.getBlockState(BlockPos.containing(x + 2, y - 1, z))).getBlock() == Blocks.BEDROCK)) {
					{
						BlockPos _pos = BlockPos.containing(x + 2, y - 1, z);
						Block.dropResources(world.getBlockState(_pos), world, BlockPos.containing(x, y, z), null);
						world.destroyBlock(_pos, false);
					}
				}
				if ((world.getBlockState(BlockPos.containing(x - 2, y - 1, z))).is(BlockTags.create(Identifier.parse("minecraft:mineable/pickaxe"))) && !((world.getBlockState(BlockPos.containing(x - 2, y - 1, z))).getBlock() == Blocks.BEDROCK)) {
					{
						BlockPos _pos = BlockPos.containing(x - 2, y - 1, z);
						Block.dropResources(world.getBlockState(_pos), world, BlockPos.containing(x, y, z), null);
						world.destroyBlock(_pos, false);
					}
				}
				if ((world.getBlockState(BlockPos.containing(x - 2, y, z))).is(BlockTags.create(Identifier.parse("minecraft:mineable/pickaxe"))) && !((world.getBlockState(BlockPos.containing(x - 2, y, z))).getBlock() == Blocks.BEDROCK)) {
					{
						BlockPos _pos = BlockPos.containing(x - 2, y, z);
						Block.dropResources(world.getBlockState(_pos), world, BlockPos.containing(x, y, z), null);
						world.destroyBlock(_pos, false);
					}
				}
				if ((world.getBlockState(BlockPos.containing(x + 2, y, z))).is(BlockTags.create(Identifier.parse("minecraft:mineable/pickaxe"))) && !((world.getBlockState(BlockPos.containing(x + 2, y, z))).getBlock() == Blocks.BEDROCK)) {
					{
						BlockPos _pos = BlockPos.containing(x + 2, y, z);
						Block.dropResources(world.getBlockState(_pos), world, BlockPos.containing(x, y, z), null);
						world.destroyBlock(_pos, false);
					}
				}
			} else if ((entity.getDirection()) == Direction.WEST || (entity.getDirection()) == Direction.EAST) {
				if ((world.getBlockState(BlockPos.containing(x, y, z + 1))).is(BlockTags.create(Identifier.parse("minecraft:mineable/pickaxe"))) && !((world.getBlockState(BlockPos.containing(x, y, z + 1))).getBlock() == Blocks.BEDROCK)) {
					{
						BlockPos _pos = BlockPos.containing(x, y, z + 1);
						Block.dropResources(world.getBlockState(_pos), world, BlockPos.containing(x, y, z), null);
						world.destroyBlock(_pos, false);
					}
				}
				if ((world.getBlockState(BlockPos.containing(x, y, z - 1))).is(BlockTags.create(Identifier.parse("minecraft:mineable/pickaxe"))) && !((world.getBlockState(BlockPos.containing(x, y, z - 1))).getBlock() == Blocks.BEDROCK)) {
					{
						BlockPos _pos = BlockPos.containing(x, y, z - 1);
						Block.dropResources(world.getBlockState(_pos), world, BlockPos.containing(x, y, z), null);
						world.destroyBlock(_pos, false);
					}
				}
				if ((world.getBlockState(BlockPos.containing(x, y + 1, z + 1))).is(BlockTags.create(Identifier.parse("minecraft:mineable/pickaxe"))) && !((world.getBlockState(BlockPos.containing(x, y + 1, z + 1))).getBlock() == Blocks.BEDROCK)) {
					{
						BlockPos _pos = BlockPos.containing(x, y + 1, z + 1);
						Block.dropResources(world.getBlockState(_pos), world, BlockPos.containing(x, y, z), null);
						world.destroyBlock(_pos, false);
					}
				}
				if ((world.getBlockState(BlockPos.containing(x, y - 1, z + 1))).is(BlockTags.create(Identifier.parse("minecraft:mineable/pickaxe"))) && !((world.getBlockState(BlockPos.containing(x, y - 1, z + 1))).getBlock() == Blocks.BEDROCK)) {
					{
						BlockPos _pos = BlockPos.containing(x, y - 1, z + 1);
						Block.dropResources(world.getBlockState(_pos), world, BlockPos.containing(x, y, z), null);
						world.destroyBlock(_pos, false);
					}
				}
				if ((world.getBlockState(BlockPos.containing(x, y - 1, z - 1))).is(BlockTags.create(Identifier.parse("minecraft:mineable/pickaxe"))) && !((world.getBlockState(BlockPos.containing(x, y - 1, z - 1))).getBlock() == Blocks.BEDROCK)) {
					{
						BlockPos _pos = BlockPos.containing(x, y - 1, z - 1);
						Block.dropResources(world.getBlockState(_pos), world, BlockPos.containing(x, y, z), null);
						world.destroyBlock(_pos, false);
					}
				}
				if ((world.getBlockState(BlockPos.containing(x, y + 1, z - 1))).is(BlockTags.create(Identifier.parse("minecraft:mineable/pickaxe"))) && !((world.getBlockState(BlockPos.containing(x, y + 1, z - 1))).getBlock() == Blocks.BEDROCK)) {
					{
						BlockPos _pos = BlockPos.containing(x, y + 1, z - 1);
						Block.dropResources(world.getBlockState(_pos), world, BlockPos.containing(x, y, z), null);
						world.destroyBlock(_pos, false);
					}
				}
				if ((world.getBlockState(BlockPos.containing(x, y + 1, z))).is(BlockTags.create(Identifier.parse("minecraft:mineable/pickaxe"))) && !((world.getBlockState(BlockPos.containing(x, y + 1, z))).getBlock() == Blocks.BEDROCK)) {
					{
						BlockPos _pos = BlockPos.containing(x, y + 1, z);
						Block.dropResources(world.getBlockState(_pos), world, BlockPos.containing(x, y, z), null);
						world.destroyBlock(_pos, false);
					}
				}
				if ((world.getBlockState(BlockPos.containing(x, y - 1, z))).is(BlockTags.create(Identifier.parse("minecraft:mineable/pickaxe"))) && !((world.getBlockState(BlockPos.containing(x, y - 1, z))).getBlock() == Blocks.BEDROCK)) {
					{
						BlockPos _pos = BlockPos.containing(x, y - 1, z);
						Block.dropResources(world.getBlockState(_pos), world, BlockPos.containing(x, y, z), null);
						world.destroyBlock(_pos, false);
					}
				}
				if ((world.getBlockState(BlockPos.containing(x, y + 2, z))).is(BlockTags.create(Identifier.parse("minecraft:mineable/pickaxe"))) && !((world.getBlockState(BlockPos.containing(x, y + 2, z))).getBlock() == Blocks.BEDROCK)) {
					{
						BlockPos _pos = BlockPos.containing(x, y + 2, z);
						Block.dropResources(world.getBlockState(_pos), world, BlockPos.containing(x, y, z), null);
						world.destroyBlock(_pos, false);
					}
				}
				if ((world.getBlockState(BlockPos.containing(x, y + 3, z))).is(BlockTags.create(Identifier.parse("minecraft:mineable/pickaxe"))) && !((world.getBlockState(BlockPos.containing(x, y + 3, z))).getBlock() == Blocks.BEDROCK)) {
					{
						BlockPos _pos = BlockPos.containing(x, y + 3, z);
						Block.dropResources(world.getBlockState(_pos), world, BlockPos.containing(x, y, z), null);
						world.destroyBlock(_pos, false);
					}
				}
				if ((world.getBlockState(BlockPos.containing(x, y + 2, z - 1))).is(BlockTags.create(Identifier.parse("minecraft:mineable/pickaxe"))) && !((world.getBlockState(BlockPos.containing(x, y + 2, z - 1))).getBlock() == Blocks.BEDROCK)) {
					{
						BlockPos _pos = BlockPos.containing(x, y + 2, z - 1);
						Block.dropResources(world.getBlockState(_pos), world, BlockPos.containing(x, y, z), null);
						world.destroyBlock(_pos, false);
					}
				}
				if ((world.getBlockState(BlockPos.containing(x, y + 2, z + 1))).is(BlockTags.create(Identifier.parse("minecraft:mineable/pickaxe"))) && !((world.getBlockState(BlockPos.containing(x, y + 2, z + 1))).getBlock() == Blocks.BEDROCK)) {
					{
						BlockPos _pos = BlockPos.containing(x, y + 2, z + 1);
						Block.dropResources(world.getBlockState(_pos), world, BlockPos.containing(x, y, z), null);
						world.destroyBlock(_pos, false);
					}
				}
				if ((world.getBlockState(BlockPos.containing(x, y + 3, z + 1))).is(BlockTags.create(Identifier.parse("minecraft:mineable/pickaxe"))) && !((world.getBlockState(BlockPos.containing(x, y + 3, z + 1))).getBlock() == Blocks.BEDROCK)) {
					{
						BlockPos _pos = BlockPos.containing(x, y + 3, z + 1);
						Block.dropResources(world.getBlockState(_pos), world, BlockPos.containing(x, y, z), null);
						world.destroyBlock(_pos, false);
					}
				}
				if ((world.getBlockState(BlockPos.containing(x, y + 3, z - 1))).is(BlockTags.create(Identifier.parse("minecraft:mineable/pickaxe"))) && !((world.getBlockState(BlockPos.containing(x, y + 3, z - 1))).getBlock() == Blocks.BEDROCK)) {
					{
						BlockPos _pos = BlockPos.containing(x, y + 3, z - 1);
						Block.dropResources(world.getBlockState(_pos), world, BlockPos.containing(x, y, z), null);
						world.destroyBlock(_pos, false);
					}
				}
				if ((world.getBlockState(BlockPos.containing(x, y, z + 2))).is(BlockTags.create(Identifier.parse("minecraft:mineable/pickaxe"))) && !((world.getBlockState(BlockPos.containing(x, y, z + 2))).getBlock() == Blocks.BEDROCK)) {
					{
						BlockPos _pos = BlockPos.containing(x, y, z + 2);
						Block.dropResources(world.getBlockState(_pos), world, BlockPos.containing(x, y, z), null);
						world.destroyBlock(_pos, false);
					}
				}
				if ((world.getBlockState(BlockPos.containing(x, y, z - 2))).is(BlockTags.create(Identifier.parse("minecraft:mineable/pickaxe"))) && !((world.getBlockState(BlockPos.containing(x, y, z - 2))).getBlock() == Blocks.BEDROCK)) {
					{
						BlockPos _pos = BlockPos.containing(x, y, z - 2);
						Block.dropResources(world.getBlockState(_pos), world, BlockPos.containing(x, y, z), null);
						world.destroyBlock(_pos, false);
					}
				}
				if ((world.getBlockState(BlockPos.containing(x, y + 3, z - 2))).is(BlockTags.create(Identifier.parse("minecraft:mineable/pickaxe"))) && !((world.getBlockState(BlockPos.containing(x, y + 3, z - 2))).getBlock() == Blocks.BEDROCK)) {
					{
						BlockPos _pos = BlockPos.containing(x, y + 3, z - 2);
						Block.dropResources(world.getBlockState(_pos), world, BlockPos.containing(x, y, z), null);
						world.destroyBlock(_pos, false);
					}
				}
				if ((world.getBlockState(BlockPos.containing(x, y + 2, z - 2))).is(BlockTags.create(Identifier.parse("minecraft:mineable/pickaxe"))) && !((world.getBlockState(BlockPos.containing(x, y + 2, z - 2))).getBlock() == Blocks.BEDROCK)) {
					{
						BlockPos _pos = BlockPos.containing(x, y + 2, z - 2);
						Block.dropResources(world.getBlockState(_pos), world, BlockPos.containing(x, y, z), null);
						world.destroyBlock(_pos, false);
					}
				}
				if ((world.getBlockState(BlockPos.containing(x, y + 1, z - 2))).is(BlockTags.create(Identifier.parse("minecraft:mineable/pickaxe"))) && !((world.getBlockState(BlockPos.containing(x, y + 1, z - 2))).getBlock() == Blocks.BEDROCK)) {
					{
						BlockPos _pos = BlockPos.containing(x, y + 1, z - 2);
						Block.dropResources(world.getBlockState(_pos), world, BlockPos.containing(x, y, z), null);
						world.destroyBlock(_pos, false);
					}
				}
				if ((world.getBlockState(BlockPos.containing(x, y - 1, z - 2))).is(BlockTags.create(Identifier.parse("minecraft:mineable/pickaxe"))) && !((world.getBlockState(BlockPos.containing(x, y - 1, z - 2))).getBlock() == Blocks.BEDROCK)) {
					{
						BlockPos _pos = BlockPos.containing(x, y - 1, z - 2);
						Block.dropResources(world.getBlockState(_pos), world, BlockPos.containing(x, y, z), null);
						world.destroyBlock(_pos, false);
					}
				}
				if ((world.getBlockState(BlockPos.containing(x, y - 1, z + 2))).is(BlockTags.create(Identifier.parse("minecraft:mineable/pickaxe"))) && !((world.getBlockState(BlockPos.containing(x, y - 1, z + 2))).getBlock() == Blocks.BEDROCK)) {
					{
						BlockPos _pos = BlockPos.containing(x, y - 1, z + 2);
						Block.dropResources(world.getBlockState(_pos), world, BlockPos.containing(x, y, z), null);
						world.destroyBlock(_pos, false);
					}
				}
				if ((world.getBlockState(BlockPos.containing(x, y + 1, z + 2))).is(BlockTags.create(Identifier.parse("minecraft:mineable/pickaxe"))) && !((world.getBlockState(BlockPos.containing(x, y + 1, z + 2))).getBlock() == Blocks.BEDROCK)) {
					{
						BlockPos _pos = BlockPos.containing(x, y + 1, z + 2);
						Block.dropResources(world.getBlockState(_pos), world, BlockPos.containing(x, y, z), null);
						world.destroyBlock(_pos, false);
					}
				}
				if ((world.getBlockState(BlockPos.containing(x, y + 2, z + 2))).is(BlockTags.create(Identifier.parse("minecraft:mineable/pickaxe"))) && !((world.getBlockState(BlockPos.containing(x, y + 2, z + 2))).getBlock() == Blocks.BEDROCK)) {
					{
						BlockPos _pos = BlockPos.containing(x, y + 2, z + 2);
						Block.dropResources(world.getBlockState(_pos), world, BlockPos.containing(x, y, z), null);
						world.destroyBlock(_pos, false);
					}
				}
				if ((world.getBlockState(BlockPos.containing(x, y + 3, z + 2))).is(BlockTags.create(Identifier.parse("minecraft:mineable/pickaxe"))) && !((world.getBlockState(BlockPos.containing(x, y + 3, z + 2))).getBlock() == Blocks.BEDROCK)) {
					{
						BlockPos _pos = BlockPos.containing(x, y + 3, z + 2);
						Block.dropResources(world.getBlockState(_pos), world, BlockPos.containing(x, y, z), null);
						world.destroyBlock(_pos, false);
					}
				}
			}
		}
	}
}