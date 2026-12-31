package palamod.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.network.chat.Component;

public class GetDescriptionPalamachinePalahelpProcedure {
	public static String execute(Entity entity) {
		if (entity == null)
			return "";
		String output = "";
		String item_description = "";
		String translation_key_prefix = "";
		translation_key_prefix = "palamod.procedure.palamachine_";
		if (0 == entity.getPersistentData().getDoubleOr("mode_palamachine_craft", 0) || 1 == entity.getPersistentData().getDoubleOr("mode_palamachine_craft", 0)) {
			item_description = translation_key_prefix + "paladium_small_ring";
		} else if (2 == entity.getPersistentData().getDoubleOr("mode_palamachine_craft", 0) || 3 == entity.getPersistentData().getDoubleOr("mode_palamachine_craft", 0)) {
			item_description = translation_key_prefix + "paladium_medium_ring";
		} else if (4 == entity.getPersistentData().getDoubleOr("mode_palamachine_craft", 0) || 5 == entity.getPersistentData().getDoubleOr("mode_palamachine_craft", 0)) {
			item_description = translation_key_prefix + "paladium_big_ring";
		} else if (6 == entity.getPersistentData().getDoubleOr("mode_palamachine_craft", 0) || 7 == entity.getPersistentData().getDoubleOr("mode_palamachine_craft", 0)) {
			item_description = translation_key_prefix + "green_paladium_small_ring";
		} else if (8 == entity.getPersistentData().getDoubleOr("mode_palamachine_craft", 0) || 9 == entity.getPersistentData().getDoubleOr("mode_palamachine_craft", 0)) {
			item_description = translation_key_prefix + "green_paladium_medium_ring";
		} else if (10 == entity.getPersistentData().getDoubleOr("mode_palamachine_craft", 0) || 11 == entity.getPersistentData().getDoubleOr("mode_palamachine_craft", 0)) {
			item_description = translation_key_prefix + "green_paladium_big_ring";
		} else if (12 == entity.getPersistentData().getDoubleOr("mode_palamachine_craft", 0) || 13 == entity.getPersistentData().getDoubleOr("mode_palamachine_craft", 0)) {
			item_description = translation_key_prefix + "endium_small_ring";
		} else if (14 == entity.getPersistentData().getDoubleOr("mode_palamachine_craft", 0) || 15 == entity.getPersistentData().getDoubleOr("mode_palamachine_craft", 0)) {
			item_description = translation_key_prefix + "endium_medium_ring";
		} else if (16 == entity.getPersistentData().getDoubleOr("mode_palamachine_craft", 0) || 17 == entity.getPersistentData().getDoubleOr("mode_palamachine_craft", 0)) {
			item_description = translation_key_prefix + "endium_big_ring";
		} else if (18 == entity.getPersistentData().getDoubleOr("mode_palamachine_craft", 0)) {
			item_description = translation_key_prefix + "green_unclaim_finder";
		} else if (19 == entity.getPersistentData().getDoubleOr("mode_palamachine_craft", 0)) {
			item_description = translation_key_prefix + "orange_unclaim_finder";
		} else if (20 == entity.getPersistentData().getDoubleOr("mode_palamachine_craft", 0)) {
			item_description = translation_key_prefix + "red_unclaim_finder";
		} else if (21 == entity.getPersistentData().getDoubleOr("mode_palamachine_craft", 0)) {
			item_description = translation_key_prefix + "blue_unclaim_finder";
		} else {
			item_description = translation_key_prefix + "out_of_bound";
		}
		output = (Component.translatable((translation_key_prefix + "description")).getString()).replace("%1", Component.translatable(item_description).getString());
		return output;
	}
}