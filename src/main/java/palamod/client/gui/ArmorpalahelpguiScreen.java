package palamod.client.gui;

import palamod.world.inventory.ArmorpalahelpguiMenu;

import palamod.network.ArmorpalahelpguiButtonMessage;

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

public class ArmorpalahelpguiScreen extends AbstractContainerScreen<ArmorpalahelpguiMenu> implements PalamodModScreens.ScreenAccessor {
	private final Level world;
	private final int x, y, z;
	private final Player entity;
	private boolean menuStateUpdateActive = false;
	private Button button_if_bugged;
	private ImageButton imagebutton_arrow_adminshop;
	private ImageButton imagebutton_cross_no_button;
	private ImageButton imagebutton_home_pixel_adminshop;
	private static final Identifier IMAGE_0 = Identifier.parse("palamod:textures/screens/armorpalahelpgui.png");

	public ArmorpalahelpguiScreen(ArmorpalahelpguiMenu container, Inventory inventory, Component title) {
		super(container, inventory, title, 300, 200);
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
		if (mouseX > leftPos + 30 && mouseX < leftPos + 76 && mouseY > topPos + 30 && mouseY < topPos + 47) {
			String hoverText = Component.translatable("gui.palamod.armorpalahelpgui.tooltip_amethyst_armor").getString();
			if (hoverText != null) {
				guiGraphics.setComponentTooltipForNextFrame(font, Arrays.stream(hoverText.split("\\\\n|\\R")).map(Component::literal).collect(Collectors.toList()), mouseX, mouseY);
			}
		}
		if (mouseX > leftPos + 30 && mouseX < leftPos + 77 && mouseY > topPos + 69 && mouseY < topPos + 88) {
			String hoverText = Component.translatable("gui.palamod.armorpalahelpgui.tooltip_this_armor_set_is_craftable").getString();
			if (hoverText != null) {
				guiGraphics.setComponentTooltipForNextFrame(font, Arrays.stream(hoverText.split("\\\\n|\\R")).map(Component::literal).collect(Collectors.toList()), mouseX, mouseY);
			}
		}
		if (mouseX > leftPos + 30 && mouseX < leftPos + 76 && mouseY > topPos + 89 && mouseY < topPos + 106) {
			String hoverText = Component.translatable("gui.palamod.armorpalahelpgui.tooltip_this_armor_is_obtenable_in_the_e").getString();
			if (hoverText != null) {
				guiGraphics.setComponentTooltipForNextFrame(font, Arrays.stream(hoverText.split("\\\\n|\\R")).map(Component::literal).collect(Collectors.toList()), mouseX, mouseY);
			}
		}
		if (mouseX > leftPos + 98 && mouseX < leftPos + 144 && mouseY > topPos + 30 && mouseY < topPos + 47) {
			String hoverText = Component.translatable("gui.palamod.armorpalahelpgui.tooltip_titane_armor_set").getString();
			if (hoverText != null) {
				guiGraphics.setComponentTooltipForNextFrame(font, Arrays.stream(hoverText.split("\\\\n|\\R")).map(Component::literal).collect(Collectors.toList()), mouseX, mouseY);
			}
		}
		if (mouseX > leftPos + 98 && mouseX < leftPos + 144 && mouseY > topPos + 69 && mouseY < topPos + 87) {
			String hoverText = Component.translatable("gui.palamod.armorpalahelpgui.tooltip_this_armor_set_is_craftable1").getString();
			if (hoverText != null) {
				guiGraphics.setComponentTooltipForNextFrame(font, Arrays.stream(hoverText.split("\\\\n|\\R")).map(Component::literal).collect(Collectors.toList()), mouseX, mouseY);
			}
		}
		if (mouseX > leftPos + 166 && mouseX < leftPos + 212 && mouseY > topPos + 69 && mouseY < topPos + 87) {
			String hoverText = Component.translatable("gui.palamod.armorpalahelpgui.tooltip_this_armor_set_is_craftable2").getString();
			if (hoverText != null) {
				guiGraphics.setComponentTooltipForNextFrame(font, Arrays.stream(hoverText.split("\\\\n|\\R")).map(Component::literal).collect(Collectors.toList()), mouseX, mouseY);
			}
		}
		if (mouseX > leftPos + 234 && mouseX < leftPos + 280 && mouseY > topPos + 69 && mouseY < topPos + 87) {
			String hoverText = Component.translatable("gui.palamod.armorpalahelpgui.tooltip_this_armor_set_is_craftable3").getString();
			if (hoverText != null) {
				guiGraphics.setComponentTooltipForNextFrame(font, Arrays.stream(hoverText.split("\\\\n|\\R")).map(Component::literal).collect(Collectors.toList()), mouseX, mouseY);
			}
		}
		if (mouseX > leftPos + 30 && mouseX < leftPos + 76 && mouseY > topPos + 158 && mouseY < topPos + 176) {
			String hoverText = Component.translatable("gui.palamod.armorpalahelpgui.tooltip_this_armor_set_is_craftable4").getString();
			if (hoverText != null) {
				guiGraphics.setComponentTooltipForNextFrame(font, Arrays.stream(hoverText.split("\\\\n|\\R")).map(Component::literal).collect(Collectors.toList()), mouseX, mouseY);
			}
		}
		if (mouseX > leftPos + 234 && mouseX < leftPos + 280 && mouseY > topPos + 158 && mouseY < topPos + 176) {
			String hoverText = Component.translatable("gui.palamod.armorpalahelpgui.tooltip_this_armor_set_is_craftable5").getString();
			if (hoverText != null) {
				guiGraphics.setComponentTooltipForNextFrame(font, Arrays.stream(hoverText.split("\\\\n|\\R")).map(Component::literal).collect(Collectors.toList()), mouseX, mouseY);
			}
		}
		if (mouseX > leftPos + 98 && mouseX < leftPos + 144 && mouseY > topPos + 89 && mouseY < topPos + 106) {
			String hoverText = Component.translatable("gui.palamod.armorpalahelpgui.tooltip_this_armor_is_obtenable_in_the_e1").getString();
			if (hoverText != null) {
				guiGraphics.setComponentTooltipForNextFrame(font, Arrays.stream(hoverText.split("\\\\n|\\R")).map(Component::literal).collect(Collectors.toList()), mouseX, mouseY);
			}
		}
		if (mouseX > leftPos + 166 && mouseX < leftPos + 212 && mouseY > topPos + 89 && mouseY < topPos + 106) {
			String hoverText = Component.translatable("gui.palamod.armorpalahelpgui.tooltip_this_armor_is_obtenable_in_the_m").getString();
			if (hoverText != null) {
				guiGraphics.setComponentTooltipForNextFrame(font, Arrays.stream(hoverText.split("\\\\n|\\R")).map(Component::literal).collect(Collectors.toList()), mouseX, mouseY);
			}
		}
		if (mouseX > leftPos + 234 && mouseX < leftPos + 280 && mouseY > topPos + 89 && mouseY < topPos + 106) {
			String hoverText = Component.translatable("gui.palamod.armorpalahelpgui.tooltip_this_armor_is_obtenable_in_the_m1").getString();
			if (hoverText != null) {
				guiGraphics.setComponentTooltipForNextFrame(font, Arrays.stream(hoverText.split("\\\\n|\\R")).map(Component::literal).collect(Collectors.toList()), mouseX, mouseY);
			}
		}
		if (mouseX > leftPos + 234 && mouseX < leftPos + 280 && mouseY > topPos + 178 && mouseY < topPos + 195) {
			String hoverText = Component.translatable("gui.palamod.armorpalahelpgui.tooltip_this_armor_is_obtenable_in_the_m2").getString();
			if (hoverText != null) {
				guiGraphics.setComponentTooltipForNextFrame(font, Arrays.stream(hoverText.split("\\\\n|\\R")).map(Component::literal).collect(Collectors.toList()), mouseX, mouseY);
			}
		}
		if (mouseX > leftPos + 30 && mouseX < leftPos + 76 && mouseY > topPos + 178 && mouseY < topPos + 195) {
			String hoverText = Component.translatable("gui.palamod.armorpalahelpgui.tooltip_this_armor_is_obtenable_in_the_m3").getString();
			if (hoverText != null) {
				guiGraphics.setComponentTooltipForNextFrame(font, Arrays.stream(hoverText.split("\\\\n|\\R")).map(Component::literal).collect(Collectors.toList()), mouseX, mouseY);
			}
		}
		if (mouseX > leftPos + 98 && mouseX < leftPos + 144 && mouseY > topPos + 158 && mouseY < topPos + 176) {
			String hoverText = Component.translatable("gui.palamod.armorpalahelpgui.tooltip_this_armor_set_is_in_in_lucky_bl").getString();
			if (hoverText != null) {
				guiGraphics.setComponentTooltipForNextFrame(font, Arrays.stream(hoverText.split("\\\\n|\\R")).map(Component::literal).collect(Collectors.toList()), mouseX, mouseY);
			}
		}
		if (mouseX > leftPos + 166 && mouseX < leftPos + 212 && mouseY > topPos + 158 && mouseY < topPos + 176) {
			String hoverText = Component.translatable("gui.palamod.armorpalahelpgui.tooltip_this_armor_set_is_in_in_lucky_bl1").getString();
			if (hoverText != null) {
				guiGraphics.setComponentTooltipForNextFrame(font, Arrays.stream(hoverText.split("\\\\n|\\R")).map(Component::literal).collect(Collectors.toList()), mouseX, mouseY);
			}
		}
		if (mouseX > leftPos + 166 && mouseX < leftPos + 212 && mouseY > topPos + 30 && mouseY < topPos + 47) {
			String hoverText = Component.translatable("gui.palamod.armorpalahelpgui.tooltip_paladium_armor_set").getString();
			if (hoverText != null) {
				guiGraphics.setComponentTooltipForNextFrame(font, Arrays.stream(hoverText.split("\\\\n|\\R")).map(Component::literal).collect(Collectors.toList()), mouseX, mouseY);
			}
		}
		if (mouseX > leftPos + 234 && mouseX < leftPos + 280 && mouseY > topPos + 30 && mouseY < topPos + 47) {
			String hoverText = Component.translatable("gui.palamod.armorpalahelpgui.tooltip_endium_armor_set").getString();
			if (hoverText != null) {
				guiGraphics.setComponentTooltipForNextFrame(font, Arrays.stream(hoverText.split("\\\\n|\\R")).map(Component::literal).collect(Collectors.toList()), mouseX, mouseY);
			}
		}
		if (mouseX > leftPos + 234 && mouseX < leftPos + 280 && mouseY > topPos + 119 && mouseY < topPos + 136) {
			String hoverText = Component.translatable("gui.palamod.armorpalahelpgui.tooltip_travel_armor_set").getString();
			if (hoverText != null) {
				guiGraphics.setComponentTooltipForNextFrame(font, Arrays.stream(hoverText.split("\\\\n|\\R")).map(Component::literal).collect(Collectors.toList()), mouseX, mouseY);
			}
		}
		if (mouseX > leftPos + 166 && mouseX < leftPos + 212 && mouseY > topPos + 119 && mouseY < topPos + 136) {
			String hoverText = Component.translatable("gui.palamod.armorpalahelpgui.tooltip_rainbow_armor_set").getString();
			if (hoverText != null) {
				guiGraphics.setComponentTooltipForNextFrame(font, Arrays.stream(hoverText.split("\\\\n|\\R")).map(Component::literal).collect(Collectors.toList()), mouseX, mouseY);
			}
		}
		if (mouseX > leftPos + 98 && mouseX < leftPos + 144 && mouseY > topPos + 119 && mouseY < topPos + 136) {
			String hoverText = Component.translatable("gui.palamod.armorpalahelpgui.tooltip_invisible_armor_set").getString();
			if (hoverText != null) {
				guiGraphics.setComponentTooltipForNextFrame(font, Arrays.stream(hoverText.split("\\\\n|\\R")).map(Component::literal).collect(Collectors.toList()), mouseX, mouseY);
			}
		}
		if (mouseX > leftPos + 30 && mouseX < leftPos + 76 && mouseY > topPos + 119 && mouseY < topPos + 136) {
			String hoverText = Component.translatable("gui.palamod.armorpalahelpgui.tooltip_mixed_endium_armor_set").getString();
			if (hoverText != null) {
				guiGraphics.setComponentTooltipForNextFrame(font, Arrays.stream(hoverText.split("\\\\n|\\R")).map(Component::literal).collect(Collectors.toList()), mouseX, mouseY);
			}
		}
		if (mouseX > leftPos + 234 && mouseX < leftPos + 258 && mouseY > topPos + 49 && mouseY < topPos + 67) {
			String hoverText = Component.translatable("gui.palamod.armorpalahelpgui.tooltip_night_vision_helmet_strengh").getString();
			if (hoverText != null) {
				guiGraphics.setComponentTooltipForNextFrame(font, Arrays.stream(hoverText.split("\\\\n|\\R")).map(Component::literal).collect(Collectors.toList()), mouseX, mouseY);
			}
		}
		if (mouseX > leftPos + 166 && mouseX < leftPos + 212 && mouseY > topPos + 49 && mouseY < topPos + 67) {
			String hoverText = Component.translatable("gui.palamod.armorpalahelpgui.tooltip_night_vision_helmet_strengh1").getString();
			if (hoverText != null) {
				guiGraphics.setComponentTooltipForNextFrame(font, Arrays.stream(hoverText.split("\\\\n|\\R")).map(Component::literal).collect(Collectors.toList()), mouseX, mouseY);
			}
		}
		if (mouseX > leftPos + 258 && mouseX < leftPos + 280 && mouseY > topPos + 49 && mouseY < topPos + 67) {
			String hoverText = Component.translatable("gui.palamod.armorpalahelpgui.tooltip_full_set_invisible").getString();
			if (hoverText != null) {
				guiGraphics.setComponentTooltipForNextFrame(font, Arrays.stream(hoverText.split("\\\\n|\\R")).map(Component::literal).collect(Collectors.toList()), mouseX, mouseY);
			}
		}
		if (mouseX > leftPos + 30 && mouseX < leftPos + 76 && mouseY > topPos + 138 && mouseY < topPos + 156) {
			String hoverText = Component.translatable("gui.palamod.armorpalahelpgui.tooltip_night_vision_helmet_strengh2").getString();
			if (hoverText != null) {
				guiGraphics.setComponentTooltipForNextFrame(font, Arrays.stream(hoverText.split("\\\\n|\\R")).map(Component::literal).collect(Collectors.toList()), mouseX, mouseY);
			}
		}
		if (mouseX > leftPos + 98 && mouseX < leftPos + 144 && mouseY > topPos + 138 && mouseY < topPos + 156) {
			String hoverText = Component.translatable("gui.palamod.armorpalahelpgui.tooltip_night_vision_helmet_strengh3").getString();
			if (hoverText != null) {
				guiGraphics.setComponentTooltipForNextFrame(font, Arrays.stream(hoverText.split("\\\\n|\\R")).map(Component::literal).collect(Collectors.toList()), mouseX, mouseY);
			}
		}
		if (mouseX > leftPos + 234 && mouseX < leftPos + 280 && mouseY > topPos + 138 && mouseY < topPos + 156) {
			String hoverText = Component.translatable("gui.palamod.armorpalahelpgui.tooltip_underwater_breathing_helmet").getString();
			if (hoverText != null) {
				guiGraphics.setComponentTooltipForNextFrame(font, Arrays.stream(hoverText.split("\\\\n|\\R")).map(Component::literal).collect(Collectors.toList()), mouseX, mouseY);
			}
		}
		super.extractRenderState(guiGraphics, mouseX, mouseY, partialTicks);
	}

