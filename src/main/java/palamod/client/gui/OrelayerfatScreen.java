package palamod.client.gui;

import palamod.world.inventory.OrelayerfatMenu;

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

public class OrelayerfatScreen extends AbstractContainerScreen<OrelayerfatMenu> implements PalamodModScreens.ScreenAccessor {
	private final Level world;
	private final int x, y, z;
	private final Player entity;
	private boolean menuStateUpdateActive = false;
	private static final Identifier IMAGE_0 = Identifier.parse("palamod:textures/screens/orelayerfat.png");

	public OrelayerfatScreen(OrelayerfatMenu container, Inventory inventory, Component title) {
		super(container, inventory, title, 250, 100);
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
		guiGraphics.blit(RenderPipelines.GUI_TEXTURED, IMAGE_0, this.leftPos + -1, this.topPos + 0, 0, 0, 250, 100, 250, 100);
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
			String labelText = Component.translatable("gui.palamod.orelayerfat.label_paladium_64_15").getString();
			if (labelText != null) {
				int lineY = 57;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 4, lineY, -3407872, false);
					lineY += this.font.lineHeight + 2;
				}
			}
		}
		{
			String labelText = Component.translatable("gui.palamod.orelayerfat.label_titane_64_32").getString();
			if (labelText != null) {
				int lineY = 69;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 5, lineY, -10066330, false);
					lineY += this.font.lineHeight + 2;
				}
			}
		}
		{
			String labelText = Component.translatable("gui.palamod.orelayerfat.label_amethyst_64_80").getString();
			if (labelText != null) {
				int lineY = 80;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 7, lineY, -6750055, false);
					lineY += this.font.lineHeight + 2;
				}
			}
		}
		{
			String labelText = Component.translatable("gui.palamod.orelayerfat.label_findium_64_150").getString();
			if (labelText != null) {
				int lineY = 42;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 5, lineY, -13312, false);
					lineY += this.font.lineHeight + 2;
				}
			}
		}
		{
			String labelText = Component.translatable("gui.palamod.orelayerfat.label_green_paladium_64_128").getString();
			if (labelText != null) {
				int lineY = 28;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 6, lineY, -16738048, false);
					lineY += this.font.lineHeight + 2;
				}
			}
		}
		{
			String labelText = Component.translatable("gui.palamod.orelayerfat.label_endium_64_128_customs_p").getString();
			if (labelText != null) {
				int lineY = 15;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 5, lineY, -16777114, false);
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