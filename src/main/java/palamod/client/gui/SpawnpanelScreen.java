package palamod.client.gui;

import palamod.world.inventory.SpawnpanelMenu;

import palamod.procedures.Spawnpanel_get_spawnProcedure;

import palamod.network.SpawnpanelButtonMessage;

import palamod.init.PalamodModScreens;

import net.neoforged.neoforge.client.network.ClientPacketDistributor;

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

public class SpawnpanelScreen extends AbstractContainerScreen<SpawnpanelMenu> implements PalamodModScreens.ScreenAccessor {
	private final Level world;
	private final int x, y, z;
	private final Player entity;
	private boolean menuStateUpdateActive = false;
	private Button button_change_spawn;
	private static final Identifier IMAGE_0 = Identifier.parse("palamod:textures/screens/spawnpanel.png");

	public SpawnpanelScreen(SpawnpanelMenu container, Inventory inventory, Component title) {
		super(container, inventory, title, 150, 100);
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
		guiGraphics.blit(RenderPipelines.GUI_TEXTURED, IMAGE_0, this.leftPos + -1, this.topPos + 0, 0, 0, 150, 100, 150, 100);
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
			String labelText = Spawnpanel_get_spawnProcedure.execute(world);
			if (labelText != null) {
				int lineY = 56;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 5, lineY, -12829636, false);
					lineY += this.font.lineHeight + 2;
				}
			}
		}
		{
			String labelText = Component.translatable("gui.palamod.spawnpanel.label_spawn_panel").getString();
			if (labelText != null) {
				int lineY = 2;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 46, lineY, -12829636, false);
					lineY += this.font.lineHeight + 2;
				}
			}
		}
	}

	@Override
	public void init() {
		super.init();
		button_change_spawn = Button.builder(Component.translatable("gui.palamod.spawnpanel.button_change_spawn"), e -> {
			int x = SpawnpanelScreen.this.x;
			int y = SpawnpanelScreen.this.y;
			if (true) {
				ClientPacketDistributor.sendToServer(new SpawnpanelButtonMessage(0, x, y, z));
				SpawnpanelButtonMessage.handleButtonAction(entity, 0, x, y, z);
			}
		}).bounds(this.leftPos + 3, this.topPos + 75, 92, 20).build();
		this.addRenderableWidget(button_change_spawn);
	}
}