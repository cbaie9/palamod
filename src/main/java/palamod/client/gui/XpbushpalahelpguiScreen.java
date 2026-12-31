package palamod.client.gui;

import palamod.world.inventory.XpbushpalahelpguiMenu;

import palamod.network.XpbushpalahelpguiButtonMessage;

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

import com.mojang.blaze3d.platform.InputConstants;

public class XpbushpalahelpguiScreen extends AbstractContainerScreen<XpbushpalahelpguiMenu> implements PalamodModScreens.ScreenAccessor {
	private final Level world;
	private final int x, y, z;
	private final Player entity;
	private boolean menuStateUpdateActive = false;
	private ImageButton imagebutton_arrow_adminshop;
	private ImageButton imagebutton_cross_no_button;
	private ImageButton imagebutton_home_pixel_adminshop;
	private static final Identifier IMAGE_0 = Identifier.parse("palamod:textures/screens/xpbushpalahelpgui.png");
	private static final Identifier IMAGE_1 = Identifier.parse("palamod:textures/screens/xp_berry.png");
	private static final Identifier IMAGE_2 = Identifier.parse("palamod:textures/screens/berry_xp_bush_fancy.png");
	private static final Identifier IMAGE_3 = Identifier.parse("palamod:textures/screens/left_gray_line.png");
	private static final Identifier IMAGE_4 = Identifier.parse("palamod:textures/screens/right_gray_line.png");

