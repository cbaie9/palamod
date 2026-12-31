package palamod.client.gui;

import palamod.world.inventory.AnalyserresultMenu;

import palamod.procedures.*;

import palamod.init.PalamodModScreens;

import net.minecraft.world.level.Level;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.resources.Identifier;
import net.minecraft.network.chat.Component;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.GuiGraphicsExtractor;

import com.mojang.blaze3d.platform.InputConstants;

public class AnalyserresultScreen extends AbstractContainerScreen<AnalyserresultMenu> implements PalamodModScreens.ScreenAccessor {
	private final Level world;
	private final int x, y, z;
	private final Player entity;
	private boolean menuStateUpdateActive = false;
	private static final Identifier IMAGE_0 = Identifier.parse("palamod:textures/screens/analyserresult.png");
	private static final Identifier IMAGE_1 = Identifier.parse("palamod:textures/screens/end_stone.png");
	private static final Identifier IMAGE_2 = Identifier.parse("palamod:textures/screens/clay.png");
	private static final Identifier IMAGE_3 = Identifier.parse("palamod:textures/screens/paladium_ore.png");
	private static final Identifier IMAGE_4 = Identifier.parse("palamod:textures/screens/planks_oak.png");
	private static final Identifier IMAGE_5 = Identifier.parse("palamod:textures/screens/cobblestone.png");
	private static final Identifier IMAGE_6 = Identifier.parse("palamod:textures/screens/chest_ico32.png");
	private static final Identifier IMAGE_7 = Identifier.parse("palamod:textures/screens/dirt.png");
	private static final Identifier IMAGE_8 = Identifier.parse("palamod:textures/screens/erable_log.png");
	private static final Identifier IMAGE_9 = Identifier.parse("palamod:textures/screens/wool_colored_white.png");
	private static final Identifier IMAGE_10 = Identifier.parse("palamod:textures/screens/bedrock.png");
	private static final Identifier IMAGE_11 = Identifier.parse("palamod:textures/screens/air_scre.png");
	private static final Identifier IMAGE_12 = Identifier.parse("palamod:textures/screens/shulker_screen.png");
	private static final Identifier IMAGE_13 = Identifier.parse("palamod:textures/screens/stone32.png");

	public AnalyserresultScreen(AnalyserresultMenu container, Inventory inventory, Component title) {
		super(container, inventory, title, 400, 220);
		this.world = container.world;
		this.x = container.x;
		this.y = container.y;
		this.z = container.z;
		this.entity = container.entity;
	}

	@Override
	public void updateMenuState(int elementType, String name, Object elementState) {
		menuStateUpdateActive = true;
		menuStateUpdateActive = false;
	}

	@Override
	public void extractRenderState(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY, float partialTicks) {
		super.extractRenderState(guiGraphics, mouseX, mouseY, partialTicks);
	}

