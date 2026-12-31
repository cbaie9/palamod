package palamod.procedures;

import net.minecraft.world.entity.Entity;

public class GetTextItemName5PalahelpXpGainProcedure {
	public static String execute(Entity entity) {
		if (entity == null)
			return "";
		return entity.getPersistentData().getStringOr("xpgain_getTextItemName_5", "");
	}
}