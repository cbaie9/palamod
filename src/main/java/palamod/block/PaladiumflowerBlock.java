package palamod.block;

import net.minecraft.world.level.material.PushReaction;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.FlowerBlock;
import net.minecraft.world.effect.MobEffects;

public class PaladiumflowerBlock extends FlowerBlock {
	public PaladiumflowerBlock(BlockBehaviour.Properties properties) {
		super(MobEffects.SPEED, 100, properties.mapColor(MapColor.PLANT).sound(SoundType.GRASS).instabreak().postProcess((bs, br, bp) -> bp).emissiveRendering(bs -> true).lightLevel(state -> 15).noCollision().offsetType(BlockBehaviour.OffsetType.XZ)
				.pushReaction(PushReaction.POPPED));
	}
}