	@Override
	public void extractBackground(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY, float partialTicks) {
		super.extractBackground(guiGraphics, mouseX, mouseY, partialTicks);
		guiGraphics.blit(RenderPipelines.GUI_TEXTURED, IMAGE_0, this.leftPos + -1, this.topPos + 0, 0, 0, 400, 220, 400, 220);
		guiGraphics.blit(RenderPipelines.GUI_TEXTURED, IMAGE_1, this.leftPos + 6, this.topPos + 7, 0, 0, 16, 16, 16, 16);
		guiGraphics.blit(RenderPipelines.GUI_TEXTURED, IMAGE_2, this.leftPos + 118, this.topPos + 6, 0, 0, 16, 16, 16, 16);
		guiGraphics.blit(RenderPipelines.GUI_TEXTURED, IMAGE_3, this.leftPos + 5, this.topPos + 39, 0, 0, 16, 16, 16, 16);
		guiGraphics.blit(RenderPipelines.GUI_TEXTURED, IMAGE_4, this.leftPos + 5, this.topPos + 71, 0, 0, 16, 16, 16, 16);
		guiGraphics.blit(RenderPipelines.GUI_TEXTURED, IMAGE_5, this.leftPos + 5, this.topPos + 102, 0, 0, 16, 16, 16, 16);
		guiGraphics.blit(RenderPipelines.GUI_TEXTURED, IMAGE_6, this.leftPos + 3, this.topPos + 135, 0, 0, 16, 16, 16, 16);
		guiGraphics.blit(RenderPipelines.GUI_TEXTURED, IMAGE_7, this.leftPos + 5, this.topPos + 166, 0, 0, 16, 16, 16, 16);
		guiGraphics.blit(RenderPipelines.GUI_TEXTURED, IMAGE_8, this.leftPos + 118, this.topPos + 38, 0, 0, 16, 16, 16, 16);
		guiGraphics.blit(RenderPipelines.GUI_TEXTURED, IMAGE_9, this.leftPos + 118, this.topPos + 70, 0, 0, 16, 16, 16, 16);
		guiGraphics.blit(RenderPipelines.GUI_TEXTURED, IMAGE_10, this.leftPos + 118, this.topPos + 101, 0, 0, 16, 16, 16, 16);
		guiGraphics.blit(RenderPipelines.GUI_TEXTURED, IMAGE_11, this.leftPos + 118, this.topPos + 133, 0, 0, 16, 16, 16, 16);
		guiGraphics.blit(RenderPipelines.GUI_TEXTURED, IMAGE_12, this.leftPos + 118, this.topPos + 165, 0, 0, 16, 16, 16, 16);
		guiGraphics.blit(RenderPipelines.GUI_TEXTURED, IMAGE_13, this.leftPos + 231, this.topPos + 9, 0, 0, 16, 16, 16, 16);
	}

	@Override
	public boolean keyPressed(KeyEvent event) {
		int key = InputConstants.getKey(event).getValue();
		if (key == 256) {
			this.minecraft.player.closeContainer();
			return true;
		}
		return super.keyPressed(event);
	}

