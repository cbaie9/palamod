package palamod.client.gui;

import palamod.world.inventory.PalahelpblockMenu;

import palamod.procedures.ClosetheguitransProcedure;

import palamod.network.PalahelpblockButtonMessage;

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
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.GuiGraphicsExtractor;

import java.util.stream.Collectors;
import java.util.Arrays;

import com.mojang.blaze3d.platform.InputConstants;

public class PalahelpblockScreen extends AbstractContainerScreen<PalahelpblockMenu> implements PalamodModScreens.ScreenAccessor {
	private final Level world;
	private final int x, y, z;
	private final Player entity;
	private boolean menuStateUpdateActive = false;
	private Button button_ore;
	private Button button_trees;
	private Button button_machine;
	private Button button_fluid;
	private ImageButton imagebutton_close_gui_nohover;
	private ImageButton imagebutton_arrow_back_true_1;
	private static final Identifier IMAGE_0 = Identifier.parse("palamod:textures/screens/gui176_166.png");
	private static final Identifier IMAGE_1 = Identifier.parse("palamod:textures/screens/adminshopblockoakwood.png");
	private static final Identifier IMAGE_2 = Identifier.parse("palamod:textures/screens/left_gray_line.png");
	private static final Identifier IMAGE_3 = Identifier.parse("palamod:textures/screens/right_gray_line.png");
	private static final Identifier IMAGE_4 = Identifier.parse("palamod:textures/screens/pack.png");

	public PalahelpblockScreen(PalahelpblockMenu container, Inventory inventory, Component title) {
		super(container, inventory, title, 176, 166);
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
		if (mouseX > leftPos + 153 && mouseX < leftPos + 170 && mouseY > topPos + 4 && mouseY < topPos + 21) {
			String hoverText = ClosetheguitransProcedure.execute();
			if (hoverText != null) {
				guiGraphics.setComponentTooltipForNextFrame(font, Arrays.stream(hoverText.split("\\\\n|\\R")).map(Component::literal).collect(Collectors.toList()), mouseX, mouseY);
			}
		}
		if (mouseX > leftPos + 134 && mouseX < leftPos + 149 && mouseY > topPos + 5 && mouseY < topPos + 20) {
			String hoverText = Component.translatable("gui.palamod.palahelpblock.tooltip_back_to_palahelp_menu").getString();
			if (hoverText != null) {
				guiGraphics.setComponentTooltipForNextFrame(font, Arrays.stream(hoverText.split("\\\\n|\\R")).map(Component::literal).collect(Collectors.toList()), mouseX, mouseY);
			}
		}
		super.extractRenderState(guiGraphics, mouseX, mouseY, partialTicks);
	}

