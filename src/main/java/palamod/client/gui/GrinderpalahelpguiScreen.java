package palamod.client.gui;

import palamod.world.inventory.GrinderpalahelpguiMenu;

import palamod.procedures.TRADreturntosumarryProcedure;

import palamod.network.GrinderpalahelpguiButtonMessage;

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
import net.minecraft.client.gui.components.WidgetSprites;
import net.minecraft.client.gui.components.ImageButton;
import net.minecraft.client.gui.GuiGraphicsExtractor;

import java.util.stream.Collectors;
import java.util.Arrays;

import com.mojang.blaze3d.platform.InputConstants;

public class GrinderpalahelpguiScreen extends AbstractContainerScreen<GrinderpalahelpguiMenu> implements PalamodModScreens.ScreenAccessor {
	private final Level world;
	private final int x, y, z;
	private final Player entity;
	private boolean menuStateUpdateActive = false;
	private ImageButton imagebutton_arrow_adminshop;
	private ImageButton imagebutton_example_gui_button;
	private ImageButton imagebutton_sommaire_btn;
	private ImageButton imagebutton_arrow_palahelp_right_off;
	private static final Identifier IMAGE_0 = Identifier.parse("palamod:textures/screens/template_livre.png");
	private static final Identifier IMAGE_1 = Identifier.parse("palamod:textures/screens/underline_48px.png");
	private static final Identifier IMAGE_2 = Identifier.parse("palamod:textures/screens/underline_48px.png");
	private static final Identifier IMAGE_3 = Identifier.parse("palamod:textures/screens/underline_48px.png");
	private static final Identifier IMAGE_4 = Identifier.parse("palamod:textures/screens/underline_48px.png");
	private static final Identifier IMAGE_5 = Identifier.parse("palamod:textures/screens/grinder_palahelp_layer1.png");
	private static final Identifier IMAGE_6 = Identifier.parse("palamod:textures/screens/grinder_palahelp_layer2.png");

