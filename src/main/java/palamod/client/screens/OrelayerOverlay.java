package palamod.client.screens;

import palamod.procedures.OrelayershowProcedure;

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
public class OrelayerOverlay {
	@SubscribeEvent(priority = EventPriority.LOW)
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
		if (OrelayershowProcedure.execute(entity)) {
			{
				String labelText = Component.translatable("gui.palamod.orelayer.label_empty").getString();
				if (labelText != null) {
					int lineY = h / 2 + -76;
					for (String line : labelText.split("\\\\n|\\R")) {
						event.getGuiGraphics().text(Minecraft.getInstance().font, line, w / 2 + -211, lineY, -1, false);
						lineY += Minecraft.getInstance().font.lineHeight + 2;
					}
				}
			}
			{
				String labelText = Component.translatable("gui.palamod.orelayer.label_paladium_64_15").getString();
				if (labelText != null) {
					int lineY = h / 2 + -31;
					for (String line : labelText.split("\\\\n|\\R")) {
						event.getGuiGraphics().text(Minecraft.getInstance().font, line, w / 2 + -210, lineY, -3407872, false);
						lineY += Minecraft.getInstance().font.lineHeight + 2;
					}
				}
			}
			{
				String labelText = Component.translatable("gui.palamod.orelayer.label_endium_64_128_customs_p").getString();
				if (labelText != null) {
					int lineY = h / 2 + -66;
					for (String line : labelText.split("\\\\n|\\R")) {
						event.getGuiGraphics().text(Minecraft.getInstance().font, line, w / 2 + -211, lineY, -16777114, false);
						lineY += Minecraft.getInstance().font.lineHeight + 2;
					}
				}
			}
			{
				String labelText = Component.translatable("gui.palamod.orelayer.label_green_paladium_64_128").getString();
				if (labelText != null) {
					int lineY = h / 2 + -55;
					for (String line : labelText.split("\\\\n|\\R")) {
						event.getGuiGraphics().text(Minecraft.getInstance().font, line, w / 2 + -210, lineY, -13395712, false);
						lineY += Minecraft.getInstance().font.lineHeight + 2;
					}
				}
			}
			{
				String labelText = Component.translatable("gui.palamod.orelayer.label_titane_64_32").getString();
				if (labelText != null) {
					int lineY = h / 2 + -20;
					for (String line : labelText.split("\\\\n|\\R")) {
						event.getGuiGraphics().text(Minecraft.getInstance().font, line, w / 2 + -210, lineY, -10066330, false);
						lineY += Minecraft.getInstance().font.lineHeight + 2;
					}
				}
			}
			{
				String labelText = Component.translatable("gui.palamod.orelayer.label_amethyst_64_80").getString();
				if (labelText != null) {
					int lineY = h / 2 + -9;
					for (String line : labelText.split("\\\\n|\\R")) {
						event.getGuiGraphics().text(Minecraft.getInstance().font, line, w / 2 + -210, lineY, -6750055, false);
						lineY += Minecraft.getInstance().font.lineHeight + 2;
					}
				}
			}
			{
				String labelText = Component.translatable("gui.palamod.orelayer.label_findium_64_150").getString();
				if (labelText != null) {
					int lineY = h / 2 + -45;
					for (String line : labelText.split("\\\\n|\\R")) {
						event.getGuiGraphics().text(Minecraft.getInstance().font, line, w / 2 + -210, lineY, -13312, false);
						lineY += Minecraft.getInstance().font.lineHeight + 2;
					}
				}
			}
			{
				String labelText = Component.translatable("gui.palamod.orelayer.label_empty1").getString();
				if (labelText != null) {
					int lineY = h / 2 + 2;
					for (String line : labelText.split("\\\\n|\\R")) {
						event.getGuiGraphics().text(Minecraft.getInstance().font, line, w / 2 + -211, lineY, -1, false);
						lineY += Minecraft.getInstance().font.lineHeight + 2;
					}
				}
			}
		}
	}
}