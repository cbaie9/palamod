package palamod.client.gui;

import palamod.world.inventory.PalamachineguiMenu;

import palamod.procedures.Grindertrans0Procedure;
import palamod.procedures.GetspritepalamachinecircleProcedure;

import palamod.init.PalamodModScreens;

import net.minecraft.world.level.Level;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.util.Mth;
import net.minecraft.resources.Identifier;
import net.minecraft.network.chat.Component;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.GuiGraphicsExtractor;

import com.mojang.blaze3d.platform.InputConstants;

public class PalamachineguiScreen extends AbstractContainerScreen<PalamachineguiMenu> implements PalamodModScreens.ScreenAccessor {
	private final Level world;
	private final int x, y, z;
	private final Player entity;
	private boolean menuStateUpdateActive = false;
	private static final Identifier IMAGE_0 = Identifier.parse("palamod:textures/screens/palamachinegui.png");
	private static final Identifier SPRITE_0 = Identifier.parse("palamod:textures/screens/circle_sprite_palamachine.png");

	public PalamachineguiScreen(PalamachineguiMenu container, Inventory inventory, Component title) {
		super(container, inventory, title, 176, 176);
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
		guiGraphics.blit(RenderPipelines.GUI_TEXTURED, IMAGE_0, this.leftPos + 0, this.topPos + 0, 0, 0, 176, 176, 176, 176);
		guiGraphics.blit(RenderPipelines.GUI_TEXTURED, SPRITE_0, this.leftPos + 48, this.topPos + 5, Mth.clamp((int) GetspritepalamachinecircleProcedure.execute(world, x, y, z) * 80, 0, 1040), 0, 80, 80, 1120, 80);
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
			String labelText = Component.translatable("gui.palamod.palamachinegui.label_palamachine").getString();
			if (labelText != null) {
				int lineY = 3;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 3, lineY, -3407872, false);
					lineY += this.font.lineHeight + 2;
				}
			}
		}
		{
			String labelText = Grindertrans0Procedure.execute();
			if (labelText != null) {
				int lineY = 84;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 4, lineY, -4671036, false);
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