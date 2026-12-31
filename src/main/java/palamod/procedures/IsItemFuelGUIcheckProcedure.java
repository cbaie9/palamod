package palamod.procedures;

import net.minecraft.world.level.storage.loot.providers.number.ints.ResolvableInt;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.item.component.CookingFuel;
import net.minecraft.world.item.ItemStack;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.core.component.DataComponents;

import java.util.Optional;

public class IsItemFuelGUIcheckProcedure {
	public static boolean execute(LevelAccessor world, ItemStack itemstack) {
		return !(0 < (world instanceof ServerLevel _levelFV1
				? ResolvableInt.getFromItem(itemstack, DataComponents.COOKING_FUEL, CookingFuel::burnTime, new LootContext.Builder(new LootParams.Builder(_levelFV1).create(LootContextParamSets.EMPTY)).create(Optional.empty()), 0)
				: 0));
	}
}