	@Override
	protected void extractLabels(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY) {
		{
			String labelText = Component.translatable("gui.palamod.analyserresult.label_ores").getString();
			if (labelText != null) {
				int lineY = 40;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 40, lineY, -12829636, false);
					lineY += this.font.lineHeight + 2;
				}
			}
		}
		{
			String labelText = Component.translatable("gui.palamod.analyserresult.label_endstone").getString();
			if (labelText != null) {
				int lineY = 7;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 39, lineY, -12829636, false);
					lineY += this.font.lineHeight + 2;
				}
			}
		}
		{
			String labelText = Component.translatable("gui.palamod.analyserresult.label_planks").getString();
			if (labelText != null) {
				int lineY = 73;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 38, lineY, -12829636, false);
					lineY += this.font.lineHeight + 2;
				}
			}
		}
		{
			String labelText = Component.translatable("gui.palamod.analyserresult.label_clay").getString();
			if (labelText != null) {
				int lineY = 6;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 153, lineY, -12829636, false);
					lineY += this.font.lineHeight + 2;
				}
			}
		}
		{
			String labelText = Component.translatable("gui.palamod.analyserresult.label_cobblestone").getString();
			if (labelText != null) {
				int lineY = 99;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 37, lineY, -12829636, false);
					lineY += this.font.lineHeight + 2;
				}
			}
		}
		{
			String labelText = Component.translatable("gui.palamod.analyserresult.label_chests").getString();
			if (labelText != null) {
				int lineY = 137;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 35, lineY, -12829636, false);
					lineY += this.font.lineHeight + 2;
				}
			}
		}
		{
			String labelText = Component.translatable("gui.palamod.analyserresult.label_dirt").getString();
			if (labelText != null) {
				int lineY = 166;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 37, lineY, -12829636, false);
					lineY += this.font.lineHeight + 2;
				}
			}
		}
		{
			String labelText = Component.translatable("gui.palamod.analyserresult.label_logs").getString();
			if (labelText != null) {
				int lineY = 39;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 151, lineY, -12829636, false);
					lineY += this.font.lineHeight + 2;
				}
			}
		}
		{
			String labelText = Component.translatable("gui.palamod.analyserresult.label_wool").getString();
			if (labelText != null) {
				int lineY = 71;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 153, lineY, -12829636, false);
					lineY += this.font.lineHeight + 2;
				}
			}
		}
		{
			String labelText = Component.translatable("gui.palamod.analyserresult.label_bedrock").getString();
			if (labelText != null) {
				int lineY = 101;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 151, lineY, -12829636, false);
					lineY += this.font.lineHeight + 2;
				}
			}
		}
		{
			String labelText = AnalyreturnoresProcedure.execute();
			if (labelText != null) {
				int lineY = 59;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 39, lineY, -12829636, false);
					lineY += this.font.lineHeight + 2;
				}
			}
		}
		{
			String labelText = AnalyreturndirtProcedure.execute();
			if (labelText != null) {
				int lineY = 187;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 37, lineY, -12829636, false);
					lineY += this.font.lineHeight + 2;
				}
			}
		}
		{
			String labelText = AnalyreturnstoneProcedure.execute();
			if (labelText != null) {
				int lineY = 22;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 268, lineY, -12829636, false);
					lineY += this.font.lineHeight + 2;
				}
			}
		}
		{
			String labelText = AnalyreturnendstoneProcedure.execute();
			if (labelText != null) {
				int lineY = 19;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 40, lineY, -12829636, false);
					lineY += this.font.lineHeight + 2;
				}
			}
		}
		{
			String labelText = AnalyreturnairProcedure.execute();
			if (labelText != null) {
				int lineY = 148;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 152, lineY, -12829636, false);
					lineY += this.font.lineHeight + 2;
				}
			}
		}
		{
			String labelText = AnalyreturnshulkerProcedure.execute();
			if (labelText != null) {
				int lineY = 178;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 152, lineY, -12829636, false);
					lineY += this.font.lineHeight + 2;
				}
			}
		}
		{
			String labelText = AnalyreturnchestProcedure.execute();
			if (labelText != null) {
				int lineY = 148;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 34, lineY, -12829636, false);
					lineY += this.font.lineHeight + 2;
				}
			}
		}
		{
			String labelText = AnalyreturnwoolProcedure.execute();
			if (labelText != null) {
				int lineY = 84;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 153, lineY, -12829636, false);
					lineY += this.font.lineHeight + 2;
				}
			}
		}
		{
			String labelText = AnalyreturnbedrockProcedure.execute();
			if (labelText != null) {
				int lineY = 112;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 152, lineY, -12829636, false);
					lineY += this.font.lineHeight + 2;
				}
			}
		}
		{
			String labelText = AnalyreturncobbleProcedure.execute();
			if (labelText != null) {
				int lineY = 111;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 25, lineY, -12829636, false);
					lineY += this.font.lineHeight + 2;
				}
			}
		}
		{
			String labelText = AnalyreturnlogsProcedure.execute();
			if (labelText != null) {
				int lineY = 51;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 153, lineY, -12829636, false);
					lineY += this.font.lineHeight + 2;
				}
			}
		}
		{
			String labelText = AnalyreturnplanksProcedure.execute();
			if (labelText != null) {
				int lineY = 84;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 38, lineY, -12829636, false);
					lineY += this.font.lineHeight + 2;
				}
			}
		}
		{
			String labelText = Component.translatable("gui.palamod.analyserresult.label_air").getString();
			if (labelText != null) {
				int lineY = 130;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 151, lineY, -12829636, false);
					lineY += this.font.lineHeight + 2;
				}
			}
		}
		{
			String labelText = Component.translatable("gui.palamod.analyserresult.label_stone").getString();
			if (labelText != null) {
				int lineY = 9;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 267, lineY, -12829636, false);
					lineY += this.font.lineHeight + 2;
				}
			}
		}
		{
			String labelText = Component.translatable("gui.palamod.analyserresult.label_shulker").getString();
			if (labelText != null) {
				int lineY = 165;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 151, lineY, -12829636, false);
					lineY += this.font.lineHeight + 2;
				}
			}
		}
		{
			String labelText = AnalyreturnclayProcedure.execute();
			if (labelText != null) {
				int lineY = 22;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 151, lineY, -12829636, false);
					lineY += this.font.lineHeight + 2;
				}
			}
		}
	}

	@Override
	public void init() {
		super.init();
	}
}