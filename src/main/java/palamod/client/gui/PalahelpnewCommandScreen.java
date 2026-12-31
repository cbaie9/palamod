package palamod.client.gui;

import palamod.world.inventory.PalahelpnewCommandMenu;

import palamod.procedures.TRADreturntosumarryProcedure;

import palamod.network.PalahelpnewCommandButtonMessage;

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

public class PalahelpnewCommandScreen extends AbstractContainerScreen<PalahelpnewCommandMenu> implements PalamodModScreens.ScreenAccessor {
	private final Level world;
	private final int x, y, z;
	private final Player entity;
	private boolean menuStateUpdateActive = false;
	private ImageButton imagebutton_arrow_palahelp_left_off;
	private ImageButton imagebutton_sommaire_btn;
	private ImageButton imagebutton_arrow_palahelp_right_off;
	private static final Identifier IMAGE_0 = Identifier.parse("palamod:textures/screens/template_livre.png");

	public PalahelpnewCommandScreen(PalahelpnewCommandMenu container, Inventory inventory, Component title) {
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
		if (mouseX > leftPos + 127 && mouseX < leftPos + 145 && mouseY > topPos + -1 && mouseY < topPos + 17) {
			String hoverText = TRADreturntosumarryProcedure.execute();
			if (hoverText != null) {
				guiGraphics.setComponentTooltipForNextFrame(font, Arrays.stream(hoverText.split("\\\\n|\\R")).map(Component::literal).collect(Collectors.toList()), mouseX, mouseY);
			}
		}
		if (mouseX > leftPos + 20 && mouseX < leftPos + 58 && mouseY > topPos + 28 && mouseY < topPos + 41) {
			String hoverText = Component.translatable("gui.palamod.palahelpnew_command.tooltip_teleport_you_to_the_spawn_the_ad").getString();
			if (hoverText != null) {
				guiGraphics.setComponentTooltipForNextFrame(font, Arrays.stream(hoverText.split("\\\\n|\\R")).map(Component::literal).collect(Collectors.toList()), mouseX, mouseY);
			}
		}
		if (mouseX > leftPos + 20 && mouseX < leftPos + 73 && mouseY > topPos + 41 && mouseY < topPos + 52) {
			String hoverText = Component.translatable("gui.palamod.palahelpnew_command.tooltip_administrators_only_setup_at").getString();
			if (hoverText != null) {
				guiGraphics.setComponentTooltipForNextFrame(font, Arrays.stream(hoverText.split("\\\\n|\\R")).map(Component::literal).collect(Collectors.toList()), mouseX, mouseY);
			}
		}
		if (mouseX > leftPos + 20 && mouseX < leftPos + 144 && mouseY > topPos + 72 && mouseY < topPos + 85) {
			String hoverText = Component.translatable("gui.palamod.palahelpnew_command.tooltip_teleport_to_the_home_named_in_th").getString();
			if (hoverText != null) {
				guiGraphics.setComponentTooltipForNextFrame(font, Arrays.stream(hoverText.split("\\\\n|\\R")).map(Component::literal).collect(Collectors.toList()), mouseX, mouseY);
			}
		}
		if (mouseX > leftPos + 20 && mouseX < leftPos + 102 && mouseY > topPos + 63 && mouseY < topPos + 72) {
			String hoverText = Component.translatable("gui.palamod.palahelpnew_command.tooltip_create_a_home_with_given_name_in").getString();
			if (hoverText != null) {
				guiGraphics.setComponentTooltipForNextFrame(font, Arrays.stream(hoverText.split("\\\\n|\\R")).map(Component::literal).collect(Collectors.toList()), mouseX, mouseY);
			}
		}
		if (mouseX > leftPos + 20 && mouseX < leftPos + 65 && mouseY > topPos + 85 && mouseY < topPos + 93) {
			String hoverText = Component.translatable("gui.palamod.palahelpnew_command.tooltip_delete_the_given_home_in_the_1st").getString();
			if (hoverText != null) {
				guiGraphics.setComponentTooltipForNextFrame(font, Arrays.stream(hoverText.split("\\\\n|\\R")).map(Component::literal).collect(Collectors.toList()), mouseX, mouseY);
			}
		}
		if (mouseX > leftPos + 20 && mouseX < leftPos + 48 && mouseY > topPos + 93 && mouseY < topPos + 103) {
			String hoverText = Component.translatable("gui.palamod.palahelpnew_command.tooltip_give_the_player_a_starting_kit").getString();
			if (hoverText != null) {
				guiGraphics.setComponentTooltipForNextFrame(font, Arrays.stream(hoverText.split("\\\\n|\\R")).map(Component::literal).collect(Collectors.toList()), mouseX, mouseY);
			}
		}
		if (mouseX > leftPos + 20 && mouseX < leftPos + 47 && mouseY > topPos + 103 && mouseY < topPos + 112) {
			String hoverText = Component.translatable("gui.palamod.palahelpnew_command.tooltip_give_saturation_2_to_the_player").getString();
			if (hoverText != null) {
				guiGraphics.setComponentTooltipForNextFrame(font, Arrays.stream(hoverText.split("\\\\n|\\R")).map(Component::literal).collect(Collectors.toList()), mouseX, mouseY);
			}
		}
		if (mouseX > leftPos + 20 && mouseX < leftPos + 110 && mouseY > topPos + 112 && mouseY < topPos + 122) {
			String hoverText = Component.translatable("gui.palamod.palahelpnew_command.tooltip_open_the_adminshop_where_you_can").getString();
			if (hoverText != null) {
				guiGraphics.setComponentTooltipForNextFrame(font, Arrays.stream(hoverText.split("\\\\n|\\R")).map(Component::literal).collect(Collectors.toList()), mouseX, mouseY);
			}
		}
		if (mouseX > leftPos + 20 && mouseX < leftPos + 89 && mouseY > topPos + 122 && mouseY < topPos + 131) {
			String hoverText = Component.translatable("gui.palamod.palahelpnew_command.tooltip_administrators_only_the_old_ga").getString();
			if (hoverText != null) {
				guiGraphics.setComponentTooltipForNextFrame(font, Arrays.stream(hoverText.split("\\\\n|\\R")).map(Component::literal).collect(Collectors.toList()), mouseX, mouseY);
			}
		}
		if (mouseX > leftPos + 20 && mouseX < leftPos + 97 && mouseY > topPos + 131 && mouseY < topPos + 140) {
			String hoverText = Component.translatable("gui.palamod.palahelpnew_command.tooltip_administrators_only_execute").getString();
			if (hoverText != null) {
				guiGraphics.setComponentTooltipForNextFrame(font, Arrays.stream(hoverText.split("\\\\n|\\R")).map(Component::literal).collect(Collectors.toList()), mouseX, mouseY);
			}
		}
		if (mouseX > leftPos + 20 && mouseX < leftPos + 51 && mouseY > topPos + 140 && mouseY < topPos + 150) {
			String hoverText = Component.translatable("gui.palamod.palahelpnew_command.tooltip_teleport_at_a_random_location_on").getString();
			if (hoverText != null) {
				guiGraphics.setComponentTooltipForNextFrame(font, Arrays.stream(hoverText.split("\\\\n|\\R")).map(Component::literal).collect(Collectors.toList()), mouseX, mouseY);
			}
		}
		if (mouseX > leftPos + 177 && mouseX < leftPos + 211 && mouseY > topPos + 12 && mouseY < topPos + 24) {
			String hoverText = Component.translatable("gui.palamod.palahelpnew_command.tooltip_show_the_current_player_money_f").getString();
			if (hoverText != null) {
				guiGraphics.setComponentTooltipForNextFrame(font, Arrays.stream(hoverText.split("\\\\n|\\R")).map(Component::literal).collect(Collectors.toList()), mouseX, mouseY);
			}
		}
		if (mouseX > leftPos + 177 && mouseX < leftPos + 211 && mouseY > topPos + 24 && mouseY < topPos + 32) {
			String hoverText = Component.translatable("gui.palamod.palahelpnew_command.tooltip_pay_the_given_player_the_given_a").getString();
			if (hoverText != null) {
				guiGraphics.setComponentTooltipForNextFrame(font, Arrays.stream(hoverText.split("\\\\n|\\R")).map(Component::literal).collect(Collectors.toList()), mouseX, mouseY);
			}
		}
		if (mouseX > leftPos + 177 && mouseX < leftPos + 204 && mouseY > topPos + 32 && mouseY < topPos + 42) {
			String hoverText = Component.translatable("gui.palamod.palahelpnew_command.tooltip_teleport_at_the_position_where_y").getString();
			if (hoverText != null) {
				guiGraphics.setComponentTooltipForNextFrame(font, Arrays.stream(hoverText.split("\\\\n|\\R")).map(Component::literal).collect(Collectors.toList()), mouseX, mouseY);
			}
		}
		if (mouseX > leftPos + 177 && mouseX < leftPos + 215 && mouseY > topPos + 42 && mouseY < topPos + 51) {
			String hoverText = Component.translatable("gui.palamod.palahelpnew_command.tooltip_teleport_at_random_location_in_t").getString();
			if (hoverText != null) {
				guiGraphics.setComponentTooltipForNextFrame(font, Arrays.stream(hoverText.split("\\\\n|\\R")).map(Component::literal).collect(Collectors.toList()), mouseX, mouseY);
			}
		}
		if (mouseX > leftPos + 20 && mouseX < leftPos + 54 && mouseY > topPos + 52 && mouseY < topPos + 63) {
			String hoverText = Component.translatable("gui.palamod.palahelpnew_command.tooltip_open_the_job_system_interface_n").getString();
			if (hoverText != null) {
				guiGraphics.setComponentTooltipForNextFrame(font, Arrays.stream(hoverText.split("\\\\n|\\R")).map(Component::literal).collect(Collectors.toList()), mouseX, mouseY);
			}
		}
		if (mouseX > leftPos + 176 && mouseX < leftPos + 220 && mouseY > topPos + 51 && mouseY < topPos + 61) {
			String hoverText = Component.translatable("gui.palamod.palahelpnew_command.tooltip_a_command_to_teleport_at_a_rando").getString();
			if (hoverText != null) {
				guiGraphics.setComponentTooltipForNextFrame(font, Arrays.stream(hoverText.split("\\\\n|\\R")).map(Component::literal).collect(Collectors.toList()), mouseX, mouseY);
			}
		}
		if (mouseX > leftPos + 176 && mouseX < leftPos + 211 && mouseY > topPos + 61 && mouseY < topPos + 72) {
			String hoverText = Component.translatable("gui.palamod.palahelpnew_command.tooltip_open_the_craft_table_interface").getString();
			if (hoverText != null) {
				guiGraphics.setComponentTooltipForNextFrame(font, Arrays.stream(hoverText.split("\\\\n|\\R")).map(Component::literal).collect(Collectors.toList()), mouseX, mouseY);
			}
		}
		if (mouseX > leftPos + 20 && mouseX < leftPos + 57 && mouseY > topPos + 150 && mouseY < topPos + 170) {
			String hoverText = Component.translatable("gui.palamod.palahelpnew_command.tooltip_go_to_palahelp_ores_and_liquids").getString();
			if (hoverText != null) {
				guiGraphics.setComponentTooltipForNextFrame(font, Arrays.stream(hoverText.split("\\\\n|\\R")).map(Component::literal).collect(Collectors.toList()), mouseX, mouseY);
			}
		}
		if (mouseX > leftPos + 264 && mouseX < leftPos + 306 && mouseY > topPos + 147 && mouseY < topPos + 171) {
			String hoverText = Component.translatable("gui.palamod.palahelpnew_command.tooltip_go_to_palahelp_jobs").getString();
			if (hoverText != null) {
				guiGraphics.setComponentTooltipForNextFrame(font, Arrays.stream(hoverText.split("\\\\n|\\R")).map(Component::literal).collect(Collectors.toList()), mouseX, mouseY);
			}
		}
		super.extractRenderState(guiGraphics, mouseX, mouseY, partialTicks);
	}

