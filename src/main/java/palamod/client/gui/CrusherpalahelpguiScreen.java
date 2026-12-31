package palamod.client.gui;

import palamod.world.inventory.CrusherpalahelpguiMenu;

import palamod.procedures.TRADreturntosumarryProcedure;
import palamod.procedures.ClosetheguitransProcedure;

import palamod.network.CrusherpalahelpguiButtonMessage;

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

public class CrusherpalahelpguiScreen extends AbstractContainerScreen<CrusherpalahelpguiMenu> implements PalamodModScreens.ScreenAccessor {
	private final Level world;
	private final int x, y, z;
	private final Player entity;
	private boolean menuStateUpdateActive = false;
	private ImageButton imagebutton_cross_no_button;
	private ImageButton imagebutton_example_gui_button;
	private ImageButton imagebutton_arrow_adminshop;
	private ImageButton imagebutton_home_pixel_adminshop;
	private ImageButton imagebutton_book_button;
	private ImageButton imagebutton_sommaire_btn;
	private ImageButton imagebutton_arrow_palahelp_left_off;
	private static final Identifier IMAGE_0 = Identifier.parse("palamod:textures/screens/template_livre.png");
	private static final Identifier IMAGE_1 = Identifier.parse("palamod:textures/screens/crusher_front.png");

	public CrusherpalahelpguiScreen(CrusherpalahelpguiMenu container, Inventory inventory, Component title) {
		super(container, inventory, title, 420, 200);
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
		if (mouseX > leftPos + 163 && mouseX < leftPos + 183 && mouseY > topPos + 162 && mouseY < topPos + 180) {
			String hoverText = Component.translatable("gui.palamod.crusherpalahelpgui.tooltip_see_craft_for_crusher").getString();
			if (hoverText != null) {
				guiGraphics.setComponentTooltipForNextFrame(font, Arrays.stream(hoverText.split("\\\\n|\\R")).map(Component::literal).collect(Collectors.toList()), mouseX, mouseY);
			}
		}
		if (mouseX > leftPos + 395 && mouseX < leftPos + 411 && mouseY > topPos + 3 && mouseY < topPos + 19) {
			String hoverText = ClosetheguitransProcedure.execute();
			if (hoverText != null) {
				guiGraphics.setComponentTooltipForNextFrame(font, Arrays.stream(hoverText.split("\\\\n|\\R")).map(Component::literal).collect(Collectors.toList()), mouseX, mouseY);
			}
		}
		if (mouseX > leftPos + 224 && mouseX < leftPos + 244 && mouseY > topPos + 19 && mouseY < topPos + 38) {
			String hoverText = TRADreturntosumarryProcedure.execute();
			if (hoverText != null) {
				guiGraphics.setComponentTooltipForNextFrame(font, Arrays.stream(hoverText.split("\\\\n|\\R")).map(Component::literal).collect(Collectors.toList()), mouseX, mouseY);
			}
		}
		if (mouseX > leftPos + 67 && mouseX < leftPos + 103 && mouseY > topPos + 164 && mouseY < topPos + 184) {
			String hoverText = Component.translatable("gui.palamod.crusherpalahelpgui.tooltip_go_to_palahelp_grinder").getString();
			if (hoverText != null) {
				guiGraphics.setComponentTooltipForNextFrame(font, Arrays.stream(hoverText.split("\\\\n|\\R")).map(Component::literal).collect(Collectors.toList()), mouseX, mouseY);
			}
		}
		super.extractRenderState(guiGraphics, mouseX, mouseY, partialTicks);
	}

