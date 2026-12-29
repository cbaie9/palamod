/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package palamod.init;

import palamod.PalamodMod;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.event.entity.EntityAttributeModificationEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;

import net.minecraft.world.entity.ai.attributes.RangedAttribute;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.core.registries.BuiltInRegistries;

@EventBusSubscriber
public class PalamodModAttributes {
	public static final DeferredRegister<Attribute> REGISTRY = DeferredRegister.create(BuiltInRegistries.ATTRIBUTE, PalamodMod.MODID);
	public static final DeferredHolder<Attribute, Attribute> IS_FIGHTING = REGISTRY.register("is_fighting", () -> new RangedAttribute("attribute.palamod.is_fighting", 0d, 0d, 1d).setSyncable(true).setSentiment(Attribute.Sentiment.NEUTRAL));
	public static final DeferredHolder<Attribute, Attribute> FIGHTING_TIME = REGISTRY.register("fighting_time", () -> new RangedAttribute("attribute.palamod.fighting_time", 0d, 0d, 300d).setSyncable(true).setSentiment(Attribute.Sentiment.NEGATIVE));

	@SubscribeEvent
	public static void addAttributes(EntityAttributeModificationEvent event) {
		event.add(EntityTypes.PLAYER, IS_FIGHTING);
		event.add(EntityTypes.PLAYER, FIGHTING_TIME);
	}
}