	@Override
	public void extractBackground(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY, float partialTicks) {
		super.extractBackground(guiGraphics, mouseX, mouseY, partialTicks);
		guiGraphics.blit(RenderPipelines.GUI_TEXTURED, IMAGE_0, this.leftPos + 0, this.topPos + 0, 0, 0, 320, 180, 320, 180);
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
			String labelText = Component.translatable("gui.palamod.palahelpnew_command.label_palahelp_command").getString();
			if (labelText != null) {
				int lineY = 12;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 35, lineY, -12829636, false);
					lineY += this.font.lineHeight + 2;
				}
			}
		}
		{
			String labelText = Component.translatable("gui.palamod.palahelpnew_command.label_spawn").getString();
			if (labelText != null) {
				int lineY = 29;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 21, lineY, -12829636, false);
					lineY += this.font.lineHeight + 2;
				}
			}
		}
		{
			String labelText = Component.translatable("gui.palamod.palahelpnew_command.label_setspawn").getString();
			if (labelText != null) {
				int lineY = 40;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 21, lineY, -12829636, false);
					lineY += this.font.lineHeight + 2;
				}
			}
		}
		{
			String labelText = Component.translatable("gui.palamod.palahelpnew_command.label_sethome_name").getString();
			if (labelText != null) {
				int lineY = 62;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 21, lineY, -12829636, false);
					lineY += this.font.lineHeight + 2;
				}
			}
		}
		{
			String labelText = Component.translatable("gui.palamod.palahelpnew_command.label_feed").getString();
			if (labelText != null) {
				int lineY = 101;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 19, lineY, -12829636, false);
					lineY += this.font.lineHeight + 2;
				}
			}
		}
		{
			String labelText = Component.translatable("gui.palamod.palahelpnew_command.label_palakit").getString();
			if (labelText != null) {
				int lineY = 91;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 19, lineY, -12829636, false);
					lineY += this.font.lineHeight + 2;
				}
			}
		}
		{
			String labelText = Component.translatable("gui.palamod.palahelpnew_command.label_home_nameinfo").getString();
			if (labelText != null) {
				int lineY = 71;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 20, lineY, -12829636, false);
					lineY += this.font.lineHeight + 2;
				}
			}
		}
		{
			String labelText = Component.translatable("gui.palamod.palahelpnew_command.label_delhome").getString();
			if (labelText != null) {
				int lineY = 83;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 20, lineY, -12829636, false);
					lineY += this.font.lineHeight + 2;
				}
			}
		}
		{
			String labelText = Component.translatable("gui.palamod.palahelpnew_command.label_adminshop").getString();
			if (labelText != null) {
				int lineY = 111;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 21, lineY, -12829636, false);
					lineY += this.font.lineHeight + 2;
				}
			}
		}
		{
			String labelText = Component.translatable("gui.palamod.palahelpnew_command.label_gm_0123").getString();
			if (labelText != null) {
				int lineY = 120;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 18, lineY, -12829636, false);
					lineY += this.font.lineHeight + 2;
				}
			}
		}
		{
			String labelText = Component.translatable("gui.palamod.palahelpnew_command.label_palalag_force_admin").getString();
			if (labelText != null) {
				int lineY = 129;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 19, lineY, -12829636, false);
					lineY += this.font.lineHeight + 2;
				}
			}
		}
		{
			String labelText = Component.translatable("gui.palamod.palahelpnew_command.label_rtp").getString();
			if (labelText != null) {
				int lineY = 139;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 20, lineY, -12829636, false);
					lineY += this.font.lineHeight + 2;
				}
			}
		}
		{
			String labelText = Component.translatable("gui.palamod.palahelpnew_command.label_money").getString();
			if (labelText != null) {
				int lineY = 12;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 178, lineY, -12829636, false);
					lineY += this.font.lineHeight + 2;
				}
			}
		}
		{
			String labelText = Component.translatable("gui.palamod.palahelpnew_command.label_pay").getString();
			if (labelText != null) {
				int lineY = 21;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 177, lineY, -12829636, false);
					lineY += this.font.lineHeight + 2;
				}
			}
		}
		{
			String labelText = Component.translatable("gui.palamod.palahelpnew_command.label_back").getString();
			if (labelText != null) {
				int lineY = 31;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 176, lineY, -12829636, false);
					lineY += this.font.lineHeight + 2;
				}
			}
		}
		{
			String labelText = Component.translatable("gui.palamod.palahelpnew_command.label_nether").getString();
			if (labelText != null) {
				int lineY = 41;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 175, lineY, -12829636, false);
					lineY += this.font.lineHeight + 2;
				}
			}
		}
		{
			String labelText = Component.translatable("gui.palamod.palahelpnew_command.label_jobs").getString();
			if (labelText != null) {
				int lineY = 52;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 19, lineY, -12829636, false);
					lineY += this.font.lineHeight + 2;
				}
			}
		}
		{
			String labelText = Component.translatable("gui.palamod.palahelpnew_command.label_rtp1").getString();
			if (labelText != null) {
				int lineY = 51;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 176, lineY, -12829636, false);
					lineY += this.font.lineHeight + 2;
				}
			}
		}
		{
			String labelText = Component.translatable("gui.palamod.palahelpnew_command.label_craft").getString();
			if (labelText != null) {
				int lineY = 61;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 177, lineY, -12829636, false);
					lineY += this.font.lineHeight + 2;
				}
			}
		}
		{
			String labelText = Component.translatable("gui.palamod.palahelpnew_command.label_here_all_the_main_commandnthe_m").getString();
			if (labelText != null) {
				int lineY = 73;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 170, lineY, -16777063, false);
					lineY += this.font.lineHeight + 2;
				}
			}
		}
	}

	@Override
	public void init() {
		super.init();
		imagebutton_arrow_palahelp_left_off = new ImageButton(this.leftPos + 20, this.topPos + 150, 41, 20,
				new WidgetSprites(Identifier.parse("palamod:textures/screens/arrow_palahelp_left_off.png"), Identifier.parse("palamod:textures/screens/arrow_palahelp_left_on.png")), e -> {
					int x = PalahelpnewCommandScreen.this.x;
					int y = PalahelpnewCommandScreen.this.y;
					if (true) {
						ClientPacketDistributor.sendToServer(new PalahelpnewCommandButtonMessage(0, x, y, z));
						PalahelpnewCommandButtonMessage.handleButtonAction(entity, 0, x, y, z);
					}
				}) {
			@Override
			public void extractContents(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY, float partialTicks) {
				guiGraphics.blit(RenderPipelines.GUI_TEXTURED, sprites.get(isActive(), isHoveredOrFocused()), getX(), getY(), 0, 0, width, height, width, height);
			}
		};
		this.addRenderableWidget(imagebutton_arrow_palahelp_left_off);
		imagebutton_sommaire_btn = new ImageButton(this.leftPos + 129, this.topPos + -1, 14, 18, new WidgetSprites(Identifier.parse("palamod:textures/screens/sommaire_btn.png"), Identifier.parse("palamod:textures/screens/sommaire_btn.png")), e -> {
			int x = PalahelpnewCommandScreen.this.x;
			int y = PalahelpnewCommandScreen.this.y;
			if (true) {
				ClientPacketDistributor.sendToServer(new PalahelpnewCommandButtonMessage(1, x, y, z));
				PalahelpnewCommandButtonMessage.handleButtonAction(entity, 1, x, y, z);
			}
		}) {
			@Override
			public void extractContents(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY, float partialTicks) {
				guiGraphics.blit(RenderPipelines.GUI_TEXTURED, sprites.get(isActive(), isHoveredOrFocused()), getX(), getY(), 0, 0, width, height, width, height);
			}
		};
		this.addRenderableWidget(imagebutton_sommaire_btn);
		imagebutton_arrow_palahelp_right_off = new ImageButton(this.leftPos + 264, this.topPos + 150, 41, 20,
				new WidgetSprites(Identifier.parse("palamod:textures/screens/arrow_palahelp_right_off.png"), Identifier.parse("palamod:textures/screens/arrow_palahelp_right_on.png")), e -> {
					int x = PalahelpnewCommandScreen.this.x;
					int y = PalahelpnewCommandScreen.this.y;
					if (true) {
						ClientPacketDistributor.sendToServer(new PalahelpnewCommandButtonMessage(2, x, y, z));
						PalahelpnewCommandButtonMessage.handleButtonAction(entity, 2, x, y, z);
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