	public XpbushpalahelpguiScreen(XpbushpalahelpguiMenu container, Inventory inventory, Component title) {
		super(container, inventory, title, 200, 166);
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
		guiGraphics.blit(RenderPipelines.GUI_TEXTURED, IMAGE_0, this.leftPos + -1, this.topPos + 0, 0, 0, 200, 166, 200, 166);
		guiGraphics.blit(RenderPipelines.GUI_TEXTURED, IMAGE_1, this.leftPos + 4, this.topPos + 80, 0, 0, 32, 32, 32, 32);
		guiGraphics.blit(RenderPipelines.GUI_TEXTURED, IMAGE_2, this.leftPos + 6, this.topPos + 124, 0, 0, 16, 16, 16, 16);
		guiGraphics.blit(RenderPipelines.GUI_TEXTURED, IMAGE_3, this.leftPos + -1, this.topPos + 0, 0, 0, 100, 24, 100, 24);
		guiGraphics.blit(RenderPipelines.GUI_TEXTURED, IMAGE_4, this.leftPos + 99, this.topPos + 0, 0, 0, 100, 24, 100, 24);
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
			String labelText = Component.translatable("gui.palamod.xpbushpalahelpgui.label_xp_bush").getString();
			if (labelText != null) {
				int lineY = 7;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 4, lineY, -1, false);
					lineY += this.font.lineHeight + 2;
				}
			}
		}
		{
			String labelText = Component.translatable("gui.palamod.xpbushpalahelpgui.label_xp_bush_est_une_plant_qui_fait_p").getString();
			if (labelText != null) {
				int lineY = 25;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 2, lineY, -12829636, false);
					lineY += this.font.lineHeight + 2;
				}
			}
		}
		{
			String labelText = Component.translatable("gui.palamod.xpbushpalahelpgui.label_des_xp_berries_qui_vous_donne_de").getString();
			if (labelText != null) {
				int lineY = 35;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 2, lineY, -12829636, false);
					lineY += this.font.lineHeight + 2;
				}
			}
		}
		{
			String labelText = Component.translatable("gui.palamod.xpbushpalahelpgui.label_quand_vous_faites_clique_droit_d").getString();
			if (labelText != null) {
				int lineY = 46;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 2, lineY, -12829636, false);
					lineY += this.font.lineHeight + 2;
				}
			}
		}
		{
			String labelText = Component.translatable("gui.palamod.xpbushpalahelpgui.label_vous_pouvez_les_compresser_en").getString();
			if (labelText != null) {
				int lineY = 56;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 2, lineY, -12829636, false);
					lineY += this.font.lineHeight + 2;
				}
			}
		}
		{
			String labelText = Component.translatable("gui.palamod.xpbushpalahelpgui.label_compressed_xp_berries").getString();
			if (labelText != null) {
				int lineY = 67;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 2, lineY, -12829636, false);
					lineY += this.font.lineHeight + 2;
				}
			}
		}
		{
			String labelText = Component.translatable("gui.palamod.xpbushpalahelpgui.label_xp_berry").getString();
			if (labelText != null) {
				int lineY = 92;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 38, lineY, -12829636, false);
					lineY += this.font.lineHeight + 2;
				}
			}
		}
		{
			String labelText = Component.translatable("gui.palamod.xpbushpalahelpgui.label_xp_bush1").getString();
			if (labelText != null) {
				int lineY = 134;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 43, lineY, -12829636, false);
					lineY += this.font.lineHeight + 2;
				}
			}
		}
	}

	@Override
	public void init() {
		super.init();
		imagebutton_arrow_adminshop = new ImageButton(this.leftPos + 158, this.topPos + 5, 16, 16,
				new WidgetSprites(Identifier.parse("palamod:textures/screens/arrow_adminshop.png"), Identifier.parse("palamod:textures/screens/arrow_adminshop_poi.png")), e -> {
					int x = XpbushpalahelpguiScreen.this.x;
					int y = XpbushpalahelpguiScreen.this.y;
					if (true) {
						ClientPacketDistributor.sendToServer(new XpbushpalahelpguiButtonMessage(0, x, y, z));
						XpbushpalahelpguiButtonMessage.handleButtonAction(entity, 0, x, y, z);
					}
				}) {
			@Override
			public void extractContents(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY, float partialTicks) {
				guiGraphics.blit(RenderPipelines.GUI_TEXTURED, sprites.get(isActive(), isHoveredOrFocused()), getX(), getY(), 0, 0, width, height, width, height);
			}
		};
		this.addRenderableWidget(imagebutton_arrow_adminshop);
		imagebutton_cross_no_button = new ImageButton(this.leftPos + 177, this.topPos + 5, 16, 16,
				new WidgetSprites(Identifier.parse("palamod:textures/screens/cross_no_button.png"), Identifier.parse("palamod:textures/screens/pointed_cross_no_button.png")), e -> {
					int x = XpbushpalahelpguiScreen.this.x;
					int y = XpbushpalahelpguiScreen.this.y;
					if (true) {
						ClientPacketDistributor.sendToServer(new XpbushpalahelpguiButtonMessage(1, x, y, z));
						XpbushpalahelpguiButtonMessage.handleButtonAction(entity, 1, x, y, z);
					}
				}) {
			@Override
			public void extractContents(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY, float partialTicks) {
				guiGraphics.blit(RenderPipelines.GUI_TEXTURED, sprites.get(isActive(), isHoveredOrFocused()), getX(), getY(), 0, 0, width, height, width, height);
			}
		};
		this.addRenderableWidget(imagebutton_cross_no_button);
		imagebutton_home_pixel_adminshop = new ImageButton(this.leftPos + 139, this.topPos + 5, 16, 16,
				new WidgetSprites(Identifier.parse("palamod:textures/screens/home_pixel_adminshop.png"), Identifier.parse("palamod:textures/screens/pointec_home_pixel_adminshop.png")), e -> {
					int x = XpbushpalahelpguiScreen.this.x;
					int y = XpbushpalahelpguiScreen.this.y;
					if (true) {
						ClientPacketDistributor.sendToServer(new XpbushpalahelpguiButtonMessage(2, x, y, z));
						XpbushpalahelpguiButtonMessage.handleButtonAction(entity, 2, x, y, z);
					}
				}) {
			@Override
			public void extractContents(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY, float partialTicks) {
				guiGraphics.blit(RenderPipelines.GUI_TEXTURED, sprites.get(isActive(), isHoveredOrFocused()), getX(), getY(), 0, 0, width, height, width, height);
			}
		};
		this.addRenderableWidget(imagebutton_home_pixel_adminshop);
	}
}