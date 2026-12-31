package palamod.client.gui;

import palamod.world.inventory.UploaderguipalahelpMenu;

import palamod.procedures.Palahelpuploader2Procedure;
import palamod.procedures.Palahelpuploader1Procedure;
import palamod.procedures.Palahelpuploader0Procedure;

import palamod.network.UploaderguipalahelpButtonMessage;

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

public class UploaderguipalahelpScreen extends AbstractContainerScreen<UploaderguipalahelpMenu> implements PalamodModScreens.ScreenAccessor {
	private final Level world;
	private final int x, y, z;
	private final Player entity;
	private boolean menuStateUpdateActive = false;
	private Button button_gui_example_wip;
	private static final Identifier IMAGE_0 = Identifier.parse("palamod:textures/screens/uploaderguipalahelp.png");

	public UploaderguipalahelpScreen(UploaderguipalahelpMenu container, Inventory inventory, Component title) {
		super(container, inventory, title, 319, 200);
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
		guiGraphics.blit(RenderPipelines.GUI_TEXTURED, IMAGE_0, this.leftPos + 0, this.topPos + 0, 0, 0, 319, 200, 319, 200);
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
			String labelText = Component.translatable("gui.palamod.uploaderguipalahelp.label_page_en_cours_de_redaction").getString();
			if (labelText != null) {
				int lineY = 24;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 21, lineY, -12829636, false);
					lineY += this.font.lineHeight + 2;
				}
			}
		}
		{
			String labelText = Component.translatable("gui.palamod.uploaderguipalahelp.label_this_page_is_working_in_progress").getString();
			if (labelText != null) {
				int lineY = 11;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 20, lineY, -12829636, false);
					lineY += this.font.lineHeight + 2;
				}
			}
		}
		{
			String labelText = Component.translatable("gui.palamod.uploaderguipalahelp.label_uploader").getString();
			if (labelText != null) {
				int lineY = 46;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 125, lineY, -65536, false);
					lineY += this.font.lineHeight + 2;
				}
			}
		}
		{
			String labelText = Palahelpuploader0Procedure.execute(entity);
			if (labelText != null) {
				int lineY = 60;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 4, lineY, -12829636, false);
					lineY += this.font.lineHeight + 2;
				}
			}
		}
		{
			String labelText = Palahelpuploader1Procedure.execute(entity);
			if (labelText != null) {
				int lineY = 71;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 4, lineY, -12829636, false);
					lineY += this.font.lineHeight + 2;
				}
			}
		}
		{
			String labelText = Palahelpuploader2Procedure.execute(entity);
			if (labelText != null) {
				int lineY = 82;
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
		button_gui_example_wip = Button.builder(Component.translatable("gui.palamod.uploaderguipalahelp.button_gui_example_wip"), e -> {
			int x = UploaderguipalahelpScreen.this.x;
			int y = UploaderguipalahelpScreen.this.y;
			if (true) {
				ClientPacketDistributor.sendToServer(new UploaderguipalahelpButtonMessage(0, x, y, z));
				UploaderguipalahelpButtonMessage.handleButtonAction(entity, 0, x, y, z);
			}
		}).bounds(this.leftPos + 6, this.topPos + 170, 123, 20).build();
		this.addRenderableWidget(button_gui_example_wip);
	}
}