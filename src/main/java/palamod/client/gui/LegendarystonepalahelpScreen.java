package palamod.client.gui;

import palamod.world.inventory.LegendarystonepalahelpMenu;

import palamod.network.LegendarystonepalahelpButtonMessage;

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

public class LegendarystonepalahelpScreen extends AbstractContainerScreen<LegendarystonepalahelpMenu> implements PalamodModScreens.ScreenAccessor {
	private final Level world;
	private final int x, y, z;
	private final Player entity;
	private boolean menuStateUpdateActive = false;
	private ImageButton imagebutton_cross_no_button;
	private ImageButton imagebutton_home_pixel_adminshop;
	private ImageButton imagebutton_arrow_adminshop;
	private static final Identifier IMAGE_0 = Identifier.parse("palamod:textures/screens/legendarystonepalahelp.png");
	private static final Identifier IMAGE_1 = Identifier.parse("palamod:textures/screens/legend_fortune.png");
	private static final Identifier IMAGE_2 = Identifier.parse("palamod:textures/screens/legend_invisibility.png");
	private static final Identifier IMAGE_3 = Identifier.parse("palamod:textures/screens/legend_jobs.png");
	private static final Identifier IMAGE_4 = Identifier.parse("palamod:textures/screens/legend_power.png");
	private static final Identifier IMAGE_5 = Identifier.parse("palamod:textures/screens/legend_tp.png");
	private static final Identifier IMAGE_6 = Identifier.parse("palamod:textures/screens/legend_random.png");
	private static final Identifier IMAGE_7 = Identifier.parse("palamod:textures/screens/left_gray_line.png");
	private static final Identifier IMAGE_8 = Identifier.parse("palamod:textures/screens/mid_gray_line.png");
	private static final Identifier IMAGE_9 = Identifier.parse("palamod:textures/screens/right_gray_line.png");

