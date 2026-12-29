package palamod.world.features;

import palamod.PalamodMod;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;

import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplateManager;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplate;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructurePlaceSettings;
import net.minecraft.world.level.levelgen.structure.templatesystem.BlockIgnoreProcessor;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.resources.Identifier;
import net.minecraft.core.registries.codec.RegistryCodecs;
import net.minecraft.core.registries.Registries;
import net.minecraft.core.Vec3i;
import net.minecraft.core.HolderSet;
import net.minecraft.core.Holder;
import net.minecraft.core.BlockPos;

import com.mojang.serialization.codecs.RecordCodecBuilder;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.Codec;

public record StructureFeature(Identifier structure, boolean randomRotation, boolean randomMirror, HolderSet<Block> ignoredBlocks, Vec3i offset) implements Feature {
	public static final DeferredRegister<MapCodec<? extends Feature>> REGISTRY = DeferredRegister.create(Registries.FEATURE_TYPE, PalamodMod.MODID);
	public static final DeferredHolder<MapCodec<? extends Feature>, MapCodec<? extends Feature>> STRUCTURE_FEATURE = REGISTRY.register("structure_feature", () -> StructureFeature.CODEC);
	public static final MapCodec<StructureFeature> CODEC = RecordCodecBuilder
			.mapCodec(builder -> builder.group(Identifier.CODEC.fieldOf("structure").forGetter(StructureFeature::structure), Codec.BOOL.fieldOf("random_rotation").orElse(false).forGetter(StructureFeature::randomRotation),
					Codec.BOOL.fieldOf("random_mirror").orElse(false).forGetter(StructureFeature::randomMirror), RegistryCodecs.holderSet(Registries.BLOCK).fieldOf("ignored_blocks").forGetter(StructureFeature::ignoredBlocks),
					Vec3i.offsetCodec(48).optionalFieldOf("offset", Vec3i.ZERO).forGetter(StructureFeature::offset)).apply(builder, StructureFeature::new));

	@Override
	public MapCodec<StructureFeature> codec() {
		return CODEC;
	}

	@Override
	public boolean place(WorldGenLevel worldGenLevel, ChunkGenerator chunkGenerator, RandomSource random, BlockPos origin) {
		Rotation rotation = this.randomRotation ? Rotation.getRandom(random) : Rotation.NONE;
		Mirror mirror = this.randomMirror ? Mirror.values()[random.nextInt(2)] : Mirror.NONE;
		// Load the structure template
		StructureTemplateManager structureManager = worldGenLevel.getLevel().getServer().getStructureTemplateManager();
		StructureTemplate template = structureManager.getOrCreate(this.structure);
		StructurePlaceSettings placeSettings = new StructurePlaceSettings().setRotation(rotation).setMirror(mirror).setRandom(random).setIgnoreEntities(false)
				.addProcessor(new BlockIgnoreProcessor(this.ignoredBlocks.stream().map(Holder::value).toList()));
		BlockPos placePos = origin.offset(StructureTemplate.calculateRelativePosition(placeSettings, new BlockPos(this.offset.getX(), this.offset.getY(), this.offset.getZ())));
		template.placeInWorld(worldGenLevel, placePos, placePos, placeSettings, random, 2);
		return true;
	}
}