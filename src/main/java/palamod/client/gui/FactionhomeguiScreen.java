package palamod.client.gui;

import palamod.world.inventory.FactionhomeguiMenu;

import palamod.procedures.Factionhomeguisubprocess1Procedure;

import palamod.init.PalamodModScreens;

import net.minecraft.world.level.Level;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.resources.Identifier;
import net.minecraft.network.chat.Component;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.GuiGraphicsExtractor;

import com.mojang.blaze3d.platform.InputConstants;

public class FactionhomeguiScreen extends AbstractContainerScreen<FactionhomeguiMenu> implements PalamodModScreens.ScreenAccessor {
	private final Level world;
	private final int x, y, z;
	private final Player entity;
	private boolean menuStateUpdateActive = false;
	private Button button_invite;
	private static final Identifier BACKGROUND = Identifier.parse("palamod:textures/screens/factionhomegui.png");

	public FactionhomeguiScreen(FactionhomeguiMenu container, Inventory inventory, Component title) {
		super(container, inventory, title, 300, 200);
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
		guiGraphics.blit(RenderPipelines.GUI_TEXTURED, BACKGROUND, this.leftPos, this.topPos, 0, 0, this.imageWidth, this.imageHeight, this.imageWidth, this.imageHeight);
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
			String labelText = Component.translatable("gui.palamod.factionhomegui.label_faction_home").getString();
			if (labelText != null) {
				int lineY = 3;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 116, lineY, -12829636, false);
					lineY += this.font.lineHeight + 2;
				}
			}
		}
		{
			String labelText = Component.translatable("gui.palamod.factionhomegui.label_empty").getString();
			if (labelText != null) {
				int lineY = 71;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 19, lineY, -12829636, false);
					lineY += this.font.lineHeight + 2;
				}
			}
		}
		{
			String labelText = Factionhomeguisubprocess1Procedure.execute(world, entity);
			if (labelText != null) {
				int lineY = 25;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 4, lineY, -12829636, false);
					lineY += this.font.lineHeight + 2;
				}
			}
		}
	}

	@Override
	public void init() {
		super.init();
		button_invite = Button.builder(Component.translatable("gui.palamod.factionhomegui.button_invite"), e -> {
		}).bounds(this.leftPos + 8, this.topPos + 171, 56, 20).build();
		this.addRenderableWidget(button_invite);
	}
}