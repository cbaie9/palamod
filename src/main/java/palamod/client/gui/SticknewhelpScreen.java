package palamod.client.gui;

import palamod.world.inventory.SticknewhelpMenu;

import palamod.procedures.Getlabelnewstick1Procedure;
import palamod.procedures.ClosetheguitransProcedure;

import palamod.network.SticknewhelpButtonMessage;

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

public class SticknewhelpScreen extends AbstractContainerScreen<SticknewhelpMenu> implements PalamodModScreens.ScreenAccessor {
	private final Level world;
	private final int x, y, z;
	private final Player entity;
	private boolean menuStateUpdateActive = false;
	private ImageButton imagebutton_cross_no_button;
	private ImageButton imagebutton_arrow_adminshop;
	private ImageButton imagebutton_home_pixel_adminshop;
	private ImageButton imagebutton_speed_stick;
	private ImageButton imagebutton_jump_stick2;
	private ImageButton imagebutton_hyperjump_stick;
	private ImageButton imagebutton_heal_stick;
	private ImageButton imagebutton_damage_stick;
	private ImageButton imagebutton_strenghtstick;
	private ImageButton imagebutton_stickofgod;
	private static final Identifier IMAGE_0 = Identifier.parse("palamod:textures/screens/sticknewhelp.png");
	private static final Identifier IMAGE_1 = Identifier.parse("palamod:textures/screens/left_gray_line.png");
	private static final Identifier IMAGE_2 = Identifier.parse("palamod:textures/screens/mid_gray_line.png");
	private static final Identifier IMAGE_3 = Identifier.parse("palamod:textures/screens/mid_gray_line.png");
	private static final Identifier IMAGE_4 = Identifier.parse("palamod:textures/screens/right_gray_line.png");
	private static final Identifier IMAGE_5 = Identifier.parse("palamod:textures/screens/arrow_new.png");
	private static final Identifier IMAGE_6 = Identifier.parse("palamod:textures/screens/mid_gray_line.png");

	public SticknewhelpScreen(SticknewhelpMenu container, Inventory inventory, Component title) {
		super(container, inventory, title, 400, 225);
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
		if (mouseX > leftPos + 379 && mouseX < leftPos + 395 && mouseY > topPos + 4 && mouseY < topPos + 20) {
			String hoverText = ClosetheguitransProcedure.execute();
			if (hoverText != null) {
				guiGraphics.setComponentTooltipForNextFrame(font, Arrays.stream(hoverText.split("\\\\n|\\R")).map(Component::literal).collect(Collectors.toList()), mouseX, mouseY);
			}
		}
		super.extractRenderState(guiGraphics, mouseX, mouseY, partialTicks);
	}

