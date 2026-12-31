package palamod.client.gui;

import palamod.world.inventory.OnlinedetectorguiMenu;

import palamod.procedures.OnlinedetectorgetplayerProcedure;

import palamod.network.OnlinedetectorguiButtonMessage;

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
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.GuiGraphicsExtractor;

import com.mojang.blaze3d.platform.InputConstants;

public class OnlinedetectorguiScreen extends AbstractContainerScreen<OnlinedetectorguiMenu> implements PalamodModScreens.ScreenAccessor {
	private final Level world;
	private final int x, y, z;
	private final Player entity;
	private boolean menuStateUpdateActive = false;
	private EditBox player_name;
	private Button button_detect;
	private static final Identifier IMAGE_0 = Identifier.parse("palamod:textures/screens/onlinedetectorgui.png");

	public OnlinedetectorguiScreen(OnlinedetectorguiMenu container, Inventory inventory, Component title) {
		super(container, inventory, title, 150, 60);
		this.world = container.world;
		this.x = container.x;
		this.y = container.y;
		this.z = container.z;
		this.entity = container.entity;
	}

	@Override
	public void updateMenuState(int elementType, String name, Object elementState) {
		menuStateUpdateActive = true;
		if (elementType == 0 && elementState instanceof String stringState) {
			if (name.equals("player_name"))
				player_name.setValue(stringState);
		}
		menuStateUpdateActive = false;
	}

	@Override
	public void extractRenderState(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY, float partialTicks) {
		super.extractRenderState(guiGraphics, mouseX, mouseY, partialTicks);
		player_name.extractWidgetRenderState(guiGraphics, mouseX, mouseY, partialTicks);
	}

	@Override
	public void extractBackground(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY, float partialTicks) {
		super.extractBackground(guiGraphics, mouseX, mouseY, partialTicks);
		guiGraphics.blit(RenderPipelines.GUI_TEXTURED, IMAGE_0, this.leftPos + -1, this.topPos + 0, 0, 0, 150, 60, 150, 60);
	}

	@Override
	public boolean keyPressed(KeyEvent event) {
		int key = InputConstants.getKey(event).getValue();
		if (key == 256) {
			this.minecraft.player.closeContainer();
			return true;
		}
		if (player_name.isFocused())
			return player_name.keyPressed(event);
		return super.keyPressed(event);
	}

	@Override
	public void resize(int width, int height) {
		String player_nameValue = player_name.getValue();
		super.resize(width, height);
		player_name.setValue(player_nameValue);
	}

	@Override
	protected void extractLabels(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY) {
		{
			String labelText = Component.translatable("gui.palamod.onlinedetectorgui.label_insert_player_to_detect").getString();
			if (labelText != null) {
				int lineY = 4;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 6, lineY, -12829636, false);
					lineY += this.font.lineHeight + 2;
				}
			}
		}
		{
			String labelText = Component.translatable("gui.palamod.onlinedetectorgui.label_status").getString();
			if (labelText != null) {
				int lineY = 37;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 63, lineY, -12829636, false);
					lineY += this.font.lineHeight + 2;
				}
			}
		}
		{
			String labelText = OnlinedetectorgetplayerProcedure.execute(world, x, y, z);
			if (labelText != null) {
				int lineY = 47;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 63, lineY, -12828690, false);
					lineY += this.font.lineHeight + 2;
				}
			}
		}
	}

	@Override
	public void init() {
		super.init();
		player_name = new EditBox(this.font, this.leftPos + 4, this.topPos + 16, 137, 20, Component.translatable("gui.palamod.onlinedetectorgui.player_name"));
		player_name.setMaxLength(8192);
		player_name.setResponder(content -> {
			if (!menuStateUpdateActive)
				menu.sendMenuStateUpdate(entity, 0, "player_name", content, false);
		});
		player_name.setHint(Component.translatable("gui.palamod.onlinedetectorgui.player_name"));
		this.addWidget(this.player_name);
		button_detect = Button.builder(Component.translatable("gui.palamod.onlinedetectorgui.button_detect"), e -> {
			int x = OnlinedetectorguiScreen.this.x;
			int y = OnlinedetectorguiScreen.this.y;
			if (true) {
				ClientPacketDistributor.sendToServer(new OnlinedetectorguiButtonMessage(0, x, y, z));
				OnlinedetectorguiButtonMessage.handleButtonAction(entity, 0, x, y, z);
			}
		}).bounds(this.leftPos + 4, this.topPos + 37, 56, 20).build();
		this.addRenderableWidget(button_detect);
	}
}