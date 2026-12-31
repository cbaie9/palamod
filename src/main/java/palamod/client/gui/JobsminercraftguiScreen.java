package palamod.client.gui;

import palamod.world.inventory.JobsminercraftguiMenu;

import palamod.procedures.*;

import palamod.network.JobsminercraftguiButtonMessage;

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

public class JobsminercraftguiScreen extends AbstractContainerScreen<JobsminercraftguiMenu> implements PalamodModScreens.ScreenAccessor {
	private final Level world;
	private final int x, y, z;
	private final Player entity;
	private boolean menuStateUpdateActive = false;
	private ImageButton imagebutton_cross_no_button;
	private ImageButton imagebutton_endium_pickaxe;
	private ImageButton imagebutton_potg_of_1;
	private ImageButton imagebutton_amethyste_exca;
	private ImageButton imagebutton_titane_excavator;
	private ImageButton imagebutton_paladium_excavator;
	private ImageButton imagebutton_magical_tool16;
	private ImageButton imagebutton_voidstone;
	private ImageButton imagebutton_obsidian_pickaxe;
	private ImageButton imagebutton_boom_obsi;
	private ImageButton imagebutton_big_obsi;
	private ImageButton imagebutton_spike_obsi;
	private ImageButton imagebutton_spike_obsi_1;
	private ImageButton imagebutton_spike_obsi_2;
	private ImageButton imagebutton_spike_obsi_3;
	private ImageButton imagebutton_spike_obsi_4;
	private ImageButton imagebutton_spike_obsi_5;
	private ImageButton imagebutton_spike_obsi_6;
	private ImageButton imagebutton_lava_obsi;
	private ImageButton imagebutton_fake_obsi;
	private ImageButton imagebutton_slime_obsi;
	private ImageButton imagebutton_poison_obsi;
	private ImageButton imagebutton_cave_block_vfufu;
	private ImageButton imagebutton_big_tnt_side;
	private ImageButton imagebutton_effect_tnt_side;
	private ImageButton imagebutton_wither_tnt_side;
	private ImageButton imagebutton_sponge_tnt_side;
	private ImageButton imagebutton_sponge;
	private ImageButton imagebutton_endium_tnt_side;
	private ImageButton imagebutton_beta_block;
	private ImageButton imagebutton_beta_block1;
	private ImageButton imagebutton_beta_block2;
	private ImageButton imagebutton_beta_block3;
	private ImageButton imagebutton_beta_block4;
	private ImageButton imagebutton_cobblebreaker_front;
	private ImageButton imagebutton_cobblebreaker_amethyst_upgrade;
	private ImageButton imagebutton_cobblebreaker_titane_upgrade;
	private ImageButton imagebutton_cobblebreaker_paladium_upgrade;
	private ImageButton imagebutton_voidstone_minage;
	private ImageButton imagebutton_moula_stone;
	private ImageButton imagebutton_sealed_xp_bottle;
	private ImageButton imagebutton_forge_front_off;
	private ImageButton imagebutton_beta_block5;
	private ImageButton imagebutton_withered_obsidian_0;
	private ImageButton imagebutton_green_paladium_excavator;
	private static final Identifier IMAGE_0 = Identifier.parse("palamod:textures/screens/jobsminercraftgui.png");
	private static final Identifier IMAGE_1 = Identifier.parse("palamod:textures/screens/left_gray_line.png");
	private static final Identifier IMAGE_2 = Identifier.parse("palamod:textures/screens/mid_gray_line.png");
	private static final Identifier IMAGE_3 = Identifier.parse("palamod:textures/screens/mid_gray_line.png");
	private static final Identifier IMAGE_4 = Identifier.parse("palamod:textures/screens/right_gray_line.png");
	private static final Identifier IMAGE_5 = Identifier.parse("palamod:textures/screens/line_hor.png");
	private static final Identifier IMAGE_6 = Identifier.parse("palamod:textures/screens/line_hor.png");
	private static final Identifier IMAGE_7 = Identifier.parse("palamod:textures/screens/line_hor.png");
	private static final Identifier IMAGE_8 = Identifier.parse("palamod:textures/screens/line_hor.png");
	private static final Identifier IMAGE_9 = Identifier.parse("palamod:textures/screens/line_hor.png");
	private static final Identifier IMAGE_10 = Identifier.parse("palamod:textures/screens/line_hor.png");
	private static final Identifier IMAGE_11 = Identifier.parse("palamod:textures/screens/line_ver.png");
	private static final Identifier IMAGE_12 = Identifier.parse("palamod:textures/screens/line_ver.png");
	private static final Identifier IMAGE_13 = Identifier.parse("palamod:textures/screens/line_hor.png");
	private static final Identifier IMAGE_14 = Identifier.parse("palamod:textures/screens/line_ver.png");
	private static final Identifier IMAGE_15 = Identifier.parse("palamod:textures/screens/line_ver.png");
	private static final Identifier IMAGE_16 = Identifier.parse("palamod:textures/screens/line_ver.png");
	private static final Identifier IMAGE_17 = Identifier.parse("palamod:textures/screens/line_hor.png");
	private static final Identifier IMAGE_18 = Identifier.parse("palamod:textures/screens/line_ver.png");
	private static final Identifier IMAGE_19 = Identifier.parse("palamod:textures/screens/arrow_right_full.png");

