package palamod.client.gui;

import palamod.world.inventory.NewPalahelpGuiIntroMenu;

import palamod.network.NewPalahelpGuiIntroButtonMessage;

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

import java.util.stream.Collectors;
import java.util.Arrays;

import com.mojang.blaze3d.platform.InputConstants;

public class NewPalahelpGuiIntroScreen extends AbstractContainerScreen<NewPalahelpGuiIntroMenu> implements PalamodModScreens.ScreenAccessor {
	private final Level world;
	private final int x, y, z;
	private final Player entity;
	private boolean menuStateUpdateActive = false;
	private Button button_ores;
	private Button button_trees;
	private Button button_armors;
	private Button button_liquids;
	private Button button_commands;
	private Button button_jobs;
	private Button button_grinder;
	private Button button_palamachine;
	private Button button_crusher;
	private Button button_more;
	private Button button_legacy_palahelp;
	private static final Identifier IMAGE_0 = Identifier.parse("palamod:textures/screens/template_livre.png");
	private static final Identifier IMAGE_1 = Identifier.parse("palamod:textures/screens/paladium_block_photo.png");

	public NewPalahelpGuiIntroScreen(NewPalahelpGuiIntroMenu container, Inventory inventory, Component title) {
		super(container, inventory, title, 320, 180);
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
		if (mouseX > leftPos + 88 && mouseX < leftPos + 138 && mouseY > topPos + 155 && mouseY < topPos + 167) {
			String hoverText = Component.translatable("gui.palamod.new_palahelp_gui_intro.tooltip_can_also_be_accessible_by_the_co").getString();
			if (hoverText != null) {
				guiGraphics.setComponentTooltipForNextFrame(font, Arrays.stream(hoverText.split("\\\\n|\\R")).map(Component::literal).collect(Collectors.toList()), mouseX, mouseY);
			}
		}
		if (mouseX > leftPos + 17 && mouseX < leftPos + 117 && mouseY > topPos + 121 && mouseY < topPos + 141) {
			String hoverText = Component.translatable("gui.palamod.new_palahelp_gui_intro.tooltip_old_palahelp_because_this_versio").getString();
			if (hoverText != null) {
				guiGraphics.setComponentTooltipForNextFrame(font, Arrays.stream(hoverText.split("\\\\n|\\R")).map(Component::literal).collect(Collectors.toList()), mouseX, mouseY);
			}
		}
		super.extractRenderState(guiGraphics, mouseX, mouseY, partialTicks);
	}

