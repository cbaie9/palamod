package palamod.procedures;

import palamod.init.PalamodModItems;

import net.neoforged.neoforge.event.level.block.BreakBlockEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.bus.api.Event;

import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.item.crafting.SingleRecipeInput;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.BlockTags;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.Identifier;
import net.minecraft.core.registries.Registries;
import net.minecraft.core.Direction;
import net.minecraft.core.BlockPos;

import javax.annotation.Nullable;

@EventBusSubscriber
public class HammersmeltProcedure {
	@SubscribeEvent
	public static void onBlockBreak(BreakBlockEvent event) {
		execute(event, event.getLevel(), event.getPos().getX(), event.getPos().getY(), event.getPos().getZ(), event.getPlayer());
	}

	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
		execute(null, world, x, y, z, entity);
	}

	private static void execute(@Nullable Event event, LevelAccessor world, double x, double y, double z, Entity entity) {
		if (entity == null)
			return;
		String tag = "";
		boolean removeBlock = false;
		double i = 0;
		double j = 0;
		double nloop = 0;
		double block_x = 0;
		double block_y = 0;
		double block_z = 0;
		ItemStack smelting_result = ItemStack.EMPTY;
		BlockState block = Blocks.AIR.defaultBlockState();
		if ((entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).is(ItemTags.create(Identifier.parse("palamod:hammer_smelt_extented")))) {
			tag = "mineable/pickaxe";
			i = -1;
			for (int _i1 = 0; _i1 < 3; _i1++) {
				j = -1;
				for (int _i2 = 0; _i2 < 3; _i2++) {
					if (i != 0 || j != 0) {
						if (entity.getXRot() > 40 || entity.getXRot() < -40) {
							block_x = x + i;
							block_y = y;
							block_z = z + j;
						} else if ((entity.getDirection()).getAxis() == Direction.Axis.Z) {
							block_x = x + i;
							block_y = y + j;
							block_z = z;
						} else if ((entity.getDirection()).getAxis() == Direction.Axis.X) {
							block_x = x;
							block_y = y + j;
							block_z = z + i;
						}
					} else {
						block_x = x;
						block_y = y;
						block_z = z;
					}
					block = (world.getBlockState(BlockPos.containing(block_x, block_y, block_z)));
					if (block.is(BlockTags.create(Identifier.parse((tag).toLowerCase(java.util.Locale.ENGLISH))))) {
						if (new ItemStack(PalamodModItems.PALADIUM_HAMMER.get()).isCorrectToolForDrops(block) == true) {
							smelting_result = (getItemStackSmeltingResult(world, (new ItemStack(block.getBlock())))).copy();
							if (!(smelting_result.getItem() == Blocks.AIR.asItem()) && (entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY)
									.getEnchantmentLevel(world.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(ResourceKey.create(Registries.ENCHANTMENT, Identifier.parse("palamod:smelt")))) != 0) {
								for (int _i3 = 0; _i3 < (int) GetFortuneBonusAmountProcedure.execute((entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY)
										.getEnchantmentLevel(world.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(ResourceKey.create(Registries.ENCHANTMENT, Identifier.parse("palamod:hammer_fortune"))))); _i3++) {
									if (world instanceof ServerLevel _level) {
										ItemEntity entityToSpawn = new ItemEntity(_level, (block_x + 0.5), (block_y + 0.5), (block_z + 0.5), smelting_result);
										entityToSpawn.setPickUpDelay(10);
										_level.addFreshEntity(entityToSpawn);
									}
								}
								removeBlock = true;
							} else {
								removeBlock = false;
							}
							if (removeBlock == true) {
								world.destroyBlock(BlockPos.containing(block_x, block_y, block_z), false);
							} else {
								if (i != 0 || j != 0) {
									ForturneprocessoredropProcedure.execute(world, block_x, block_y, block_z, entity);
								}
								{
									BlockPos _pos = BlockPos.containing(block_x, block_y, block_z);
									Block.dropResources(world.getBlockState(_pos), world, BlockPos.containing(block_x, block_y, block_z), null);
									world.destroyBlock(_pos, false);
								}
							}
						}
					}
					j = j + 1;
				}
				i = i + 1;
			}
		}
	}

	private static ItemStack getItemStackSmeltingResult(LevelAccessor level, ItemStack input) {
		SingleRecipeInput recipeInput = new SingleRecipeInput(input);
		if (level instanceof ServerLevel serverLevel) {
			return serverLevel.recipeAccess().getRecipeFor(RecipeType.SMELTING, recipeInput, serverLevel).map(recipe -> recipe.value().assemble(recipeInput).copy()).orElse(ItemStack.EMPTY);
		}
		return ItemStack.EMPTY;
	}
}