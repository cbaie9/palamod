package palamod.item;

import palamod.procedures.PaladiumhammerToolInInventoryTickProcedure;

import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Item;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.Entity;
import net.minecraft.tags.TagKey;
import net.minecraft.tags.BlockTags;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.resources.Identifier;
import net.minecraft.core.registries.Registries;

import javax.annotation.Nullable;

public class GreenpaladiumhammerItem extends Item {
	private static final ToolMaterial TOOL_MATERIAL = new ToolMaterial(BlockTags.INCORRECT_FOR_NETHERITE_TOOL, 3999, 8f, 0, 1, TagKey.create(Registries.ITEM, Identifier.parse("palamod:green_paladium_hammer_repair_items")));

	public GreenpaladiumhammerItem(Item.Properties properties) {
		super(properties.pickaxe(TOOL_MATERIAL, 0f, -3f));
	}

	@Override
	public void inventoryTick(ItemStack itemstack, ServerLevel world, Entity entity, @Nullable EquipmentSlot equipmentSlot) {
		super.inventoryTick(itemstack, world, entity, equipmentSlot);
		PaladiumhammerToolInInventoryTickProcedure.execute(world, itemstack);
	}
}