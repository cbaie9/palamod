package palamod.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.item.crafting.SingleRecipeInput;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.item.ItemStack;
import net.minecraft.server.level.ServerLevel;

public class CanPutItemInsideFurnaceProcedure {
	public static boolean execute(LevelAccessor world, ItemStack itemstack) {
		return !(world instanceof ServerLevel _level1 && _level1.recipeAccess().getRecipeFor(RecipeType.SMELTING, new SingleRecipeInput(itemstack), _level1).isPresent());
	}
}