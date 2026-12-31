package palamod.client.gui;

import palamod.world.inventory.PalahelpneworeliquidMenu;

import palamod.procedures.TRADreturntosumarryProcedure;

import palamod.network.PalahelpneworeliquidButtonMessage;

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

public class PalahelpneworeliquidScreen extends AbstractContainerScreen<PalahelpneworeliquidMenu> implements PalamodModScreens.ScreenAccessor {
	private final Level world;
	private final int x, y, z;
	private final Player entity;
	private boolean menuStateUpdateActive = false;
	private ImageButton imagebutton_sommaire_btn;
	private ImageButton imagebutton_arrow_palahelp_left_off;
	private ImageButton imagebutton_arrow_palahelp_right_off;
	private static final Identifier IMAGE_0 = Identifier.parse("palamod:textures/screens/template_livre.png");
	private static final Identifier IMAGE_1 = Identifier.parse("palamod:textures/screens/amethyst_ingot.png");
	private static final Identifier IMAGE_2 = Identifier.parse("palamod:textures/screens/titane_ingot.png");
	private static final Identifier IMAGE_3 = Identifier.parse("palamod:textures/screens/paladium_ingot.png");
	private static final Identifier IMAGE_4 = Identifier.parse("palamod:textures/screens/paladium_ore.png");
	private static final Identifier IMAGE_5 = Identifier.parse("palamod:textures/screens/paladium_green_ingot.png");
	private static final Identifier IMAGE_6 = Identifier.parse("palamod:textures/screens/endium_nugets_vfufu.png");
	private static final Identifier IMAGE_7 = Identifier.parse("palamod:textures/screens/7angel.png");
	private static final Identifier IMAGE_8 = Identifier.parse("palamod:textures/screens/6_fluid.png");
	private static final Identifier IMAGE_9 = Identifier.parse("palamod:textures/screens/amethyst_ore.png");
	private static final Identifier IMAGE_10 = Identifier.parse("palamod:textures/screens/titane_ore.png");
	private static final Identifier IMAGE_11 = Identifier.parse("palamod:textures/screens/paladium_green_ore.png");
	private static final Identifier IMAGE_12 = Identifier.parse("palamod:textures/screens/endium_nugget_ore.png");
	private static final Identifier IMAGE_13 = Identifier.parse("palamod:textures/screens/legend_power.png");

