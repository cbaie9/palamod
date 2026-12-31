package palamod.client.gui;

import palamod.world.inventory.Palaerror0005Menu;

import palamod.network.Palaerror0005ButtonMessage;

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

public class Palaerror0005Screen extends AbstractContainerScreen<Palaerror0005Menu> implements PalamodModScreens.ScreenAccessor {
	private final Level world;
	private final int x, y, z;
	private final Player entity;
	private boolean menuStateUpdateActive = false;
	private Button button_quit;
	private static final Identifier IMAGE_0 = Identifier.parse("palamod:textures/screens/palaerror_0005.png");

	public Palaerror0005Screen(Palaerror0005Menu container, Inventory inventory, Component title) {
		super(container, inventory, title, 180, 80);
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
		guiGraphics.blit(RenderPipelines.GUI_TEXTURED, IMAGE_0, this.leftPos + -1, this.topPos + 0, 0, 0, 180, 80, 180, 80);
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
			String labelText = Component.translatable("gui.palamod.palaerror_0005.label_pala_err0r_0005").getString();
			if (labelText != null) {
				int lineY = 4;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 47, lineY, -12829636, false);
					lineY += this.font.lineHeight + 2;
				}
			}
		}
		{
			String labelText = Component.translatable("gui.palamod.palaerror_0005.label_you_dont_have_the_permission_to").getString();
			if (labelText != null) {
				int lineY = 26;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 5, lineY, -12829636, false);
					lineY += this.font.lineHeight + 2;
				}
			}
		}
		{
			String labelText = Component.translatable("gui.palamod.palaerror_0005.label_do_that_action").getString();
			if (labelText != null) {
				int lineY = 36;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 5, lineY, -12829636, false);
					lineY += this.font.lineHeight + 2;
				}
			}
		}
	}

	@Override
	public void init() {
		super.init();
		button_quit = Button.builder(Component.translatable("gui.palamod.palaerror_0005.button_quit"), e -> {
			int x = Palaerror0005Screen.this.x;
			int y = Palaerror0005Screen.this.y;
			if (true) {
				ClientPacketDistributor.sendToServer(new Palaerror0005ButtonMessage(0, x, y, z));
				Palaerror0005ButtonMessage.handleButtonAction(entity, 0, x, y, z);
			}
		}).bounds(this.leftPos + 68, this.topPos + 53, 46, 20).build();
		this.addRenderableWidget(button_quit);
	}
}