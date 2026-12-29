/*
 *	MCreator note: This file will be REGENERATED on each build.
 */
package palamod.init;

import palamod.network.OpenclickerMessage;
import palamod.network.JobskeybindingMessage;
import palamod.network.FactionblindingMessage;
import palamod.network.AdminshopkeyblindingMessage;

import net.neoforged.neoforge.client.network.ClientPacketDistributor;
import net.neoforged.neoforge.client.event.RegisterKeyMappingsEvent;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.api.distmarker.Dist;

import net.minecraft.resources.Identifier;
import net.minecraft.client.Minecraft;
import net.minecraft.client.KeyMapping;

import com.mojang.blaze3d.platform.InputConstants;

@EventBusSubscriber(Dist.CLIENT)
public class PalamodModKeyMappings {
	public static final KeyMapping.Category CATEGORY_PALAMOD = new KeyMapping.Category(Identifier.parse("palamod:palamod"));
	public static final KeyMapping.Category CATEGORY_UI = new KeyMapping.Category(Identifier.parse("palamod:ui"));
	public static final KeyMapping ADMINSHOPKEYBLINDING = new KeyMapping("key.palamod.adminshopkeyblinding",

			InputConstants.KEY_O, CATEGORY_PALAMOD) {
		private boolean isDownOld = false;

		@Override
		public void setDown(boolean isDown) {
			super.setDown(isDown);
			if (isDownOld != isDown && isDown) {
				ClientPacketDistributor.sendToServer(new AdminshopkeyblindingMessage(0, 0));
				AdminshopkeyblindingMessage.pressAction(Minecraft.getInstance().player, 0, 0);
			}
			isDownOld = isDown;
		}
	};
	public static final KeyMapping FACTIONBLINDING = new KeyMapping("key.palamod.factionblinding",

			InputConstants.KEY_F, CATEGORY_PALAMOD) {
		private boolean isDownOld = false;

		@Override
		public void setDown(boolean isDown) {
			super.setDown(isDown);
			if (isDownOld != isDown && isDown) {
				ClientPacketDistributor.sendToServer(new FactionblindingMessage(0, 0));
				FactionblindingMessage.pressAction(Minecraft.getInstance().player, 0, 0);
			}
			isDownOld = isDown;
		}
	};
	public static final KeyMapping JOBSKEYBINDING = new KeyMapping("key.palamod.jobskeybinding",

			InputConstants.KEY_J, CATEGORY_PALAMOD) {
		private boolean isDownOld = false;

		@Override
		public void setDown(boolean isDown) {
			super.setDown(isDown);
			if (isDownOld != isDown && isDown) {
				ClientPacketDistributor.sendToServer(new JobskeybindingMessage(0, 0));
				JobskeybindingMessage.pressAction(Minecraft.getInstance().player, 0, 0);
			}
			isDownOld = isDown;
		}
	};
	public static final KeyMapping OPENCLICKER = new KeyMapping("key.palamod.openclicker",

			InputConstants.KEY_K, CATEGORY_UI) {
		private boolean isDownOld = false;

		@Override
		public void setDown(boolean isDown) {
			super.setDown(isDown);
			if (isDownOld != isDown && isDown) {
				ClientPacketDistributor.sendToServer(new OpenclickerMessage(0, 0));
				OpenclickerMessage.pressAction(Minecraft.getInstance().player, 0, 0);
			}
			isDownOld = isDown;
		}
	};

	@SubscribeEvent
	public static void registerKeyMappings(RegisterKeyMappingsEvent event) {
		event.registerCategory(CATEGORY_PALAMOD);
		event.registerCategory(CATEGORY_UI);
		event.register(ADMINSHOPKEYBLINDING);
		event.register(FACTIONBLINDING);
		event.register(JOBSKEYBINDING);
		event.register(OPENCLICKER);
	}

	@EventBusSubscriber(Dist.CLIENT)
	public static class KeyEventListener {
		@SubscribeEvent
		public static void onClientTick(ClientTickEvent.Post event) {
			if (Minecraft.getInstance().gui.screen() == null) {
				ADMINSHOPKEYBLINDING.consumeClick();
				FACTIONBLINDING.consumeClick();
				JOBSKEYBINDING.consumeClick();
				OPENCLICKER.consumeClick();
			}
		}
	}
}