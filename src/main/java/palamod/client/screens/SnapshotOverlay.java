package palamod.client.screens;

import palamod.procedures.DevchecksnapProcedure;

import net.neoforged.neoforge.client.event.RenderGuiEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.api.distmarker.Dist;

import net.minecraft.world.level.Level;
import net.minecraft.world.entity.player.Player;
import net.minecraft.network.chat.Component;
import net.minecraft.client.Minecraft;

@EventBusSubscriber(Dist.CLIENT)
public class SnapshotOverlay {
	@SubscribeEvent(priority = EventPriority.LOWEST)
	public static void eventHandler(RenderGuiEvent.Pre event) {
		int w = event.getGuiGraphics().guiWidth();
		int h = event.getGuiGraphics().guiHeight();
		Level world = null;
		double x = 0;
		double y = 0;
		double z = 0;
		Player entity = Minecraft.getInstance().player;
		if (entity != null) {
			world = entity.level();
			x = entity.getX();
			y = entity.getY();
			z = entity.getZ();
		}
		if (true) {
			if (DevchecksnapProcedure.execute(entity)) {
				String labelText = Component.translatable("gui.palamod.snapshot.label_paladium_creator_footage_devlopp").getString();
				if (labelText != null) {
					int lineY = 10;
					for (String line : labelText.split("\\\\n|\\R")) {
						event.getGuiGraphics().text(Minecraft.getInstance().font, line, 1, lineY, -26368, false);
						lineY += Minecraft.getInstance().font.lineHeight + 2;
					}
				}
			}
		}
	}
}