package palamod.client.screens;

import palamod.procedures.*;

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
public class DynamicorelayerOverlay {
	@SubscribeEvent(priority = EventPriority.NORMAL)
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
		if (MinageprocessdynamicchecknbtProcedure.execute(entity)) {
			if (DynamiccheckendiumfullverProcedure.execute(world, x, y, z, entity)) {
				String labelText = Component.translatable("gui.palamod.dynamicorelayer.label_empty").getString();
				if (labelText != null) {
					int lineY = h / 2 + -76;
					for (String line : labelText.split("\\\\n|\\R")) {
						event.getGuiGraphics().text(Minecraft.getInstance().font, line, w / 2 + -211, lineY, -1, false);
						lineY += Minecraft.getInstance().font.lineHeight + 2;
					}
				}
			}
			if (DynamiccechkpaladiumProcedure.execute(entity)) {
				String labelText = Component.translatable("gui.palamod.dynamicorelayer.label_paladium_64_15").getString();
				if (labelText != null) {
					int lineY = h / 2 + -9;
					for (String line : labelText.split("\\\\n|\\R")) {
						event.getGuiGraphics().text(Minecraft.getInstance().font, line, w / 2 + -210, lineY, -3407872, false);
						lineY += Minecraft.getInstance().font.lineHeight + 2;
					}
				}
			}
			if (DynamiccheckendiumfullverProcedure.execute(world, x, y, z, entity)) {
				String labelText = Component.translatable("gui.palamod.dynamicorelayer.label_endium_64_128_customs_p").getString();
				if (labelText != null) {
					int lineY = h / 2 + -66;
					for (String line : labelText.split("\\\\n|\\R")) {
						event.getGuiGraphics().text(Minecraft.getInstance().font, line, w / 2 + -211, lineY, -16777114, false);
						lineY += Minecraft.getInstance().font.lineHeight + 2;
					}
				}
			}
			{
				String labelText = Component.translatable("gui.palamod.dynamicorelayer.label_green_paladium_64_128").getString();
				if (labelText != null) {
					int lineY = h / 2 + -55;
					for (String line : labelText.split("\\\\n|\\R")) {
						event.getGuiGraphics().text(Minecraft.getInstance().font, line, w / 2 + -210, lineY, -13395712, false);
						lineY += Minecraft.getInstance().font.lineHeight + 2;
					}
				}
			}
			if (DynamicchecktitaneProcedure.execute(entity)) {
				String labelText = Component.translatable("gui.palamod.dynamicorelayer.label_titane_64_32").getString();
				if (labelText != null) {
					int lineY = h / 2 + -20;
					for (String line : labelText.split("\\\\n|\\R")) {
						event.getGuiGraphics().text(Minecraft.getInstance().font, line, w / 2 + -210, lineY, -10066330, false);
						lineY += Minecraft.getInstance().font.lineHeight + 2;
					}
				}
			}
			if (DynamiccheckamethystProcedure.execute(entity)) {
				String labelText = Component.translatable("gui.palamod.dynamicorelayer.label_amethyst_64_80").getString();
				if (labelText != null) {
					int lineY = h / 2 + -32;
					for (String line : labelText.split("\\\\n|\\R")) {
						event.getGuiGraphics().text(Minecraft.getInstance().font, line, w / 2 + -211, lineY, -6750055, false);
						lineY += Minecraft.getInstance().font.lineHeight + 2;
					}
				}
			}
			{
				String labelText = Component.translatable("gui.palamod.dynamicorelayer.label_findium_64_150").getString();
				if (labelText != null) {
					int lineY = h / 2 + -44;
					for (String line : labelText.split("\\\\n|\\R")) {
						event.getGuiGraphics().text(Minecraft.getInstance().font, line, w / 2 + -211, lineY, -13312, false);
						lineY += Minecraft.getInstance().font.lineHeight + 2;
					}
				}
			}
			if (Dynamicchecksector5Procedure.execute(entity)) {
				String labelText = Component.translatable("gui.palamod.dynamicorelayer.label_empty1").getString();
				if (labelText != null) {
					int lineY = h / 2 + 2;
					for (String line : labelText.split("\\\\n|\\R")) {
						event.getGuiGraphics().text(Minecraft.getInstance().font, line, w / 2 + -211, lineY, -1, false);
						lineY += Minecraft.getInstance().font.lineHeight + 2;
					}
				}
			}
			if (Dynamicchecksector4Procedure.execute(entity)) {
				String labelText = Component.translatable("gui.palamod.dynamicorelayer.label_empty2").getString();
				if (labelText != null) {
					int lineY = h / 2 + -9;
					for (String line : labelText.split("\\\\n|\\R")) {
						event.getGuiGraphics().text(Minecraft.getInstance().font, line, w / 2 + -210, lineY, -1, false);
						lineY += Minecraft.getInstance().font.lineHeight + 2;
					}
				}
			}
			if (Dynamicchecksector3Procedure.execute(entity)) {
				String labelText = Component.translatable("gui.palamod.dynamicorelayer.label_empty3").getString();
				if (labelText != null) {
					int lineY = h / 2 + -20;
					for (String line : labelText.split("\\\\n|\\R")) {
						event.getGuiGraphics().text(Minecraft.getInstance().font, line, w / 2 + -210, lineY, -1, false);
						lineY += Minecraft.getInstance().font.lineHeight + 2;
					}
				}
			}
			if (DynamiccheckendiumfullverenverProcedure.execute(world, x, y, z, entity)) {
				String labelText = Component.translatable("gui.palamod.dynamicorelayer.label_empty4").getString();
				if (labelText != null) {
					int lineY = h / 2 + -68;
					for (String line : labelText.split("\\\\n|\\R")) {
						event.getGuiGraphics().text(Minecraft.getInstance().font, line, w / 2 + -212, lineY, -1, false);
						lineY += Minecraft.getInstance().font.lineHeight + 2;
					}
				}
			}
			if (Dynamicchecksector1Procedure.execute(entity)) {
				String labelText = Component.translatable("gui.palamod.dynamicorelayer.label_empty5").getString();
				if (labelText != null) {
					int lineY = h / 2 + -45;
					for (String line : labelText.split("\\\\n|\\R")) {
						event.getGuiGraphics().text(Minecraft.getInstance().font, line, w / 2 + -210, lineY, -1, false);
						lineY += Minecraft.getInstance().font.lineHeight + 2;
					}
				}
			}
			if (Dynamicchecksector2Procedure.execute(entity)) {
				String labelText = Component.translatable("gui.palamod.dynamicorelayer.label_empty6").getString();
				if (labelText != null) {
					int lineY = h / 2 + -31;
					for (String line : labelText.split("\\\\n|\\R")) {
						event.getGuiGraphics().text(Minecraft.getInstance().font, line, w / 2 + -210, lineY, -1, false);
						lineY += Minecraft.getInstance().font.lineHeight + 2;
					}
				}
			}
		}
	}
}