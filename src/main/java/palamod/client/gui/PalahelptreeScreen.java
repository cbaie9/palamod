package palamod.client.gui;

import palamod.world.inventory.PalahelptreeMenu;

import palamod.procedures.*;

import palamod.network.PalahelptreeButtonMessage;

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

public class PalahelptreeScreen extends AbstractContainerScreen<PalahelptreeMenu> implements PalamodModScreens.ScreenAccessor {
	private final Level world;
	private final int x, y, z;
	private final Player entity;
	private boolean menuStateUpdateActive = false;
	private ImageButton imagebutton_home_pixel_adminshop;
	private ImageButton imagebutton_arrow_adminshop;
	private ImageButton imagebutton_cross_no_button;
	private static final Identifier IMAGE_0 = Identifier.parse("palamod:textures/screens/palahelptree.png");
	private static final Identifier IMAGE_1 = Identifier.parse("palamod:textures/screens/erable_log.png");
	private static final Identifier IMAGE_2 = Identifier.parse("palamod:textures/screens/jacaranda_log.png");
	private static final Identifier IMAGE_3 = Identifier.parse("palamod:textures/screens/judeecercis_log.png");
	private static final Identifier IMAGE_4 = Identifier.parse("palamod:textures/screens/ostrya_log.png");
	private static final Identifier IMAGE_5 = Identifier.parse("palamod:textures/screens/left_gray_line.png");
	private static final Identifier IMAGE_6 = Identifier.parse("palamod:textures/screens/mid_gray_line.png");
	private static final Identifier IMAGE_7 = Identifier.parse("palamod:textures/screens/right_gray_line.png");

	public PalahelptreeScreen(PalahelptreeMenu container, Inventory inventory, Component title) {
		super(container, inventory, title, 220, 166);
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
		guiGraphics.blit(RenderPipelines.GUI_TEXTURED, IMAGE_0, this.leftPos + -1, this.topPos + 0, 0, 0, 220, 166, 220, 166);
		guiGraphics.blit(RenderPipelines.GUI_TEXTURED, IMAGE_1, this.leftPos + 10, this.topPos + 102, 0, 0, 16, 16, 16, 16);
		guiGraphics.blit(RenderPipelines.GUI_TEXTURED, IMAGE_2, this.leftPos + 10, this.topPos + 34, 0, 0, 16, 16, 16, 16);
		guiGraphics.blit(RenderPipelines.GUI_TEXTURED, IMAGE_3, this.leftPos + 10, this.topPos + 67, 0, 0, 16, 16, 16, 16);
		guiGraphics.blit(RenderPipelines.GUI_TEXTURED, IMAGE_4, this.leftPos + 10, this.topPos + 133, 0, 0, 16, 16, 16, 16);
		guiGraphics.blit(RenderPipelines.GUI_TEXTURED, IMAGE_5, this.leftPos + -1, this.topPos + 0, 0, 0, 100, 24, 100, 24);
		guiGraphics.blit(RenderPipelines.GUI_TEXTURED, IMAGE_6, this.leftPos + 77, this.topPos + 0, 0, 0, 100, 24, 100, 24);
		guiGraphics.blit(RenderPipelines.GUI_TEXTURED, IMAGE_7, this.leftPos + 119, this.topPos + 0, 0, 0, 100, 24, 100, 24);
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
		guiGraphics.text(this.font, Palahelptree0Procedure.execute(entity), 38, 96, -52480, false);
		guiGraphics.text(this.font, Palahelptree1Procedure.execute(entity), 38, 108, -52480, false);
		guiGraphics.text(this.font, Palahelptree2Procedure.execute(entity), 35, 30, -6750055, false);
		guiGraphics.text(this.font, Palahelptree3Procedure.execute(entity), 35, 44, -6750055, false);
		guiGraphics.text(this.font, Palahelptree4Procedure.execute(entity), 35, 65, -12829636, false);
		guiGraphics.text(this.font, Palahelptree5Procedure.execute(entity), 35, 77, -12829636, false);
		guiGraphics.text(this.font, Palahelptree6Procedure.execute(entity), 38, 131, -13434727, false);
		guiGraphics.text(this.font, Palahelptree7Procedure.execute(entity), 38, 144, -13434727, false);
		guiGraphics.text(this.font, Component.translatable("gui.palamod.palahelptree.label_palahelp_trees"), 59, 7, -1, false);
	}

	@Override
	public void init() {
		super.init();
		imagebutton_home_pixel_adminshop = new ImageButton(this.leftPos + 153, this.topPos + 4, 16, 16,
				new WidgetSprites(Identifier.parse("palamod:textures/screens/home_pixel_adminshop.png"), Identifier.parse("palamod:textures/screens/pointec_home_pixel_adminshop.png")), e -> {
					int x = PalahelptreeScreen.this.x;
					int y = PalahelptreeScreen.this.y;
					if (true) {
						ClientPacketDistributor.sendToServer(new PalahelptreeButtonMessage(0, x, y, z));
						PalahelptreeButtonMessage.handleButtonAction(entity, 0, x, y, z);
					}
				}) {
			@Override
			public void extractContents(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY, float partialTicks) {
				guiGraphics.blit(RenderPipelines.GUI_TEXTURED, sprites.get(isActive(), isHoveredOrFocused()), getX(), getY(), 0, 0, width, height, width, height);
			}
		};
		this.addRenderableWidget(imagebutton_home_pixel_adminshop);
		imagebutton_arrow_adminshop = new ImageButton(this.leftPos + 173, this.topPos + 4, 16, 16,
				new WidgetSprites(Identifier.parse("palamod:textures/screens/arrow_adminshop.png"), Identifier.parse("palamod:textures/screens/arrow_adminshop_poi.png")), e -> {
					int x = PalahelptreeScreen.this.x;
					int y = PalahelptreeScreen.this.y;
					if (true) {
						ClientPacketDistributor.sendToServer(new PalahelptreeButtonMessage(1, x, y, z));
						PalahelptreeButtonMessage.handleButtonAction(entity, 1, x, y, z);
					}
				}) {
			@Override
			public void extractContents(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY, float partialTicks) {
				guiGraphics.blit(RenderPipelines.GUI_TEXTURED, sprites.get(isActive(), isHoveredOrFocused()), getX(), getY(), 0, 0, width, height, width, height);
			}
		};
		this.addRenderableWidget(imagebutton_arrow_adminshop);
		imagebutton_cross_no_button = new ImageButton(this.leftPos + 195, this.topPos + 4, 16, 16,
				new WidgetSprites(Identifier.parse("palamod:textures/screens/cross_no_button.png"), Identifier.parse("palamod:textures/screens/pointed_cross_no_button.png")), e -> {
					int x = PalahelptreeScreen.this.x;
					int y = PalahelptreeScreen.this.y;
					if (true) {
						ClientPacketDistributor.sendToServer(new PalahelptreeButtonMessage(2, x, y, z));
						PalahelptreeButtonMessage.handleButtonAction(entity, 2, x, y, z);
					}
				}) {
			@Override
			public void extractContents(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY, float partialTicks) {
				guiGraphics.blit(RenderPipelines.GUI_TEXTURED, sprites.get(isActive(), isHoveredOrFocused()), getX(), getY(), 0, 0, width, height, width, height);
			}
		};
		this.addRenderableWidget(imagebutton_cross_no_button);
	}
}