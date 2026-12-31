package palamod.item.inventory;

import palamod.world.inventory.NewPalahelpGuiIntroMenu;

import palamod.init.PalamodModItems;

import net.neoforged.neoforge.transfer.item.ItemResource;
import net.neoforged.neoforge.transfer.item.ItemAccessItemHandler;
import net.neoforged.neoforge.transfer.access.ItemAccess;
import net.neoforged.neoforge.event.entity.item.ItemTossEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;

import net.minecraft.world.entity.player.Player;
import net.minecraft.core.component.DataComponents;

@EventBusSubscriber
public class PalamodonboardingbookInventoryCapability extends ItemAccessItemHandler {
	@SubscribeEvent
	public static void onItemDropped(ItemTossEvent event) {
		if (event.getEntity().getItem().getItem() == PalamodModItems.PALAMOD_ONBOARDING_BOOK.get()) {
			Player player = event.getPlayer();
			if (player.containerMenu instanceof NewPalahelpGuiIntroMenu)
				player.closeContainer();
		}
	}

	public PalamodonboardingbookInventoryCapability(ItemAccess access) {
		super(access, DataComponents.CONTAINER, 9);
	}

	@Override
	public boolean isValid(int index, ItemResource resource) {
		return super.isValid(index, resource) && resource.getItem() != PalamodModItems.PALAMOD_ONBOARDING_BOOK.get();
	}
}