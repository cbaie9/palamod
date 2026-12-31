package palamod.client.gui;

import palamod.world.inventory.PalahelpnewPalamachineMenu;

import palamod.procedures.GetDescriptionPalamachinePalahelpProcedure;
import palamod.procedures.ClosetheguitransProcedure;

import palamod.network.PalahelpnewPalamachineButtonMessage;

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

public class PalahelpnewPalamachineScreen extends AbstractContainerScreen<PalahelpnewPalamachineMenu> implements PalamodModScreens.ScreenAccessor {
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
	private ImageButton imagebutton_endium_medium_ring;
	private ImageButton imagebutton_endium_big_ring;
	private ImageButton imagebutton_unclaimfinder;
	private ImageButton imagebutton_unclaimfinder_orange;
	private ImageButton imagebutton_unclaimfinder_red;
	private ImageButton imagebutton_unclaimfinder_precise;
	private ImageButton imagebutton_heal_stick1;
	private static final Identifier IMAGE_0 = Identifier.parse("palamod:textures/screens/sticknewhelp.png");
	private static final Identifier IMAGE_1 = Identifier.parse("palamod:textures/screens/left_gray_line.png");
	private static final Identifier IMAGE_2 = Identifier.parse("palamod:textures/screens/mid_gray_line.png");
	private static final Identifier IMAGE_3 = Identifier.parse("palamod:textures/screens/mid_gray_line.png");
	private static final Identifier IMAGE_4 = Identifier.parse("palamod:textures/screens/right_gray_line.png");
	private static final Identifier IMAGE_5 = Identifier.parse("palamod:textures/screens/mid_gray_line.png");
	private static final Identifier SPRITE_0 = Identifier.parse("palamod:textures/screens/arrow_right_furnace_sprite.png");

