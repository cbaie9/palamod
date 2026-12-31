package palamod.procedures;

import net.minecraft.world.entity.Entity;

public class GetSprite0PalahelpJobsXpGainProcedure {
	public static double execute(Entity entity) {
		if (entity == null)
			return 0;
		return entity.getPersistentData().getDoubleOr("xpgain_getTextItemName_0", 0);
	}
}