	@Override
	public void extractBackground(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY, float partialTicks) {
		super.extractBackground(guiGraphics, mouseX, mouseY, partialTicks);
		guiGraphics.blit(RenderPipelines.GUI_TEXTURED, IMAGE_0, this.leftPos + 50, this.topPos + 19, 0, 0, 320, 180, 320, 180);
		guiGraphics.blit(RenderPipelines.GUI_TEXTURED, IMAGE_1, this.leftPos + 68, this.topPos + 28, 0, 0, 16, 16, 16, 16);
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
			String labelText = Component.translatable("gui.palamod.crusherpalahelpgui.label_paladium_crusher_wiki").getString();
			if (labelText != null) {
				int lineY = 32;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 86, lineY, -13421773, false);
					lineY += this.font.lineHeight + 2;
				}
			}
		}
		{
			String labelText = Component.translatable("gui.palamod.crusherpalahelpgui.label_11_v1").getString();
			if (labelText != null) {
				int lineY = 184;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 374, lineY, -1, false);
					lineY += this.font.lineHeight + 2;
				}
			}
		}
		{
			String labelText = Component.translatable("gui.palamod.crusherpalahelpgui.label_this_is_the_crusher_the_machine").getString();
			if (labelText != null) {
				int lineY = 45;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 64, lineY, -12829636, false);
					lineY += this.font.lineHeight + 2;
				}
			}
		}
		{
			String labelText = Component.translatable("gui.palamod.crusherpalahelpgui.label_to_finish_the_creation_of_the_in").getString();
			if (labelText != null) {
				int lineY = 38;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 222, lineY, -65536, false);
					lineY += this.font.lineHeight + 2;
				}
			}
		}
		{
			String labelText = Component.translatable("gui.palamod.crusherpalahelpgui.label_note_its_not_mandatory_to_put").getString();
			if (labelText != null) {
				int lineY = 120;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 221, lineY, -26368, false);
					lineY += this.font.lineHeight + 2;
				}
			}
		}
		{
			String labelText = Component.translatable("gui.palamod.crusherpalahelpgui.label_you_can_see_all_the_crafts_here").getString();
			if (labelText != null) {
				int lineY = 139;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 64, lineY, -12829636, false);
					lineY += this.font.lineHeight + 2;
				}
			}
		}
	}

	@Override
	public void init() {
		super.init();
		imagebutton_cross_no_button = new ImageButton(this.leftPos + 395, this.topPos + 3, 16, 16,
				new WidgetSprites(Identifier.parse("palamod:textures/screens/cross_no_button.png"), Identifier.parse("palamod:textures/screens/pointed_cross_no_button.png")), e -> {
					int x = CrusherpalahelpguiScreen.this.x;
					int y = CrusherpalahelpguiScreen.this.y;
					if (true) {
						ClientPacketDistributor.sendToServer(new CrusherpalahelpguiButtonMessage(0, x, y, z));
						CrusherpalahelpguiButtonMessage.handleButtonAction(entity, 0, x, y, z);
					}
				}) {
			@Override
			public void extractContents(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY, float partialTicks) {
				guiGraphics.blit(RenderPipelines.GUI_TEXTURED, sprites.get(isActive(), isHoveredOrFocused()), getX(), getY(), 0, 0, width, height, width, height);
			}
		};
		this.addRenderableWidget(imagebutton_cross_no_button);
		imagebutton_example_gui_button = new ImageButton(this.leftPos + 372, this.topPos + 3, 16, 16,
				new WidgetSprites(Identifier.parse("palamod:textures/screens/example_gui_button.png"), Identifier.parse("palamod:textures/screens/example_gui_button_poi.png")), e -> {
					int x = CrusherpalahelpguiScreen.this.x;
					int y = CrusherpalahelpguiScreen.this.y;
					if (true) {
						ClientPacketDistributor.sendToServer(new CrusherpalahelpguiButtonMessage(1, x, y, z));
						CrusherpalahelpguiButtonMessage.handleButtonAction(entity, 1, x, y, z);
					}
				}) {
			@Override
			public void extractContents(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY, float partialTicks) {
				guiGraphics.blit(RenderPipelines.GUI_TEXTURED, sprites.get(isActive(), isHoveredOrFocused()), getX(), getY(), 0, 0, width, height, width, height);
			}
		};
		this.addRenderableWidget(imagebutton_example_gui_button);
		imagebutton_arrow_adminshop = new ImageButton(this.leftPos + 325, this.topPos + 3, 16, 16,
				new WidgetSprites(Identifier.parse("palamod:textures/screens/arrow_adminshop.png"), Identifier.parse("palamod:textures/screens/arrow_adminshop_poi.png")), e -> {
					int x = CrusherpalahelpguiScreen.this.x;
					int y = CrusherpalahelpguiScreen.this.y;
					if (true) {
						ClientPacketDistributor.sendToServer(new CrusherpalahelpguiButtonMessage(2, x, y, z));
						CrusherpalahelpguiButtonMessage.handleButtonAction(entity, 2, x, y, z);
					}
				}) {
			@Override
			public void extractContents(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY, float partialTicks) {
				guiGraphics.blit(RenderPipelines.GUI_TEXTURED, sprites.get(isActive(), isHoveredOrFocused()), getX(), getY(), 0, 0, width, height, width, height);
			}
		};
		this.addRenderableWidget(imagebutton_arrow_adminshop);
		imagebutton_home_pixel_adminshop = new ImageButton(this.leftPos + 348, this.topPos + 3, 16, 16,
				new WidgetSprites(Identifier.parse("palamod:textures/screens/home_pixel_adminshop.png"), Identifier.parse("palamod:textures/screens/pointec_home_pixel_adminshop.png")), e -> {
					int x = CrusherpalahelpguiScreen.this.x;
					int y = CrusherpalahelpguiScreen.this.y;
					if (true) {
						ClientPacketDistributor.sendToServer(new CrusherpalahelpguiButtonMessage(3, x, y, z));
						CrusherpalahelpguiButtonMessage.handleButtonAction(entity, 3, x, y, z);
					}
				}) {
			@Override
			public void extractContents(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY, float partialTicks) {
				guiGraphics.blit(RenderPipelines.GUI_TEXTURED, sprites.get(isActive(), isHoveredOrFocused()), getX(), getY(), 0, 0, width, height, width, height);
			}
		};
		this.addRenderableWidget(imagebutton_home_pixel_adminshop);
		imagebutton_book_button = new ImageButton(this.leftPos + 163, this.topPos + 162, 20, 18, new WidgetSprites(Identifier.parse("palamod:textures/screens/book_button.png"), Identifier.parse("palamod:textures/screens/book_button_hover.png")),
				e -> {
					int x = CrusherpalahelpguiScreen.this.x;
					int y = CrusherpalahelpguiScreen.this.y;
					if (true) {
						ClientPacketDistributor.sendToServer(new CrusherpalahelpguiButtonMessage(4, x, y, z));
						CrusherpalahelpguiButtonMessage.handleButtonAction(entity, 4, x, y, z);
					}
				}) {
			@Override
			public void extractContents(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY, float partialTicks) {
				guiGraphics.blit(RenderPipelines.GUI_TEXTURED, sprites.get(isActive(), isHoveredOrFocused()), getX(), getY(), 0, 0, width, height, width, height);
			}
		};
		this.addRenderableWidget(imagebutton_book_button);
		imagebutton_sommaire_btn = new ImageButton(this.leftPos + 227, this.topPos + 19, 14, 18, new WidgetSprites(Identifier.parse("palamod:textures/screens/sommaire_btn.png"), Identifier.parse("palamod:textures/screens/sommaire_btn.png")), e -> {
			int x = CrusherpalahelpguiScreen.this.x;
			int y = CrusherpalahelpguiScreen.this.y;
			if (true) {
				ClientPacketDistributor.sendToServer(new CrusherpalahelpguiButtonMessage(5, x, y, z));
				CrusherpalahelpguiButtonMessage.handleButtonAction(entity, 5, x, y, z);
			}
		}) {
			@Override
			public void extractContents(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY, float partialTicks) {
				guiGraphics.blit(RenderPipelines.GUI_TEXTURED, sprites.get(isActive(), isHoveredOrFocused()), getX(), getY(), 0, 0, width, height, width, height);
			}
		};
		this.addRenderableWidget(imagebutton_sommaire_btn);
		imagebutton_arrow_palahelp_left_off = new ImageButton(this.leftPos + 67, this.topPos + 164, 41, 20,
				new WidgetSprites(Identifier.parse("palamod:textures/screens/arrow_palahelp_left_off.png"), Identifier.parse("palamod:textures/screens/arrow_palahelp_left_on.png")), e -> {
					int x = CrusherpalahelpguiScreen.this.x;
					int y = CrusherpalahelpguiScreen.this.y;
					if (true) {
						ClientPacketDistributor.sendToServer(new CrusherpalahelpguiButtonMessage(6, x, y, z));
						CrusherpalahelpguiButtonMessage.handleButtonAction(entity, 6, x, y, z);
					}
				}) {
			@Override
			public void extractContents(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY, float partialTicks) {
				guiGraphics.blit(RenderPipelines.GUI_TEXTURED, sprites.get(isActive(), isHoveredOrFocused()), getX(), getY(), 0, 0, width, height, width, height);
			}
		};
		this.addRenderableWidget(imagebutton_arrow_palahelp_left_off);
	}
}