	public PalahelpnewPalamachineScreen(PalahelpnewPalamachineMenu container, Inventory inventory, Component title) {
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
		if (mouseX > leftPos + 284 && mouseX < leftPos + 301 && mouseY > topPos + 81 && mouseY < topPos + 98) {
			String hoverText = Component.translatable("gui.palamod.palahelpnew_palamachine.tooltip_go_to_palahelp").getString();
			if (hoverText != null) {
				guiGraphics.setComponentTooltipForNextFrame(font, Arrays.stream(hoverText.split("\\\\n|\\R")).map(Component::literal).collect(Collectors.toList()), mouseX, mouseY);
			}
		}
		if (mouseX > leftPos + 42 && mouseX < leftPos + 60 && mouseY > topPos + 86 && mouseY < topPos + 98) {
			String hoverText = Component.translatable("gui.palamod.palahelpnew_palamachine.tooltip_paladium_small_ring").getString();
			if (hoverText != null) {
				guiGraphics.setComponentTooltipForNextFrame(font, Arrays.stream(hoverText.split("\\\\n|\\R")).map(Component::literal).collect(Collectors.toList()), mouseX, mouseY);
			}
		}
		if (mouseX > leftPos + 61 && mouseX < leftPos + 79 && mouseY > topPos + 86 && mouseY < topPos + 98) {
			String hoverText = Component.translatable("gui.palamod.palahelpnew_palamachine.tooltip_paladium_medium_ring").getString();
			if (hoverText != null) {
				guiGraphics.setComponentTooltipForNextFrame(font, Arrays.stream(hoverText.split("\\\\n|\\R")).map(Component::literal).collect(Collectors.toList()), mouseX, mouseY);
			}
		}
		if (mouseX > leftPos + 80 && mouseX < leftPos + 98 && mouseY > topPos + 86 && mouseY < topPos + 98) {
			String hoverText = Component.translatable("gui.palamod.palahelpnew_palamachine.tooltip_paladium_big_ring").getString();
			if (hoverText != null) {
				guiGraphics.setComponentTooltipForNextFrame(font, Arrays.stream(hoverText.split("\\\\n|\\R")).map(Component::literal).collect(Collectors.toList()), mouseX, mouseY);
			}
		}
		if (mouseX > leftPos + 99 && mouseX < leftPos + 116 && mouseY > topPos + 86 && mouseY < topPos + 98) {
			String hoverText = Component.translatable("gui.palamod.palahelpnew_palamachine.tooltip_green_paladium_small_ring").getString();
			if (hoverText != null) {
				guiGraphics.setComponentTooltipForNextFrame(font, Arrays.stream(hoverText.split("\\\\n|\\R")).map(Component::literal).collect(Collectors.toList()), mouseX, mouseY);
			}
		}
		if (mouseX > leftPos + 117 && mouseX < leftPos + 135 && mouseY > topPos + 86 && mouseY < topPos + 98) {
			String hoverText = Component.translatable("gui.palamod.palahelpnew_palamachine.tooltip_green_paladium_medium_ring").getString();
			if (hoverText != null) {
				guiGraphics.setComponentTooltipForNextFrame(font, Arrays.stream(hoverText.split("\\\\n|\\R")).map(Component::literal).collect(Collectors.toList()), mouseX, mouseY);
			}
		}
		if (mouseX > leftPos + 136 && mouseX < leftPos + 154 && mouseY > topPos + 86 && mouseY < topPos + 98) {
			String hoverText = Component.translatable("gui.palamod.palahelpnew_palamachine.tooltip_green_paladium_big_ring").getString();
			if (hoverText != null) {
				guiGraphics.setComponentTooltipForNextFrame(font, Arrays.stream(hoverText.split("\\\\n|\\R")).map(Component::literal).collect(Collectors.toList()), mouseX, mouseY);
			}
		}
		if (mouseX > leftPos + 155 && mouseX < leftPos + 173 && mouseY > topPos + 86 && mouseY < topPos + 98) {
			String hoverText = Component.translatable("gui.palamod.palahelpnew_palamachine.tooltip_endium_small_ring").getString();
			if (hoverText != null) {
				guiGraphics.setComponentTooltipForNextFrame(font, Arrays.stream(hoverText.split("\\\\n|\\R")).map(Component::literal).collect(Collectors.toList()), mouseX, mouseY);
			}
		}
		if (mouseX > leftPos + 174 && mouseX < leftPos + 192 && mouseY > topPos + 86 && mouseY < topPos + 98) {
			String hoverText = Component.translatable("gui.palamod.palahelpnew_palamachine.tooltip_endium_medium_ring").getString();
			if (hoverText != null) {
				guiGraphics.setComponentTooltipForNextFrame(font, Arrays.stream(hoverText.split("\\\\n|\\R")).map(Component::literal).collect(Collectors.toList()), mouseX, mouseY);
			}
		}
		if (mouseX > leftPos + 193 && mouseX < leftPos + 211 && mouseY > topPos + 86 && mouseY < topPos + 98) {
			String hoverText = Component.translatable("gui.palamod.palahelpnew_palamachine.tooltip_endium_big_ring").getString();
			if (hoverText != null) {
				guiGraphics.setComponentTooltipForNextFrame(font, Arrays.stream(hoverText.split("\\\\n|\\R")).map(Component::literal).collect(Collectors.toList()), mouseX, mouseY);
			}
		}
		if (mouseX > leftPos + 212 && mouseX < leftPos + 229 && mouseY > topPos + 81 && mouseY < topPos + 98) {
			String hoverText = Component.translatable("gui.palamod.palahelpnew_palamachine.tooltip_green_unclaim_finder").getString();
			if (hoverText != null) {
				guiGraphics.setComponentTooltipForNextFrame(font, Arrays.stream(hoverText.split("\\\\n|\\R")).map(Component::literal).collect(Collectors.toList()), mouseX, mouseY);
			}
		}
		if (mouseX > leftPos + 230 && mouseX < leftPos + 247 && mouseY > topPos + 81 && mouseY < topPos + 98) {
			String hoverText = Component.translatable("gui.palamod.palahelpnew_palamachine.tooltip_orange_unclaim_finder").getString();
			if (hoverText != null) {
				guiGraphics.setComponentTooltipForNextFrame(font, Arrays.stream(hoverText.split("\\\\n|\\R")).map(Component::literal).collect(Collectors.toList()), mouseX, mouseY);
			}
		}
		if (mouseX > leftPos + 248 && mouseX < leftPos + 265 && mouseY > topPos + 81 && mouseY < topPos + 98) {
			String hoverText = Component.translatable("gui.palamod.palahelpnew_palamachine.tooltip_red_unclaim_finder").getString();
			if (hoverText != null) {
				guiGraphics.setComponentTooltipForNextFrame(font, Arrays.stream(hoverText.split("\\\\n|\\R")).map(Component::literal).collect(Collectors.toList()), mouseX, mouseY);
			}
		}
		if (mouseX > leftPos + 266 && mouseX < leftPos + 283 && mouseY > topPos + 81 && mouseY < topPos + 98) {
			String hoverText = Component.translatable("gui.palamod.palahelpnew_palamachine.tooltip_blue_unclaim_finder").getString();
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
		guiGraphics.blit(RenderPipelines.GUI_TEXTURED, IMAGE_5, this.leftPos + 260, this.topPos + 0, 0, 0, 100, 24, 100, 24);
		guiGraphics.blit(RenderPipelines.GUI_TEXTURED, SPRITE_0, this.leftPos + 333, this.topPos + 143, 0, 0, 22, 15, 506, 15);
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
			String labelText = Component.translatable("gui.palamod.palahelpnew_palamachine.label_palahelp_stick").getString();
			if (labelText != null) {
				int lineY = 8;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 158, lineY, -1, false);
					lineY += this.font.lineHeight + 2;
				}
			}
		}
		{
			String labelText = Component.translatable("gui.palamod.palahelpnew_palamachine.label_effect_of_the_stick").getString();
			if (labelText != null) {
				int lineY = 26;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 4, lineY, -1, false);
					lineY += this.font.lineHeight + 2;
				}
			}
		}
		{
			String labelText = Component.translatable("gui.palamod.palahelpnew_palamachine.label_palamachine").getString();
			if (labelText != null) {
				int lineY = 106;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 61, lineY, -1, false);
					lineY += this.font.lineHeight + 2;
				}
			}
		}
		{
			String labelText = Component.translatable("gui.palamod.palahelpnew_palamachine.label_craft").getString();
			if (labelText != null) {
				int lineY = 88;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 5, lineY, -1, false);
					lineY += this.font.lineHeight + 2;
				}
			}
		}
		{
			String labelText = GetDescriptionPalamachinePalahelpProcedure.execute(entity);
			if (labelText != null) {
				int lineY = 59;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 4, lineY, -1, false);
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
					int x = PalahelpnewPalamachineScreen.this.x;
					int y = PalahelpnewPalamachineScreen.this.y;
					if (true) {
						ClientPacketDistributor.sendToServer(new PalahelpnewPalamachineButtonMessage(0, x, y, z));
						PalahelpnewPalamachineButtonMessage.handleButtonAction(entity, 0, x, y, z);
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
					int x = PalahelpnewPalamachineScreen.this.x;
					int y = PalahelpnewPalamachineScreen.this.y;
					if (true) {
						ClientPacketDistributor.sendToServer(new PalahelpnewPalamachineButtonMessage(1, x, y, z));
						PalahelpnewPalamachineButtonMessage.handleButtonAction(entity, 1, x, y, z);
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
					int x = PalahelpnewPalamachineScreen.this.x;
					int y = PalahelpnewPalamachineScreen.this.y;
					if (true) {
						ClientPacketDistributor.sendToServer(new PalahelpnewPalamachineButtonMessage(2, x, y, z));
						PalahelpnewPalamachineButtonMessage.handleButtonAction(entity, 2, x, y, z);
					}
				}) {
			@Override
			public void extractContents(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY, float partialTicks) {
				guiGraphics.blit(RenderPipelines.GUI_TEXTURED, sprites.get(isActive(), isHoveredOrFocused()), getX(), getY(), 0, 0, width, height, width, height);
			}
		};
		this.addRenderableWidget(imagebutton_home_pixel_adminshop);
		imagebutton_speed_stick = new ImageButton(this.leftPos + 43, this.topPos + 84, 16, 16, new WidgetSprites(Identifier.parse("palamod:textures/screens/paladium_small_ring.png"), Identifier.parse("palamod:textures/screens/white_small_ring.png")),
				e -> {
					int x = PalahelpnewPalamachineScreen.this.x;
					int y = PalahelpnewPalamachineScreen.this.y;
					if (true) {
						ClientPacketDistributor.sendToServer(new PalahelpnewPalamachineButtonMessage(3, x, y, z));
						PalahelpnewPalamachineButtonMessage.handleButtonAction(entity, 3, x, y, z);
					}
				}) {
			@Override
			public void extractContents(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY, float partialTicks) {
				guiGraphics.blit(RenderPipelines.GUI_TEXTURED, sprites.get(isActive(), isHoveredOrFocused()), getX(), getY(), 0, 0, width, height, width, height);
			}
		};
		this.addRenderableWidget(imagebutton_speed_stick);
		imagebutton_jump_stick2 = new ImageButton(this.leftPos + 62, this.topPos + 84, 16, 16,
				new WidgetSprites(Identifier.parse("palamod:textures/screens/paladium_medium_ring.png"), Identifier.parse("palamod:textures/screens/white_medium_ring.png")), e -> {
					int x = PalahelpnewPalamachineScreen.this.x;
					int y = PalahelpnewPalamachineScreen.this.y;
					if (true) {
						ClientPacketDistributor.sendToServer(new PalahelpnewPalamachineButtonMessage(4, x, y, z));
						PalahelpnewPalamachineButtonMessage.handleButtonAction(entity, 4, x, y, z);
					}
				}) {
			@Override
			public void extractContents(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY, float partialTicks) {
				guiGraphics.blit(RenderPipelines.GUI_TEXTURED, sprites.get(isActive(), isHoveredOrFocused()), getX(), getY(), 0, 0, width, height, width, height);
			}
		};
		this.addRenderableWidget(imagebutton_jump_stick2);
		imagebutton_hyperjump_stick = new ImageButton(this.leftPos + 81, this.topPos + 85, 16, 16, new WidgetSprites(Identifier.parse("palamod:textures/screens/paladium_big_ring.png"), Identifier.parse("palamod:textures/screens/white_big_ring.png")),
				e -> {
					int x = PalahelpnewPalamachineScreen.this.x;
					int y = PalahelpnewPalamachineScreen.this.y;
					if (true) {
						ClientPacketDistributor.sendToServer(new PalahelpnewPalamachineButtonMessage(5, x, y, z));
						PalahelpnewPalamachineButtonMessage.handleButtonAction(entity, 5, x, y, z);
					}
				}) {
			@Override
			public void extractContents(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY, float partialTicks) {
				guiGraphics.blit(RenderPipelines.GUI_TEXTURED, sprites.get(isActive(), isHoveredOrFocused()), getX(), getY(), 0, 0, width, height, width, height);
			}
		};
		this.addRenderableWidget(imagebutton_hyperjump_stick);
		imagebutton_heal_stick = new ImageButton(this.leftPos + 100, this.topPos + 84, 16, 16,
				new WidgetSprites(Identifier.parse("palamod:textures/screens/green_paladium_small_ring.png"), Identifier.parse("palamod:textures/screens/white_small_ring.png")), e -> {
					int x = PalahelpnewPalamachineScreen.this.x;
					int y = PalahelpnewPalamachineScreen.this.y;
					if (true) {
						ClientPacketDistributor.sendToServer(new PalahelpnewPalamachineButtonMessage(6, x, y, z));
						PalahelpnewPalamachineButtonMessage.handleButtonAction(entity, 6, x, y, z);
					}
				}) {
			@Override
			public void extractContents(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY, float partialTicks) {
				guiGraphics.blit(RenderPipelines.GUI_TEXTURED, sprites.get(isActive(), isHoveredOrFocused()), getX(), getY(), 0, 0, width, height, width, height);
			}
		};
		this.addRenderableWidget(imagebutton_heal_stick);
		imagebutton_damage_stick = new ImageButton(this.leftPos + 118, this.topPos + 84, 16, 16,
				new WidgetSprites(Identifier.parse("palamod:textures/screens/green_paladium_medium_ring.png"), Identifier.parse("palamod:textures/screens/white_medium_ring.png")), e -> {
					int x = PalahelpnewPalamachineScreen.this.x;
					int y = PalahelpnewPalamachineScreen.this.y;
					if (true) {
						ClientPacketDistributor.sendToServer(new PalahelpnewPalamachineButtonMessage(7, x, y, z));
						PalahelpnewPalamachineButtonMessage.handleButtonAction(entity, 7, x, y, z);
					}
				}) {
			@Override
			public void extractContents(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY, float partialTicks) {
				guiGraphics.blit(RenderPipelines.GUI_TEXTURED, sprites.get(isActive(), isHoveredOrFocused()), getX(), getY(), 0, 0, width, height, width, height);
			}
		};
		this.addRenderableWidget(imagebutton_damage_stick);
		imagebutton_strenghtstick = new ImageButton(this.leftPos + 137, this.topPos + 85, 16, 16,
				new WidgetSprites(Identifier.parse("palamod:textures/screens/green_paladium_big_ring.png"), Identifier.parse("palamod:textures/screens/white_big_ring.png")), e -> {
					int x = PalahelpnewPalamachineScreen.this.x;
					int y = PalahelpnewPalamachineScreen.this.y;
					if (true) {
						ClientPacketDistributor.sendToServer(new PalahelpnewPalamachineButtonMessage(8, x, y, z));
						PalahelpnewPalamachineButtonMessage.handleButtonAction(entity, 8, x, y, z);
					}
				}) {
			@Override
			public void extractContents(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY, float partialTicks) {
				guiGraphics.blit(RenderPipelines.GUI_TEXTURED, sprites.get(isActive(), isHoveredOrFocused()), getX(), getY(), 0, 0, width, height, width, height);
			}
		};
		this.addRenderableWidget(imagebutton_strenghtstick);
		imagebutton_stickofgod = new ImageButton(this.leftPos + 156, this.topPos + 84, 16, 16, new WidgetSprites(Identifier.parse("palamod:textures/screens/endium_small_ring.png"), Identifier.parse("palamod:textures/screens/white_small_ring.png")),
				e -> {
					int x = PalahelpnewPalamachineScreen.this.x;
					int y = PalahelpnewPalamachineScreen.this.y;
					if (true) {
						ClientPacketDistributor.sendToServer(new PalahelpnewPalamachineButtonMessage(9, x, y, z));
						PalahelpnewPalamachineButtonMessage.handleButtonAction(entity, 9, x, y, z);
					}
				}) {
			@Override
			public void extractContents(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY, float partialTicks) {
				guiGraphics.blit(RenderPipelines.GUI_TEXTURED, sprites.get(isActive(), isHoveredOrFocused()), getX(), getY(), 0, 0, width, height, width, height);
			}
		};
		this.addRenderableWidget(imagebutton_stickofgod);
		imagebutton_endium_medium_ring = new ImageButton(this.leftPos + 175, this.topPos + 84, 16, 16,
				new WidgetSprites(Identifier.parse("palamod:textures/screens/endium_medium_ring.png"), Identifier.parse("palamod:textures/screens/white_medium_ring.png")), e -> {
					int x = PalahelpnewPalamachineScreen.this.x;
					int y = PalahelpnewPalamachineScreen.this.y;
					if (true) {
						ClientPacketDistributor.sendToServer(new PalahelpnewPalamachineButtonMessage(10, x, y, z));
						PalahelpnewPalamachineButtonMessage.handleButtonAction(entity, 10, x, y, z);
					}
				}) {
			@Override
			public void extractContents(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY, float partialTicks) {
				guiGraphics.blit(RenderPipelines.GUI_TEXTURED, sprites.get(isActive(), isHoveredOrFocused()), getX(), getY(), 0, 0, width, height, width, height);
			}
		};
		this.addRenderableWidget(imagebutton_endium_medium_ring);
		imagebutton_endium_big_ring = new ImageButton(this.leftPos + 194, this.topPos + 85, 16, 16, new WidgetSprites(Identifier.parse("palamod:textures/screens/endium_big_ring.png"), Identifier.parse("palamod:textures/screens/white_big_ring.png")),
				e -> {
					int x = PalahelpnewPalamachineScreen.this.x;
					int y = PalahelpnewPalamachineScreen.this.y;
					if (true) {
						ClientPacketDistributor.sendToServer(new PalahelpnewPalamachineButtonMessage(11, x, y, z));
						PalahelpnewPalamachineButtonMessage.handleButtonAction(entity, 11, x, y, z);
					}
				}) {
			@Override
			public void extractContents(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY, float partialTicks) {
				guiGraphics.blit(RenderPipelines.GUI_TEXTURED, sprites.get(isActive(), isHoveredOrFocused()), getX(), getY(), 0, 0, width, height, width, height);
			}
		};
		this.addRenderableWidget(imagebutton_endium_big_ring);
		imagebutton_unclaimfinder = new ImageButton(this.leftPos + 213, this.topPos + 82, 16, 16,
				new WidgetSprites(Identifier.parse("palamod:textures/screens/unclaimfinder.png"), Identifier.parse("palamod:textures/screens/white_unclaim_finder.png")), e -> {
					int x = PalahelpnewPalamachineScreen.this.x;
					int y = PalahelpnewPalamachineScreen.this.y;
					if (true) {
						ClientPacketDistributor.sendToServer(new PalahelpnewPalamachineButtonMessage(12, x, y, z));
						PalahelpnewPalamachineButtonMessage.handleButtonAction(entity, 12, x, y, z);
					}
				}) {
			@Override
			public void extractContents(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY, float partialTicks) {
				guiGraphics.blit(RenderPipelines.GUI_TEXTURED, sprites.get(isActive(), isHoveredOrFocused()), getX(), getY(), 0, 0, width, height, width, height);
			}
		};
		this.addRenderableWidget(imagebutton_unclaimfinder);
		imagebutton_unclaimfinder_orange = new ImageButton(this.leftPos + 231, this.topPos + 82, 16, 16,
				new WidgetSprites(Identifier.parse("palamod:textures/screens/unclaimfinder_orange.png"), Identifier.parse("palamod:textures/screens/white_unclaim_finder.png")), e -> {
					int x = PalahelpnewPalamachineScreen.this.x;
					int y = PalahelpnewPalamachineScreen.this.y;
					if (true) {
						ClientPacketDistributor.sendToServer(new PalahelpnewPalamachineButtonMessage(13, x, y, z));
						PalahelpnewPalamachineButtonMessage.handleButtonAction(entity, 13, x, y, z);
					}
				}) {
			@Override
			public void extractContents(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY, float partialTicks) {
				guiGraphics.blit(RenderPipelines.GUI_TEXTURED, sprites.get(isActive(), isHoveredOrFocused()), getX(), getY(), 0, 0, width, height, width, height);
			}
		};
		this.addRenderableWidget(imagebutton_unclaimfinder_orange);
		imagebutton_unclaimfinder_red = new ImageButton(this.leftPos + 249, this.topPos + 82, 16, 16,
				new WidgetSprites(Identifier.parse("palamod:textures/screens/unclaimfinder_red.png"), Identifier.parse("palamod:textures/screens/white_unclaim_finder.png")), e -> {
					int x = PalahelpnewPalamachineScreen.this.x;
					int y = PalahelpnewPalamachineScreen.this.y;
					if (true) {
						ClientPacketDistributor.sendToServer(new PalahelpnewPalamachineButtonMessage(14, x, y, z));
						PalahelpnewPalamachineButtonMessage.handleButtonAction(entity, 14, x, y, z);
					}
				}) {
			@Override
			public void extractContents(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY, float partialTicks) {
				guiGraphics.blit(RenderPipelines.GUI_TEXTURED, sprites.get(isActive(), isHoveredOrFocused()), getX(), getY(), 0, 0, width, height, width, height);
			}
		};
		this.addRenderableWidget(imagebutton_unclaimfinder_red);
		imagebutton_unclaimfinder_precise = new ImageButton(this.leftPos + 267, this.topPos + 82, 16, 16,
				new WidgetSprites(Identifier.parse("palamod:textures/screens/unclaimfinder_precise.png"), Identifier.parse("palamod:textures/screens/white_unclaim_finder.png")), e -> {
					int x = PalahelpnewPalamachineScreen.this.x;
					int y = PalahelpnewPalamachineScreen.this.y;
					if (true) {
						ClientPacketDistributor.sendToServer(new PalahelpnewPalamachineButtonMessage(15, x, y, z));
						PalahelpnewPalamachineButtonMessage.handleButtonAction(entity, 15, x, y, z);
					}
				}) {
			@Override
			public void extractContents(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY, float partialTicks) {
				guiGraphics.blit(RenderPipelines.GUI_TEXTURED, sprites.get(isActive(), isHoveredOrFocused()), getX(), getY(), 0, 0, width, height, width, height);
			}
		};
		this.addRenderableWidget(imagebutton_unclaimfinder_precise);
		imagebutton_heal_stick1 = new ImageButton(this.leftPos + 284, this.topPos + 82, 16, 16, new WidgetSprites(Identifier.parse("palamod:textures/screens/heal_stick.png"), Identifier.parse("palamod:textures/screens/heal_stick_hover_poi.png")),
				e -> {
					int x = PalahelpnewPalamachineScreen.this.x;
					int y = PalahelpnewPalamachineScreen.this.y;
					if (true) {
						ClientPacketDistributor.sendToServer(new PalahelpnewPalamachineButtonMessage(16, x, y, z));
						PalahelpnewPalamachineButtonMessage.handleButtonAction(entity, 16, x, y, z);
					}
				}) {
			@Override
			public void extractContents(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY, float partialTicks) {
				guiGraphics.blit(RenderPipelines.GUI_TEXTURED, sprites.get(isActive(), isHoveredOrFocused()), getX(), getY(), 0, 0, width, height, width, height);
			}
		};
		this.addRenderableWidget(imagebutton_heal_stick1);
	}
}