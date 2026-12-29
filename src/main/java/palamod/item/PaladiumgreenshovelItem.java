package palamod.item;

import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.item.Item;
import net.minecraft.tags.TagKey;
import net.minecraft.tags.BlockTags;
import net.minecraft.resources.Identifier;
import net.minecraft.core.registries.Registries;

public class PaladiumgreenshovelItem extends Item {
	private static final ToolMaterial TOOL_MATERIAL = new ToolMaterial(BlockTags.INCORRECT_FOR_NETHERITE_TOOL, 4999, 36f, 0, 14, TagKey.create(Registries.ITEM, Identifier.parse("palamod:green_paladium_shovel_repair_items")));

	public PaladiumgreenshovelItem(Item.Properties properties) {
		super(properties.shovel(TOOL_MATERIAL, 4f, -3.5f));
	}
}