	public PalahelpneworeliquidScreen(PalahelpneworeliquidMenu container, Inventory inventory, Component title) {
		super(container, inventory, title, 318, 176);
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
		if (mouseX > leftPos + 15 && mouseX < leftPos + 90 && mouseY > topPos + 137 && mouseY < topPos + 164) {
			String hoverText = Component.translatable("gui.palamod.palahelpneworeliquid.tooltip_the_ultimate_ore_craftable_tho").getString();
			if (hoverText != null) {
				guiGraphics.setComponentTooltipForNextFrame(font, Arrays.stream(hoverText.split("\\\\n|\\R")).map(Component::literal).collect(Collectors.toList()), mouseX, mouseY);
			}
		}
		if (mouseX > leftPos + 15 && mouseX < leftPos + 90 && mouseY > topPos + 20 && mouseY < topPos + 50) {
			String hoverText = Component.translatable("gui.palamod.palahelpneworeliquid.tooltip_low_level_ore_easily_available").getString();
			if (hoverText != null) {
				guiGraphics.setComponentTooltipForNextFrame(font, Arrays.stream(hoverText.split("\\\\n|\\R")).map(Component::literal).collect(Collectors.toList()), mouseX, mouseY);
			}
		}
		if (mouseX > leftPos + 15 && mouseX < leftPos + 90 && mouseY > topPos + 50 && mouseY < topPos + 79) {
			String hoverText = Component.translatable("gui.palamod.palahelpneworeliquid.tooltip_durable_a_very_good_start_for_f").getString();
			if (hoverText != null) {
				guiGraphics.setComponentTooltipForNextFrame(font, Arrays.stream(hoverText.split("\\\\n|\\R")).map(Component::literal).collect(Collectors.toList()), mouseX, mouseY);
			}
		}
		if (mouseX > leftPos + 15 && mouseX < leftPos + 90 && mouseY > topPos + 79 && mouseY < topPos + 108) {
			String hoverText = Component.translatable("gui.palamod.palahelpneworeliquid.tooltip_the_most_powerful_minable_ore_t").getString();
			if (hoverText != null) {
				guiGraphics.setComponentTooltipForNextFrame(font, Arrays.stream(hoverText.split("\\\\n|\\R")).map(Component::literal).collect(Collectors.toList()), mouseX, mouseY);
			}
		}
		if (mouseX > leftPos + 15 && mouseX < leftPos + 90 && mouseY > topPos + 108 && mouseY < topPos + 137) {
			String hoverText = Component.translatable("gui.palamod.palahelpneworeliquid.tooltip_equivalent_to_paladium_but_more").getString();
			if (hoverText != null) {
				guiGraphics.setComponentTooltipForNextFrame(font, Arrays.stream(hoverText.split("\\\\n|\\R")).map(Component::literal).collect(Collectors.toList()), mouseX, mouseY);
			}
		}
		if (mouseX > leftPos + 220 && mouseX < leftPos + 234 && mouseY > topPos + 93 && mouseY < topPos + 106) {
			String hoverText = Component.translatable("gui.palamod.palahelpneworeliquid.tooltip_to_nullify_its_damage_you_can_u").getString();
			if (hoverText != null) {
				guiGraphics.setComponentTooltipForNextFrame(font, Arrays.stream(hoverText.split("\\\\n|\\R")).map(Component::literal).collect(Collectors.toList()), mouseX, mouseY);
			}
		}
		if (mouseX > leftPos + 182 && mouseX < leftPos + 306 && mouseY > topPos + 106 && mouseY < topPos + 144) {
			String hoverText = Component.translatable("gui.palamod.palahelpneworeliquid.tooltip_a_type_of_water_which_deals_dama").getString();
			if (hoverText != null) {
				guiGraphics.setComponentTooltipForNextFrame(font, Arrays.stream(hoverText.split("\\\\n|\\R")).map(Component::literal).collect(Collectors.toList()), mouseX, mouseY);
			}
		}
		if (mouseX > leftPos + 181 && mouseX < leftPos + 305 && mouseY > topPos + 33 && mouseY < topPos + 80) {
			String hoverText = Component.translatable("gui.palamod.palahelpneworeliquid.tooltip_a_type_of_water_which_heals_when").getString();
			if (hoverText != null) {
				guiGraphics.setComponentTooltipForNextFrame(font, Arrays.stream(hoverText.split("\\\\n|\\R")).map(Component::literal).collect(Collectors.toList()), mouseX, mouseY);
			}
		}
		if (mouseX > leftPos + 119 && mouseX < leftPos + 138 && mouseY > topPos + -4 && mouseY < topPos + 18) {
			String hoverText = TRADreturntosumarryProcedure.execute();
			if (hoverText != null) {
				guiGraphics.setComponentTooltipForNextFrame(font, Arrays.stream(hoverText.split("\\\\n|\\R")).map(Component::literal).collect(Collectors.toList()), mouseX, mouseY);
			}
		}
		if (mouseX > leftPos + 103 && mouseX < leftPos + 142 && mouseY > topPos + 142 && mouseY < topPos + 167) {
			String hoverText = Component.translatable("gui.palamod.palahelpneworeliquid.tooltip_go_to_palahelp_trees").getString();
			if (hoverText != null) {
				guiGraphics.setComponentTooltipForNextFrame(font, Arrays.stream(hoverText.split("\\\\n|\\R")).map(Component::literal).collect(Collectors.toList()), mouseX, mouseY);
			}
		}
		if (mouseX > leftPos + 260 && mouseX < leftPos + 300 && mouseY > topPos + 144 && mouseY < topPos + 168) {
			String hoverText = Component.translatable("gui.palamod.palahelpneworeliquid.tooltip_go_to_palahelp_command").getString();
			if (hoverText != null) {
				guiGraphics.setComponentTooltipForNextFrame(font, Arrays.stream(hoverText.split("\\\\n|\\R")).map(Component::literal).collect(Collectors.toList()), mouseX, mouseY);
			}
		}
		super.extractRenderState(guiGraphics, mouseX, mouseY, partialTicks);
	}