	public LegendarystonepalahelpScreen(LegendarystonepalahelpMenu container, Inventory inventory, Component title) {
		super(container, inventory, title, 220, 200);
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
		guiGraphics.blit(RenderPipelines.GUI_TEXTURED, IMAGE_0, this.leftPos + -1, this.topPos + 0, 0, 0, 220, 200, 220, 200);
		guiGraphics.blit(RenderPipelines.GUI_TEXTURED, IMAGE_1, this.leftPos + 10, this.topPos + 50, 0, 0, 16, 16, 16, 16);
		guiGraphics.blit(RenderPipelines.GUI_TEXTURED, IMAGE_2, this.leftPos + 10, this.topPos + 74, 0, 0, 16, 16, 16, 16);
		guiGraphics.blit(RenderPipelines.GUI_TEXTURED, IMAGE_3, this.leftPos + 10, this.topPos + 95, 0, 0, 16, 16, 16, 16);
		guiGraphics.blit(RenderPipelines.GUI_TEXTURED, IMAGE_4, this.leftPos + 10, this.topPos + 116, 0, 0, 16, 16, 16, 16);
		guiGraphics.blit(RenderPipelines.GUI_TEXTURED, IMAGE_5, this.leftPos + 10, this.topPos + 140, 0, 0, 16, 16, 16, 16);
		guiGraphics.blit(RenderPipelines.GUI_TEXTURED, IMAGE_6, this.leftPos + 11, this.topPos + 167, 0, 0, 16, 16, 16, 16);
		guiGraphics.blit(RenderPipelines.GUI_TEXTURED, IMAGE_7, this.leftPos + -1, this.topPos + 0, 0, 0, 100, 24, 100, 24);
		guiGraphics.blit(RenderPipelines.GUI_TEXTURED, IMAGE_8, this.leftPos + 88, this.topPos + 0, 0, 0, 100, 24, 100, 24);
		guiGraphics.blit(RenderPipelines.GUI_TEXTURED, IMAGE_9, this.leftPos + 119, this.topPos + 0, 0, 0, 100, 24, 100, 24);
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
			String labelText = Component.translatable("gui.palamod.legendarystonepalahelp.label_legendary_stone_wiki").getString();
			if (labelText != null) {
				int lineY = 7;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 3, lineY, -1, false);
					lineY += this.font.lineHeight + 2;
				}
			}
		}
		{
			String labelText = Component.translatable("gui.palamod.legendarystonepalahelp.label_forturne_permet_de_vous_give").getString();
			if (labelText != null) {
				int lineY = 54;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 26, lineY, -12829636, false);
					lineY += this.font.lineHeight + 2;
				}
			}
		}
		{
			String labelText = Component.translatable("gui.palamod.legendarystonepalahelp.label_note_utilisable_une_fois_tous_l").getString();
			if (labelText != null) {
				int lineY = 24;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 3, lineY, -16777012, false);
					lineY += this.font.lineHeight + 2;
				}
			}
		}
		{
			String labelText = Component.translatable("gui.palamod.legendarystonepalahelp.label_invisible_vous_rend_invisible").getString();
			if (labelText != null) {
				int lineY = 76;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 26, lineY, -12829636, false);
					lineY += this.font.lineHeight + 2;
				}
			}
		}
		{
			String labelText = Component.translatable("gui.palamod.legendarystonepalahelp.label_jobs_vous_donne_de_lxp").getString();
			if (labelText != null) {
				int lineY = 98;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 25, lineY, -12829636, false);
					lineY += this.font.lineHeight + 2;
				}
			}
		}
		{
			String labelText = Component.translatable("gui.palamod.legendarystonepalahelp.label_power_vous_permet_detre_prote").getString();
			if (labelText != null) {
				int lineY = 119;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 26, lineY, -12829636, false);
					lineY += this.font.lineHeight + 2;
				}
			}
		}
		{
			String labelText = Component.translatable("gui.palamod.legendarystonepalahelp.label_contre_la_fake_water").getString();
			if (labelText != null) {
				int lineY = 130;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 14, lineY, -12829636, false);
					lineY += this.font.lineHeight + 2;
				}
			}
		}
		{
			String labelText = Component.translatable("gui.palamod.legendarystonepalahelp.label_teleportation_vous_tp_aletorem").getString();
			if (labelText != null) {
				int lineY = 144;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 27, lineY, -12829636, false);
					lineY += this.font.lineHeight + 2;
				}
			}
		}
		{
			String labelText = Component.translatable("gui.palamod.legendarystonepalahelp.label_sur_la_map").getString();
			if (labelText != null) {
				int lineY = 157;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 13, lineY, -12829636, false);
					lineY += this.font.lineHeight + 2;
				}
			}
		}
		{
			String labelText = Component.translatable("gui.palamod.legendarystonepalahelp.label_random_vous_donne_une_des_5_pi").getString();
			if (labelText != null) {
				int lineY = 173;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 26, lineY, -12829636, false);
					lineY += this.font.lineHeight + 2;
				}
			}
		}
		{
			String labelText = Component.translatable("gui.palamod.legendarystonepalahelp.label_au_dessus").getString();
			if (labelText != null) {
				int lineY = 183;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 12, lineY, -12829636, false);
					lineY += this.font.lineHeight + 2;
				}
			}
		}
		{
			String labelText = Component.translatable("gui.palamod.legendarystonepalahelp.label_effect").getString();
			if (labelText != null) {
				int lineY = 85;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 27, lineY, -12829636, false);
					lineY += this.font.lineHeight + 2;
				}
			}
		}
	}

	@Override
	public void init() {
		super.init();
		imagebutton_cross_no_button = new ImageButton(this.leftPos + 198, this.topPos + 5, 16, 16,
				new WidgetSprites(Identifier.parse("palamod:textures/screens/cross_no_button.png"), Identifier.parse("palamod:textures/screens/pointed_cross_no_button.png")), e -> {
					int x = LegendarystonepalahelpScreen.this.x;
					int y = LegendarystonepalahelpScreen.this.y;
					if (true) {
						ClientPacketDistributor.sendToServer(new LegendarystonepalahelpButtonMessage(0, x, y, z));
						LegendarystonepalahelpButtonMessage.handleButtonAction(entity, 0, x, y, z);
					}
				}) {
			@Override
			public void extractContents(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY, float partialTicks) {
				guiGraphics.blit(RenderPipelines.GUI_TEXTURED, sprites.get(isActive(), isHoveredOrFocused()), getX(), getY(), 0, 0, width, height, width, height);
			}
		};
		this.addRenderableWidget(imagebutton_cross_no_button);
		imagebutton_home_pixel_adminshop = new ImageButton(this.leftPos + 164, this.topPos + 5, 16, 16,
				new WidgetSprites(Identifier.parse("palamod:textures/screens/home_pixel_adminshop.png"), Identifier.parse("palamod:textures/screens/pointec_home_pixel_adminshop.png")), e -> {
					int x = LegendarystonepalahelpScreen.this.x;
					int y = LegendarystonepalahelpScreen.this.y;
					if (true) {
						ClientPacketDistributor.sendToServer(new LegendarystonepalahelpButtonMessage(1, x, y, z));
						LegendarystonepalahelpButtonMessage.handleButtonAction(entity, 1, x, y, z);
					}
				}) {
			@Override
			public void extractContents(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY, float partialTicks) {
				guiGraphics.blit(RenderPipelines.GUI_TEXTURED, sprites.get(isActive(), isHoveredOrFocused()), getX(), getY(), 0, 0, width, height, width, height);
			}
		};
		this.addRenderableWidget(imagebutton_home_pixel_adminshop);
		imagebutton_arrow_adminshop = new ImageButton(this.leftPos + 180, this.topPos + 5, 16, 16,
				new WidgetSprites(Identifier.parse("palamod:textures/screens/arrow_adminshop.png"), Identifier.parse("palamod:textures/screens/arrow_adminshop_poi.png")), e -> {
					int x = LegendarystonepalahelpScreen.this.x;
					int y = LegendarystonepalahelpScreen.this.y;
					if (true) {
						ClientPacketDistributor.sendToServer(new LegendarystonepalahelpButtonMessage(2, x, y, z));
						LegendarystonepalahelpButtonMessage.handleButtonAction(entity, 2, x, y, z);
					}
				}) {
			@Override
			public void extractContents(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY, float partialTicks) {
				guiGraphics.blit(RenderPipelines.GUI_TEXTURED, sprites.get(isActive(), isHoveredOrFocused()), getX(), getY(), 0, 0, width, height, width, height);
			}
		};
		this.addRenderableWidget(imagebutton_arrow_adminshop);
	}
}