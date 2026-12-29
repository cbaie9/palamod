/*
 *	MCreator note: This file will be REGENERATED on each build.
 */
package palamod.init;

import net.neoforged.neoforge.event.ModifyDefaultComponentsEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;

import net.minecraft.world.level.storage.loot.providers.number.floats.ContextFloatProviders;
import net.minecraft.world.item.component.CookingFuel;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.Identifier;
import net.minecraft.core.registries.Registries;
import net.minecraft.core.component.DataComponents;

@EventBusSubscriber
public class PalamodModFuels {
	@SubscribeEvent
	public static void modifyItemComponents(ModifyDefaultComponentsEvent event) {
		event.modify(PalamodModBlocks.JACARANDA_PLANKS.get().asItem(), (builder, _, _) -> builder.set(DataComponents.COOKING_FUEL,
				new CookingFuel(ResourceKey.create(Registries.CONTEXT_INT_PROVIDER, Identifier.fromNamespaceAndPath("palamod", "fuel/jacarandaplankfuel")), ContextFloatProviders.COOKING_DEFAULT_SPEED_MULTIPLIER)));
		event.modify(PalamodModBlocks.JACARANDA_STAIRS.get().asItem(), (builder, _, _) -> builder.set(DataComponents.COOKING_FUEL,
				new CookingFuel(ResourceKey.create(Registries.CONTEXT_INT_PROVIDER, Identifier.fromNamespaceAndPath("palamod", "fuel/jacarandastairsfuel")), ContextFloatProviders.COOKING_DEFAULT_SPEED_MULTIPLIER)));
		event.modify(PalamodModBlocks.JACARANDA_SLAB.get().asItem(), (builder, _, _) -> builder.set(DataComponents.COOKING_FUEL,
				new CookingFuel(ResourceKey.create(Registries.CONTEXT_INT_PROVIDER, Identifier.fromNamespaceAndPath("palamod", "fuel/jacarandaslabfuel")), ContextFloatProviders.COOKING_DEFAULT_SPEED_MULTIPLIER)));
		event.modify(PalamodModBlocks.JACARANDA_LOG.get().asItem(), (builder, _, _) -> builder.set(DataComponents.COOKING_FUEL,
				new CookingFuel(ResourceKey.create(Registries.CONTEXT_INT_PROVIDER, Identifier.fromNamespaceAndPath("palamod", "fuel/jacarandalogfuel")), ContextFloatProviders.COOKING_DEFAULT_SPEED_MULTIPLIER)));
		event.modify(PalamodModBlocks.JACARANDA_WOOD.get().asItem(), (builder, _, _) -> builder.set(DataComponents.COOKING_FUEL,
				new CookingFuel(ResourceKey.create(Registries.CONTEXT_INT_PROVIDER, Identifier.fromNamespaceAndPath("palamod", "fuel/jacarandawoodfuel")), ContextFloatProviders.COOKING_DEFAULT_SPEED_MULTIPLIER)));
		event.modify(PalamodModBlocks.OSTRYA_WOOD_PLANKS.get().asItem(), (builder, _, _) -> builder.set(DataComponents.COOKING_FUEL,
				new CookingFuel(ResourceKey.create(Registries.CONTEXT_INT_PROVIDER, Identifier.fromNamespaceAndPath("palamod", "fuel/ostryaplankfuel")), ContextFloatProviders.COOKING_DEFAULT_SPEED_MULTIPLIER)));
		event.modify(PalamodModBlocks.OSTRYA_WOOD_STAIRS.get().asItem(), (builder, _, _) -> builder.set(DataComponents.COOKING_FUEL,
				new CookingFuel(ResourceKey.create(Registries.CONTEXT_INT_PROVIDER, Identifier.fromNamespaceAndPath("palamod", "fuel/ostryastairsfuel")), ContextFloatProviders.COOKING_DEFAULT_SPEED_MULTIPLIER)));
		event.modify(PalamodModBlocks.OSTRYA_WOOD_SLAB.get().asItem(), (builder, _, _) -> builder.set(DataComponents.COOKING_FUEL,
				new CookingFuel(ResourceKey.create(Registries.CONTEXT_INT_PROVIDER, Identifier.fromNamespaceAndPath("palamod", "fuel/ostryaslabfuel")), ContextFloatProviders.COOKING_DEFAULT_SPEED_MULTIPLIER)));
		event.modify(PalamodModBlocks.JUDEECERCIS_PLANKS.get().asItem(), (builder, _, _) -> builder.set(DataComponents.COOKING_FUEL,
				new CookingFuel(ResourceKey.create(Registries.CONTEXT_INT_PROVIDER, Identifier.fromNamespaceAndPath("palamod", "fuel/judeecercisplankfuel")), ContextFloatProviders.COOKING_DEFAULT_SPEED_MULTIPLIER)));
		event.modify(PalamodModBlocks.JUDEECERCIS_STAIRS.get().asItem(), (builder, _, _) -> builder.set(DataComponents.COOKING_FUEL,
				new CookingFuel(ResourceKey.create(Registries.CONTEXT_INT_PROVIDER, Identifier.fromNamespaceAndPath("palamod", "fuel/judeecercisstairsfuel")), ContextFloatProviders.COOKING_DEFAULT_SPEED_MULTIPLIER)));
		event.modify(PalamodModBlocks.JUDEECERCIS_SLAB.get().asItem(), (builder, _, _) -> builder.set(DataComponents.COOKING_FUEL,
				new CookingFuel(ResourceKey.create(Registries.CONTEXT_INT_PROVIDER, Identifier.fromNamespaceAndPath("palamod", "fuel/judeecercisslabfuel")), ContextFloatProviders.COOKING_DEFAULT_SPEED_MULTIPLIER)));
		event.modify(PalamodModBlocks.ERABLE_LOG.get().asItem(), (builder, _, _) -> builder.set(DataComponents.COOKING_FUEL,
				new CookingFuel(ResourceKey.create(Registries.CONTEXT_INT_PROVIDER, Identifier.fromNamespaceAndPath("palamod", "fuel/judeecercislogfuel")), ContextFloatProviders.COOKING_DEFAULT_SPEED_MULTIPLIER)));
		event.modify(PalamodModBlocks.ERABLE_PLANKS.get().asItem(), (builder, _, _) -> builder.set(DataComponents.COOKING_FUEL,
				new CookingFuel(ResourceKey.create(Registries.CONTEXT_INT_PROVIDER, Identifier.fromNamespaceAndPath("palamod", "fuel/erableplanksfuel")), ContextFloatProviders.COOKING_DEFAULT_SPEED_MULTIPLIER)));
		event.modify(PalamodModBlocks.ERABLE_STAIRS.get().asItem(), (builder, _, _) -> builder.set(DataComponents.COOKING_FUEL,
				new CookingFuel(ResourceKey.create(Registries.CONTEXT_INT_PROVIDER, Identifier.fromNamespaceAndPath("palamod", "fuel/erablestairsfuel")), ContextFloatProviders.COOKING_DEFAULT_SPEED_MULTIPLIER)));
		event.modify(PalamodModBlocks.ERABLE_SLAB.get().asItem(), (builder, _, _) -> builder.set(DataComponents.COOKING_FUEL,
				new CookingFuel(ResourceKey.create(Registries.CONTEXT_INT_PROVIDER, Identifier.fromNamespaceAndPath("palamod", "fuel/erableslabfuel")), ContextFloatProviders.COOKING_DEFAULT_SPEED_MULTIPLIER)));
		event.modify(PalamodModBlocks.ERABLE_WOOD.get().asItem(), (builder, _, _) -> builder.set(DataComponents.COOKING_FUEL,
				new CookingFuel(ResourceKey.create(Registries.CONTEXT_INT_PROVIDER, Identifier.fromNamespaceAndPath("palamod", "fuel/erablelogfuel")), ContextFloatProviders.COOKING_DEFAULT_SPEED_MULTIPLIER)));
		event.modify(PalamodModBlocks.ERABLE_FENCE.get().asItem(), (builder, _, _) -> builder.set(DataComponents.COOKING_FUEL,
				new CookingFuel(ResourceKey.create(Registries.CONTEXT_INT_PROVIDER, Identifier.fromNamespaceAndPath("palamod", "fuel/erablefencefuel")), ContextFloatProviders.COOKING_DEFAULT_SPEED_MULTIPLIER)));
		event.modify(PalamodModBlocks.ERABLE_FENCE_GATE.get().asItem(), (builder, _, _) -> builder.set(DataComponents.COOKING_FUEL,
				new CookingFuel(ResourceKey.create(Registries.CONTEXT_INT_PROVIDER, Identifier.fromNamespaceAndPath("palamod", "fuel/erablefencegatefuel")), ContextFloatProviders.COOKING_DEFAULT_SPEED_MULTIPLIER)));
		event.modify(PalamodModBlocks.ERABLE_LEAVES.get().asItem(), (builder, _, _) -> builder.set(DataComponents.COOKING_FUEL,
				new CookingFuel(ResourceKey.create(Registries.CONTEXT_INT_PROVIDER, Identifier.fromNamespaceAndPath("palamod", "fuel/erableleavefuel")), ContextFloatProviders.COOKING_DEFAULT_SPEED_MULTIPLIER)));
		event.modify(PalamodModBlocks.JUDEECERCIS_FENCE_GATE.get().asItem(), (builder, _, _) -> builder.set(DataComponents.COOKING_FUEL,
				new CookingFuel(ResourceKey.create(Registries.CONTEXT_INT_PROVIDER, Identifier.fromNamespaceAndPath("palamod", "fuel/judeecercisfencegatefuel")), ContextFloatProviders.COOKING_DEFAULT_SPEED_MULTIPLIER)));
		event.modify(PalamodModBlocks.JUDEECERCIS_FENCE.get().asItem(), (builder, _, _) -> builder.set(DataComponents.COOKING_FUEL,
				new CookingFuel(ResourceKey.create(Registries.CONTEXT_INT_PROVIDER, Identifier.fromNamespaceAndPath("palamod", "fuel/judeecercisfencefuel")), ContextFloatProviders.COOKING_DEFAULT_SPEED_MULTIPLIER)));
		event.modify(PalamodModBlocks.JUDEECERCIS_LEAVES.get().asItem(), (builder, _, _) -> builder.set(DataComponents.COOKING_FUEL,
				new CookingFuel(ResourceKey.create(Registries.CONTEXT_INT_PROVIDER, Identifier.fromNamespaceAndPath("palamod", "fuel/judeecercisleavefuel")), ContextFloatProviders.COOKING_DEFAULT_SPEED_MULTIPLIER)));
		event.modify(PalamodModBlocks.JACARANDA_LEAVES.get().asItem(), (builder, _, _) -> builder.set(DataComponents.COOKING_FUEL,
				new CookingFuel(ResourceKey.create(Registries.CONTEXT_INT_PROVIDER, Identifier.fromNamespaceAndPath("palamod", "fuel/jacarandaleavefuel")), ContextFloatProviders.COOKING_DEFAULT_SPEED_MULTIPLIER)));
		event.modify(PalamodModBlocks.OSTRYA_WOOD_LEAVES.get().asItem(), (builder, _, _) -> builder.set(DataComponents.COOKING_FUEL,
				new CookingFuel(ResourceKey.create(Registries.CONTEXT_INT_PROVIDER, Identifier.fromNamespaceAndPath("palamod", "fuel/ostryaleavefuel")), ContextFloatProviders.COOKING_DEFAULT_SPEED_MULTIPLIER)));
		event.modify(PalamodModBlocks.JACARANDA_FENCE_GATE.get().asItem(), (builder, _, _) -> builder.set(DataComponents.COOKING_FUEL,
				new CookingFuel(ResourceKey.create(Registries.CONTEXT_INT_PROVIDER, Identifier.fromNamespaceAndPath("palamod", "fuel/jacarandafencegatefuel")), ContextFloatProviders.COOKING_DEFAULT_SPEED_MULTIPLIER)));
		event.modify(PalamodModBlocks.JACARANDA_FENCE.get().asItem(), (builder, _, _) -> builder.set(DataComponents.COOKING_FUEL,
				new CookingFuel(ResourceKey.create(Registries.CONTEXT_INT_PROVIDER, Identifier.fromNamespaceAndPath("palamod", "fuel/jacarandafencefuel")), ContextFloatProviders.COOKING_DEFAULT_SPEED_MULTIPLIER)));
		event.modify(PalamodModBlocks.OSTRYA_WOOD_FENCE.get().asItem(), (builder, _, _) -> builder.set(DataComponents.COOKING_FUEL,
				new CookingFuel(ResourceKey.create(Registries.CONTEXT_INT_PROVIDER, Identifier.fromNamespaceAndPath("palamod", "fuel/ostryafencefuel")), ContextFloatProviders.COOKING_DEFAULT_SPEED_MULTIPLIER)));
		event.modify(PalamodModBlocks.OSTRYA_WOOD_FENCE_GATE.get().asItem(), (builder, _, _) -> builder.set(DataComponents.COOKING_FUEL,
				new CookingFuel(ResourceKey.create(Registries.CONTEXT_INT_PROVIDER, Identifier.fromNamespaceAndPath("palamod", "fuel/ostryafencegatefuel")), ContextFloatProviders.COOKING_DEFAULT_SPEED_MULTIPLIER)));
		event.modify(PalamodModItems.GOLD_MIXEDCOAL.get(), (builder, _, _) -> builder.set(DataComponents.COOKING_FUEL,
				new CookingFuel(ResourceKey.create(Registries.CONTEXT_INT_PROVIDER, Identifier.fromNamespaceAndPath("palamod", "fuel/ormixedcoal")), ContextFloatProviders.COOKING_DEFAULT_SPEED_MULTIPLIER)));
		event.modify(PalamodModItems.AMETHYST_MIXEDCOAL.get(), (builder, _, _) -> builder.set(DataComponents.COOKING_FUEL,
				new CookingFuel(ResourceKey.create(Registries.CONTEXT_INT_PROVIDER, Identifier.fromNamespaceAndPath("palamod", "fuel/amethystmixedcoalfuel")), ContextFloatProviders.COOKING_DEFAULT_SPEED_MULTIPLIER)));
		event.modify(PalamodModItems.TITANE_MIXED_COAL.get(), (builder, _, _) -> builder.set(DataComponents.COOKING_FUEL,
				new CookingFuel(ResourceKey.create(Registries.CONTEXT_INT_PROVIDER, Identifier.fromNamespaceAndPath("palamod", "fuel/titanemixedcoalfuel")), ContextFloatProviders.COOKING_DEFAULT_SPEED_MULTIPLIER)));
		event.modify(PalamodModItems.PALADIUM_MIXED_CHARCOAL.get(), (builder, _, _) -> builder.set(DataComponents.COOKING_FUEL,
				new CookingFuel(ResourceKey.create(Registries.CONTEXT_INT_PROVIDER, Identifier.fromNamespaceAndPath("palamod", "fuel/palamixedcoalfuel")), ContextFloatProviders.COOKING_DEFAULT_SPEED_MULTIPLIER)));
		event.modify(PalamodModBlocks.WET_LAVA_SPONGE.get().asItem(), (builder, _, _) -> builder.set(DataComponents.COOKING_FUEL,
				new CookingFuel(ResourceKey.create(Registries.CONTEXT_INT_PROVIDER, Identifier.fromNamespaceAndPath("palamod", "fuel/wetlavafuel")), ContextFloatProviders.COOKING_DEFAULT_SPEED_MULTIPLIER)));
	}
}