	public JobsminercraftguiScreen(JobsminercraftguiMenu container, Inventory inventory, Component title) {
		super(container, inventory, title, 300, 210);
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
		if (mouseX > leftPos + 277 && mouseX < leftPos + 293 && mouseY > topPos + 4 && mouseY < topPos + 20) {
			String hoverText = ClosetheguitransProcedure.execute();
			if (hoverText != null) {
				guiGraphics.setComponentTooltipForNextFrame(font, Arrays.stream(hoverText.split("\\\\n|\\R")).map(Component::literal).collect(Collectors.toList()), mouseX, mouseY);
			}
		}
		if (mouseX > leftPos + 10 && mouseX < leftPos + 26 && mouseY > topPos + 29 && mouseY < topPos + 45) {
			String hoverText = Component.translatable("gui.palamod.jobsminercraftgui.tooltip_endium_pickaxe").getString();
			if (hoverText != null) {
				guiGraphics.setComponentTooltipForNextFrame(font, Arrays.stream(hoverText.split("\\\\n|\\R")).map(Component::literal).collect(Collectors.toList()), mouseX, mouseY);
			}
		}
		if (mouseX > leftPos + 30 && mouseX < leftPos + 45 && mouseY > topPos + 29 && mouseY < topPos + 45) {
			String hoverText = Component.translatable("gui.palamod.jobsminercraftgui.tooltip_pickaxe_of_the_gods").getString();
			if (hoverText != null) {
				guiGraphics.setComponentTooltipForNextFrame(font, Arrays.stream(hoverText.split("\\\\n|\\R")).map(Component::literal).collect(Collectors.toList()), mouseX, mouseY);
			}
		}
		if (mouseX > leftPos + 48 && mouseX < leftPos + 64 && mouseY > topPos + 29 && mouseY < topPos + 45) {
			String hoverText = Component.translatable("gui.palamod.jobsminercraftgui.tooltip_amethyst_excavator").getString();
			if (hoverText != null) {
				guiGraphics.setComponentTooltipForNextFrame(font, Arrays.stream(hoverText.split("\\\\n|\\R")).map(Component::literal).collect(Collectors.toList()), mouseX, mouseY);
			}
		}
		if (mouseX > leftPos + 67 && mouseX < leftPos + 83 && mouseY > topPos + 29 && mouseY < topPos + 45) {
			String hoverText = Component.translatable("gui.palamod.jobsminercraftgui.tooltip_titane_excavator").getString();
			if (hoverText != null) {
				guiGraphics.setComponentTooltipForNextFrame(font, Arrays.stream(hoverText.split("\\\\n|\\R")).map(Component::literal).collect(Collectors.toList()), mouseX, mouseY);
			}
		}
		if (mouseX > leftPos + 86 && mouseX < leftPos + 102 && mouseY > topPos + 29 && mouseY < topPos + 45) {
			String hoverText = Component.translatable("gui.palamod.jobsminercraftgui.tooltip_paladium_excavator").getString();
			if (hoverText != null) {
				guiGraphics.setComponentTooltipForNextFrame(font, Arrays.stream(hoverText.split("\\\\n|\\R")).map(Component::literal).collect(Collectors.toList()), mouseX, mouseY);
			}
		}
		if (mouseX > leftPos + 105 && mouseX < leftPos + 121 && mouseY > topPos + 29 && mouseY < topPos + 45) {
			String hoverText = Component.translatable("gui.palamod.jobsminercraftgui.tooltip_magical_tool").getString();
			if (hoverText != null) {
				guiGraphics.setComponentTooltipForNextFrame(font, Arrays.stream(hoverText.split("\\\\n|\\R")).map(Component::literal).collect(Collectors.toList()), mouseX, mouseY);
			}
		}
		if (mouseX > leftPos + 124 && mouseX < leftPos + 140 && mouseY > topPos + 29 && mouseY < topPos + 45) {
			String hoverText = Component.translatable("gui.palamod.jobsminercraftgui.tooltip_voidstone").getString();
			if (hoverText != null) {
				guiGraphics.setComponentTooltipForNextFrame(font, Arrays.stream(hoverText.split("\\\\n|\\R")).map(Component::literal).collect(Collectors.toList()), mouseX, mouseY);
			}
		}
		if (mouseX > leftPos + 143 && mouseX < leftPos + 159 && mouseY > topPos + 29 && mouseY < topPos + 45) {
			String hoverText = Component.translatable("gui.palamod.jobsminercraftgui.tooltip_obsidian_pickaxe").getString();
			if (hoverText != null) {
				guiGraphics.setComponentTooltipForNextFrame(font, Arrays.stream(hoverText.split("\\\\n|\\R")).map(Component::literal).collect(Collectors.toList()), mouseX, mouseY);
			}
		}
		if (mouseX > leftPos + 162 && mouseX < leftPos + 178 && mouseY > topPos + 29 && mouseY < topPos + 45) {
			String hoverText = Component.translatable("gui.palamod.jobsminercraftgui.tooltip_obsidian_tnt").getString();
			if (hoverText != null) {
				guiGraphics.setComponentTooltipForNextFrame(font, Arrays.stream(hoverText.split("\\\\n|\\R")).map(Component::literal).collect(Collectors.toList()), mouseX, mouseY);
			}
		}
		if (mouseX > leftPos + 10 && mouseX < leftPos + 26 && mouseY > topPos + 48 && mouseY < topPos + 64) {
			String hoverText = Component.translatable("gui.palamod.jobsminercraftgui.tooltip_compressed_obsidian").getString();
			if (hoverText != null) {
				guiGraphics.setComponentTooltipForNextFrame(font, Arrays.stream(hoverText.split("\\\\n|\\R")).map(Component::literal).collect(Collectors.toList()), mouseX, mouseY);
			}
		}
		if (mouseX > leftPos + 29 && mouseX < leftPos + 45 && mouseY > topPos + 48 && mouseY < topPos + 64) {
			String hoverText = Component.translatable("gui.palamod.jobsminercraftgui.tooltip_mega_boom_tnt_soon").getString();
			if (hoverText != null) {
				guiGraphics.setComponentTooltipForNextFrame(font, Arrays.stream(hoverText.split("\\\\n|\\R")).map(Component::literal).collect(Collectors.toList()), mouseX, mouseY);
			}
		}
		if (mouseX > leftPos + 48 && mouseX < leftPos + 64 && mouseY > topPos + 48 && mouseY < topPos + 64) {
			String hoverText = Component.translatable("gui.palamod.jobsminercraftgui.tooltip_wodden_spike_obsidian").getString();
			if (hoverText != null) {
				guiGraphics.setComponentTooltipForNextFrame(font, Arrays.stream(hoverText.split("\\\\n|\\R")).map(Component::literal).collect(Collectors.toList()), mouseX, mouseY);
			}
		}
		if (mouseX > leftPos + 67 && mouseX < leftPos + 83 && mouseY > topPos + 48 && mouseY < topPos + 64) {
			String hoverText = Component.translatable("gui.palamod.jobsminercraftgui.tooltip_iron_spike_obsidian").getString();
			if (hoverText != null) {
				guiGraphics.setComponentTooltipForNextFrame(font, Arrays.stream(hoverText.split("\\\\n|\\R")).map(Component::literal).collect(Collectors.toList()), mouseX, mouseY);
			}
		}
		if (mouseX > leftPos + 86 && mouseX < leftPos + 102 && mouseY > topPos + 48 && mouseY < topPos + 64) {
			String hoverText = Component.translatable("gui.palamod.jobsminercraftgui.tooltip_golden_spike_obsidian").getString();
			if (hoverText != null) {
				guiGraphics.setComponentTooltipForNextFrame(font, Arrays.stream(hoverText.split("\\\\n|\\R")).map(Component::literal).collect(Collectors.toList()), mouseX, mouseY);
			}
		}
		if (mouseX > leftPos + 105 && mouseX < leftPos + 121 && mouseY > topPos + 48 && mouseY < topPos + 64) {
			String hoverText = Component.translatable("gui.palamod.jobsminercraftgui.tooltip_diamond_spike_obsidian").getString();
			if (hoverText != null) {
				guiGraphics.setComponentTooltipForNextFrame(font, Arrays.stream(hoverText.split("\\\\n|\\R")).map(Component::literal).collect(Collectors.toList()), mouseX, mouseY);
			}
		}
		if (mouseX > leftPos + 124 && mouseX < leftPos + 140 && mouseY > topPos + 48 && mouseY < topPos + 64) {
			String hoverText = Component.translatable("gui.palamod.jobsminercraftgui.tooltip_amethyst_spike_obsidian").getString();
			if (hoverText != null) {
				guiGraphics.setComponentTooltipForNextFrame(font, Arrays.stream(hoverText.split("\\\\n|\\R")).map(Component::literal).collect(Collectors.toList()), mouseX, mouseY);
			}
		}
		if (mouseX > leftPos + 143 && mouseX < leftPos + 159 && mouseY > topPos + 48 && mouseY < topPos + 64) {
			String hoverText = Component.translatable("gui.palamod.jobsminercraftgui.tooltip_titane_spike_obsidian").getString();
			if (hoverText != null) {
				guiGraphics.setComponentTooltipForNextFrame(font, Arrays.stream(hoverText.split("\\\\n|\\R")).map(Component::literal).collect(Collectors.toList()), mouseX, mouseY);
			}
		}
		if (mouseX > leftPos + 162 && mouseX < leftPos + 178 && mouseY > topPos + 48 && mouseY < topPos + 64) {
			String hoverText = Component.translatable("gui.palamod.jobsminercraftgui.tooltip_paladium_spike_obsidian").getString();
			if (hoverText != null) {
				guiGraphics.setComponentTooltipForNextFrame(font, Arrays.stream(hoverText.split("\\\\n|\\R")).map(Component::literal).collect(Collectors.toList()), mouseX, mouseY);
			}
		}
		if (mouseX > leftPos + 10 && mouseX < leftPos + 26 && mouseY > topPos + 67 && mouseY < topPos + 83) {
			String hoverText = Component.translatable("gui.palamod.jobsminercraftgui.tooltip_lava_obsidian").getString();
			if (hoverText != null) {
				guiGraphics.setComponentTooltipForNextFrame(font, Arrays.stream(hoverText.split("\\\\n|\\R")).map(Component::literal).collect(Collectors.toList()), mouseX, mouseY);
			}
		}
		if (mouseX > leftPos + 29 && mouseX < leftPos + 45 && mouseY > topPos + 67 && mouseY < topPos + 83) {
			String hoverText = Component.translatable("gui.palamod.jobsminercraftgui.tooltip_fake_water_obsidian").getString();
			if (hoverText != null) {
				guiGraphics.setComponentTooltipForNextFrame(font, Arrays.stream(hoverText.split("\\\\n|\\R")).map(Component::literal).collect(Collectors.toList()), mouseX, mouseY);
			}
		}
		if (mouseX > leftPos + 48 && mouseX < leftPos + 64 && mouseY > topPos + 67 && mouseY < topPos + 83) {
			String hoverText = Component.translatable("gui.palamod.jobsminercraftgui.tooltip_slime_obsidian").getString();
			if (hoverText != null) {
				guiGraphics.setComponentTooltipForNextFrame(font, Arrays.stream(hoverText.split("\\\\n|\\R")).map(Component::literal).collect(Collectors.toList()), mouseX, mouseY);
			}
		}
		if (mouseX > leftPos + 67 && mouseX < leftPos + 83 && mouseY > topPos + 67 && mouseY < topPos + 83) {
			String hoverText = Component.translatable("gui.palamod.jobsminercraftgui.tooltip_poison_obsidian").getString();
			if (hoverText != null) {
				guiGraphics.setComponentTooltipForNextFrame(font, Arrays.stream(hoverText.split("\\\\n|\\R")).map(Component::literal).collect(Collectors.toList()), mouseX, mouseY);
			}
		}
		if (mouseX > leftPos + 86 && mouseX < leftPos + 102 && mouseY > topPos + 67 && mouseY < topPos + 83) {
			String hoverText = Component.translatable("gui.palamod.jobsminercraftgui.tooltip_cave_block").getString();
			if (hoverText != null) {
				guiGraphics.setComponentTooltipForNextFrame(font, Arrays.stream(hoverText.split("\\\\n|\\R")).map(Component::literal).collect(Collectors.toList()), mouseX, mouseY);
			}
		}
		if (mouseX > leftPos + 105 && mouseX < leftPos + 121 && mouseY > topPos + 67 && mouseY < topPos + 83) {
			String hoverText = Component.translatable("gui.palamod.jobsminercraftgui.tooltip_compact_tnt").getString();
			if (hoverText != null) {
				guiGraphics.setComponentTooltipForNextFrame(font, Arrays.stream(hoverText.split("\\\\n|\\R")).map(Component::literal).collect(Collectors.toList()), mouseX, mouseY);
			}
		}
		if (mouseX > leftPos + 124 && mouseX < leftPos + 140 && mouseY > topPos + 67 && mouseY < topPos + 83) {
			String hoverText = Component.translatable("gui.palamod.jobsminercraftgui.tooltip_magic_tnt").getString();
			if (hoverText != null) {
				guiGraphics.setComponentTooltipForNextFrame(font, Arrays.stream(hoverText.split("\\\\n|\\R")).map(Component::literal).collect(Collectors.toList()), mouseX, mouseY);
			}
		}
		if (mouseX > leftPos + 143 && mouseX < leftPos + 159 && mouseY > topPos + 67 && mouseY < topPos + 83) {
			String hoverText = Component.translatable("gui.palamod.jobsminercraftgui.tooltip_wither_tnt").getString();
			if (hoverText != null) {
				guiGraphics.setComponentTooltipForNextFrame(font, Arrays.stream(hoverText.split("\\\\n|\\R")).map(Component::literal).collect(Collectors.toList()), mouseX, mouseY);
			}
		}
		if (mouseX > leftPos + 162 && mouseX < leftPos + 178 && mouseY > topPos + 67 && mouseY < topPos + 83) {
			String hoverText = Component.translatable("gui.palamod.jobsminercraftgui.tooltip_sponge_tnt").getString();
			if (hoverText != null) {
				guiGraphics.setComponentTooltipForNextFrame(font, Arrays.stream(hoverText.split("\\\\n|\\R")).map(Component::literal).collect(Collectors.toList()), mouseX, mouseY);
			}
		}
		if (mouseX > leftPos + 10 && mouseX < leftPos + 26 && mouseY > topPos + 86 && mouseY < topPos + 102) {
			String hoverText = Component.translatable("gui.palamod.jobsminercraftgui.tooltip_compressed_sponge").getString();
			if (hoverText != null) {
				guiGraphics.setComponentTooltipForNextFrame(font, Arrays.stream(hoverText.split("\\\\n|\\R")).map(Component::literal).collect(Collectors.toList()), mouseX, mouseY);
			}
		}
		if (mouseX > leftPos + 29 && mouseX < leftPos + 45 && mouseY > topPos + 86 && mouseY < topPos + 102) {
			String hoverText = Component.translatable("gui.palamod.jobsminercraftgui.tooltip_endium_tnt").getString();
			if (hoverText != null) {
				guiGraphics.setComponentTooltipForNextFrame(font, Arrays.stream(hoverText.split("\\\\n|\\R")).map(Component::literal).collect(Collectors.toList()), mouseX, mouseY);
			}
		}
		if (mouseX > leftPos + 48 && mouseX < leftPos + 64 && mouseY > topPos + 86 && mouseY < topPos + 102) {
			String hoverText = Component.translatable("gui.palamod.jobsminercraftgui.tooltip_amethyst_builder_wand").getString();
			if (hoverText != null) {
				guiGraphics.setComponentTooltipForNextFrame(font, Arrays.stream(hoverText.split("\\\\n|\\R")).map(Component::literal).collect(Collectors.toList()), mouseX, mouseY);
			}
		}
		if (mouseX > leftPos + 67 && mouseX < leftPos + 83 && mouseY > topPos + 86 && mouseY < topPos + 102) {
			String hoverText = Component.translatable("gui.palamod.jobsminercraftgui.tooltip_titane_builder_wand").getString();
			if (hoverText != null) {
				guiGraphics.setComponentTooltipForNextFrame(font, Arrays.stream(hoverText.split("\\\\n|\\R")).map(Component::literal).collect(Collectors.toList()), mouseX, mouseY);
			}
		}
		if (mouseX > leftPos + 86 && mouseX < leftPos + 102 && mouseY > topPos + 86 && mouseY < topPos + 102) {
			String hoverText = Component.translatable("gui.palamod.jobsminercraftgui.tooltip_paladium_builder_wand").getString();
			if (hoverText != null) {
				guiGraphics.setComponentTooltipForNextFrame(font, Arrays.stream(hoverText.split("\\\\n|\\R")).map(Component::literal).collect(Collectors.toList()), mouseX, mouseY);
			}
		}
		if (mouseX > leftPos + 105 && mouseX < leftPos + 121 && mouseY > topPos + 86 && mouseY < topPos + 102) {
			String hoverText = Component.translatable("gui.palamod.jobsminercraftgui.tooltip_endium_builder_wand").getString();
			if (hoverText != null) {
				guiGraphics.setComponentTooltipForNextFrame(font, Arrays.stream(hoverText.split("\\\\n|\\R")).map(Component::literal).collect(Collectors.toList()), mouseX, mouseY);
			}
		}
		if (mouseX > leftPos + 124 && mouseX < leftPos + 140 && mouseY > topPos + 86 && mouseY < topPos + 102) {
			String hoverText = Component.translatable("gui.palamod.jobsminercraftgui.tooltip_cobblebreaker").getString();
			if (hoverText != null) {
				guiGraphics.setComponentTooltipForNextFrame(font, Arrays.stream(hoverText.split("\\\\n|\\R")).map(Component::literal).collect(Collectors.toList()), mouseX, mouseY);
			}
		}
		if (mouseX > leftPos + 143 && mouseX < leftPos + 159 && mouseY > topPos + 86 && mouseY < topPos + 102) {
			String hoverText = Component.translatable("gui.palamod.jobsminercraftgui.tooltip_cobblebreaker_amethyst_upgrade").getString();
			if (hoverText != null) {
				guiGraphics.setComponentTooltipForNextFrame(font, Arrays.stream(hoverText.split("\\\\n|\\R")).map(Component::literal).collect(Collectors.toList()), mouseX, mouseY);
			}
		}
		if (mouseX > leftPos + 162 && mouseX < leftPos + 178 && mouseY > topPos + 86 && mouseY < topPos + 102) {
			String hoverText = Component.translatable("gui.palamod.jobsminercraftgui.tooltip_cobblebreakers_titane_upgrade").getString();
			if (hoverText != null) {
				guiGraphics.setComponentTooltipForNextFrame(font, Arrays.stream(hoverText.split("\\\\n|\\R")).map(Component::literal).collect(Collectors.toList()), mouseX, mouseY);
			}
		}
		if (mouseX > leftPos + 11 && mouseX < leftPos + 26 && mouseY > topPos + 105 && mouseY < topPos + 121) {
			String hoverText = Component.translatable("gui.palamod.jobsminercraftgui.tooltip_cobblebreakers_paladium_upgrade").getString();
			if (hoverText != null) {
				guiGraphics.setComponentTooltipForNextFrame(font, Arrays.stream(hoverText.split("\\\\n|\\R")).map(Component::literal).collect(Collectors.toList()), mouseX, mouseY);
			}
		}
		if (mouseX > leftPos + 30 && mouseX < leftPos + 45 && mouseY > topPos + 105 && mouseY < topPos + 121) {
			String hoverText = Component.translatable("gui.palamod.jobsminercraftgui.tooltip_minage_voidstone").getString();
			if (hoverText != null) {
				guiGraphics.setComponentTooltipForNextFrame(font, Arrays.stream(hoverText.split("\\\\n|\\R")).map(Component::literal).collect(Collectors.toList()), mouseX, mouseY);
			}
		}
		if (mouseX > leftPos + 48 && mouseX < leftPos + 64 && mouseY > topPos + 105 && mouseY < topPos + 121) {
			String hoverText = Component.translatable("gui.palamod.jobsminercraftgui.tooltip_dollard_stone").getString();
			if (hoverText != null) {
				guiGraphics.setComponentTooltipForNextFrame(font, Arrays.stream(hoverText.split("\\\\n|\\R")).map(Component::literal).collect(Collectors.toList()), mouseX, mouseY);
			}
		}
		if (mouseX > leftPos + 67 && mouseX < leftPos + 83 && mouseY > topPos + 105 && mouseY < topPos + 121) {
			String hoverText = Component.translatable("gui.palamod.jobsminercraftgui.tooltip_sealed_xp_bottle").getString();
			if (hoverText != null) {
				guiGraphics.setComponentTooltipForNextFrame(font, Arrays.stream(hoverText.split("\\\\n|\\R")).map(Component::literal).collect(Collectors.toList()), mouseX, mouseY);
			}
		}
		if (mouseX > leftPos + 86 && mouseX < leftPos + 102 && mouseY > topPos + 105 && mouseY < topPos + 121) {
			String hoverText = Component.translatable("gui.palamod.jobsminercraftgui.tooltip_palaforge").getString();
			if (hoverText != null) {
				guiGraphics.setComponentTooltipForNextFrame(font, Arrays.stream(hoverText.split("\\\\n|\\R")).map(Component::literal).collect(Collectors.toList()), mouseX, mouseY);
			}
		}
		if (mouseX > leftPos + 105 && mouseX < leftPos + 121 && mouseY > topPos + 105 && mouseY < topPos + 121) {
			String hoverText = Component.translatable("gui.palamod.jobsminercraftgui.tooltip_autocrafter").getString();
			if (hoverText != null) {
				guiGraphics.setComponentTooltipForNextFrame(font, Arrays.stream(hoverText.split("\\\\n|\\R")).map(Component::literal).collect(Collectors.toList()), mouseX, mouseY);
			}
		}
		if (mouseX > leftPos + 124 && mouseX < leftPos + 140 && mouseY > topPos + 105 && mouseY < topPos + 121) {
			String hoverText = Component.translatable("gui.palamod.jobsminercraftgui.tooltip_withered_obsidian").getString();
			if (hoverText != null) {
				guiGraphics.setComponentTooltipForNextFrame(font, Arrays.stream(hoverText.split("\\\\n|\\R")).map(Component::literal).collect(Collectors.toList()), mouseX, mouseY);
			}
		}
		if (mouseX > leftPos + 143 && mouseX < leftPos + 159 && mouseY > topPos + 105 && mouseY < topPos + 121) {
			String hoverText = Component.translatable("gui.palamod.jobsminercraftgui.tooltip_green_paladium_excavator").getString();
			if (hoverText != null) {
				guiGraphics.setComponentTooltipForNextFrame(font, Arrays.stream(hoverText.split("\\\\n|\\R")).map(Component::literal).collect(Collectors.toList()), mouseX, mouseY);
			}
		}
		super.extractRenderState(guiGraphics, mouseX, mouseY, partialTicks);
	}