	@Override
	public void extractBackground(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY, float partialTicks) {
		super.extractBackground(guiGraphics, mouseX, mouseY, partialTicks);
		guiGraphics.blit(RenderPipelines.GUI_TEXTURED, IMAGE_0, this.leftPos + 1, this.topPos + -2, 0, 0, 320, 180, 320, 180);
		guiGraphics.blit(RenderPipelines.GUI_TEXTURED, IMAGE_1, this.leftPos + 60, this.topPos + 32, 0, 0, 85, 84, 85, 84);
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
			String labelText = Component.translatable("gui.palamod.new_palahelp_gui_intro.label_palahelp").getString();
			if (labelText != null) {
				int lineY = 10;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 17, lineY, -52480, false);
					lineY += this.font.lineHeight + 2;
				}
			}
		}
		{
			String labelText = Component.translatable("gui.palamod.new_palahelp_gui_intro.label_thanks_for_install_my_mod").getString();
			if (labelText != null) {
				int lineY = 21;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 15, lineY, -12829636, false);
					lineY += this.font.lineHeight + 2;
				}
			}
		}
		{
			String labelText = Component.translatable("gui.palamod.new_palahelp_gui_intro.label_this_is_an_intern_wiki_for_the_m").getString();
			if (labelText != null) {
				int lineY = 142;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 17, lineY, -12829636, false);
					lineY += this.font.lineHeight + 2;
				}
			}
		}
		{
			String labelText = Component.translatable("gui.palamod.new_palahelp_gui_intro.label_for_the_mod").getString();
			if (labelText != null) {
				int lineY = 155;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 16, lineY, -12829636, false);
					lineY += this.font.lineHeight + 2;
				}
			}
		}
		{
			String labelText = Component.translatable("gui.palamod.new_palahelp_gui_intro.label_summary").getString();
			if (labelText != null) {
				int lineY = 14;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 218, lineY, -12829636, false);
					lineY += this.font.lineHeight + 2;
				}
			}
		}
		{
			String labelText = Component.translatable("gui.palamod.new_palahelp_gui_intro.label_machines").getString();
			if (labelText != null) {
				int lineY = 99;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 187, lineY, -16777063, false);
					lineY += this.font.lineHeight + 2;
				}
			}
		}
		{
			String labelText = Component.translatable("gui.palamod.new_palahelp_gui_intro.label_my_mod").getString();
			if (labelText != null) {
				int lineY = 30;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 17, lineY, -12829636, false);
					lineY += this.font.lineHeight + 2;
				}
			}
		}
	}

	@Override
	public void init() {
		super.init();
		button_ores = Button.builder(Component.translatable("gui.palamod.new_palahelp_gui_intro.button_ores"), e -> {
			int x = NewPalahelpGuiIntroScreen.this.x;
			int y = NewPalahelpGuiIntroScreen.this.y;
			if (true) {
				ClientPacketDistributor.sendToServer(new NewPalahelpGuiIntroButtonMessage(0, x, y, z));
				NewPalahelpGuiIntroButtonMessage.handleButtonAction(entity, 0, x, y, z);
			}
		}).bounds(this.leftPos + 188, this.topPos + 30, 50, 20).build();
		this.addRenderableWidget(button_ores);
		button_trees = Button.builder(Component.translatable("gui.palamod.new_palahelp_gui_intro.button_trees"), e -> {
			int x = NewPalahelpGuiIntroScreen.this.x;
			int y = NewPalahelpGuiIntroScreen.this.y;
			if (true) {
				ClientPacketDistributor.sendToServer(new NewPalahelpGuiIntroButtonMessage(1, x, y, z));
				NewPalahelpGuiIntroButtonMessage.handleButtonAction(entity, 1, x, y, z);
			}
		}).bounds(this.leftPos + 188, this.topPos + 54, 50, 20).build();
		this.addRenderableWidget(button_trees);
		button_armors = Button.builder(Component.translatable("gui.palamod.new_palahelp_gui_intro.button_armors"), e -> {
			int x = NewPalahelpGuiIntroScreen.this.x;
			int y = NewPalahelpGuiIntroScreen.this.y;
			if (true) {
				ClientPacketDistributor.sendToServer(new NewPalahelpGuiIntroButtonMessage(2, x, y, z));
				NewPalahelpGuiIntroButtonMessage.handleButtonAction(entity, 2, x, y, z);
			}
		}).bounds(this.leftPos + 242, this.topPos + 30, 61, 20).build();
		this.addRenderableWidget(button_armors);
		button_liquids = Button.builder(Component.translatable("gui.palamod.new_palahelp_gui_intro.button_liquids"), e -> {
			int x = NewPalahelpGuiIntroScreen.this.x;
			int y = NewPalahelpGuiIntroScreen.this.y;
			if (true) {
				ClientPacketDistributor.sendToServer(new NewPalahelpGuiIntroButtonMessage(3, x, y, z));
				NewPalahelpGuiIntroButtonMessage.handleButtonAction(entity, 3, x, y, z);
			}
		}).bounds(this.leftPos + 242, this.topPos + 54, 61, 20).build();
		this.addRenderableWidget(button_liquids);
		button_commands = Button.builder(Component.translatable("gui.palamod.new_palahelp_gui_intro.button_commands"), e -> {
			int x = NewPalahelpGuiIntroScreen.this.x;
			int y = NewPalahelpGuiIntroScreen.this.y;
			if (true) {
				ClientPacketDistributor.sendToServer(new NewPalahelpGuiIntroButtonMessage(4, x, y, z));
				NewPalahelpGuiIntroButtonMessage.handleButtonAction(entity, 4, x, y, z);
			}
		}).bounds(this.leftPos + 188, this.topPos + 76, 50, 20).build();
		this.addRenderableWidget(button_commands);
		button_jobs = Button.builder(Component.translatable("gui.palamod.new_palahelp_gui_intro.button_jobs"), e -> {
			int x = NewPalahelpGuiIntroScreen.this.x;
			int y = NewPalahelpGuiIntroScreen.this.y;
			if (true) {
				ClientPacketDistributor.sendToServer(new NewPalahelpGuiIntroButtonMessage(5, x, y, z));
				NewPalahelpGuiIntroButtonMessage.handleButtonAction(entity, 5, x, y, z);
			}
		}).bounds(this.leftPos + 242, this.topPos + 76, 61, 20).build();
		this.addRenderableWidget(button_jobs);
		button_grinder = Button.builder(Component.translatable("gui.palamod.new_palahelp_gui_intro.button_grinder"), e -> {
			int x = NewPalahelpGuiIntroScreen.this.x;
			int y = NewPalahelpGuiIntroScreen.this.y;
			if (true) {
				ClientPacketDistributor.sendToServer(new NewPalahelpGuiIntroButtonMessage(6, x, y, z));
				NewPalahelpGuiIntroButtonMessage.handleButtonAction(entity, 6, x, y, z);
			}
		}).bounds(this.leftPos + 188, this.topPos + 113, 50, 20).build();
		this.addRenderableWidget(button_grinder);
		button_palamachine = Button.builder(Component.translatable("gui.palamod.new_palahelp_gui_intro.button_palamachine"), e -> {
			int x = NewPalahelpGuiIntroScreen.this.x;
			int y = NewPalahelpGuiIntroScreen.this.y;
			if (true) {
				ClientPacketDistributor.sendToServer(new NewPalahelpGuiIntroButtonMessage(7, x, y, z));
				NewPalahelpGuiIntroButtonMessage.handleButtonAction(entity, 7, x, y, z);
			}
		}).bounds(this.leftPos + 242, this.topPos + 113, 61, 20).build();
		this.addRenderableWidget(button_palamachine);
		button_crusher = Button.builder(Component.translatable("gui.palamod.new_palahelp_gui_intro.button_crusher"), e -> {
			int x = NewPalahelpGuiIntroScreen.this.x;
			int y = NewPalahelpGuiIntroScreen.this.y;
			if (true) {
				ClientPacketDistributor.sendToServer(new NewPalahelpGuiIntroButtonMessage(8, x, y, z));
				NewPalahelpGuiIntroButtonMessage.handleButtonAction(entity, 8, x, y, z);
			}
		}).bounds(this.leftPos + 188, this.topPos + 135, 50, 20).build();
		this.addRenderableWidget(button_crusher);
		button_more = Button.builder(Component.translatable("gui.palamod.new_palahelp_gui_intro.button_more"), e -> {
		}).bounds(this.leftPos + 242, this.topPos + 134, 61, 20).build();
		this.addRenderableWidget(button_more);
		button_legacy_palahelp = Button.builder(Component.translatable("gui.palamod.new_palahelp_gui_intro.button_legacy_palahelp"), e -> {
			int x = NewPalahelpGuiIntroScreen.this.x;
			int y = NewPalahelpGuiIntroScreen.this.y;
			if (true) {
				ClientPacketDistributor.sendToServer(new NewPalahelpGuiIntroButtonMessage(10, x, y, z));
				NewPalahelpGuiIntroButtonMessage.handleButtonAction(entity, 10, x, y, z);
			}
		}).bounds(this.leftPos + 17, this.topPos + 121, 100, 20).build();
		this.addRenderableWidget(button_legacy_palahelp);
	}
}