	@Override
	public void extractBackground(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY, float partialTicks) {
		super.extractBackground(guiGraphics, mouseX, mouseY, partialTicks);
		guiGraphics.blit(RenderPipelines.GUI_TEXTURED, IMAGE_0, this.leftPos + -2, this.topPos + 0, 0, 0, 320, 180, 320, 180);
		guiGraphics.blit(RenderPipelines.GUI_TEXTURED, IMAGE_1, this.leftPos + 22, this.topPos + 31, 0, 0, 16, 16, 16, 16);
		guiGraphics.blit(RenderPipelines.GUI_TEXTURED, IMAGE_2, this.leftPos + 18, this.topPos + 58, 0, 0, 16, 16, 16, 16);
		guiGraphics.blit(RenderPipelines.GUI_TEXTURED, IMAGE_3, this.leftPos + 17, this.topPos + 88, 0, 0, 16, 16, 16, 16);
		guiGraphics.blit(RenderPipelines.GUI_TEXTURED, IMAGE_4, this.leftPos + 38, this.topPos + 90, 0, 0, 16, 16, 16, 16);
		guiGraphics.blit(RenderPipelines.GUI_TEXTURED, IMAGE_5, this.leftPos + 18, this.topPos + 119, 0, 0, 16, 16, 16, 16);
		guiGraphics.blit(RenderPipelines.GUI_TEXTURED, IMAGE_6, this.leftPos + 19, this.topPos + 149, 0, 0, 16, 16, 16, 16);
		guiGraphics.blit(RenderPipelines.GUI_TEXTURED, IMAGE_7, this.leftPos + 183, this.topPos + 34, 0, 0, 42, 43, 42, 43);
		guiGraphics.blit(RenderPipelines.GUI_TEXTURED, IMAGE_8, this.leftPos + 182, this.topPos + 100, 0, 0, 44, 42, 44, 42);
		guiGraphics.blit(RenderPipelines.GUI_TEXTURED, IMAGE_9, this.leftPos + 39, this.topPos + 30, 0, 0, 16, 16, 16, 16);
		guiGraphics.blit(RenderPipelines.GUI_TEXTURED, IMAGE_10, this.leftPos + 37, this.topPos + 59, 0, 0, 16, 16, 16, 16);
		guiGraphics.blit(RenderPipelines.GUI_TEXTURED, IMAGE_11, this.leftPos + 39, this.topPos + 118, 0, 0, 16, 16, 16, 16);
		guiGraphics.blit(RenderPipelines.GUI_TEXTURED, IMAGE_12, this.leftPos + 40, this.topPos + 148, 0, 0, 16, 16, 16, 16);
		guiGraphics.blit(RenderPipelines.GUI_TEXTURED, IMAGE_13, this.leftPos + 223, this.topPos + 96, 0, 0, 8, 8, 8, 8);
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
			String labelText = Component.translatable("gui.palamod.palahelpneworeliquid.label_amethyst").getString();
			if (labelText != null) {
				int lineY = 19;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 37, lineY, -6750055, false);
					lineY += this.font.lineHeight + 2;
				}
			}
		}
		{
			String labelText = Component.translatable("gui.palamod.palahelpneworeliquid.label_titane").getString();
			if (labelText != null) {
				int lineY = 48;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 45, lineY, -12829636, false);
					lineY += this.font.lineHeight + 2;
				}
			}
		}
		{
			String labelText = Component.translatable("gui.palamod.palahelpneworeliquid.label_paladium").getString();
			if (labelText != null) {
				int lineY = 77;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 45, lineY, -65536, false);
					lineY += this.font.lineHeight + 2;
				}
			}
		}
		{
			String labelText = Component.translatable("gui.palamod.palahelpneworeliquid.label_green_paladium").getString();
			if (labelText != null) {
				int lineY = 107;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 16, lineY, -16724992, false);
					lineY += this.font.lineHeight + 2;
				}
			}
		}
		{
			String labelText = Component.translatable("gui.palamod.palahelpneworeliquid.label_endium").getString();
			if (labelText != null) {
				int lineY = 135;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 41, lineY, -16777012, false);
					lineY += this.font.lineHeight + 2;
				}
			}
		}
		{
			String labelText = Component.translatable("gui.palamod.palahelpneworeliquid.label_ores_and_materials").getString();
			if (labelText != null) {
				int lineY = 7;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 21, lineY, -12829636, false);
					lineY += this.font.lineHeight + 2;
				}
			}
		}
		{
			String labelText = Component.translatable("gui.palamod.palahelpneworeliquid.label_liquids").getString();
			if (labelText != null) {
				int lineY = 11;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 222, lineY, -12829636, false);
					lineY += this.font.lineHeight + 2;
				}
			}
		}
		{
			String labelText = Component.translatable("gui.palamod.palahelpneworeliquid.label_fake_water").getString();
			if (labelText != null) {
				int lineY = 112;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 236, lineY, -12829636, false);
					lineY += this.font.lineHeight + 2;
				}
			}
		}
		{
			String labelText = Component.translatable("gui.palamod.palahelpneworeliquid.label_angelic_water").getString();
			if (labelText != null) {
				int lineY = 46;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 235, lineY, -12829636, false);
					lineY += this.font.lineHeight + 2;
				}
			}
		}
	}

	@Override
	public void init() {
		super.init();
		imagebutton_sommaire_btn = new ImageButton(this.leftPos + 121, this.topPos + -1, 14, 18, new WidgetSprites(Identifier.parse("palamod:textures/screens/sommaire_btn.png"), Identifier.parse("palamod:textures/screens/sommaire_btn.png")), e -> {
			int x = PalahelpneworeliquidScreen.this.x;
			int y = PalahelpneworeliquidScreen.this.y;
			if (true) {
				ClientPacketDistributor.sendToServer(new PalahelpneworeliquidButtonMessage(0, x, y, z));
				PalahelpneworeliquidButtonMessage.handleButtonAction(entity, 0, x, y, z);
			}
		}) {
			@Override
			public void extractContents(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY, float partialTicks) {
				guiGraphics.blit(RenderPipelines.GUI_TEXTURED, sprites.get(isActive(), isHoveredOrFocused()), getX(), getY(), 0, 0, width, height, width, height);
			}
		};
		this.addRenderableWidget(imagebutton_sommaire_btn);
		imagebutton_arrow_palahelp_left_off = new ImageButton(this.leftPos + 104, this.topPos + 146, 41, 20,
				new WidgetSprites(Identifier.parse("palamod:textures/screens/arrow_palahelp_left_off.png"), Identifier.parse("palamod:textures/screens/arrow_palahelp_left_on.png")), e -> {
					int x = PalahelpneworeliquidScreen.this.x;
					int y = PalahelpneworeliquidScreen.this.y;
					if (true) {
						ClientPacketDistributor.sendToServer(new PalahelpneworeliquidButtonMessage(1, x, y, z));
						PalahelpneworeliquidButtonMessage.handleButtonAction(entity, 1, x, y, z);
					}
				}) {
			@Override
			public void extractContents(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY, float partialTicks) {
				guiGraphics.blit(RenderPipelines.GUI_TEXTURED, sprites.get(isActive(), isHoveredOrFocused()), getX(), getY(), 0, 0, width, height, width, height);
			}
		};
		this.addRenderableWidget(imagebutton_arrow_palahelp_left_off);
		imagebutton_arrow_palahelp_right_off = new ImageButton(this.leftPos + 262, this.topPos + 146, 41, 20,
				new WidgetSprites(Identifier.parse("palamod:textures/screens/arrow_palahelp_right_off.png"), Identifier.parse("palamod:textures/screens/arrow_palahelp_right_on.png")), e -> {
					int x = PalahelpneworeliquidScreen.this.x;
					int y = PalahelpneworeliquidScreen.this.y;
					if (true) {
						ClientPacketDistributor.sendToServer(new PalahelpneworeliquidButtonMessage(2, x, y, z));
						PalahelpneworeliquidButtonMessage.handleButtonAction(entity, 2, x, y, z);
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