	public GrinderpalahelpguiScreen(GrinderpalahelpguiMenu container, Inventory inventory, Component title) {
		super(container, inventory, title, 319, 180);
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
	public boolean isPauseScreen() {
		return true;
	}

	@Override
	public void extractRenderState(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY, float partialTicks) {
		if (mouseX > leftPos + 10 && mouseX < leftPos + 156 && mouseY > topPos + 35 && mouseY < topPos + 64) {
			String hoverText = Component.translatable("gui.palamod.grinderpalahelpgui.tooltip_list_of_upgrades_that_the_mod_ha").getString();
			if (hoverText != null) {
				guiGraphics.setComponentTooltipForNextFrame(font, Arrays.stream(hoverText.split("\\\\n|\\R")).map(Component::literal).collect(Collectors.toList()), mouseX, mouseY);
			}
		}
		if (mouseX > leftPos + 14 && mouseX < leftPos + 75 && mouseY > topPos + 109 && mouseY < topPos + 121) {
			String hoverText = Component.translatable("gui.palamod.grinderpalahelpgui.tooltip_materials_needed_for_the_grinder").getString();
			if (hoverText != null) {
				guiGraphics.setComponentTooltipForNextFrame(font, Arrays.stream(hoverText.split("\\\\n|\\R")).map(Component::literal).collect(Collectors.toList()), mouseX, mouseY);
			}
		}
		if (mouseX > leftPos + 175 && mouseX < leftPos + 225 && mouseY > topPos + 92 && mouseY < topPos + 142) {
			String hoverText = Component.translatable("gui.palamod.grinderpalahelpgui.tooltip_layer_1_and_3_of_the_grinder").getString();
			if (hoverText != null) {
				guiGraphics.setComponentTooltipForNextFrame(font, Arrays.stream(hoverText.split("\\\\n|\\R")).map(Component::literal).collect(Collectors.toList()), mouseX, mouseY);
			}
		}
		if (mouseX > leftPos + 225 && mouseX < leftPos + 275 && mouseY > topPos + 92 && mouseY < topPos + 142) {
			String hoverText = Component.translatable("gui.palamod.grinderpalahelpgui.tooltip_layer_2_of_the_grinder").getString();
			if (hoverText != null) {
				guiGraphics.setComponentTooltipForNextFrame(font, Arrays.stream(hoverText.split("\\\\n|\\R")).map(Component::literal).collect(Collectors.toList()), mouseX, mouseY);
			}
		}
		if (mouseX > leftPos + 129 && mouseX < leftPos + 147 && mouseY > topPos + -2 && mouseY < topPos + 18) {
			String hoverText = TRADreturntosumarryProcedure.execute();
			if (hoverText != null) {
				guiGraphics.setComponentTooltipForNextFrame(font, Arrays.stream(hoverText.split("\\\\n|\\R")).map(Component::literal).collect(Collectors.toList()), mouseX, mouseY);
			}
		}
		if (mouseX > leftPos + 14 && mouseX < leftPos + 55 && mouseY > topPos + 144 && mouseY < topPos + 165) {
			String hoverText = Component.translatable("gui.palamod.grinderpalahelpgui.tooltip_return_to_previous_page_palahe").getString();
			if (hoverText != null) {
				guiGraphics.setComponentTooltipForNextFrame(font, Arrays.stream(hoverText.split("\\\\n|\\R")).map(Component::literal).collect(Collectors.toList()), mouseX, mouseY);
			}
		}
		if (mouseX > leftPos + 278 && mouseX < leftPos + 304 && mouseY > topPos + 107 && mouseY < topPos + 137) {
			String hoverText = Component.translatable("gui.palamod.grinderpalahelpgui.tooltip_example_graphical_user_interface").getString();
			if (hoverText != null) {
				guiGraphics.setComponentTooltipForNextFrame(font, Arrays.stream(hoverText.split("\\\\n|\\R")).map(Component::literal).collect(Collectors.toList()), mouseX, mouseY);
			}
		}
		if (mouseX > leftPos + 262 && mouseX < leftPos + 298 && mouseY > topPos + 146 && mouseY < topPos + 166) {
			String hoverText = Component.translatable("gui.palamod.grinderpalahelpgui.tooltip_go_to_palahelp_crusher").getString();
			if (hoverText != null) {
				guiGraphics.setComponentTooltipForNextFrame(font, Arrays.stream(hoverText.split("\\\\n|\\R")).map(Component::literal).collect(Collectors.toList()), mouseX, mouseY);
			}
		}
		super.extractRenderState(guiGraphics, mouseX, mouseY, partialTicks);
	}

	@Override
	public void extractBackground(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY, float partialTicks) {
		super.extractBackground(guiGraphics, mouseX, mouseY, partialTicks);
		guiGraphics.blit(RenderPipelines.GUI_TEXTURED, IMAGE_0, this.leftPos + 0, this.topPos + 0, 0, 0, 320, 180, 320, 180);
		guiGraphics.blit(RenderPipelines.GUI_TEXTURED, IMAGE_1, this.leftPos + 10, this.topPos + 39, 0, 0, 48, 16, 48, 16);
		guiGraphics.blit(RenderPipelines.GUI_TEXTURED, IMAGE_2, this.leftPos + 58, this.topPos + 39, 0, 0, 48, 16, 48, 16);
		guiGraphics.blit(RenderPipelines.GUI_TEXTURED, IMAGE_3, this.leftPos + 105, this.topPos + 39, 0, 0, 48, 16, 48, 16);
		guiGraphics.blit(RenderPipelines.GUI_TEXTURED, IMAGE_4, this.leftPos + 15, this.topPos + 105, 0, 0, 48, 16, 48, 16);
		guiGraphics.blit(RenderPipelines.GUI_TEXTURED, IMAGE_5, this.leftPos + 175, this.topPos + 92, 0, 0, 50, 50, 50, 50);
		guiGraphics.blit(RenderPipelines.GUI_TEXTURED, IMAGE_6, this.leftPos + 225, this.topPos + 92, 0, 0, 50, 50, 50, 50);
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
			String labelText = Component.translatable("gui.palamod.grinderpalahelpgui.label_grinder").getString();
			if (labelText != null) {
				int lineY = 12;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 27, lineY, -6750208, true);
					lineY += this.font.lineHeight + 2;
				}
			}
		}
		{
			String labelText = Component.translatable("gui.palamod.grinderpalahelpgui.label_the_grinder_is_a_machine_that_cr").getString();
			if (labelText != null) {
				int lineY = 25;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 15, lineY, -13421773, false);
					lineY += this.font.lineHeight + 2;
				}
			}
		}
		{
			String labelText = Component.translatable("gui.palamod.grinderpalahelpgui.label_you_can_also_apply_special_craft").getString();
			if (labelText != null) {
				int lineY = 70;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 13, lineY, -10066330, false);
					lineY += this.font.lineHeight + 2;
				}
			}
		}
		{
			String labelText = Component.translatable("gui.palamod.grinderpalahelpgui.label_requirement").getString();
			if (labelText != null) {
				int lineY = 111;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 14, lineY, -12829636, false);
					lineY += this.font.lineHeight + 2;
				}
			}
		}
		{
			String labelText = Component.translatable("gui.palamod.grinderpalahelpgui.label_beta4test_v2001").getString();
			if (labelText != null) {
				int lineY = 159;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 176, lineY, -12829636, false);
					lineY += this.font.lineHeight + 2;
				}
			}
		}
		{
			String labelText = Component.translatable("gui.palamod.grinderpalahelpgui.label_the_grinder_is_a_structurenso_y").getString();
			if (labelText != null) {
				int lineY = 26;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 173, lineY, -12829636, false);
					lineY += this.font.lineHeight + 2;
				}
			}
		}
		{
			String labelText = Component.translatable("gui.palamod.grinderpalahelpgui.label_here_the_3_layer_ofn_the_grinde").getString();
			if (labelText != null) {
				int lineY = 71;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 171, lineY, -12829636, false);
					lineY += this.font.lineHeight + 2;
				}
			}
		}
	}

	@Override
	public void init() {
		super.init();
		imagebutton_arrow_adminshop = new ImageButton(this.leftPos + 15, this.topPos + 145, 41, 20,
				new WidgetSprites(Identifier.parse("palamod:textures/screens/arrow_palahelp_left_off.png"), Identifier.parse("palamod:textures/screens/arrow_palahelp_left_on.png")), e -> {
					int x = GrinderpalahelpguiScreen.this.x;
					int y = GrinderpalahelpguiScreen.this.y;
					if (true) {
						ClientPacketDistributor.sendToServer(new GrinderpalahelpguiButtonMessage(0, x, y, z));
						GrinderpalahelpguiButtonMessage.handleButtonAction(entity, 0, x, y, z);
					}
				}) {
			@Override
			public void extractContents(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY, float partialTicks) {
				guiGraphics.blit(RenderPipelines.GUI_TEXTURED, sprites.get(isActive(), isHoveredOrFocused()), getX(), getY(), 0, 0, width, height, width, height);
			}
		};
		this.addRenderableWidget(imagebutton_arrow_adminshop);
		imagebutton_example_gui_button = new ImageButton(this.leftPos + 284, this.topPos + 116, 16, 16,
				new WidgetSprites(Identifier.parse("palamod:textures/screens/example_gui_button.png"), Identifier.parse("palamod:textures/screens/example_gui_button_poi.png")), e -> {
					int x = GrinderpalahelpguiScreen.this.x;
					int y = GrinderpalahelpguiScreen.this.y;
					if (true) {
						ClientPacketDistributor.sendToServer(new GrinderpalahelpguiButtonMessage(1, x, y, z));
						GrinderpalahelpguiButtonMessage.handleButtonAction(entity, 1, x, y, z);
					}
				}) {
			@Override
			public void extractContents(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY, float partialTicks) {
				guiGraphics.blit(RenderPipelines.GUI_TEXTURED, sprites.get(isActive(), isHoveredOrFocused()), getX(), getY(), 0, 0, width, height, width, height);
			}
		};
		this.addRenderableWidget(imagebutton_example_gui_button);
		imagebutton_sommaire_btn = new ImageButton(this.leftPos + 131, this.topPos + -1, 14, 18, new WidgetSprites(Identifier.parse("palamod:textures/screens/sommaire_btn.png"), Identifier.parse("palamod:textures/screens/sommaire_btn.png")), e -> {
			int x = GrinderpalahelpguiScreen.this.x;
			int y = GrinderpalahelpguiScreen.this.y;
			if (true) {
				ClientPacketDistributor.sendToServer(new GrinderpalahelpguiButtonMessage(2, x, y, z));
				GrinderpalahelpguiButtonMessage.handleButtonAction(entity, 2, x, y, z);
			}
		}) {
			@Override
			public void extractContents(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY, float partialTicks) {
				guiGraphics.blit(RenderPipelines.GUI_TEXTURED, sprites.get(isActive(), isHoveredOrFocused()), getX(), getY(), 0, 0, width, height, width, height);
			}
		};
		this.addRenderableWidget(imagebutton_sommaire_btn);
		imagebutton_arrow_palahelp_right_off = new ImageButton(this.leftPos + 262, this.topPos + 146, 41, 20,
				new WidgetSprites(Identifier.parse("palamod:textures/screens/arrow_palahelp_right_off.png"), Identifier.parse("palamod:textures/screens/arrow_palahelp_right_on.png")), e -> {
					int x = GrinderpalahelpguiScreen.this.x;
					int y = GrinderpalahelpguiScreen.this.y;
					if (true) {
						ClientPacketDistributor.sendToServer(new GrinderpalahelpguiButtonMessage(3, x, y, z));
						GrinderpalahelpguiButtonMessage.handleButtonAction(entity, 3, x, y, z);
					}
				}) {
			@Override
			public void extractContents(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY, float partialTicks) {
				guiGraphics.blit(RenderPipelines.GUI_TEXTURED, sprites.get(isActive(), isHoveredOrFocused()), getX(), getY(), 0, 0, width, height, width, height);
			}
		};
		this.addRenderableWidget(imagebutton_arrow_palahelp_right_off);
	}
}