	@Override
	public void extractBackground(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY, float partialTicks) {
		super.extractBackground(guiGraphics, mouseX, mouseY, partialTicks);
		guiGraphics.blit(RenderPipelines.GUI_TEXTURED, IMAGE_0, this.leftPos + 0, this.topPos + 0, 0, 0, 300, 210, 300, 210);
		guiGraphics.blit(RenderPipelines.GUI_TEXTURED, IMAGE_1, this.leftPos + 0, this.topPos + 0, 0, 0, 100, 24, 100, 24);
		guiGraphics.blit(RenderPipelines.GUI_TEXTURED, IMAGE_2, this.leftPos + 100, this.topPos + 0, 0, 0, 100, 24, 100, 24);
		guiGraphics.blit(RenderPipelines.GUI_TEXTURED, IMAGE_3, this.leftPos + 190, this.topPos + 0, 0, 0, 100, 24, 100, 24);
		guiGraphics.blit(RenderPipelines.GUI_TEXTURED, IMAGE_4, this.leftPos + 200, this.topPos + 0, 0, 0, 100, 24, 100, 24);
		guiGraphics.blit(RenderPipelines.GUI_TEXTURED, IMAGE_5, this.leftPos + 281, this.topPos + 112, 0, 0, 16, 3, 16, 3);
		guiGraphics.blit(RenderPipelines.GUI_TEXTURED, IMAGE_6, this.leftPos + 265, this.topPos + 112, 0, 0, 16, 3, 16, 3);
		guiGraphics.blit(RenderPipelines.GUI_TEXTURED, IMAGE_7, this.leftPos + 249, this.topPos + 112, 0, 0, 16, 3, 16, 3);
		guiGraphics.blit(RenderPipelines.GUI_TEXTURED, IMAGE_8, this.leftPos + 233, this.topPos + 112, 0, 0, 16, 3, 16, 3);
		guiGraphics.blit(RenderPipelines.GUI_TEXTURED, IMAGE_9, this.leftPos + 217, this.topPos + 112, 0, 0, 16, 3, 16, 3);
		guiGraphics.blit(RenderPipelines.GUI_TEXTURED, IMAGE_10, this.leftPos + 201, this.topPos + 112, 0, 0, 16, 3, 16, 3);
		guiGraphics.blit(RenderPipelines.GUI_TEXTURED, IMAGE_11, this.leftPos + 171, this.topPos + 191, 0, 0, 3, 16, 3, 16);
		guiGraphics.blit(RenderPipelines.GUI_TEXTURED, IMAGE_12, this.leftPos + 171, this.topPos + 175, 0, 0, 3, 16, 3, 16);
		guiGraphics.blit(RenderPipelines.GUI_TEXTURED, IMAGE_13, this.leftPos + 185, this.topPos + 112, 0, 0, 16, 3, 16, 3);
		guiGraphics.blit(RenderPipelines.GUI_TEXTURED, IMAGE_14, this.leftPos + 171, this.topPos + 159, 0, 0, 3, 16, 3, 16);
		guiGraphics.blit(RenderPipelines.GUI_TEXTURED, IMAGE_15, this.leftPos + 171, this.topPos + 143, 0, 0, 3, 16, 3, 16);
		guiGraphics.blit(RenderPipelines.GUI_TEXTURED, IMAGE_16, this.leftPos + 171, this.topPos + 127, 0, 0, 3, 16, 3, 16);
		guiGraphics.blit(RenderPipelines.GUI_TEXTURED, IMAGE_17, this.leftPos + 171, this.topPos + 112, 0, 0, 16, 3, 16, 3);
		guiGraphics.blit(RenderPipelines.GUI_TEXTURED, IMAGE_18, this.leftPos + 171, this.topPos + 113, 0, 0, 3, 16, 3, 16);
		guiGraphics.blit(RenderPipelines.GUI_TEXTURED, IMAGE_19, this.leftPos + 241, this.topPos + 56, 0, 0, 16, 14, 16, 14);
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
			String labelText = Component.translatable("gui.palamod.jobsminercraftgui.label_jobs_miner_crafts").getString();
			if (labelText != null) {
				int lineY = 7;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 106, lineY, -1, false);
					lineY += this.font.lineHeight + 2;
				}
			}
		}
		{
			String labelText = Component.translatable("gui.palamod.jobsminercraftgui.label_information").getString();
			if (labelText != null) {
				int lineY = 115;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 174, lineY, -1, false);
					lineY += this.font.lineHeight + 2;
				}
			}
		}
		{
			String labelText = JobsgetinfotextProcedure.execute(entity);
			if (labelText != null) {
				int lineY = 128;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 175, lineY, -1, false);
					lineY += this.font.lineHeight + 2;
				}
			}
		}
		{
			String labelText = JobsgetlvlrequiredProcedure.execute(entity);
			if (labelText != null) {
				int lineY = 193;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 177, lineY, -16738048, false);
					lineY += this.font.lineHeight + 2;
				}
			}
		}
		{
			String labelText = Jobsgetinfotext2Procedure.execute(entity);
			if (labelText != null) {
				int lineY = 139;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 175, lineY, -1, false);
					lineY += this.font.lineHeight + 2;
				}
			}
		}
		{
			String labelText = Jobsgetinfotext3Procedure.execute(entity);
			if (labelText != null) {
				int lineY = 149;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 175, lineY, -1, false);
					lineY += this.font.lineHeight + 2;
				}
			}
		}
		{
			String labelText = JobsgetdurabilityProcedure.execute(entity);
			if (labelText != null) {
				int lineY = 183;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 177, lineY, -16737895, false);
					lineY += this.font.lineHeight + 2;
				}
			}
		}
		{
			String labelText = Jobsgetinfotext4Procedure.execute(entity);
			if (labelText != null) {
				int lineY = 158;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 175, lineY, -1, false);
					lineY += this.font.lineHeight + 2;
				}
			}
		}
		{
			String labelText = Jobsgetinfotext5Procedure.execute(entity);
			if (labelText != null) {
				int lineY = 167;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 175, lineY, -1, false);
					lineY += this.font.lineHeight + 2;
				}
			}
		}
	}

	@Override
	public void init() {
		super.init();
		imagebutton_cross_no_button = new ImageButton(this.leftPos + 277, this.topPos + 4, 16, 16,
				new WidgetSprites(Identifier.parse("palamod:textures/screens/cross_no_button.png"), Identifier.parse("palamod:textures/screens/pointed_cross_no_button.png")), e -> {
					int x = JobsminercraftguiScreen.this.x;
					int y = JobsminercraftguiScreen.this.y;
					if (true) {
						ClientPacketDistributor.sendToServer(new JobsminercraftguiButtonMessage(0, x, y, z));
						JobsminercraftguiButtonMessage.handleButtonAction(entity, 0, x, y, z);
					}
				}) {
			@Override
			public void extractContents(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY, float partialTicks) {
				guiGraphics.blit(RenderPipelines.GUI_TEXTURED, sprites.get(isActive(), isHoveredOrFocused()), getX(), getY(), 0, 0, width, height, width, height);
			}
		};
		this.addRenderableWidget(imagebutton_cross_no_button);
		imagebutton_endium_pickaxe = new ImageButton(this.leftPos + 10, this.topPos + 29, 16, 16,
				new WidgetSprites(Identifier.parse("palamod:textures/screens/endium_pickaxe.png"), Identifier.parse("palamod:textures/screens/endium_pickaxe_white.png")), e -> {
					int x = JobsminercraftguiScreen.this.x;
					int y = JobsminercraftguiScreen.this.y;
					if (true) {
						ClientPacketDistributor.sendToServer(new JobsminercraftguiButtonMessage(1, x, y, z));
						JobsminercraftguiButtonMessage.handleButtonAction(entity, 1, x, y, z);
					}
				}) {
			@Override
			public void extractContents(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY, float partialTicks) {
				guiGraphics.blit(RenderPipelines.GUI_TEXTURED, sprites.get(isActive(), isHoveredOrFocused()), getX(), getY(), 0, 0, width, height, width, height);
			}
		};
		this.addRenderableWidget(imagebutton_endium_pickaxe);
		imagebutton_potg_of_1 = new ImageButton(this.leftPos + 30, this.topPos + 28, 16, 16, new WidgetSprites(Identifier.parse("palamod:textures/screens/potg_of_1.png"), Identifier.parse("palamod:textures/screens/potg_of_white.png")), e -> {
		}) {
			@Override
			public void extractContents(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY, float partialTicks) {
				guiGraphics.blit(RenderPipelines.GUI_TEXTURED, sprites.get(isActive(), isHoveredOrFocused()), getX(), getY(), 0, 0, width, height, width, height);
			}
		};
		this.addRenderableWidget(imagebutton_potg_of_1);
		imagebutton_amethyste_exca = new ImageButton(this.leftPos + 48, this.topPos + 29, 16, 16,
				new WidgetSprites(Identifier.parse("palamod:textures/screens/amethyste_exca.png"), Identifier.parse("palamod:textures/screens/amethyst_excavator_white.png")), e -> {
					int x = JobsminercraftguiScreen.this.x;
					int y = JobsminercraftguiScreen.this.y;
					if (true) {
						ClientPacketDistributor.sendToServer(new JobsminercraftguiButtonMessage(3, x, y, z));
						JobsminercraftguiButtonMessage.handleButtonAction(entity, 3, x, y, z);
					}
				}) {
			@Override
			public void extractContents(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY, float partialTicks) {
				guiGraphics.blit(RenderPipelines.GUI_TEXTURED, sprites.get(isActive(), isHoveredOrFocused()), getX(), getY(), 0, 0, width, height, width, height);
			}
		};
		this.addRenderableWidget(imagebutton_amethyste_exca);
		imagebutton_titane_excavator = new ImageButton(this.leftPos + 67, this.topPos + 29, 16, 16,
				new WidgetSprites(Identifier.parse("palamod:textures/screens/titane_excavator.png"), Identifier.parse("palamod:textures/screens/titane_excavator_white.png")), e -> {
					int x = JobsminercraftguiScreen.this.x;
					int y = JobsminercraftguiScreen.this.y;
					if (true) {
						ClientPacketDistributor.sendToServer(new JobsminercraftguiButtonMessage(4, x, y, z));
						JobsminercraftguiButtonMessage.handleButtonAction(entity, 4, x, y, z);
					}
				}) {
			@Override
			public void extractContents(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY, float partialTicks) {
				guiGraphics.blit(RenderPipelines.GUI_TEXTURED, sprites.get(isActive(), isHoveredOrFocused()), getX(), getY(), 0, 0, width, height, width, height);
			}
		};
		this.addRenderableWidget(imagebutton_titane_excavator);
		imagebutton_paladium_excavator = new ImageButton(this.leftPos + 86, this.topPos + 29, 16, 16,
				new WidgetSprites(Identifier.parse("palamod:textures/screens/paladium_excavator.png"), Identifier.parse("palamod:textures/screens/paladium_excavator_white.png")), e -> {
					int x = JobsminercraftguiScreen.this.x;
					int y = JobsminercraftguiScreen.this.y;
					if (true) {
						ClientPacketDistributor.sendToServer(new JobsminercraftguiButtonMessage(5, x, y, z));
						JobsminercraftguiButtonMessage.handleButtonAction(entity, 5, x, y, z);
					}
				}) {
			@Override
			public void extractContents(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY, float partialTicks) {
				guiGraphics.blit(RenderPipelines.GUI_TEXTURED, sprites.get(isActive(), isHoveredOrFocused()), getX(), getY(), 0, 0, width, height, width, height);
			}
		};
		this.addRenderableWidget(imagebutton_paladium_excavator);
		imagebutton_magical_tool16 = new ImageButton(this.leftPos + 105, this.topPos + 29, 16, 16,
				new WidgetSprites(Identifier.parse("palamod:textures/screens/magical_tool16.png"), Identifier.parse("palamod:textures/screens/magical_tool16_white.png")), e -> {
					int x = JobsminercraftguiScreen.this.x;
					int y = JobsminercraftguiScreen.this.y;
					if (true) {
						ClientPacketDistributor.sendToServer(new JobsminercraftguiButtonMessage(6, x, y, z));
						JobsminercraftguiButtonMessage.handleButtonAction(entity, 6, x, y, z);
					}
				}) {
			@Override
			public void extractContents(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY, float partialTicks) {
				guiGraphics.blit(RenderPipelines.GUI_TEXTURED, sprites.get(isActive(), isHoveredOrFocused()), getX(), getY(), 0, 0, width, height, width, height);
			}
		};
		this.addRenderableWidget(imagebutton_magical_tool16);
		imagebutton_voidstone = new ImageButton(this.leftPos + 124, this.topPos + 29, 16, 16, new WidgetSprites(Identifier.parse("palamod:textures/screens/voidstone.png"), Identifier.parse("palamod:textures/screens/voidstone_white.png")), e -> {
			int x = JobsminercraftguiScreen.this.x;
			int y = JobsminercraftguiScreen.this.y;
			if (true) {
				ClientPacketDistributor.sendToServer(new JobsminercraftguiButtonMessage(7, x, y, z));
				JobsminercraftguiButtonMessage.handleButtonAction(entity, 7, x, y, z);
			}
		}) {
			@Override
			public void extractContents(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY, float partialTicks) {
				guiGraphics.blit(RenderPipelines.GUI_TEXTURED, sprites.get(isActive(), isHoveredOrFocused()), getX(), getY(), 0, 0, width, height, width, height);
			}
		};
		this.addRenderableWidget(imagebutton_voidstone);
		imagebutton_obsidian_pickaxe = new ImageButton(this.leftPos + 143, this.topPos + 29, 16, 16,
				new WidgetSprites(Identifier.parse("palamod:textures/screens/obsidian_pickaxe.png"), Identifier.parse("palamod:textures/screens/obsidian_pickaxe_white.png")), e -> {
					int x = JobsminercraftguiScreen.this.x;
					int y = JobsminercraftguiScreen.this.y;
					if (true) {
						ClientPacketDistributor.sendToServer(new JobsminercraftguiButtonMessage(8, x, y, z));
						JobsminercraftguiButtonMessage.handleButtonAction(entity, 8, x, y, z);
					}
				}) {
			@Override
			public void extractContents(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY, float partialTicks) {
				guiGraphics.blit(RenderPipelines.GUI_TEXTURED, sprites.get(isActive(), isHoveredOrFocused()), getX(), getY(), 0, 0, width, height, width, height);
			}
		};
		this.addRenderableWidget(imagebutton_obsidian_pickaxe);
		imagebutton_boom_obsi = new ImageButton(this.leftPos + 162, this.topPos + 29, 16, 16, new WidgetSprites(Identifier.parse("palamod:textures/screens/boom_obsi.png"), Identifier.parse("palamod:textures/screens/block_white.png")), e -> {
			int x = JobsminercraftguiScreen.this.x;
			int y = JobsminercraftguiScreen.this.y;
			if (true) {
				ClientPacketDistributor.sendToServer(new JobsminercraftguiButtonMessage(9, x, y, z));
				JobsminercraftguiButtonMessage.handleButtonAction(entity, 9, x, y, z);
			}
		}) {
			@Override
			public void extractContents(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY, float partialTicks) {
				guiGraphics.blit(RenderPipelines.GUI_TEXTURED, sprites.get(isActive(), isHoveredOrFocused()), getX(), getY(), 0, 0, width, height, width, height);
			}
		};
		this.addRenderableWidget(imagebutton_boom_obsi);
		imagebutton_big_obsi = new ImageButton(this.leftPos + 10, this.topPos + 48, 16, 16, new WidgetSprites(Identifier.parse("palamod:textures/screens/big_obsi.png"), Identifier.parse("palamod:textures/screens/block_white.png")), e -> {
			int x = JobsminercraftguiScreen.this.x;
			int y = JobsminercraftguiScreen.this.y;
			if (true) {
				ClientPacketDistributor.sendToServer(new JobsminercraftguiButtonMessage(10, x, y, z));
				JobsminercraftguiButtonMessage.handleButtonAction(entity, 10, x, y, z);
			}
		}) {
			@Override
			public void extractContents(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY, float partialTicks) {
				guiGraphics.blit(RenderPipelines.GUI_TEXTURED, sprites.get(isActive(), isHoveredOrFocused()), getX(), getY(), 0, 0, width, height, width, height);
			}
		};
		this.addRenderableWidget(imagebutton_big_obsi);
		imagebutton_spike_obsi = new ImageButton(this.leftPos + 48, this.topPos + 48, 16, 16, new WidgetSprites(Identifier.parse("palamod:textures/screens/spike_obsi.png"), Identifier.parse("palamod:textures/screens/block_white.png")), e -> {
			int x = JobsminercraftguiScreen.this.x;
			int y = JobsminercraftguiScreen.this.y;
			if (true) {
				ClientPacketDistributor.sendToServer(new JobsminercraftguiButtonMessage(11, x, y, z));
				JobsminercraftguiButtonMessage.handleButtonAction(entity, 11, x, y, z);
			}
		}) {
			@Override
			public void extractContents(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY, float partialTicks) {
				guiGraphics.blit(RenderPipelines.GUI_TEXTURED, sprites.get(isActive(), isHoveredOrFocused()), getX(), getY(), 0, 0, width, height, width, height);
			}
		};
		this.addRenderableWidget(imagebutton_spike_obsi);
		imagebutton_spike_obsi_1 = new ImageButton(this.leftPos + 67, this.topPos + 48, 16, 16, new WidgetSprites(Identifier.parse("palamod:textures/screens/spike_obsi_1.png"), Identifier.parse("palamod:textures/screens/block_white.png")), e -> {
			int x = JobsminercraftguiScreen.this.x;
			int y = JobsminercraftguiScreen.this.y;
			if (true) {
				ClientPacketDistributor.sendToServer(new JobsminercraftguiButtonMessage(12, x, y, z));
				JobsminercraftguiButtonMessage.handleButtonAction(entity, 12, x, y, z);
			}
		}) {
			@Override
			public void extractContents(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY, float partialTicks) {
				guiGraphics.blit(RenderPipelines.GUI_TEXTURED, sprites.get(isActive(), isHoveredOrFocused()), getX(), getY(), 0, 0, width, height, width, height);
			}
		};
		this.addRenderableWidget(imagebutton_spike_obsi_1);
		imagebutton_spike_obsi_2 = new ImageButton(this.leftPos + 86, this.topPos + 48, 16, 16, new WidgetSprites(Identifier.parse("palamod:textures/screens/spike_obsi_2.png"), Identifier.parse("palamod:textures/screens/block_white.png")), e -> {
			int x = JobsminercraftguiScreen.this.x;
			int y = JobsminercraftguiScreen.this.y;
			if (true) {
				ClientPacketDistributor.sendToServer(new JobsminercraftguiButtonMessage(13, x, y, z));
				JobsminercraftguiButtonMessage.handleButtonAction(entity, 13, x, y, z);
			}
		}) {
			@Override
			public void extractContents(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY, float partialTicks) {
				guiGraphics.blit(RenderPipelines.GUI_TEXTURED, sprites.get(isActive(), isHoveredOrFocused()), getX(), getY(), 0, 0, width, height, width, height);
			}
		};
		this.addRenderableWidget(imagebutton_spike_obsi_2);
		imagebutton_spike_obsi_3 = new ImageButton(this.leftPos + 105, this.topPos + 48, 16, 16, new WidgetSprites(Identifier.parse("palamod:textures/screens/spike_obsi_3.png"), Identifier.parse("palamod:textures/screens/block_white.png")), e -> {
			int x = JobsminercraftguiScreen.this.x;
			int y = JobsminercraftguiScreen.this.y;
			if (true) {
				ClientPacketDistributor.sendToServer(new JobsminercraftguiButtonMessage(14, x, y, z));
				JobsminercraftguiButtonMessage.handleButtonAction(entity, 14, x, y, z);
			}
		}) {
			@Override
			public void extractContents(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY, float partialTicks) {
				guiGraphics.blit(RenderPipelines.GUI_TEXTURED, sprites.get(isActive(), isHoveredOrFocused()), getX(), getY(), 0, 0, width, height, width, height);
			}
		};
		this.addRenderableWidget(imagebutton_spike_obsi_3);
		imagebutton_spike_obsi_4 = new ImageButton(this.leftPos + 124, this.topPos + 48, 16, 16, new WidgetSprites(Identifier.parse("palamod:textures/screens/spike_obsi_4.png"), Identifier.parse("palamod:textures/screens/block_white.png")), e -> {
			int x = JobsminercraftguiScreen.this.x;
			int y = JobsminercraftguiScreen.this.y;
			if (true) {
				ClientPacketDistributor.sendToServer(new JobsminercraftguiButtonMessage(15, x, y, z));
				JobsminercraftguiButtonMessage.handleButtonAction(entity, 15, x, y, z);
			}
		}) {
			@Override
			public void extractContents(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY, float partialTicks) {
				guiGraphics.blit(RenderPipelines.GUI_TEXTURED, sprites.get(isActive(), isHoveredOrFocused()), getX(), getY(), 0, 0, width, height, width, height);
			}
		};
		this.addRenderableWidget(imagebutton_spike_obsi_4);
		imagebutton_spike_obsi_5 = new ImageButton(this.leftPos + 143, this.topPos + 48, 16, 16, new WidgetSprites(Identifier.parse("palamod:textures/screens/spike_obsi_5.png"), Identifier.parse("palamod:textures/screens/block_white.png")), e -> {
			int x = JobsminercraftguiScreen.this.x;
			int y = JobsminercraftguiScreen.this.y;
			if (true) {
				ClientPacketDistributor.sendToServer(new JobsminercraftguiButtonMessage(16, x, y, z));
				JobsminercraftguiButtonMessage.handleButtonAction(entity, 16, x, y, z);
			}
		}) {
			@Override
			public void extractContents(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY, float partialTicks) {
				guiGraphics.blit(RenderPipelines.GUI_TEXTURED, sprites.get(isActive(), isHoveredOrFocused()), getX(), getY(), 0, 0, width, height, width, height);
			}
		};
		this.addRenderableWidget(imagebutton_spike_obsi_5);
		imagebutton_spike_obsi_6 = new ImageButton(this.leftPos + 162, this.topPos + 48, 16, 16, new WidgetSprites(Identifier.parse("palamod:textures/screens/spike_obsi_6.png"), Identifier.parse("palamod:textures/screens/block_white.png")), e -> {
			int x = JobsminercraftguiScreen.this.x;
			int y = JobsminercraftguiScreen.this.y;
			if (true) {
				ClientPacketDistributor.sendToServer(new JobsminercraftguiButtonMessage(17, x, y, z));
				JobsminercraftguiButtonMessage.handleButtonAction(entity, 17, x, y, z);
			}
		}) {
			@Override
			public void extractContents(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY, float partialTicks) {
				guiGraphics.blit(RenderPipelines.GUI_TEXTURED, sprites.get(isActive(), isHoveredOrFocused()), getX(), getY(), 0, 0, width, height, width, height);
			}
		};
		this.addRenderableWidget(imagebutton_spike_obsi_6);
		imagebutton_lava_obsi = new ImageButton(this.leftPos + 10, this.topPos + 67, 16, 16, new WidgetSprites(Identifier.parse("palamod:textures/screens/lava_obsi.png"), Identifier.parse("palamod:textures/screens/block_white.png")), e -> {
			int x = JobsminercraftguiScreen.this.x;
			int y = JobsminercraftguiScreen.this.y;
			if (true) {
				ClientPacketDistributor.sendToServer(new JobsminercraftguiButtonMessage(18, x, y, z));
				JobsminercraftguiButtonMessage.handleButtonAction(entity, 18, x, y, z);
			}
		}) {
			@Override
			public void extractContents(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY, float partialTicks) {
				guiGraphics.blit(RenderPipelines.GUI_TEXTURED, sprites.get(isActive(), isHoveredOrFocused()), getX(), getY(), 0, 0, width, height, width, height);
			}
		};
		this.addRenderableWidget(imagebutton_lava_obsi);
		imagebutton_fake_obsi = new ImageButton(this.leftPos + 29, this.topPos + 67, 16, 16, new WidgetSprites(Identifier.parse("palamod:textures/screens/fake_obsi.png"), Identifier.parse("palamod:textures/screens/block_white.png")), e -> {
			int x = JobsminercraftguiScreen.this.x;
			int y = JobsminercraftguiScreen.this.y;
			if (true) {
				ClientPacketDistributor.sendToServer(new JobsminercraftguiButtonMessage(19, x, y, z));
				JobsminercraftguiButtonMessage.handleButtonAction(entity, 19, x, y, z);
			}
		}) {
			@Override
			public void extractContents(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY, float partialTicks) {
				guiGraphics.blit(RenderPipelines.GUI_TEXTURED, sprites.get(isActive(), isHoveredOrFocused()), getX(), getY(), 0, 0, width, height, width, height);
			}
		};
		this.addRenderableWidget(imagebutton_fake_obsi);
		imagebutton_slime_obsi = new ImageButton(this.leftPos + 48, this.topPos + 67, 16, 16, new WidgetSprites(Identifier.parse("palamod:textures/screens/slime_obsi.png"), Identifier.parse("palamod:textures/screens/block_white.png")), e -> {
			int x = JobsminercraftguiScreen.this.x;
			int y = JobsminercraftguiScreen.this.y;
			if (true) {
				ClientPacketDistributor.sendToServer(new JobsminercraftguiButtonMessage(20, x, y, z));
				JobsminercraftguiButtonMessage.handleButtonAction(entity, 20, x, y, z);
			}
		}) {
			@Override
			public void extractContents(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY, float partialTicks) {
				guiGraphics.blit(RenderPipelines.GUI_TEXTURED, sprites.get(isActive(), isHoveredOrFocused()), getX(), getY(), 0, 0, width, height, width, height);
			}
		};
		this.addRenderableWidget(imagebutton_slime_obsi);
		imagebutton_poison_obsi = new ImageButton(this.leftPos + 67, this.topPos + 67, 16, 16, new WidgetSprites(Identifier.parse("palamod:textures/screens/poison_obsi.png"), Identifier.parse("palamod:textures/screens/block_white.png")), e -> {
			int x = JobsminercraftguiScreen.this.x;
			int y = JobsminercraftguiScreen.this.y;
			if (true) {
				ClientPacketDistributor.sendToServer(new JobsminercraftguiButtonMessage(21, x, y, z));
				JobsminercraftguiButtonMessage.handleButtonAction(entity, 21, x, y, z);
			}
		}) {
			@Override
			public void extractContents(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY, float partialTicks) {
				guiGraphics.blit(RenderPipelines.GUI_TEXTURED, sprites.get(isActive(), isHoveredOrFocused()), getX(), getY(), 0, 0, width, height, width, height);
			}
		};
		this.addRenderableWidget(imagebutton_poison_obsi);
		imagebutton_cave_block_vfufu = new ImageButton(this.leftPos + 86, this.topPos + 67, 16, 16, new WidgetSprites(Identifier.parse("palamod:textures/screens/cave_block_vfufu.png"), Identifier.parse("palamod:textures/screens/block_white.png")),
				e -> {
					int x = JobsminercraftguiScreen.this.x;
					int y = JobsminercraftguiScreen.this.y;
					if (true) {
						ClientPacketDistributor.sendToServer(new JobsminercraftguiButtonMessage(22, x, y, z));
						JobsminercraftguiButtonMessage.handleButtonAction(entity, 22, x, y, z);
					}
				}) {
			@Override
			public void extractContents(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY, float partialTicks) {
				guiGraphics.blit(RenderPipelines.GUI_TEXTURED, sprites.get(isActive(), isHoveredOrFocused()), getX(), getY(), 0, 0, width, height, width, height);
			}
		};
		this.addRenderableWidget(imagebutton_cave_block_vfufu);
		imagebutton_big_tnt_side = new ImageButton(this.leftPos + 105, this.topPos + 67, 16, 16, new WidgetSprites(Identifier.parse("palamod:textures/screens/big_tnt_side.png"), Identifier.parse("palamod:textures/screens/block_white.png")), e -> {
			int x = JobsminercraftguiScreen.this.x;
			int y = JobsminercraftguiScreen.this.y;
			if (true) {
				ClientPacketDistributor.sendToServer(new JobsminercraftguiButtonMessage(23, x, y, z));
				JobsminercraftguiButtonMessage.handleButtonAction(entity, 23, x, y, z);
			}
		}) {
			@Override
			public void extractContents(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY, float partialTicks) {
				guiGraphics.blit(RenderPipelines.GUI_TEXTURED, sprites.get(isActive(), isHoveredOrFocused()), getX(), getY(), 0, 0, width, height, width, height);
			}
		};
		this.addRenderableWidget(imagebutton_big_tnt_side);
		imagebutton_effect_tnt_side = new ImageButton(this.leftPos + 124, this.topPos + 67, 16, 16, new WidgetSprites(Identifier.parse("palamod:textures/screens/effect_tnt_side.png"), Identifier.parse("palamod:textures/screens/block_white.png")),
				e -> {
					int x = JobsminercraftguiScreen.this.x;
					int y = JobsminercraftguiScreen.this.y;
					if (true) {
						ClientPacketDistributor.sendToServer(new JobsminercraftguiButtonMessage(24, x, y, z));
						JobsminercraftguiButtonMessage.handleButtonAction(entity, 24, x, y, z);
					}
				}) {
			@Override
			public void extractContents(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY, float partialTicks) {
				guiGraphics.blit(RenderPipelines.GUI_TEXTURED, sprites.get(isActive(), isHoveredOrFocused()), getX(), getY(), 0, 0, width, height, width, height);
			}
		};
		this.addRenderableWidget(imagebutton_effect_tnt_side);
		imagebutton_wither_tnt_side = new ImageButton(this.leftPos + 143, this.topPos + 67, 16, 16, new WidgetSprites(Identifier.parse("palamod:textures/screens/wither_tnt_side.png"), Identifier.parse("palamod:textures/screens/block_white.png")),
				e -> {
					int x = JobsminercraftguiScreen.this.x;
					int y = JobsminercraftguiScreen.this.y;
					if (true) {
						ClientPacketDistributor.sendToServer(new JobsminercraftguiButtonMessage(25, x, y, z));
						JobsminercraftguiButtonMessage.handleButtonAction(entity, 25, x, y, z);
					}
				}) {
			@Override
			public void extractContents(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY, float partialTicks) {
				guiGraphics.blit(RenderPipelines.GUI_TEXTURED, sprites.get(isActive(), isHoveredOrFocused()), getX(), getY(), 0, 0, width, height, width, height);
			}
		};
		this.addRenderableWidget(imagebutton_wither_tnt_side);
		imagebutton_sponge_tnt_side = new ImageButton(this.leftPos + 162, this.topPos + 67, 16, 16, new WidgetSprites(Identifier.parse("palamod:textures/screens/sponge_tnt_side.png"), Identifier.parse("palamod:textures/screens/block_white.png")),
				e -> {
					int x = JobsminercraftguiScreen.this.x;
					int y = JobsminercraftguiScreen.this.y;
					if (true) {
						ClientPacketDistributor.sendToServer(new JobsminercraftguiButtonMessage(26, x, y, z));
						JobsminercraftguiButtonMessage.handleButtonAction(entity, 26, x, y, z);
					}
				}) {
			@Override
			public void extractContents(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY, float partialTicks) {
				guiGraphics.blit(RenderPipelines.GUI_TEXTURED, sprites.get(isActive(), isHoveredOrFocused()), getX(), getY(), 0, 0, width, height, width, height);
			}
		};
		this.addRenderableWidget(imagebutton_sponge_tnt_side);
		imagebutton_sponge = new ImageButton(this.leftPos + 10, this.topPos + 86, 16, 16, new WidgetSprites(Identifier.parse("palamod:textures/screens/sponge.png"), Identifier.parse("palamod:textures/screens/block_white.png")), e -> {
			int x = JobsminercraftguiScreen.this.x;
			int y = JobsminercraftguiScreen.this.y;
			if (true) {
				ClientPacketDistributor.sendToServer(new JobsminercraftguiButtonMessage(27, x, y, z));
				JobsminercraftguiButtonMessage.handleButtonAction(entity, 27, x, y, z);
			}
		}) {
			@Override
			public void extractContents(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY, float partialTicks) {
				guiGraphics.blit(RenderPipelines.GUI_TEXTURED, sprites.get(isActive(), isHoveredOrFocused()), getX(), getY(), 0, 0, width, height, width, height);
			}
		};
		this.addRenderableWidget(imagebutton_sponge);
		imagebutton_endium_tnt_side = new ImageButton(this.leftPos + 29, this.topPos + 86, 16, 16, new WidgetSprites(Identifier.parse("palamod:textures/screens/endium_tnt_side.png"), Identifier.parse("palamod:textures/screens/block_white.png")),
				e -> {
					int x = JobsminercraftguiScreen.this.x;
					int y = JobsminercraftguiScreen.this.y;
					if (true) {
						ClientPacketDistributor.sendToServer(new JobsminercraftguiButtonMessage(28, x, y, z));
						JobsminercraftguiButtonMessage.handleButtonAction(entity, 28, x, y, z);
					}
				}) {
			@Override
			public void extractContents(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY, float partialTicks) {
				guiGraphics.blit(RenderPipelines.GUI_TEXTURED, sprites.get(isActive(), isHoveredOrFocused()), getX(), getY(), 0, 0, width, height, width, height);
			}
		};
		this.addRenderableWidget(imagebutton_endium_tnt_side);
		imagebutton_beta_block = new ImageButton(this.leftPos + 29, this.topPos + 48, 16, 16, new WidgetSprites(Identifier.parse("palamod:textures/screens/mega_boom_obsi_side.png"), Identifier.parse("palamod:textures/screens/block_white.png")),
				e -> {
					int x = JobsminercraftguiScreen.this.x;
					int y = JobsminercraftguiScreen.this.y;
					if (true) {
						ClientPacketDistributor.sendToServer(new JobsminercraftguiButtonMessage(29, x, y, z));
						JobsminercraftguiButtonMessage.handleButtonAction(entity, 29, x, y, z);
					}
				}) {
			@Override
			public void extractContents(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY, float partialTicks) {
				guiGraphics.blit(RenderPipelines.GUI_TEXTURED, sprites.get(isActive(), isHoveredOrFocused()), getX(), getY(), 0, 0, width, height, width, height);
			}
		};
		this.addRenderableWidget(imagebutton_beta_block);
		imagebutton_beta_block1 = new ImageButton(this.leftPos + 48, this.topPos + 86, 16, 16,
				new WidgetSprites(Identifier.parse("palamod:textures/screens/builder_wand_amethyst.png"), Identifier.parse("palamod:textures/screens/builder_wand_white.png")), e -> {
					int x = JobsminercraftguiScreen.this.x;
					int y = JobsminercraftguiScreen.this.y;
					if (true) {
						ClientPacketDistributor.sendToServer(new JobsminercraftguiButtonMessage(30, x, y, z));
						JobsminercraftguiButtonMessage.handleButtonAction(entity, 30, x, y, z);
					}
				}) {
			@Override
			public void extractContents(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY, float partialTicks) {
				guiGraphics.blit(RenderPipelines.GUI_TEXTURED, sprites.get(isActive(), isHoveredOrFocused()), getX(), getY(), 0, 0, width, height, width, height);
			}
		};
		this.addRenderableWidget(imagebutton_beta_block1);
		imagebutton_beta_block2 = new ImageButton(this.leftPos + 67, this.topPos + 86, 16, 16,
				new WidgetSprites(Identifier.parse("palamod:textures/screens/builder_wand_titane.png"), Identifier.parse("palamod:textures/screens/builder_wand_white.png")), e -> {
					int x = JobsminercraftguiScreen.this.x;
					int y = JobsminercraftguiScreen.this.y;
					if (true) {
						ClientPacketDistributor.sendToServer(new JobsminercraftguiButtonMessage(31, x, y, z));
						JobsminercraftguiButtonMessage.handleButtonAction(entity, 31, x, y, z);
					}
				}) {
			@Override
			public void extractContents(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY, float partialTicks) {
				guiGraphics.blit(RenderPipelines.GUI_TEXTURED, sprites.get(isActive(), isHoveredOrFocused()), getX(), getY(), 0, 0, width, height, width, height);
			}
		};
		this.addRenderableWidget(imagebutton_beta_block2);
		imagebutton_beta_block3 = new ImageButton(this.leftPos + 86, this.topPos + 86, 16, 16,
				new WidgetSprites(Identifier.parse("palamod:textures/screens/builder_wand_paladium.png"), Identifier.parse("palamod:textures/screens/builder_wand_white.png")), e -> {
					int x = JobsminercraftguiScreen.this.x;
					int y = JobsminercraftguiScreen.this.y;
					if (true) {
						ClientPacketDistributor.sendToServer(new JobsminercraftguiButtonMessage(32, x, y, z));
						JobsminercraftguiButtonMessage.handleButtonAction(entity, 32, x, y, z);
					}
				}) {
			@Override
			public void extractContents(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY, float partialTicks) {
				guiGraphics.blit(RenderPipelines.GUI_TEXTURED, sprites.get(isActive(), isHoveredOrFocused()), getX(), getY(), 0, 0, width, height, width, height);
			}
		};
		this.addRenderableWidget(imagebutton_beta_block3);
		imagebutton_beta_block4 = new ImageButton(this.leftPos + 105, this.topPos + 86, 16, 16,
				new WidgetSprites(Identifier.parse("palamod:textures/screens/builder_wand_endium.png"), Identifier.parse("palamod:textures/screens/builder_wand_white.png")), e -> {
					int x = JobsminercraftguiScreen.this.x;
					int y = JobsminercraftguiScreen.this.y;
					if (true) {
						ClientPacketDistributor.sendToServer(new JobsminercraftguiButtonMessage(33, x, y, z));
						JobsminercraftguiButtonMessage.handleButtonAction(entity, 33, x, y, z);
					}
				}) {
			@Override
			public void extractContents(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY, float partialTicks) {
				guiGraphics.blit(RenderPipelines.GUI_TEXTURED, sprites.get(isActive(), isHoveredOrFocused()), getX(), getY(), 0, 0, width, height, width, height);
			}
		};
		this.addRenderableWidget(imagebutton_beta_block4);
		imagebutton_cobblebreaker_front = new ImageButton(this.leftPos + 124, this.topPos + 86, 16, 16,
				new WidgetSprites(Identifier.parse("palamod:textures/screens/cobblebreaker_front.png"), Identifier.parse("palamod:textures/screens/block_white.png")), e -> {
					int x = JobsminercraftguiScreen.this.x;
					int y = JobsminercraftguiScreen.this.y;
					if (true) {
						ClientPacketDistributor.sendToServer(new JobsminercraftguiButtonMessage(34, x, y, z));
						JobsminercraftguiButtonMessage.handleButtonAction(entity, 34, x, y, z);
					}
				}) {
			@Override
			public void extractContents(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY, float partialTicks) {
				guiGraphics.blit(RenderPipelines.GUI_TEXTURED, sprites.get(isActive(), isHoveredOrFocused()), getX(), getY(), 0, 0, width, height, width, height);
			}
		};
		this.addRenderableWidget(imagebutton_cobblebreaker_front);
		imagebutton_cobblebreaker_amethyst_upgrade = new ImageButton(this.leftPos + 143, this.topPos + 86, 16, 16,
				new WidgetSprites(Identifier.parse("palamod:textures/screens/cobblebreaker_amethyst_upgrade.png"), Identifier.parse("palamod:textures/screens/upgrade_white.png")), e -> {
					int x = JobsminercraftguiScreen.this.x;
					int y = JobsminercraftguiScreen.this.y;
					if (true) {
						ClientPacketDistributor.sendToServer(new JobsminercraftguiButtonMessage(35, x, y, z));
						JobsminercraftguiButtonMessage.handleButtonAction(entity, 35, x, y, z);
					}
				}) {
			@Override
			public void extractContents(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY, float partialTicks) {
				guiGraphics.blit(RenderPipelines.GUI_TEXTURED, sprites.get(isActive(), isHoveredOrFocused()), getX(), getY(), 0, 0, width, height, width, height);
			}
		};
		this.addRenderableWidget(imagebutton_cobblebreaker_amethyst_upgrade);
		imagebutton_cobblebreaker_titane_upgrade = new ImageButton(this.leftPos + 162, this.topPos + 86, 16, 16,
				new WidgetSprites(Identifier.parse("palamod:textures/screens/cobblebreaker_titane_upgrade.png"), Identifier.parse("palamod:textures/screens/upgrade_white.png")), e -> {
					int x = JobsminercraftguiScreen.this.x;
					int y = JobsminercraftguiScreen.this.y;
					if (true) {
						ClientPacketDistributor.sendToServer(new JobsminercraftguiButtonMessage(36, x, y, z));
						JobsminercraftguiButtonMessage.handleButtonAction(entity, 36, x, y, z);
					}
				}) {
			@Override
			public void extractContents(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY, float partialTicks) {
				guiGraphics.blit(RenderPipelines.GUI_TEXTURED, sprites.get(isActive(), isHoveredOrFocused()), getX(), getY(), 0, 0, width, height, width, height);
			}
		};
		this.addRenderableWidget(imagebutton_cobblebreaker_titane_upgrade);
		imagebutton_cobblebreaker_paladium_upgrade = new ImageButton(this.leftPos + 10, this.topPos + 105, 16, 16,
				new WidgetSprites(Identifier.parse("palamod:textures/screens/cobblebreaker_paladium_upgrade.png"), Identifier.parse("palamod:textures/screens/upgrade_white.png")), e -> {
					int x = JobsminercraftguiScreen.this.x;
					int y = JobsminercraftguiScreen.this.y;
					if (true) {
						ClientPacketDistributor.sendToServer(new JobsminercraftguiButtonMessage(37, x, y, z));
						JobsminercraftguiButtonMessage.handleButtonAction(entity, 37, x, y, z);
					}
				}) {
			@Override
			public void extractContents(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY, float partialTicks) {
				guiGraphics.blit(RenderPipelines.GUI_TEXTURED, sprites.get(isActive(), isHoveredOrFocused()), getX(), getY(), 0, 0, width, height, width, height);
			}
		};
		this.addRenderableWidget(imagebutton_cobblebreaker_paladium_upgrade);
		imagebutton_voidstone_minage = new ImageButton(this.leftPos + 29, this.topPos + 105, 16, 16,
				new WidgetSprites(Identifier.parse("palamod:textures/screens/voidstone_minage.png"), Identifier.parse("palamod:textures/screens/voidstone_minage_white.png")), e -> {
					int x = JobsminercraftguiScreen.this.x;
					int y = JobsminercraftguiScreen.this.y;
					if (true) {
						ClientPacketDistributor.sendToServer(new JobsminercraftguiButtonMessage(38, x, y, z));
						JobsminercraftguiButtonMessage.handleButtonAction(entity, 38, x, y, z);
					}
				}) {
			@Override
			public void extractContents(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY, float partialTicks) {
				guiGraphics.blit(RenderPipelines.GUI_TEXTURED, sprites.get(isActive(), isHoveredOrFocused()), getX(), getY(), 0, 0, width, height, width, height);
			}
		};
		this.addRenderableWidget(imagebutton_voidstone_minage);
		imagebutton_moula_stone = new ImageButton(this.leftPos + 47, this.topPos + 105, 18, 16, new WidgetSprites(Identifier.parse("palamod:textures/screens/moula_stone.png"), Identifier.parse("palamod:textures/screens/white_moulastone.png")), e -> {
			int x = JobsminercraftguiScreen.this.x;
			int y = JobsminercraftguiScreen.this.y;
			if (true) {
				ClientPacketDistributor.sendToServer(new JobsminercraftguiButtonMessage(39, x, y, z));
				JobsminercraftguiButtonMessage.handleButtonAction(entity, 39, x, y, z);
			}
		}) {
			@Override
			public void extractContents(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY, float partialTicks) {
				guiGraphics.blit(RenderPipelines.GUI_TEXTURED, sprites.get(isActive(), isHoveredOrFocused()), getX(), getY(), 0, 0, width, height, width, height);
			}
		};
		this.addRenderableWidget(imagebutton_moula_stone);
		imagebutton_sealed_xp_bottle = new ImageButton(this.leftPos + 70, this.topPos + 106, 11, 15,
				new WidgetSprites(Identifier.parse("palamod:textures/screens/sealed_xp_bottle.png"), Identifier.parse("palamod:textures/screens/white_sealed_xp_bottle.png")), e -> {
					int x = JobsminercraftguiScreen.this.x;
					int y = JobsminercraftguiScreen.this.y;
					if (true) {
						ClientPacketDistributor.sendToServer(new JobsminercraftguiButtonMessage(40, x, y, z));
						JobsminercraftguiButtonMessage.handleButtonAction(entity, 40, x, y, z);
					}
				}) {
			@Override
			public void extractContents(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY, float partialTicks) {
				guiGraphics.blit(RenderPipelines.GUI_TEXTURED, sprites.get(isActive(), isHoveredOrFocused()), getX(), getY(), 0, 0, width, height, width, height);
			}
		};
		this.addRenderableWidget(imagebutton_sealed_xp_bottle);
		imagebutton_forge_front_off = new ImageButton(this.leftPos + 86, this.topPos + 105, 16, 16, new WidgetSprites(Identifier.parse("palamod:textures/screens/forge_front_off.png"), Identifier.parse("palamod:textures/screens/forge_front_on.png")),
				e -> {
					int x = JobsminercraftguiScreen.this.x;
					int y = JobsminercraftguiScreen.this.y;
					if (true) {
						ClientPacketDistributor.sendToServer(new JobsminercraftguiButtonMessage(41, x, y, z));
						JobsminercraftguiButtonMessage.handleButtonAction(entity, 41, x, y, z);
					}
				}) {
			@Override
			public void extractContents(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY, float partialTicks) {
				guiGraphics.blit(RenderPipelines.GUI_TEXTURED, sprites.get(isActive(), isHoveredOrFocused()), getX(), getY(), 0, 0, width, height, width, height);
			}
		};
		this.addRenderableWidget(imagebutton_forge_front_off);
		imagebutton_beta_block5 = new ImageButton(this.leftPos + 105, this.topPos + 105, 16, 16, new WidgetSprites(Identifier.parse("palamod:textures/screens/beta_block.png"), Identifier.parse("palamod:textures/screens/block_white.png")), e -> {
			int x = JobsminercraftguiScreen.this.x;
			int y = JobsminercraftguiScreen.this.y;
			if (true) {
				ClientPacketDistributor.sendToServer(new JobsminercraftguiButtonMessage(42, x, y, z));
				JobsminercraftguiButtonMessage.handleButtonAction(entity, 42, x, y, z);
			}
		}) {
			@Override
			public void extractContents(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY, float partialTicks) {
				guiGraphics.blit(RenderPipelines.GUI_TEXTURED, sprites.get(isActive(), isHoveredOrFocused()), getX(), getY(), 0, 0, width, height, width, height);
			}
		};
		this.addRenderableWidget(imagebutton_beta_block5);
		imagebutton_withered_obsidian_0 = new ImageButton(this.leftPos + 124, this.topPos + 105, 16, 16,
				new WidgetSprites(Identifier.parse("palamod:textures/screens/withered_obsidian_0.png"), Identifier.parse("palamod:textures/screens/block_white.png")), e -> {
					int x = JobsminercraftguiScreen.this.x;
					int y = JobsminercraftguiScreen.this.y;
					if (true) {
						ClientPacketDistributor.sendToServer(new JobsminercraftguiButtonMessage(43, x, y, z));
						JobsminercraftguiButtonMessage.handleButtonAction(entity, 43, x, y, z);
					}
				}) {
			@Override
			public void extractContents(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY, float partialTicks) {
				guiGraphics.blit(RenderPipelines.GUI_TEXTURED, sprites.get(isActive(), isHoveredOrFocused()), getX(), getY(), 0, 0, width, height, width, height);
			}
		};
		this.addRenderableWidget(imagebutton_withered_obsidian_0);
		imagebutton_green_paladium_excavator = new ImageButton(this.leftPos + 143, this.topPos + 105, 16, 16,
				new WidgetSprites(Identifier.parse("palamod:textures/screens/green_paladium_excavator.png"), Identifier.parse("palamod:textures/screens/paladium_excavator_white.png")), e -> {
					int x = JobsminercraftguiScreen.this.x;
					int y = JobsminercraftguiScreen.this.y;
					if (true) {
						ClientPacketDistributor.sendToServer(new JobsminercraftguiButtonMessage(44, x, y, z));
						JobsminercraftguiButtonMessage.handleButtonAction(entity, 44, x, y, z);
					}
				}) {
			@Override
			public void extractContents(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY, float partialTicks) {
				guiGraphics.blit(RenderPipelines.GUI_TEXTURED, sprites.get(isActive(), isHoveredOrFocused()), getX(), getY(), 0, 0, width, height, width, height);
			}
		};
		this.addRenderableWidget(imagebutton_green_paladium_excavator);
	}
}