	@Override
	public void extractBackground(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY, float partialTicks) {
		super.extractBackground(guiGraphics, mouseX, mouseY, partialTicks);
		guiGraphics.blit(RenderPipelines.GUI_TEXTURED, IMAGE_0, this.leftPos + 0, this.topPos + 0, 0, 0, 400, 225, 400, 225);
		guiGraphics.blit(RenderPipelines.GUI_TEXTURED, IMAGE_1, this.leftPos + 0, this.topPos + 0, 0, 0, 100, 24, 100, 24);
		guiGraphics.blit(RenderPipelines.GUI_TEXTURED, IMAGE_2, this.leftPos + 99, this.topPos + 0, 0, 0, 100, 24, 100, 24);
		guiGraphics.blit(RenderPipelines.GUI_TEXTURED, IMAGE_3, this.leftPos + 199, this.topPos + 0, 0, 0, 100, 24, 100, 24);
		guiGraphics.blit(RenderPipelines.GUI_TEXTURED, IMAGE_4, this.leftPos + 300, this.topPos + 0, 0, 0, 100, 24, 100, 24);
		guiGraphics.blit(RenderPipelines.GUI_TEXTURED, IMAGE_5, this.leftPos + 331, this.topPos + 144, 0, 0, 24, 10, 24, 10);
		guiGraphics.blit(RenderPipelines.GUI_TEXTURED, IMAGE_6, this.leftPos + 260, this.topPos + 0, 0, 0, 100, 24, 100, 24);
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
			String labelText = Component.translatable("gui.palamod.sticknewhelp.label_palahelp_stick").getString();
			if (labelText != null) {
				int lineY = 8;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 158, lineY, -1, false);
					lineY += this.font.lineHeight + 2;
				}
			}
		}
		{
			String labelText = Component.translatable("gui.palamod.sticknewhelp.label_effect_of_the_stick").getString();
			if (labelText != null) {
				int lineY = 26;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 4, lineY, -12829636, false);
					lineY += this.font.lineHeight + 2;
				}
			}
		}
		{
			String labelText = Component.translatable("gui.palamod.sticknewhelp.label_palamachine").getString();
			if (labelText != null) {
				int lineY = 106;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 61, lineY, -12829636, false);
					lineY += this.font.lineHeight + 2;
				}
			}
		}
		{
			String labelText = Component.translatable("gui.palamod.sticknewhelp.label_craft").getString();
			if (labelText != null) {
				int lineY = 83;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 3, lineY, -12829636, false);
					lineY += this.font.lineHeight + 2;
				}
			}
		}
		{
			String labelText = Getlabelnewstick1Procedure.execute(entity);
			if (labelText != null) {
				int lineY = 39;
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
		imagebutton_cross_no_button = new ImageButton(this.leftPos + 379, this.topPos + 4, 16, 16,
				new WidgetSprites(Identifier.parse("palamod:textures/screens/cross_no_button.png"), Identifier.parse("palamod:textures/screens/pointed_cross_no_button.png")), e -> {
					int x = SticknewhelpScreen.this.x;
					int y = SticknewhelpScreen.this.y;
					if (true) {
						ClientPacketDistributor.sendToServer(new SticknewhelpButtonMessage(0, x, y, z));
						SticknewhelpButtonMessage.handleButtonAction(entity, 0, x, y, z);
					}
				}) {
			@Override
			public void extractContents(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY, float partialTicks) {
				guiGraphics.blit(RenderPipelines.GUI_TEXTURED, sprites.get(isActive(), isHoveredOrFocused()), getX(), getY(), 0, 0, width, height, width, height);
			}
		};
		this.addRenderableWidget(imagebutton_cross_no_button);
		imagebutton_arrow_adminshop = new ImageButton(this.leftPos + 359, this.topPos + 4, 16, 16,
				new WidgetSprites(Identifier.parse("palamod:textures/screens/arrow_adminshop.png"), Identifier.parse("palamod:textures/screens/arrow_adminshop_poi.png")), e -> {
					int x = SticknewhelpScreen.this.x;
					int y = SticknewhelpScreen.this.y;
					if (true) {
						ClientPacketDistributor.sendToServer(new SticknewhelpButtonMessage(1, x, y, z));
						SticknewhelpButtonMessage.handleButtonAction(entity, 1, x, y, z);
					}
				}) {
			@Override
			public void extractContents(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY, float partialTicks) {
				guiGraphics.blit(RenderPipelines.GUI_TEXTURED, sprites.get(isActive(), isHoveredOrFocused()), getX(), getY(), 0, 0, width, height, width, height);
			}
		};
		this.addRenderableWidget(imagebutton_arrow_adminshop);
		imagebutton_home_pixel_adminshop = new ImageButton(this.leftPos + 342, this.topPos + 5, 16, 16,
				new WidgetSprites(Identifier.parse("palamod:textures/screens/home_pixel_adminshop.png"), Identifier.parse("palamod:textures/screens/pointec_home_pixel_adminshop.png")), e -> {
					int x = SticknewhelpScreen.this.x;
					int y = SticknewhelpScreen.this.y;
					if (true) {
						ClientPacketDistributor.sendToServer(new SticknewhelpButtonMessage(2, x, y, z));
						SticknewhelpButtonMessage.handleButtonAction(entity, 2, x, y, z);
					}
				}) {
			@Override
			public void extractContents(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY, float partialTicks) {
				guiGraphics.blit(RenderPipelines.GUI_TEXTURED, sprites.get(isActive(), isHoveredOrFocused()), getX(), getY(), 0, 0, width, height, width, height);
			}
		};
		this.addRenderableWidget(imagebutton_home_pixel_adminshop);
		imagebutton_speed_stick = new ImageButton(this.leftPos + 6, this.topPos + 4, 16, 16, new WidgetSprites(Identifier.parse("palamod:textures/screens/speed_stick.png"), Identifier.parse("palamod:textures/screens/speed_stick_hover_poi.png")),
				e -> {
					int x = SticknewhelpScreen.this.x;
					int y = SticknewhelpScreen.this.y;
					if (true) {
						ClientPacketDistributor.sendToServer(new SticknewhelpButtonMessage(3, x, y, z));
						SticknewhelpButtonMessage.handleButtonAction(entity, 3, x, y, z);
					}
				}) {
			@Override
			public void extractContents(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY, float partialTicks) {
				guiGraphics.blit(RenderPipelines.GUI_TEXTURED, sprites.get(isActive(), isHoveredOrFocused()), getX(), getY(), 0, 0, width, height, width, height);
			}
		};
		this.addRenderableWidget(imagebutton_speed_stick);
		imagebutton_jump_stick2 = new ImageButton(this.leftPos + 23, this.topPos + 4, 16, 16, new WidgetSprites(Identifier.parse("palamod:textures/screens/jump_stick2.png"), Identifier.parse("palamod:textures/screens/jump_stick_hover_poi.png")),
				e -> {
					int x = SticknewhelpScreen.this.x;
					int y = SticknewhelpScreen.this.y;
					if (true) {
						ClientPacketDistributor.sendToServer(new SticknewhelpButtonMessage(4, x, y, z));
						SticknewhelpButtonMessage.handleButtonAction(entity, 4, x, y, z);
					}
				}) {
			@Override
			public void extractContents(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY, float partialTicks) {
				guiGraphics.blit(RenderPipelines.GUI_TEXTURED, sprites.get(isActive(), isHoveredOrFocused()), getX(), getY(), 0, 0, width, height, width, height);
			}
		};
		this.addRenderableWidget(imagebutton_jump_stick2);
		imagebutton_hyperjump_stick = new ImageButton(this.leftPos + 42, this.topPos + 5, 16, 16,
				new WidgetSprites(Identifier.parse("palamod:textures/screens/hyperjump_stick.png"), Identifier.parse("palamod:textures/screens/hyper_jump_stick_hover_poi.png")), e -> {
					int x = SticknewhelpScreen.this.x;
					int y = SticknewhelpScreen.this.y;
					if (true) {
						ClientPacketDistributor.sendToServer(new SticknewhelpButtonMessage(5, x, y, z));
						SticknewhelpButtonMessage.handleButtonAction(entity, 5, x, y, z);
					}
				}) {
			@Override
			public void extractContents(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY, float partialTicks) {
				guiGraphics.blit(RenderPipelines.GUI_TEXTURED, sprites.get(isActive(), isHoveredOrFocused()), getX(), getY(), 0, 0, width, height, width, height);
			}
		};
		this.addRenderableWidget(imagebutton_hyperjump_stick);
		imagebutton_heal_stick = new ImageButton(this.leftPos + 61, this.topPos + 4, 16, 16, new WidgetSprites(Identifier.parse("palamod:textures/screens/heal_stick.png"), Identifier.parse("palamod:textures/screens/heal_stick_hover_poi.png")), e -> {
			int x = SticknewhelpScreen.this.x;
			int y = SticknewhelpScreen.this.y;
			if (true) {
				ClientPacketDistributor.sendToServer(new SticknewhelpButtonMessage(6, x, y, z));
				SticknewhelpButtonMessage.handleButtonAction(entity, 6, x, y, z);
			}
		}) {
			@Override
			public void extractContents(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY, float partialTicks) {
				guiGraphics.blit(RenderPipelines.GUI_TEXTURED, sprites.get(isActive(), isHoveredOrFocused()), getX(), getY(), 0, 0, width, height, width, height);
			}
		};
		this.addRenderableWidget(imagebutton_heal_stick);
		imagebutton_damage_stick = new ImageButton(this.leftPos + 79, this.topPos + 4, 16, 16, new WidgetSprites(Identifier.parse("palamod:textures/screens/damage_stick.png"), Identifier.parse("palamod:textures/screens/damage_stick_hover_poi.png")),
				e -> {
					int x = SticknewhelpScreen.this.x;
					int y = SticknewhelpScreen.this.y;
					if (true) {
						ClientPacketDistributor.sendToServer(new SticknewhelpButtonMessage(7, x, y, z));
						SticknewhelpButtonMessage.handleButtonAction(entity, 7, x, y, z);
					}
				}) {
			@Override
			public void extractContents(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY, float partialTicks) {
				guiGraphics.blit(RenderPipelines.GUI_TEXTURED, sprites.get(isActive(), isHoveredOrFocused()), getX(), getY(), 0, 0, width, height, width, height);
			}
		};
		this.addRenderableWidget(imagebutton_damage_stick);
		imagebutton_strenghtstick = new ImageButton(this.leftPos + 95, this.topPos + 5, 16, 16,
				new WidgetSprites(Identifier.parse("palamod:textures/screens/strenghtstick.png"), Identifier.parse("palamod:textures/screens/strenght_stick_hover_poi.png")), e -> {
					int x = SticknewhelpScreen.this.x;
					int y = SticknewhelpScreen.this.y;
					if (true) {
						ClientPacketDistributor.sendToServer(new SticknewhelpButtonMessage(8, x, y, z));
						SticknewhelpButtonMessage.handleButtonAction(entity, 8, x, y, z);
					}
				}) {
			@Override
			public void extractContents(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY, float partialTicks) {
				guiGraphics.blit(RenderPipelines.GUI_TEXTURED, sprites.get(isActive(), isHoveredOrFocused()), getX(), getY(), 0, 0, width, height, width, height);
			}
		};
		this.addRenderableWidget(imagebutton_strenghtstick);
		imagebutton_stickofgod = new ImageButton(this.leftPos + 113, this.topPos + 5, 16, 16, new WidgetSprites(Identifier.parse("palamod:textures/screens/stickofgod.png"), Identifier.parse("palamod:textures/screens/stick_of_gods_hover_poi.png")),
				e -> {
					int x = SticknewhelpScreen.this.x;
					int y = SticknewhelpScreen.this.y;
					if (true) {
						ClientPacketDistributor.sendToServer(new SticknewhelpButtonMessage(9, x, y, z));
						SticknewhelpButtonMessage.handleButtonAction(entity, 9, x, y, z);
					}
				}) {
			@Override
			public void extractContents(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY, float partialTicks) {
				guiGraphics.blit(RenderPipelines.GUI_TEXTURED, sprites.get(isActive(), isHoveredOrFocused()), getX(), getY(), 0, 0, width, height, width, height);
			}
		};
		this.addRenderableWidget(imagebutton_stickofgod);
	}
}