	@Override
	public void extractBackground(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY, float partialTicks) {
		super.extractBackground(guiGraphics, mouseX, mouseY, partialTicks);
		guiGraphics.blit(RenderPipelines.GUI_TEXTURED, IMAGE_0, this.leftPos + 0, this.topPos + 0, 0, 0, 176, 166, 176, 166);
		guiGraphics.blit(RenderPipelines.GUI_TEXTURED, IMAGE_1, this.leftPos + -1, this.topPos + 0, 0, 0, -1, -1, -1, -1);
		guiGraphics.blit(RenderPipelines.GUI_TEXTURED, IMAGE_2, this.leftPos + 0, this.topPos + 0, 0, 0, 100, 24, 100, 24);
		guiGraphics.blit(RenderPipelines.GUI_TEXTURED, IMAGE_3, this.leftPos + 76, this.topPos + 0, 0, 0, 100, 24, 100, 24);
		guiGraphics.blit(RenderPipelines.GUI_TEXTURED, IMAGE_4, this.leftPos + 6, this.topPos + 24, 0, 0, 63, 63, 63, 63);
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
			String labelText = Component.translatable("gui.palamod.palahelpblock.label_palahelp_block_menu").getString();
			if (labelText != null) {
				int lineY = 7;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 6, lineY, -1250068, false);
					lineY += this.font.lineHeight + 2;
				}
			}
		}
	}

	@Override
	public void init() {
		super.init();
		button_ore = Button.builder(Component.translatable("gui.palamod.palahelpblock.button_ore"), e -> {
			int x = PalahelpblockScreen.this.x;
			int y = PalahelpblockScreen.this.y;
			if (true) {
				ClientPacketDistributor.sendToServer(new PalahelpblockButtonMessage(0, x, y, z));
				PalahelpblockButtonMessage.handleButtonAction(entity, 0, x, y, z);
			}
		}).bounds(this.leftPos + 96, this.topPos + 31, 40, 20).build();
		this.addRenderableWidget(button_ore);
		button_trees = Button.builder(Component.translatable("gui.palamod.palahelpblock.button_trees"), e -> {
			int x = PalahelpblockScreen.this.x;
			int y = PalahelpblockScreen.this.y;
			if (true) {
				ClientPacketDistributor.sendToServer(new PalahelpblockButtonMessage(1, x, y, z));
				PalahelpblockButtonMessage.handleButtonAction(entity, 1, x, y, z);
			}
		}).bounds(this.leftPos + 96, this.topPos + 56, 50, 20).build();
		this.addRenderableWidget(button_trees);
		button_machine = Button.builder(Component.translatable("gui.palamod.palahelpblock.button_machine"), e -> {
			int x = PalahelpblockScreen.this.x;
			int y = PalahelpblockScreen.this.y;
			if (true) {
				ClientPacketDistributor.sendToServer(new PalahelpblockButtonMessage(2, x, y, z));
				PalahelpblockButtonMessage.handleButtonAction(entity, 2, x, y, z);
			}
		}).bounds(this.leftPos + 95, this.topPos + 83, 60, 20).build();
		this.addRenderableWidget(button_machine);
		button_fluid = Button.builder(Component.translatable("gui.palamod.palahelpblock.button_fluid"), e -> {
			int x = PalahelpblockScreen.this.x;
			int y = PalahelpblockScreen.this.y;
			if (true) {
				ClientPacketDistributor.sendToServer(new PalahelpblockButtonMessage(3, x, y, z));
				PalahelpblockButtonMessage.handleButtonAction(entity, 3, x, y, z);
			}
		}).bounds(this.leftPos + 96, this.topPos + 112, 50, 20).build();
		this.addRenderableWidget(button_fluid);
		imagebutton_close_gui_nohover = new ImageButton(this.leftPos + 153, this.topPos + 4, 17, 17,
				new WidgetSprites(Identifier.parse("palamod:textures/screens/close_gui_nohover.png"), Identifier.parse("palamod:textures/screens/close_gui_hover.png")), e -> {
					int x = PalahelpblockScreen.this.x;
					int y = PalahelpblockScreen.this.y;
					if (true) {
						ClientPacketDistributor.sendToServer(new PalahelpblockButtonMessage(4, x, y, z));
						PalahelpblockButtonMessage.handleButtonAction(entity, 4, x, y, z);
					}
				}) {
			@Override
			public void extractContents(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY, float partialTicks) {
				guiGraphics.blit(RenderPipelines.GUI_TEXTURED, sprites.get(isActive(), isHoveredOrFocused()), getX(), getY(), 0, 0, width, height, width, height);
			}
		};
		this.addRenderableWidget(imagebutton_close_gui_nohover);
		imagebutton_arrow_back_true_1 = new ImageButton(this.leftPos + 133, this.topPos + 4, 17, 17,
				new WidgetSprites(Identifier.parse("palamod:textures/screens/arrow_back_true_1.png"), Identifier.parse("palamod:textures/screens/arrow_back_true2.png")), e -> {
					int x = PalahelpblockScreen.this.x;
					int y = PalahelpblockScreen.this.y;
					if (true) {
						ClientPacketDistributor.sendToServer(new PalahelpblockButtonMessage(5, x, y, z));
						PalahelpblockButtonMessage.handleButtonAction(entity, 5, x, y, z);
					}
				}) {
			@Override
			public void extractContents(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY, float partialTicks) {
				guiGraphics.blit(RenderPipelines.GUI_TEXTURED, sprites.get(isActive(), isHoveredOrFocused()), getX(), getY(), 0, 0, width, height, width, height);
			}
		};
		this.addRenderableWidget(imagebutton_arrow_back_true_1);
	}
}