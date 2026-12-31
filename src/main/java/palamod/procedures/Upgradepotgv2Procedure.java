package palamod.procedures;

import palamod.init.PalamodModItems;

import palamod.PalamodMod;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.InteractionHand;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.Identifier;
import net.minecraft.network.chat.Component;
import net.minecraft.core.registries.Registries;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.BlockPos;
import net.minecraft.advancements.AdvancementProgress;
import net.minecraft.advancements.AdvancementHolder;

public class Upgradepotgv2Procedure {
	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
		if (entity == null)
			return;
		boolean auto_smelt = false;
		double big_hole = 0;
		double Pickaxe_stone_seen = 0;
		double potg_fuel = 0;
		ItemStack main_hand = ItemStack.EMPTY;
		main_hand = (entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).copy();
		if (entity instanceof ServerPlayer _player)
			_player.sendSystemMessage(
					Component.literal((main_hand.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag().getDoubleOr("Pickaxe_stone", 0) + "" + main_hand.isCorrectToolForDrops((world.getBlockState(BlockPos.containing(x, y, z)))))),
					false);
		Pickaxe_stone_seen = main_hand.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag().getDoubleOr("Pickaxe_stone", 0);
		potg_fuel = main_hand.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag().getDoubleOr("potg_fuel", 0);
		if (main_hand.isCorrectToolForDrops((world.getBlockState(BlockPos.containing(x, y, z))))) {
			if (main_hand.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag().getDoubleOr("Pickaxe_stone", 0) >= DbgetneededBlockForPotgProcedure.execute(20)) {
				if (main_hand.getEnchantmentLevel(world.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(ResourceKey.create(Registries.ENCHANTMENT, Identifier.parse("palamod:autosmeltpotg")))) != 0) {
					auto_smelt = true;
				} else if (main_hand.getEnchantmentLevel(world.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(ResourceKey.create(Registries.ENCHANTMENT, Identifier.parse("palamod:bighole")))) != 0) {
					big_hole = main_hand.getEnchantmentLevel(world.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(ResourceKey.create(Registries.ENCHANTMENT, Identifier.parse("palamod:bighole"))));
				}
				if (entity instanceof LivingEntity _entity) {
					ItemStack _setstack13 = new ItemStack(PalamodModItems.PICKAXE_OF_THE_GODS_LV20.get()).copy();
					_setstack13.setCount(1);
					_entity.setItemInHand(InteractionHand.MAIN_HAND, _setstack13);
					if (_entity instanceof Player _player)
						_player.getInventory().setChanged();
				}
				main_hand.enchant(world.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(Enchantments.EFFICIENCY), 5);
				main_hand.enchant(world.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(Enchantments.FORTUNE), 3);
				if (auto_smelt) {
					main_hand.enchant(world.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(ResourceKey.create(Registries.ENCHANTMENT, Identifier.parse("palamod:autosmeltpotg"))), 1);
				} else if (0 < big_hole) {
					main_hand.enchant(world.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(ResourceKey.create(Registries.ENCHANTMENT, Identifier.parse("palamod:bighole"))), (int) big_hole);
				}
				{
					final String _tagName = "Pickaxe_stone";
					final double _tagValue = (Pickaxe_stone_seen + 1);
					CustomData.update(DataComponents.CUSTOM_DATA, main_hand, tag -> tag.putDouble(_tagName, _tagValue));
				}
				{
					final String _tagName = "potg_fuel";
					final double _tagValue = (potg_fuel + 1);
					CustomData.update(DataComponents.CUSTOM_DATA, main_hand, tag -> tag.putDouble(_tagName, _tagValue));
				}
				if (!(entity instanceof ServerPlayer _plr20 && _plr20.level() instanceof ServerLevel _serverLevel20
						&& _plr20.getAdvancements().getOrStartProgress(_serverLevel20.getServer().getAdvancements().get(Identifier.parse("palamod:achmpotg_17new"))).isDone())) {
					if (entity instanceof ServerPlayer _player && _player.level() instanceof ServerLevel _level) {
						AdvancementHolder _adv = _level.getServer().getAdvancements().get(Identifier.parse("palamod:achmpotg_17new"));
						if (_adv != null) {
							AdvancementProgress _ap = _player.getAdvancements().getOrStartProgress(_adv);
							if (!_ap.isDone()) {
								for (String criteria : _ap.getRemainingCriteria())
									_player.getAdvancements().award(_adv, criteria);
							}
						}
					}
				}
				if (!(entity instanceof ServerPlayer _plr22 && _plr22.level() instanceof ServerLevel _serverLevel22
						&& _plr22.getAdvancements().getOrStartProgress(_serverLevel22.getServer().getAdvancements().get(Identifier.parse("palamod:achmpotg_12new"))).isDone())) {
					if (entity instanceof ServerPlayer _player && _player.level() instanceof ServerLevel _level) {
						AdvancementHolder _adv = _level.getServer().getAdvancements().get(Identifier.parse("palamod:achmpotg_12new"));
						if (_adv != null) {
							AdvancementProgress _ap = _player.getAdvancements().getOrStartProgress(_adv);
							if (!_ap.isDone()) {
								for (String criteria : _ap.getRemainingCriteria())
									_player.getAdvancements().award(_adv, criteria);
							}
						}
					}
				}
				if (!(entity instanceof ServerPlayer _plr24 && _plr24.level() instanceof ServerLevel _serverLevel24
						&& _plr24.getAdvancements().getOrStartProgress(_serverLevel24.getServer().getAdvancements().get(Identifier.parse("palamod:achmpotg_20new"))).isDone())) {
					if (entity instanceof ServerPlayer _player && _player.level() instanceof ServerLevel _level) {
						AdvancementHolder _adv = _level.getServer().getAdvancements().get(Identifier.parse("palamod:achmpotg_20new"));
						if (_adv != null) {
							AdvancementProgress _ap = _player.getAdvancements().getOrStartProgress(_adv);
							if (!_ap.isDone()) {
								for (String criteria : _ap.getRemainingCriteria())
									_player.getAdvancements().award(_adv, criteria);
							}
						}
					}
				}
			} else if (main_hand.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag().getDoubleOr("Pickaxe_stone", 0) >= DbgetneededBlockForPotgProcedure.execute(19)) {
				if (main_hand.getEnchantmentLevel(world.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(ResourceKey.create(Registries.ENCHANTMENT, Identifier.parse("palamod:autosmeltpotg")))) != 0) {
					auto_smelt = true;
				} else if (main_hand.getEnchantmentLevel(world.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(ResourceKey.create(Registries.ENCHANTMENT, Identifier.parse("palamod:bighole")))) != 0) {
					big_hole = main_hand.getEnchantmentLevel(world.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(ResourceKey.create(Registries.ENCHANTMENT, Identifier.parse("palamod:bighole"))));
				}
				if (entity instanceof LivingEntity _entity) {
					ItemStack _setstack30 = new ItemStack(PalamodModItems.PICKAXE_OF_THE_GODS_LV19.get()).copy();
					_setstack30.setCount(1);
					_entity.setItemInHand(InteractionHand.MAIN_HAND, _setstack30);
					if (_entity instanceof Player _player)
						_player.getInventory().setChanged();
				}
				{
					final String _tagName = "Pickaxe_stone";
					final double _tagValue = (Pickaxe_stone_seen + 1);
					CustomData.update(DataComponents.CUSTOM_DATA, main_hand, tag -> tag.putDouble(_tagName, _tagValue));
				}
				{
					final String _tagName = "potg_fuel";
					final double _tagValue = (potg_fuel + 1);
					CustomData.update(DataComponents.CUSTOM_DATA, main_hand, tag -> tag.putDouble(_tagName, _tagValue));
				}
				main_hand.enchant(world.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(Enchantments.EFFICIENCY), 5);
				main_hand.enchant(world.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(Enchantments.FORTUNE), 3);
				if (auto_smelt) {
					main_hand.enchant(world.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(ResourceKey.create(Registries.ENCHANTMENT, Identifier.parse("palamod:autosmeltpotg"))), 1);
				} else if (0 < big_hole) {
					main_hand.enchant(world.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(ResourceKey.create(Registries.ENCHANTMENT, Identifier.parse("palamod:bighole"))), (int) big_hole);
				}
				{
					final String _tagName = "Pickaxe_stone";
					final double _tagValue = (Pickaxe_stone_seen + 1);
					CustomData.update(DataComponents.CUSTOM_DATA, main_hand, tag -> tag.putDouble(_tagName, _tagValue));
				}
				if (!(entity instanceof ServerPlayer _plr38 && _plr38.level() instanceof ServerLevel _serverLevel38
						&& _plr38.getAdvancements().getOrStartProgress(_serverLevel38.getServer().getAdvancements().get(Identifier.parse("palamod:achmpotg_12new"))).isDone())) {
					if (entity instanceof ServerPlayer _player && _player.level() instanceof ServerLevel _level) {
						AdvancementHolder _adv = _level.getServer().getAdvancements().get(Identifier.parse("palamod:achmpotg_12new"));
						if (_adv != null) {
							AdvancementProgress _ap = _player.getAdvancements().getOrStartProgress(_adv);
							if (!_ap.isDone()) {
								for (String criteria : _ap.getRemainingCriteria())
									_player.getAdvancements().award(_adv, criteria);
							}
						}
					}
				}
				if (!(entity instanceof ServerPlayer _plr40 && _plr40.level() instanceof ServerLevel _serverLevel40
						&& _plr40.getAdvancements().getOrStartProgress(_serverLevel40.getServer().getAdvancements().get(Identifier.parse("palamod:achmpotg_17new"))).isDone())) {
					if (entity instanceof ServerPlayer _player && _player.level() instanceof ServerLevel _level) {
						AdvancementHolder _adv = _level.getServer().getAdvancements().get(Identifier.parse("palamod:achmpotg_17new"));
						if (_adv != null) {
							AdvancementProgress _ap = _player.getAdvancements().getOrStartProgress(_adv);
							if (!_ap.isDone()) {
								for (String criteria : _ap.getRemainingCriteria())
									_player.getAdvancements().award(_adv, criteria);
							}
						}
					}
				}
			} else if (main_hand.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag().getDoubleOr("Pickaxe_stone", 0) >= DbgetneededBlockForPotgProcedure.execute(18)) {
				if (main_hand.getEnchantmentLevel(world.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(ResourceKey.create(Registries.ENCHANTMENT, Identifier.parse("palamod:autosmeltpotg")))) != 0) {
					auto_smelt = true;
				} else if (main_hand.getEnchantmentLevel(world.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(ResourceKey.create(Registries.ENCHANTMENT, Identifier.parse("palamod:bighole")))) != 0) {
					big_hole = main_hand.getEnchantmentLevel(world.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(ResourceKey.create(Registries.ENCHANTMENT, Identifier.parse("palamod:bighole"))));
				}
				if (entity instanceof LivingEntity _entity) {
					ItemStack _setstack46 = new ItemStack(PalamodModItems.PICKAXE_OF_THE_GODS_LV18.get()).copy();
					_setstack46.setCount(1);
					_entity.setItemInHand(InteractionHand.MAIN_HAND, _setstack46);
					if (_entity instanceof Player _player)
						_player.getInventory().setChanged();
				}
				(entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).enchant(world.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(Enchantments.EFFICIENCY), 5);
				(entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).enchant(world.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(Enchantments.FORTUNE), 3);
				if (auto_smelt) {
					(entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY)
							.enchant(world.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(ResourceKey.create(Registries.ENCHANTMENT, Identifier.parse("palamod:autosmeltpotg"))), 1);
				} else if (0 < big_hole) {
					(entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY)
							.enchant(world.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(ResourceKey.create(Registries.ENCHANTMENT, Identifier.parse("palamod:bighole"))), (int) big_hole);
				}
				{
					final String _tagName = "potg_fuel";
					final double _tagValue = (potg_fuel + 1);
					CustomData.update(DataComponents.CUSTOM_DATA, (entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY), tag -> tag.putDouble(_tagName, _tagValue));
				}
				{
					final String _tagName = "Pickaxe_stone";
					final double _tagValue = (Pickaxe_stone_seen + 1);
					CustomData.update(DataComponents.CUSTOM_DATA, (entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY), tag -> tag.putDouble(_tagName, _tagValue));
				}
				if (!(entity instanceof ServerPlayer _plr59 && _plr59.level() instanceof ServerLevel _serverLevel59
						&& _plr59.getAdvancements().getOrStartProgress(_serverLevel59.getServer().getAdvancements().get(Identifier.parse("palamod:achmpotg_17new"))).isDone())) {
					if (entity instanceof ServerPlayer _player && _player.level() instanceof ServerLevel _level) {
						AdvancementHolder _adv = _level.getServer().getAdvancements().get(Identifier.parse("palamod:achmpotg_17new"));
						if (_adv != null) {
							AdvancementProgress _ap = _player.getAdvancements().getOrStartProgress(_adv);
							if (!_ap.isDone()) {
								for (String criteria : _ap.getRemainingCriteria())
									_player.getAdvancements().award(_adv, criteria);
							}
						}
					}
				}
				if (!(entity instanceof ServerPlayer _plr61 && _plr61.level() instanceof ServerLevel _serverLevel61
						&& _plr61.getAdvancements().getOrStartProgress(_serverLevel61.getServer().getAdvancements().get(Identifier.parse("palamod:achmpotg_12new"))).isDone())) {
					if (entity instanceof ServerPlayer _player && _player.level() instanceof ServerLevel _level) {
						AdvancementHolder _adv = _level.getServer().getAdvancements().get(Identifier.parse("palamod:achmpotg_12new"));
						if (_adv != null) {
							AdvancementProgress _ap = _player.getAdvancements().getOrStartProgress(_adv);
							if (!_ap.isDone()) {
								for (String criteria : _ap.getRemainingCriteria())
									_player.getAdvancements().award(_adv, criteria);
							}
						}
					}
				}
			} else if ((entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag().getDoubleOr("Pickaxe_stone", 0) >= DbgetneededBlockForPotgProcedure
					.execute(17)) {
				if ((entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY)
						.getEnchantmentLevel(world.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(ResourceKey.create(Registries.ENCHANTMENT, Identifier.parse("palamod:autosmeltpotg")))) != 0) {
					auto_smelt = true;
				} else if ((entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY)
						.getEnchantmentLevel(world.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(ResourceKey.create(Registries.ENCHANTMENT, Identifier.parse("palamod:bighole")))) != 0) {
					big_hole = (entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY)
							.getEnchantmentLevel(world.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(ResourceKey.create(Registries.ENCHANTMENT, Identifier.parse("palamod:bighole"))));
				}
				if (entity instanceof LivingEntity _entity) {
					ItemStack _setstack71 = new ItemStack(PalamodModItems.PICKAXE_OF_THE_GODS_LV17.get()).copy();
					_setstack71.setCount(1);
					_entity.setItemInHand(InteractionHand.MAIN_HAND, _setstack71);
					if (_entity instanceof Player _player)
						_player.getInventory().setChanged();
				}
				(entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).enchant(world.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(Enchantments.EFFICIENCY), 5);
				(entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).enchant(world.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(Enchantments.FORTUNE), 3);
				{
					final String _tagName = "potg_fuel";
					final double _tagValue = (potg_fuel + 1);
					CustomData.update(DataComponents.CUSTOM_DATA, (entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY), tag -> tag.putDouble(_tagName, _tagValue));
				}
				{
					final String _tagName = "Pickaxe_stone";
					final double _tagValue = (Pickaxe_stone_seen + 1);
					CustomData.update(DataComponents.CUSTOM_DATA, (entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY), tag -> tag.putDouble(_tagName, _tagValue));
				}
				if (auto_smelt) {
					(entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY)
							.enchant(world.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(ResourceKey.create(Registries.ENCHANTMENT, Identifier.parse("palamod:autosmeltpotg"))), 1);
				} else if (0 < big_hole) {
					(entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY)
							.enchant(world.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(ResourceKey.create(Registries.ENCHANTMENT, Identifier.parse("palamod:bighole"))), (int) big_hole);
				}
				{
					final String _tagName = "Pickaxe_stone";
					final double _tagValue = (Pickaxe_stone_seen + 1);
					CustomData.update(DataComponents.CUSTOM_DATA, (entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY), tag -> tag.putDouble(_tagName, _tagValue));
				}
				if (!(entity instanceof ServerPlayer _plr86 && _plr86.level() instanceof ServerLevel _serverLevel86
						&& _plr86.getAdvancements().getOrStartProgress(_serverLevel86.getServer().getAdvancements().get(Identifier.parse("palamod:achmpotg_17new"))).isDone())) {
					if (entity instanceof ServerPlayer _player && _player.level() instanceof ServerLevel _level) {
						AdvancementHolder _adv = _level.getServer().getAdvancements().get(Identifier.parse("palamod:achmpotg_17new"));
						if (_adv != null) {
							AdvancementProgress _ap = _player.getAdvancements().getOrStartProgress(_adv);
							if (!_ap.isDone()) {
								for (String criteria : _ap.getRemainingCriteria())
									_player.getAdvancements().award(_adv, criteria);
							}
						}
					}
				}
				if (!(entity instanceof ServerPlayer _plr88 && _plr88.level() instanceof ServerLevel _serverLevel88
						&& _plr88.getAdvancements().getOrStartProgress(_serverLevel88.getServer().getAdvancements().get(Identifier.parse("palamod:achmpotg_12new"))).isDone())) {
					if (entity instanceof ServerPlayer _player && _player.level() instanceof ServerLevel _level) {
						AdvancementHolder _adv = _level.getServer().getAdvancements().get(Identifier.parse("palamod:achmpotg_12new"));
						if (_adv != null) {
							AdvancementProgress _ap = _player.getAdvancements().getOrStartProgress(_adv);
							if (!_ap.isDone()) {
								for (String criteria : _ap.getRemainingCriteria())
									_player.getAdvancements().award(_adv, criteria);
							}
						}
					}
				}
			} else if ((entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag().getDoubleOr("Pickaxe_stone", 0) >= DbgetneededBlockForPotgProcedure
					.execute(16)) {
				if (entity instanceof LivingEntity _entity) {
					ItemStack _setstack92 = new ItemStack(PalamodModItems.PICKAXE_OF_THE_GODS_LV16.get()).copy();
					_setstack92.setCount(1);
					_entity.setItemInHand(InteractionHand.MAIN_HAND, _setstack92);
					if (_entity instanceof Player _player)
						_player.getInventory().setChanged();
				}
				(entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).enchant(world.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(Enchantments.EFFICIENCY), 5);
				(entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).enchant(world.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(Enchantments.FORTUNE), 3);
				{
					final String _tagName = "potg_fuel";
					final double _tagValue = (potg_fuel + 1);
					CustomData.update(DataComponents.CUSTOM_DATA, (entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY), tag -> tag.putDouble(_tagName, _tagValue));
				}
				{
					final String _tagName = "Pickaxe_stone";
					final double _tagValue = (Pickaxe_stone_seen + 1);
					CustomData.update(DataComponents.CUSTOM_DATA, (entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY), tag -> tag.putDouble(_tagName, _tagValue));
				}
				if (!(entity instanceof ServerPlayer _plr101 && _plr101.level() instanceof ServerLevel _serverLevel101
						&& _plr101.getAdvancements().getOrStartProgress(_serverLevel101.getServer().getAdvancements().get(Identifier.parse("palamod:achmpotg_12new"))).isDone())) {
					if (entity instanceof ServerPlayer _player && _player.level() instanceof ServerLevel _level) {
						AdvancementHolder _adv = _level.getServer().getAdvancements().get(Identifier.parse("palamod:achmpotg_12new"));
						if (_adv != null) {
							AdvancementProgress _ap = _player.getAdvancements().getOrStartProgress(_adv);
							if (!_ap.isDone()) {
								for (String criteria : _ap.getRemainingCriteria())
									_player.getAdvancements().award(_adv, criteria);
							}
						}
					}
				}
			} else if ((entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag().getDoubleOr("Pickaxe_stone", 0) >= DbgetneededBlockForPotgProcedure
					.execute(15)) {
				if (entity instanceof LivingEntity _entity) {
					ItemStack _setstack105 = new ItemStack(PalamodModItems.PICKAXE_OF_THE_GODS_LV15.get()).copy();
					_setstack105.setCount(1);
					_entity.setItemInHand(InteractionHand.MAIN_HAND, _setstack105);
					if (_entity instanceof Player _player)
						_player.getInventory().setChanged();
				}
				(entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).enchant(world.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(Enchantments.EFFICIENCY), 5);
				(entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).enchant(world.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(Enchantments.FORTUNE), 2);
				{
					final String _tagName = "Pickaxe_stone";
					final double _tagValue = (Pickaxe_stone_seen + 1);
					CustomData.update(DataComponents.CUSTOM_DATA, (entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY), tag -> tag.putDouble(_tagName, _tagValue));
				}
				if (!(entity instanceof ServerPlayer _plr112 && _plr112.level() instanceof ServerLevel _serverLevel112
						&& _plr112.getAdvancements().getOrStartProgress(_serverLevel112.getServer().getAdvancements().get(Identifier.parse("palamod:achmpotg_12new"))).isDone())) {
					if (entity instanceof ServerPlayer _player && _player.level() instanceof ServerLevel _level) {
						AdvancementHolder _adv = _level.getServer().getAdvancements().get(Identifier.parse("palamod:achmpotg_12new"));
						if (_adv != null) {
							AdvancementProgress _ap = _player.getAdvancements().getOrStartProgress(_adv);
							if (!_ap.isDone()) {
								for (String criteria : _ap.getRemainingCriteria())
									_player.getAdvancements().award(_adv, criteria);
							}
						}
					}
				}
			} else if ((entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag().getDoubleOr("Pickaxe_stone", 0) >= DbgetneededBlockForPotgProcedure
					.execute(14)) {
				if (entity instanceof LivingEntity _entity) {
					ItemStack _setstack116 = new ItemStack(PalamodModItems.PICKAXE_OF_THE_GODS_LV14.get()).copy();
					_setstack116.setCount(1);
					_entity.setItemInHand(InteractionHand.MAIN_HAND, _setstack116);
					if (_entity instanceof Player _player)
						_player.getInventory().setChanged();
				}
				(entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).enchant(world.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(Enchantments.EFFICIENCY), 5);
				(entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).enchant(world.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(Enchantments.FORTUNE), 1);
				{
					final String _tagName = "Pickaxe_stone";
					final double _tagValue = (Pickaxe_stone_seen + 1);
					CustomData.update(DataComponents.CUSTOM_DATA, (entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY), tag -> tag.putDouble(_tagName, _tagValue));
				}
				if (!(entity instanceof ServerPlayer _plr123 && _plr123.level() instanceof ServerLevel _serverLevel123
						&& _plr123.getAdvancements().getOrStartProgress(_serverLevel123.getServer().getAdvancements().get(Identifier.parse("palamod:achmpotg_12new"))).isDone())) {
					if (entity instanceof ServerPlayer _player && _player.level() instanceof ServerLevel _level) {
						AdvancementHolder _adv = _level.getServer().getAdvancements().get(Identifier.parse("palamod:achmpotg_12new"));
						if (_adv != null) {
							AdvancementProgress _ap = _player.getAdvancements().getOrStartProgress(_adv);
							if (!_ap.isDone()) {
								for (String criteria : _ap.getRemainingCriteria())
									_player.getAdvancements().award(_adv, criteria);
							}
						}
					}
				}
			} else if ((entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag().getDoubleOr("Pickaxe_stone", 0) >= DbgetneededBlockForPotgProcedure
					.execute(13)) {
				if (entity instanceof LivingEntity _entity) {
					ItemStack _setstack127 = new ItemStack(PalamodModItems.PICKAXE_OF_THE_GODS_LV13.get()).copy();
					_setstack127.setCount(1);
					_entity.setItemInHand(InteractionHand.MAIN_HAND, _setstack127);
					if (_entity instanceof Player _player)
						_player.getInventory().setChanged();
				}
				(entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).enchant(world.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(Enchantments.EFFICIENCY), 5);
				{
					final String _tagName = "Pickaxe_stone";
					final double _tagValue = (Pickaxe_stone_seen + 1);
					CustomData.update(DataComponents.CUSTOM_DATA, (entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY), tag -> tag.putDouble(_tagName, _tagValue));
				}
				if (!(entity instanceof ServerPlayer _plr132 && _plr132.level() instanceof ServerLevel _serverLevel132
						&& _plr132.getAdvancements().getOrStartProgress(_serverLevel132.getServer().getAdvancements().get(Identifier.parse("palamod:achmpotg_12new"))).isDone())) {
					if (entity instanceof ServerPlayer _player && _player.level() instanceof ServerLevel _level) {
						AdvancementHolder _adv = _level.getServer().getAdvancements().get(Identifier.parse("palamod:achmpotg_12new"));
						if (_adv != null) {
							AdvancementProgress _ap = _player.getAdvancements().getOrStartProgress(_adv);
							if (!_ap.isDone()) {
								for (String criteria : _ap.getRemainingCriteria())
									_player.getAdvancements().award(_adv, criteria);
							}
						}
					}
				}
			} else if ((entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag().getDoubleOr("Pickaxe_stone", 0) >= DbgetneededBlockForPotgProcedure
					.execute(12)) {
				if (entity instanceof LivingEntity _entity) {
					ItemStack _setstack136 = new ItemStack(PalamodModItems.PICKAXE_OF_THE_GODS_LV12.get()).copy();
					_setstack136.setCount(1);
					_entity.setItemInHand(InteractionHand.MAIN_HAND, _setstack136);
					if (_entity instanceof Player _player)
						_player.getInventory().setChanged();
				}
				(entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).enchant(world.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(Enchantments.EFFICIENCY), 4);
				{
					final String _tagName = "Pickaxe_stone";
					final double _tagValue = (Pickaxe_stone_seen + 1);
					CustomData.update(DataComponents.CUSTOM_DATA, (entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY), tag -> tag.putDouble(_tagName, _tagValue));
				}
				if (!(entity instanceof ServerPlayer _plr141 && _plr141.level() instanceof ServerLevel _serverLevel141
						&& _plr141.getAdvancements().getOrStartProgress(_serverLevel141.getServer().getAdvancements().get(Identifier.parse("palamod:achmpotg_12new"))).isDone())) {
					if (entity instanceof ServerPlayer _player && _player.level() instanceof ServerLevel _level) {
						AdvancementHolder _adv = _level.getServer().getAdvancements().get(Identifier.parse("palamod:achmpotg_12new"));
						if (_adv != null) {
							AdvancementProgress _ap = _player.getAdvancements().getOrStartProgress(_adv);
							if (!_ap.isDone()) {
								for (String criteria : _ap.getRemainingCriteria())
									_player.getAdvancements().award(_adv, criteria);
							}
						}
					}
				}
			} else if ((entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag().getDoubleOr("Pickaxe_stone", 0) >= DbgetneededBlockForPotgProcedure
					.execute(11)) {
				if (entity instanceof LivingEntity _entity) {
					ItemStack _setstack145 = new ItemStack(PalamodModItems.PICKAXE_OF_THE_GODS_LV11.get()).copy();
					_setstack145.setCount(1);
					_entity.setItemInHand(InteractionHand.MAIN_HAND, _setstack145);
					if (_entity instanceof Player _player)
						_player.getInventory().setChanged();
				}
				(entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).enchant(world.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(Enchantments.EFFICIENCY), 3);
				{
					final String _tagName = "Pickaxe_stone";
					final double _tagValue = (Pickaxe_stone_seen + 1);
					CustomData.update(DataComponents.CUSTOM_DATA, (entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY), tag -> tag.putDouble(_tagName, _tagValue));
				}
			} else if ((entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag().getDoubleOr("Pickaxe_stone", 0) >= DbgetneededBlockForPotgProcedure
					.execute(10)) {
				if (entity instanceof LivingEntity _entity) {
					ItemStack _setstack152 = new ItemStack(PalamodModItems.PICKAXE_OF_THE_GODS_LV10.get()).copy();
					_setstack152.setCount(1);
					_entity.setItemInHand(InteractionHand.MAIN_HAND, _setstack152);
					if (_entity instanceof Player _player)
						_player.getInventory().setChanged();
				}
				(entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).enchant(world.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(Enchantments.EFFICIENCY), 2);
				{
					final String _tagName = "Pickaxe_stone";
					final double _tagValue = (Pickaxe_stone_seen + 1);
					CustomData.update(DataComponents.CUSTOM_DATA, (entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY), tag -> tag.putDouble(_tagName, _tagValue));
				}
			} else if ((entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag().getDoubleOr("Pickaxe_stone", 0) >= DbgetneededBlockForPotgProcedure
					.execute(9)) {
				if (entity instanceof LivingEntity _entity) {
					ItemStack _setstack159 = new ItemStack(PalamodModItems.PICKAXE_OF_THE_GODS_LV9.get()).copy();
					_setstack159.setCount(1);
					_entity.setItemInHand(InteractionHand.MAIN_HAND, _setstack159);
					if (_entity instanceof Player _player)
						_player.getInventory().setChanged();
				}
				(entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).enchant(world.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(Enchantments.EFFICIENCY), 1);
				{
					final String _tagName = "Pickaxe_stone";
					final double _tagValue = (Pickaxe_stone_seen + 1);
					CustomData.update(DataComponents.CUSTOM_DATA, (entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY), tag -> tag.putDouble(_tagName, _tagValue));
				}
			} else if ((entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag().getDoubleOr("Pickaxe_stone", 0) >= DbgetneededBlockForPotgProcedure
					.execute(8)) {
				if (entity instanceof LivingEntity _entity) {
					ItemStack _setstack166 = new ItemStack(PalamodModItems.PICKAXE_OF_THE_GODS_LV8.get()).copy();
					_setstack166.setCount(1);
					_entity.setItemInHand(InteractionHand.MAIN_HAND, _setstack166);
					if (_entity instanceof Player _player)
						_player.getInventory().setChanged();
				}
				{
					final String _tagName = "Pickaxe_stone";
					final double _tagValue = (Pickaxe_stone_seen + 1);
					CustomData.update(DataComponents.CUSTOM_DATA, (entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY), tag -> tag.putDouble(_tagName, _tagValue));
				}
			} else if ((entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag().getDoubleOr("Pickaxe_stone", 0) >= DbgetneededBlockForPotgProcedure
					.execute(7)) {
				if (entity instanceof LivingEntity _entity) {
					ItemStack _setstack171 = new ItemStack(PalamodModItems.PICKAXE_OF_THE_GODS_LV7.get()).copy();
					_setstack171.setCount(1);
					_entity.setItemInHand(InteractionHand.MAIN_HAND, _setstack171);
					if (_entity instanceof Player _player)
						_player.getInventory().setChanged();
				}
				{
					final String _tagName = "Pickaxe_stone";
					final double _tagValue = (Pickaxe_stone_seen + 1);
					CustomData.update(DataComponents.CUSTOM_DATA, (entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY), tag -> tag.putDouble(_tagName, _tagValue));
				}
			} else if ((entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag().getDoubleOr("Pickaxe_stone", 0) >= DbgetneededBlockForPotgProcedure
					.execute(6)) {
				if (entity instanceof LivingEntity _entity) {
					ItemStack _setstack176 = new ItemStack(PalamodModItems.PICKAXE_OF_THE_GODS_LV6.get()).copy();
					_setstack176.setCount(1);
					_entity.setItemInHand(InteractionHand.MAIN_HAND, _setstack176);
					if (_entity instanceof Player _player)
						_player.getInventory().setChanged();
				}
				{
					final String _tagName = "Pickaxe_stone";
					final double _tagValue = (Pickaxe_stone_seen + 1);
					CustomData.update(DataComponents.CUSTOM_DATA, (entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY), tag -> tag.putDouble(_tagName, _tagValue));
				}
			} else if ((entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag().getDoubleOr("Pickaxe_stone", 0) >= DbgetneededBlockForPotgProcedure
					.execute(5)) {
				if (entity instanceof LivingEntity _entity) {
					ItemStack _setstack181 = new ItemStack(PalamodModItems.PICKAXE_OF_THE_GODS_LV5.get()).copy();
					_setstack181.setCount(1);
					_entity.setItemInHand(InteractionHand.MAIN_HAND, _setstack181);
					if (_entity instanceof Player _player)
						_player.getInventory().setChanged();
				}
				{
					final String _tagName = "Pickaxe_stone";
					final double _tagValue = (Pickaxe_stone_seen + 1);
					CustomData.update(DataComponents.CUSTOM_DATA, (entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY), tag -> tag.putDouble(_tagName, _tagValue));
				}
			} else if ((entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag().getDoubleOr("Pickaxe_stone", 0) >= DbgetneededBlockForPotgProcedure
					.execute(4)) {
				if (entity instanceof LivingEntity _entity) {
					ItemStack _setstack186 = new ItemStack(PalamodModItems.PICKAXE_OF_THE_GODS_LV4.get()).copy();
					_setstack186.setCount(1);
					_entity.setItemInHand(InteractionHand.MAIN_HAND, _setstack186);
					if (_entity instanceof Player _player)
						_player.getInventory().setChanged();
				}
				{
					final String _tagName = "Pickaxe_stone";
					final double _tagValue = (Pickaxe_stone_seen + 1);
					CustomData.update(DataComponents.CUSTOM_DATA, (entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY), tag -> tag.putDouble(_tagName, _tagValue));
				}
			} else if ((entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag().getDoubleOr("Pickaxe_stone", 0) >= DbgetneededBlockForPotgProcedure
					.execute(3)) {
				if (entity instanceof LivingEntity _entity) {
					ItemStack _setstack191 = new ItemStack(PalamodModItems.PICKAXE_OF_THE_GODS_LV3.get()).copy();
					_setstack191.setCount(1);
					_entity.setItemInHand(InteractionHand.MAIN_HAND, _setstack191);
					if (_entity instanceof Player _player)
						_player.getInventory().setChanged();
				}
				{
					final String _tagName = "Pickaxe_stone";
					final double _tagValue = (Pickaxe_stone_seen + 1);
					CustomData.update(DataComponents.CUSTOM_DATA, (entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY), tag -> tag.putDouble(_tagName, _tagValue));
				}
			} else if ((entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag().getDoubleOr("Pickaxe_stone", 0) >= DbgetneededBlockForPotgProcedure
					.execute(2)) {
				if (entity instanceof LivingEntity _entity) {
					ItemStack _setstack196 = new ItemStack(PalamodModItems.PICKAXE_OF_THE_GODS_LV2.get()).copy();
					_setstack196.setCount(1);
					_entity.setItemInHand(InteractionHand.MAIN_HAND, _setstack196);
					if (_entity instanceof Player _player)
						_player.getInventory().setChanged();
				}
				{
					final String _tagName = "Pickaxe_stone";
					final double _tagValue = (Pickaxe_stone_seen + 1);
					CustomData.update(DataComponents.CUSTOM_DATA, (entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY), tag -> tag.putDouble(_tagName, _tagValue));
				}
			} else {
				PalamodMod.LOGGER.debug("+1potg");
				{
					final String _tagName = "Pickaxe_stone";
					final double _tagValue = ((entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag().getDoubleOr("Pickaxe_stone", 0) + 1);
					CustomData.update(DataComponents.CUSTOM_DATA, (entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY), tag -> tag.putDouble(_tagName, _tagValue));
				}
			}
		}
		PotgenchantProcedure.execute(world, x, y, z, entity);
	}
}