package palamod.client.gui;

import palamod.world.inventory.PalahelpJobsMenu;

import palamod.procedures.TRADreturntosumarryProcedure;

import palamod.network.PalahelpJobsButtonMessage;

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

public class PalahelpJobsScreen extends AbstractContainerScreen<PalahelpJobsMenu> implements PalamodModScreens.ScreenAccessor {
	private final Level world;
	private final int x, y, z;
	private final Player entity;
	private boolean menuStateUpdateActive = false;
	private Button button_xpgain;
	private ImageButton imagebutton_arrow_palahelp_left_off;
	private ImageButton imagebutton_sommaire_btn;
	private ImageButton imagebutton_arrow_palahelp_right_off;
	private static final Identifier IMAGE_0 = Identifier.parse("palamod:textures/screens/template_livre.png");

	public PalahelpJobsScreen(PalahelpJobsMenu container, Inventory inventory, Component title) {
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
		if (mouseX > leftPos + 170 && mouseX < leftPos + 311 && mouseY > topPos + 79 && mouseY < topPos + 99) {
			String hoverText = Component.translatable("gui.palamod.palahelp_jobs.tooltip_access_jobs_xpgain_gui").getString();
			if (hoverText != null) {
				guiGraphics.setComponentTooltipForNextFrame(font, Arrays.stream(hoverText.split("\\\\n|\\R")).map(Component::literal).collect(Collectors.toList()), mouseX, mouseY);
			}
		}
		if (mouseX > leftPos + 124 && mouseX < leftPos + 142 && mouseY > topPos + -1 && mouseY < topPos + 19) {
			String hoverText = TRADreturntosumarryProcedure.execute();
			if (hoverText != null) {
				guiGraphics.setComponentTooltipForNextFrame(font, Arrays.stream(hoverText.split("\\\\n|\\R")).map(Component::literal).collect(Collectors.toList()), mouseX, mouseY);
			}
		}
		if (mouseX > leftPos + 15 && mouseX < leftPos + 60 && mouseY > topPos + 142 && mouseY < topPos + 166) {
			String hoverText = Component.translatable("gui.palamod.palahelp_jobs.tooltip_go_to_palahelp_commands").getString();
			if (hoverText != null) {
				guiGraphics.setComponentTooltipForNextFrame(font, Arrays.stream(hoverText.split("\\\\n|\\R")).map(Component::literal).collect(Collectors.toList()), mouseX, mouseY);
			}
		}
		if (mouseX > leftPos + 263 && mouseX < leftPos + 299 && mouseY > topPos + 146 && mouseY < topPos + 166) {
			String hoverText = Component.translatable("gui.palamod.palahelp_jobs.tooltip_go_to_palahelp_grinder").getString();
			if (hoverText != null) {
				guiGraphics.setComponentTooltipForNextFrame(font, Arrays.stream(hoverText.split("\\\\n|\\R")).map(Component::literal).collect(Collectors.toList()), mouseX, mouseY);
			}
		}
		super.extractRenderState(guiGraphics, mouseX, mouseY, partialTicks);
	}

	@Override
	public void extractBackground(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY, float partialTicks) {
		super.extractBackground(guiGraphics, mouseX, mouseY, partialTicks);
		guiGraphics.blit(RenderPipelines.GUI_TEXTURED, IMAGE_0, this.leftPos + 0, this.topPos + -1, 0, 0, 320, 180, 320, 180);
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
			String labelText = Component.translatable("gui.palamod.palahelp_jobs.label_the_jobs").getString();
			if (labelText != null) {
				int lineY = 11;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 15, lineY, -1, true);
					lineY += this.font.lineHeight + 2;
				}
			}
		}
		{
			String labelText = Component.translatable("gui.palamod.palahelp_jobs.label_the_jobs_is_a_level_basednsyste").getString();
			if (labelText != null) {
				int lineY = 29;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 15, lineY, -12829636, false);
					lineY += this.font.lineHeight + 2;
				}
			}
		}
		{
			String labelText = Component.translatable("gui.palamod.palahelp_jobs.label_more_information_on_thenjobs_sy").getString();
			if (labelText != null) {
				int lineY = 12;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 175, lineY, -12829636, false);
					lineY += this.font.lineHeight + 2;
				}
			}
		}
	}

	@Override
	public void init() {
		super.init();
		button_xpgain = Button.builder(Component.translatable("gui.palamod.palahelp_jobs.button_xpgain"), e -> {
			int x = PalahelpJobsScreen.this.x;
			int y = PalahelpJobsScreen.this.y;
			if (true) {
				ClientPacketDistributor.sendToServer(new PalahelpJobsButtonMessage(0, x, y, z));
				PalahelpJobsButtonMessage.handleButtonAction(entity, 0, x, y, z);
			}
		}).bounds(this.leftPos + 170, this.topPos + 79, 141, 20).build();
		this.addRenderableWidget(button_xpgain);
		imagebutton_arrow_palahelp_left_off = new ImageButton(this.leftPos + 17, this.topPos + 144, 41, 20,
				new WidgetSprites(Identifier.parse("palamod:textures/screens/arrow_palahelp_left_off.png"), Identifier.parse("palamod:textures/screens/arrow_palahelp_left_on.png")), e -> {
					int x = PalahelpJobsScreen.this.x;
					int y = PalahelpJobsScreen.this.y;
					if (true) {
						ClientPacketDistributor.sendToServer(new PalahelpJobsButtonMessage(1, x, y, z));
						PalahelpJobsButtonMessage.handleButtonAction(entity, 1, x, y, z);
					}
				}) {
			@Override
			public void extractContents(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY, float partialTicks) {
				guiGraphics.blit(RenderPipelines.GUI_TEXTURED, sprites.get(isActive(), isHoveredOrFocused()), getX(), getY(), 0, 0, width, height, width, height);
			}
		};
		this.addRenderableWidget(imagebutton_arrow_palahelp_left_off);
		imagebutton_sommaire_btn = new ImageButton(this.leftPos + 126, this.topPos + -1, 14, 18, new WidgetSprites(Identifier.parse("palamod:textures/screens/sommaire_btn.png"), Identifier.parse("palamod:textures/screens/sommaire_btn.png")), e -> {
			int x = PalahelpJobsScreen.this.x;
			int y = PalahelpJobsScreen.this.y;
			if (true) {
				ClientPacketDistributor.sendToServer(new PalahelpJobsButtonMessage(2, x, y, z));
				PalahelpJobsButtonMessage.handleButtonAction(entity, 2, x, y, z);
			}
		}) {
			@Override
			public void extractContents(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY, float partialTicks) {
				guiGraphics.blit(RenderPipelines.GUI_TEXTURED, sprites.get(isActive(), isHoveredOrFocused()), getX(), getY(), 0, 0, width, height, width, height);
			}
		};
		this.addRenderableWidget(imagebutton_sommaire_btn);
		imagebutton_arrow_palahelp_right_off = new ImageButton(this.leftPos + 263, this.topPos + 146, 41, 20,
				new WidgetSprites(Identifier.parse("palamod:textures/screens/arrow_palahelp_right_off.png"), Identifier.parse("palamod:textures/screens/arrow_palahelp_right_on.png")), e -> {
					int x = PalahelpJobsScreen.this.x;
					int y = PalahelpJobsScreen.this.y;
					if (true) {
						ClientPacketDistributor.sendToServer(new PalahelpJobsButtonMessage(3, x, y, z));
						PalahelpJobsButtonMessage.handleButtonAction(entity, 3, x, y, z);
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