	@Override
	public void extractBackground(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY, float partialTicks) {
		super.extractBackground(guiGraphics, mouseX, mouseY, partialTicks);
		guiGraphics.blit(RenderPipelines.GUI_TEXTURED, IMAGE_0, this.leftPos + 0, this.topPos + 0, 0, 0, 300, 200, 300, 200);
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
			String labelText = Component.translatable("gui.palamod.armorpalahelpgui.label_palahelp_armor").getString();
			if (labelText != null) {
				int lineY = 4;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 102, lineY, -1, false);
					lineY += this.font.lineHeight + 2;
				}
			}
		}
		{
			String labelText = Component.translatable("gui.palamod.armorpalahelpgui.label_amethyst").getString();
			if (labelText != null) {
				int lineY = 20;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 11, lineY, -1, false);
					lineY += this.font.lineHeight + 2;
				}
			}
		}
		{
			String labelText = Component.translatable("gui.palamod.armorpalahelpgui.label_titane_set").getString();
			if (labelText != null) {
				int lineY = 20;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 79, lineY, -1, false);
					lineY += this.font.lineHeight + 2;
				}
			}
		}
		{
			String labelText = Component.translatable("gui.palamod.armorpalahelpgui.label_paladium_set").getString();
			if (labelText != null) {
				int lineY = 20;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 147, lineY, -1, false);
					lineY += this.font.lineHeight + 2;
				}
			}
		}
		{
			String labelText = Component.translatable("gui.palamod.armorpalahelpgui.label_endium_set").getString();
			if (labelText != null) {
				int lineY = 20;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 215, lineY, -1, false);
					lineY += this.font.lineHeight + 2;
				}
			}
		}
		{
			String labelText = Component.translatable("gui.palamod.armorpalahelpgui.label_mixed_set").getString();
			if (labelText != null) {
				int lineY = 109;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 11, lineY, -1, false);
					lineY += this.font.lineHeight + 2;
				}
			}
		}
		{
			String labelText = Component.translatable("gui.palamod.armorpalahelpgui.label_invisible_set").getString();
			if (labelText != null) {
				int lineY = 109;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 79, lineY, -1, false);
					lineY += this.font.lineHeight + 2;
				}
			}
		}
		{
			String labelText = Component.translatable("gui.palamod.armorpalahelpgui.label_rainbow_set").getString();
			if (labelText != null) {
				int lineY = 109;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 149, lineY, -1, false);
					lineY += this.font.lineHeight + 2;
				}
			}
		}
		{
			String labelText = Component.translatable("gui.palamod.armorpalahelpgui.label_travel_set").getString();
			if (labelText != null) {
				int lineY = 109;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 215, lineY, -1, false);
					lineY += this.font.lineHeight + 2;
				}
			}
		}
		{
			String labelText = Component.translatable("gui.palamod.armorpalahelpgui.label_name").getString();
			if (labelText != null) {
				int lineY = 34;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 37, lineY, -1, false);
					lineY += this.font.lineHeight + 2;
				}
			}
		}
		{
			String labelText = Component.translatable("gui.palamod.armorpalahelpgui.label_name1").getString();
			if (labelText != null) {
				int lineY = 35;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 104, lineY, -1, false);
					lineY += this.font.lineHeight + 2;
				}
			}
		}
		{
			String labelText = Component.translatable("gui.palamod.armorpalahelpgui.label_name2").getString();
			if (labelText != null) {
				int lineY = 35;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 173, lineY, -1, false);
					lineY += this.font.lineHeight + 2;
				}
			}
		}
		{
			String labelText = Component.translatable("gui.palamod.armorpalahelpgui.label_name3").getString();
			if (labelText != null) {
				int lineY = 35;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 241, lineY, -1, false);
					lineY += this.font.lineHeight + 2;
				}
			}
		}
		{
			String labelText = Component.translatable("gui.palamod.armorpalahelpgui.label_name4").getString();
			if (labelText != null) {
				int lineY = 123;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 33, lineY, -1, false);
					lineY += this.font.lineHeight + 2;
				}
			}
		}
		{
			String labelText = Component.translatable("gui.palamod.armorpalahelpgui.label_name5").getString();
			if (labelText != null) {
				int lineY = 122;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 101, lineY, -1, false);
					lineY += this.font.lineHeight + 2;
				}
			}
		}
		{
			String labelText = Component.translatable("gui.palamod.armorpalahelpgui.label_name6").getString();
			if (labelText != null) {
				int lineY = 123;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 169, lineY, -1, false);
					lineY += this.font.lineHeight + 2;
				}
			}
		}
		{
			String labelText = Component.translatable("gui.palamod.armorpalahelpgui.label_name7").getString();
			if (labelText != null) {
				int lineY = 122;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 237, lineY, -1, false);
					lineY += this.font.lineHeight + 2;
				}
			}
		}
		{
			String labelText = Component.translatable("gui.palamod.armorpalahelpgui.label_effect2").getString();
			if (labelText != null) {
				int lineY = 52;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 169, lineY, -1, false);
					lineY += this.font.lineHeight + 2;
				}
			}
		}
		{
			String labelText = Component.translatable("gui.palamod.armorpalahelpgui.label_effect3").getString();
			if (labelText != null) {
				int lineY = 51;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 238, lineY, -1, false);
					lineY += this.font.lineHeight + 2;
				}
			}
		}
		{
			String labelText = Component.translatable("gui.palamod.armorpalahelpgui.label_effect4").getString();
			if (labelText != null) {
				int lineY = 142;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 33, lineY, -1, false);
					lineY += this.font.lineHeight + 2;
				}
			}
		}
		{
			String labelText = Component.translatable("gui.palamod.armorpalahelpgui.label_effect5").getString();
			if (labelText != null) {
				int lineY = 143;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 100, lineY, -1, false);
					lineY += this.font.lineHeight + 2;
				}
			}
		}
		{
			String labelText = Component.translatable("gui.palamod.armorpalahelpgui.label_effect7").getString();
			if (labelText != null) {
				int lineY = 141;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 238, lineY, -1, false);
					lineY += this.font.lineHeight + 2;
				}
			}
		}
		{
			String labelText = Component.translatable("gui.palamod.armorpalahelpgui.label_early_game").getString();
			if (labelText != null) {
				int lineY = 93;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 35, lineY, -1, false);
					lineY += this.font.lineHeight + 2;
				}
			}
		}
		{
			String labelText = Component.translatable("gui.palamod.armorpalahelpgui.label_early").getString();
			if (labelText != null) {
				int lineY = 92;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 106, lineY, -1, false);
					lineY += this.font.lineHeight + 2;
				}
			}
		}
		{
			String labelText = Component.translatable("gui.palamod.armorpalahelpgui.label_mid_game").getString();
			if (labelText != null) {
				int lineY = 93;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 170, lineY, -1, false);
					lineY += this.font.lineHeight + 2;
				}
			}
		}
		{
			String labelText = Component.translatable("gui.palamod.armorpalahelpgui.label_end_game").getString();
			if (labelText != null) {
				int lineY = 93;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 235, lineY, -1, false);
					lineY += this.font.lineHeight + 2;
				}
			}
		}
		{
			String labelText = Component.translatable("gui.palamod.armorpalahelpgui.label_midend").getString();
			if (labelText != null) {
				int lineY = 180;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 34, lineY, -1, false);
					lineY += this.font.lineHeight + 2;
				}
			}
		}
		{
			String labelText = Component.translatable("gui.palamod.armorpalahelpgui.label_na").getString();
			if (labelText != null) {
				int lineY = 181;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 112, lineY, -1, false);
					lineY += this.font.lineHeight + 2;
				}
			}
		}
		{
			String labelText = Component.translatable("gui.palamod.armorpalahelpgui.label_na1").getString();
			if (labelText != null) {
				int lineY = 181;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 178, lineY, -1, false);
					lineY += this.font.lineHeight + 2;
				}
			}
		}
		{
			String labelText = Component.translatable("gui.palamod.armorpalahelpgui.label_na2").getString();
			if (labelText != null) {
				int lineY = 181;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 237, lineY, -1, false);
					lineY += this.font.lineHeight + 2;
				}
			}
		}
		{
			String labelText = Component.translatable("gui.palamod.armorpalahelpgui.label_craftable").getString();
			if (labelText != null) {
				int lineY = 74;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 30, lineY, -1, false);
					lineY += this.font.lineHeight + 2;
				}
			}
		}
		{
			String labelText = Component.translatable("gui.palamod.armorpalahelpgui.label_craftable1").getString();
			if (labelText != null) {
				int lineY = 74;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 97, lineY, -1, false);
					lineY += this.font.lineHeight + 2;
				}
			}
		}
		{
			String labelText = Component.translatable("gui.palamod.armorpalahelpgui.label_craftable2").getString();
			if (labelText != null) {
				int lineY = 73;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 166, lineY, -1, false);
					lineY += this.font.lineHeight + 2;
				}
			}
		}
		{
			String labelText = Component.translatable("gui.palamod.armorpalahelpgui.label_craftable3").getString();
			if (labelText != null) {
				int lineY = 74;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 234, lineY, -1, false);
					lineY += this.font.lineHeight + 2;
				}
			}
		}
		{
			String labelText = Component.translatable("gui.palamod.armorpalahelpgui.label_craftable4").getString();
			if (labelText != null) {
				int lineY = 162;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 30, lineY, -1, false);
					lineY += this.font.lineHeight + 2;
				}
			}
		}
		{
			String labelText = Component.translatable("gui.palamod.armorpalahelpgui.label_lb_normal").getString();
			if (labelText != null) {
				int lineY = 162;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 97, lineY, -1, false);
					lineY += this.font.lineHeight + 2;
				}
			}
		}
		{
			String labelText = Component.translatable("gui.palamod.armorpalahelpgui.label_lb_classic").getString();
			if (labelText != null) {
				int lineY = 163;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 166, lineY, -1, false);
					lineY += this.font.lineHeight + 2;
				}
			}
		}
		{
			String labelText = Component.translatable("gui.palamod.armorpalahelpgui.label_craftable5").getString();
			if (labelText != null) {
				int lineY = 162;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 234, lineY, -1, false);
					lineY += this.font.lineHeight + 2;
				}
			}
		}
	}

	@Override
	public void init() {
		super.init();
		button_if_bugged = Button.builder(Component.translatable("gui.palamod.armorpalahelpgui.button_if_bugged"), e -> {
			int x = ArmorpalahelpguiScreen.this.x;
			int y = ArmorpalahelpguiScreen.this.y;
			if (true) {
				ClientPacketDistributor.sendToServer(new ArmorpalahelpguiButtonMessage(0, x, y, z));
				ArmorpalahelpguiButtonMessage.handleButtonAction(entity, 0, x, y, z);
			}
		}).bounds(this.leftPos + 12, this.topPos + 1, 57, 20).build();
		this.addRenderableWidget(button_if_bugged);
		imagebutton_arrow_adminshop = new ImageButton(this.leftPos + 254, this.topPos + 4, 17, 17,
				new WidgetSprites(Identifier.parse("palamod:textures/screens/arrow_back_true_1.png"), Identifier.parse("palamod:textures/screens/arrow_back_true2.png")), e -> {
					int x = ArmorpalahelpguiScreen.this.x;
					int y = ArmorpalahelpguiScreen.this.y;
					if (true) {
						ClientPacketDistributor.sendToServer(new ArmorpalahelpguiButtonMessage(1, x, y, z));
						ArmorpalahelpguiButtonMessage.handleButtonAction(entity, 1, x, y, z);
					}
				}) {
			@Override
			public void extractContents(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY, float partialTicks) {
				guiGraphics.blit(RenderPipelines.GUI_TEXTURED, sprites.get(isActive(), isHoveredOrFocused()), getX(), getY(), 0, 0, width, height, width, height);
			}
		};
		this.addRenderableWidget(imagebutton_arrow_adminshop);
		imagebutton_cross_no_button = new ImageButton(this.leftPos + 275, this.topPos + 4, 16, 16,
				new WidgetSprites(Identifier.parse("palamod:textures/screens/cross_no_button.png"), Identifier.parse("palamod:textures/screens/pointed_cross_no_button.png")), e -> {
					int x = ArmorpalahelpguiScreen.this.x;
					int y = ArmorpalahelpguiScreen.this.y;
					if (true) {
						ClientPacketDistributor.sendToServer(new ArmorpalahelpguiButtonMessage(2, x, y, z));
						ArmorpalahelpguiButtonMessage.handleButtonAction(entity, 2, x, y, z);
					}
				}) {
			@Override
			public void extractContents(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY, float partialTicks) {
				guiGraphics.blit(RenderPipelines.GUI_TEXTURED, sprites.get(isActive(), isHoveredOrFocused()), getX(), getY(), 0, 0, width, height, width, height);
			}
		};
		this.addRenderableWidget(imagebutton_cross_no_button);
		imagebutton_home_pixel_adminshop = new ImageButton(this.leftPos + 235, this.topPos + 4, 16, 16,
				new WidgetSprites(Identifier.parse("palamod:textures/screens/home_pixel_adminshop.png"), Identifier.parse("palamod:textures/screens/pointec_home_pixel_adminshop.png")), e -> {
					int x = ArmorpalahelpguiScreen.this.x;
					int y = ArmorpalahelpguiScreen.this.y;
					if (true) {
						ClientPacketDistributor.sendToServer(new ArmorpalahelpguiButtonMessage(3, x, y, z));
						ArmorpalahelpguiButtonMessage.handleButtonAction(entity, 3, x, y, z);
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