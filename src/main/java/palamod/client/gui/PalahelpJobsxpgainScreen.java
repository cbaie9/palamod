package palamod.client.gui;

import palamod.world.inventory.PalahelpJobsxpgainMenu;

import palamod.procedures.*;

import palamod.network.PalahelpJobsxpgainButtonMessage;

import palamod.init.PalamodModScreens;

import net.neoforged.neoforge.client.network.ClientPacketDistributor;

import net.minecraft.world.level.Level;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.util.Mth;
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

public class PalahelpJobsxpgainScreen extends AbstractContainerScreen<PalahelpJobsxpgainMenu> implements PalamodModScreens.ScreenAccessor {
	private final Level world;
	private final int x, y, z;
	private final Player entity;
	private boolean menuStateUpdateActive = false;
	private ImageButton imagebutton_jobs_xpgain_arrow_up;
	private ImageButton imagebutton_jobs_xpgain_arrow_down;
	private ImageButton imagebutton_jobs_xpgain_farmer_break;
	private ImageButton imagebutton_jobs_xpgain_farmer_craft;
	private ImageButton imagebutton_jobs_xpgain_miner_break;
	private ImageButton imagebutton_jobs_xpgain_miner_smelt;
	private ImageButton imagebutton_jobs_xpgain_hunter_smelt;
	private ImageButton imagebutton_jobs_xpgain_alchi_craft;
	private ImageButton imagebutton_jobs_xpgain_alchi_break;
	private ImageButton imagebutton_jobs_xpgain_hunter_kill;
	private ImageButton imagebutton_screen_beta3_jobs_miner;
	private ImageButton imagebutton_screen_beta3_jobs_hunter;
	private ImageButton imagebutton_screen_beta3_famer_jobs;
	private ImageButton imagebutton_screen_beta3_jobs_alchi;
	private static final Identifier IMAGE_0 = Identifier.parse("palamod:textures/screens/palahelp_jobsxpgain.png");
	private static final Identifier SPRITE_0 = Identifier.parse("palamod:textures/screens/sprite_xpgain.png");
	private static final Identifier SPRITE_1 = Identifier.parse("palamod:textures/screens/sprite_xpgain.png");
	private static final Identifier SPRITE_2 = Identifier.parse("palamod:textures/screens/sprite_xpgain.png");
	private static final Identifier SPRITE_3 = Identifier.parse("palamod:textures/screens/sprite_xpgain.png");
	private static final Identifier SPRITE_4 = Identifier.parse("palamod:textures/screens/sprite_xpgain.png");
	private static final Identifier SPRITE_5 = Identifier.parse("palamod:textures/screens/sprite_xpgain.png");

	public PalahelpJobsxpgainScreen(PalahelpJobsxpgainMenu container, Inventory inventory, Component title) {
		super(container, inventory, title, 300, 180);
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
		if (mouseX > leftPos + 8 && mouseX < leftPos + 40 && mouseY > topPos + 11 && mouseY < topPos + 43) {
			String hoverText = Component.translatable("gui.palamod.palahelp_jobsxpgain.tooltip_mining_based_experience").getString();
			if (hoverText != null) {
				guiGraphics.setComponentTooltipForNextFrame(font, Arrays.stream(hoverText.split("\\\\n|\\R")).map(Component::literal).collect(Collectors.toList()), mouseX, mouseY);
			}
		}
		if (mouseX > leftPos + 40 && mouseX < leftPos + 72 && mouseY > topPos + 11 && mouseY < topPos + 43) {
			String hoverText = Component.translatable("gui.palamod.palahelp_jobsxpgain.tooltip_smelting_base_experience_gain").getString();
			if (hoverText != null) {
				guiGraphics.setComponentTooltipForNextFrame(font, Arrays.stream(hoverText.split("\\\\n|\\R")).map(Component::literal).collect(Collectors.toList()), mouseX, mouseY);
			}
		}
		if (mouseX > leftPos + 40 && mouseX < leftPos + 72 && mouseY > topPos + 75 && mouseY < topPos + 107) {
			String hoverText = Component.translatable("gui.palamod.palahelp_jobsxpgain.tooltip_smelting_based_experience_gain").getString();
			if (hoverText != null) {
				guiGraphics.setComponentTooltipForNextFrame(font, Arrays.stream(hoverText.split("\\\\n|\\R")).map(Component::literal).collect(Collectors.toList()), mouseX, mouseY);
			}
		}
		if (mouseX > leftPos + 40 && mouseX < leftPos + 72 && mouseY > topPos + 43 && mouseY < topPos + 75) {
			String hoverText = Component.translatable("gui.palamod.palahelp_jobsxpgain.tooltip_crafting_base_experience_gain").getString();
			if (hoverText != null) {
				guiGraphics.setComponentTooltipForNextFrame(font, Arrays.stream(hoverText.split("\\\\n|\\R")).map(Component::literal).collect(Collectors.toList()), mouseX, mouseY);
			}
		}
		if (mouseX > leftPos + 8 && mouseX < leftPos + 40 && mouseY > topPos + 107 && mouseY < topPos + 139) {
			String hoverText = Component.translatable("gui.palamod.palahelp_jobsxpgain.tooltip_breaking_wood_based_experience").getString();
			if (hoverText != null) {
				guiGraphics.setComponentTooltipForNextFrame(font, Arrays.stream(hoverText.split("\\\\n|\\R")).map(Component::literal).collect(Collectors.toList()), mouseX, mouseY);
			}
		}
		if (mouseX > leftPos + 8 && mouseX < leftPos + 40 && mouseY > topPos + 43 && mouseY < topPos + 75) {
			String hoverText = Component.translatable("gui.palamod.palahelp_jobsxpgain.tooltip_breaking_crops_based_experience").getString();
			if (hoverText != null) {
				guiGraphics.setComponentTooltipForNextFrame(font, Arrays.stream(hoverText.split("\\\\n|\\R")).map(Component::literal).collect(Collectors.toList()), mouseX, mouseY);
			}
		}
		if (mouseX > leftPos + 40 && mouseX < leftPos + 72 && mouseY > topPos + 107 && mouseY < topPos + 139) {
			String hoverText = Component.translatable("gui.palamod.palahelp_jobsxpgain.tooltip_crafting_based_experience_gain").getString();
			if (hoverText != null) {
				guiGraphics.setComponentTooltipForNextFrame(font, Arrays.stream(hoverText.split("\\\\n|\\R")).map(Component::literal).collect(Collectors.toList()), mouseX, mouseY);
			}
		}
		if (mouseX > leftPos + 86 && mouseX < leftPos + 126 && mouseY > topPos + -21 && mouseY < topPos + 19) {
			String hoverText = Component.translatable("gui.palamod.palahelp_jobsxpgain.tooltip_farmer").getString();
			if (hoverText != null) {
				guiGraphics.setComponentTooltipForNextFrame(font, Arrays.stream(hoverText.split("\\\\n|\\R")).map(Component::literal).collect(Collectors.toList()), mouseX, mouseY);
			}
		}
		if (mouseX > leftPos + 134 && mouseX < leftPos + 174 && mouseY > topPos + -21 && mouseY < topPos + 19) {
			String hoverText = Component.translatable("gui.palamod.palahelp_jobsxpgain.tooltip_miner").getString();
			if (hoverText != null) {
				guiGraphics.setComponentTooltipForNextFrame(font, Arrays.stream(hoverText.split("\\\\n|\\R")).map(Component::literal).collect(Collectors.toList()), mouseX, mouseY);
			}
		}
		if (mouseX > leftPos + 183 && mouseX < leftPos + 223 && mouseY > topPos + -21 && mouseY < topPos + 19) {
			String hoverText = Component.translatable("gui.palamod.palahelp_jobsxpgain.tooltip_hunter").getString();
			if (hoverText != null) {
				guiGraphics.setComponentTooltipForNextFrame(font, Arrays.stream(hoverText.split("\\\\n|\\R")).map(Component::literal).collect(Collectors.toList()), mouseX, mouseY);
			}
		}
		if (mouseX > leftPos + 232 && mouseX < leftPos + 272 && mouseY > topPos + -20 && mouseY < topPos + 20) {
			String hoverText = Component.translatable("gui.palamod.palahelp_jobsxpgain.tooltip_alchimist").getString();
			if (hoverText != null) {
				guiGraphics.setComponentTooltipForNextFrame(font, Arrays.stream(hoverText.split("\\\\n|\\R")).map(Component::literal).collect(Collectors.toList()), mouseX, mouseY);
			}
		}
		super.extractRenderState(guiGraphics, mouseX, mouseY, partialTicks);
	}

	@Override
	public void extractBackground(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY, float partialTicks) {
		super.extractBackground(guiGraphics, mouseX, mouseY, partialTicks);
		guiGraphics.blit(RenderPipelines.GUI_TEXTURED, IMAGE_0, this.leftPos + 0, this.topPos + 0, 0, 0, 300, 180, 300, 180);
		if (ShowFromSlot0PalahelpJobsXpGainProcedure.execute(entity)) {
			guiGraphics.blit(RenderPipelines.GUI_TEXTURED, SPRITE_0, this.leftPos + 247, this.topPos + 41, Mth.clamp((int) GetSprite0PalahelpJobsXpGainProcedure.execute(entity) * 16, 0, 16), 0, 16, 16, 32, 16);
		}
		if (ShowFromSlot1PalahelpJobsXpGainProcedure.execute(entity)) {
			guiGraphics.blit(RenderPipelines.GUI_TEXTURED, SPRITE_1, this.leftPos + 247, this.topPos + 63, Mth.clamp((int) GetSprite1PalahelpJobsXpGainProcedure.execute(entity) * 16, 0, 16), 0, 16, 16, 32, 16);
		}
		if (ShowFromSlot2PalahelpJobsXpGainProcedure.execute(entity)) {
			guiGraphics.blit(RenderPipelines.GUI_TEXTURED, SPRITE_2, this.leftPos + 247, this.topPos + 84, Mth.clamp((int) GetSprite2PalahelpJobsXpGainProcedure.execute(entity) * 16, 0, 16), 0, 16, 16, 32, 16);
		}
		if (ShowFromSlot3PalahelpJobsXpGainProcedure.execute(entity)) {
			guiGraphics.blit(RenderPipelines.GUI_TEXTURED, SPRITE_3, this.leftPos + 247, this.topPos + 105, Mth.clamp((int) GetSprite3PalahelpJobsXpGainProcedure.execute(entity) * 16, 0, 16), 0, 16, 16, 32, 16);
		}
		if (ShowFromSlot4PalahelpJobsXpGainProcedure.execute(entity)) {
			guiGraphics.blit(RenderPipelines.GUI_TEXTURED, SPRITE_4, this.leftPos + 247, this.topPos + 127, Mth.clamp((int) GetSprite4PalahelpJobsXpGainProcedure.execute(entity) * 16, 0, 16), 0, 16, 16, 32, 16);
		}
		if (ShowFromSlot5PalahelpJobsXpGainProcedure.execute(entity)) {
			guiGraphics.blit(RenderPipelines.GUI_TEXTURED, SPRITE_5, this.leftPos + 247, this.topPos + 148, Mth.clamp((int) GetSprite5PalahelpJobsXpGainProcedure.execute(entity) * 16, 0, 16), 0, 16, 16, 32, 16);
		}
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
			String labelText = Component.translatable("gui.palamod.palahelp_jobsxpgain.label_item").getString();
			if (labelText != null) {
				int lineY = 25;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 145, lineY, -16751104, false);
					lineY += this.font.lineHeight + 2;
				}
			}
		}
		if (ShowFromSlot0PalahelpJobsXpGainProcedure.execute(entity)) {
			String labelText = GetTextItemName0PalahelpXpGainProcedure.execute(entity);
			if (labelText != null) {
				int lineY = 45;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 148, lineY, -65485, false);
					lineY += this.font.lineHeight + 2;
				}
			}
		}
		if (ShowFromSlot1PalahelpJobsXpGainProcedure.execute(entity)) {
			String labelText = GetTextItemName1PalahelpXpGainProcedure.execute(entity);
			if (labelText != null) {
				int lineY = 65;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 148, lineY, -65485, false);
					lineY += this.font.lineHeight + 2;
				}
			}
		}
		if (ShowFromSlot2PalahelpJobsXpGainProcedure.execute(entity)) {
			String labelText = GetTextItemName2PalahelpXpGainProcedure.execute(entity);
			if (labelText != null) {
				int lineY = 86;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 148, lineY, -65485, false);
					lineY += this.font.lineHeight + 2;
				}
			}
		}
		if (ShowFromSlot3PalahelpJobsXpGainProcedure.execute(entity)) {
			String labelText = GetTextItemName3PalahelpXpGainProcedure.execute(entity);
			if (labelText != null) {
				int lineY = 107;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 148, lineY, -65485, false);
					lineY += this.font.lineHeight + 2;
				}
			}
		}
		if (ShowFromSlot4PalahelpJobsXpGainProcedure.execute(entity)) {
			String labelText = GetTextItemName4PalahelpXpGainProcedure.execute(entity);
			if (labelText != null) {
				int lineY = 129;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 148, lineY, -65485, false);
					lineY += this.font.lineHeight + 2;
				}
			}
		}
		if (ShowFromSlot5PalahelpJobsXpGainProcedure.execute(entity)) {
			String labelText = GetTextItemName5PalahelpXpGainProcedure.execute(entity);
			if (labelText != null) {
				int lineY = 150;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 148, lineY, -65485, false);
					lineY += this.font.lineHeight + 2;
				}
			}
		}
		{
			String labelText = Component.translatable("gui.palamod.palahelp_jobsxpgain.label_can_gain_xp_now").getString();
			if (labelText != null) {
				int lineY = 25;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 212, lineY, -16777216, false);
					lineY += this.font.lineHeight + 2;
				}
			}
		}
		{
			String labelText = Component.translatable("gui.palamod.palahelp_jobsxpgain.label_note_if_no_text_appear_click").getString();
			if (labelText != null) {
				int lineY = 182;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 2, lineY, -12829636, false);
					lineY += this.font.lineHeight + 2;
				}
			}
		}
	}

	@Override
	public void init() {
		super.init();
		imagebutton_jobs_xpgain_arrow_up = new ImageButton(this.leftPos + 95, this.topPos + 165, 16, 12,
				new WidgetSprites(Identifier.parse("palamod:textures/screens/jobs_xpgain_arrow_down.png"), Identifier.parse("palamod:textures/screens/jobs_xpgain_arrow_down_hover.png")), e -> {
					int x = PalahelpJobsxpgainScreen.this.x;
					int y = PalahelpJobsxpgainScreen.this.y;
					if (PageUpPalahelpJobsXpGainLogicProcedure.execute(entity)) {
						ClientPacketDistributor.sendToServer(new PalahelpJobsxpgainButtonMessage(0, x, y, z));
						PalahelpJobsxpgainButtonMessage.handleButtonAction(entity, 0, x, y, z);
					}
				}) {
			@Override
			public void extractContents(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY, float partialTicks) {
				guiGraphics.blit(RenderPipelines.GUI_TEXTURED, sprites.get(isActive(), isHoveredOrFocused()), getX(), getY(), 0, 0, width, height, width, height);
			}
		};
		this.addRenderableWidget(imagebutton_jobs_xpgain_arrow_up);
		imagebutton_jobs_xpgain_arrow_down = new ImageButton(this.leftPos + 95, this.topPos + 29, 16, 12,
				new WidgetSprites(Identifier.parse("palamod:textures/screens/jobs_xpgain_arrow_up.png"), Identifier.parse("palamod:textures/screens/jobs_xpgain_arrow_up_hover.png")), e -> {
					int x = PalahelpJobsxpgainScreen.this.x;
					int y = PalahelpJobsxpgainScreen.this.y;
					if (PageDownPalahelpJobsXpGainLogicProcedure.execute(entity)) {
						ClientPacketDistributor.sendToServer(new PalahelpJobsxpgainButtonMessage(1, x, y, z));
						PalahelpJobsxpgainButtonMessage.handleButtonAction(entity, 1, x, y, z);
					}
				}) {
			@Override
			public void extractContents(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY, float partialTicks) {
				guiGraphics.blit(RenderPipelines.GUI_TEXTURED, sprites.get(isActive(), isHoveredOrFocused()), getX(), getY(), 0, 0, width, height, width, height);
			}
		};
		this.addRenderableWidget(imagebutton_jobs_xpgain_arrow_down);
		imagebutton_jobs_xpgain_farmer_break = new ImageButton(this.leftPos + 8, this.topPos + 43, 32, 32,
				new WidgetSprites(Identifier.parse("palamod:textures/screens/breaking_farming_recipe32_xpgain.png"), Identifier.parse("palamod:textures/screens/breaking_farming_recipe32_xpgain_hover.png")), e -> {
					int x = PalahelpJobsxpgainScreen.this.x;
					int y = PalahelpJobsxpgainScreen.this.y;
					if (IsModeFarmerJobsXpgainProcedure.execute(entity)) {
						ClientPacketDistributor.sendToServer(new PalahelpJobsxpgainButtonMessage(2, x, y, z));
						PalahelpJobsxpgainButtonMessage.handleButtonAction(entity, 2, x, y, z);
					}
				}) {
			@Override
			public void extractContents(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY, float partialTicks) {
				guiGraphics.blit(RenderPipelines.GUI_TEXTURED, sprites.get(isActive(), isHoveredOrFocused()), getX(), getY(), 0, 0, width, height, width, height);
			}
		};
		this.addRenderableWidget(imagebutton_jobs_xpgain_farmer_break);
		imagebutton_jobs_xpgain_farmer_craft = new ImageButton(this.leftPos + 40, this.topPos + 43, 32, 32,
				new WidgetSprites(Identifier.parse("palamod:textures/screens/crafting_recipe_xpgain32.png"), Identifier.parse("palamod:textures/screens/crafting_recipe_xpgain32_hover.png")), e -> {
					int x = PalahelpJobsxpgainScreen.this.x;
					int y = PalahelpJobsxpgainScreen.this.y;
					if (IsModeFarmerJobsXpgainProcedure.execute(entity)) {
						ClientPacketDistributor.sendToServer(new PalahelpJobsxpgainButtonMessage(3, x, y, z));
						PalahelpJobsxpgainButtonMessage.handleButtonAction(entity, 3, x, y, z);
					}
				}) {
			@Override
			public void extractContents(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY, float partialTicks) {
				guiGraphics.blit(RenderPipelines.GUI_TEXTURED, sprites.get(isActive(), isHoveredOrFocused()), getX(), getY(), 0, 0, width, height, width, height);
			}
		};
		this.addRenderableWidget(imagebutton_jobs_xpgain_farmer_craft);
		imagebutton_jobs_xpgain_miner_break = new ImageButton(this.leftPos + 8, this.topPos + 11, 32, 32,
				new WidgetSprites(Identifier.parse("palamod:textures/screens/base_miner.png"), Identifier.parse("palamod:textures/screens/base_miner_hover.png")), e -> {
					int x = PalahelpJobsxpgainScreen.this.x;
					int y = PalahelpJobsxpgainScreen.this.y;
					if (IsModeMinerJobsXpgainProcedure.execute(entity)) {
						ClientPacketDistributor.sendToServer(new PalahelpJobsxpgainButtonMessage(4, x, y, z));
						PalahelpJobsxpgainButtonMessage.handleButtonAction(entity, 4, x, y, z);
					}
				}) {
			@Override
			public void extractContents(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY, float partialTicks) {
				guiGraphics.blit(RenderPipelines.GUI_TEXTURED, sprites.get(isActive(), isHoveredOrFocused()), getX(), getY(), 0, 0, width, height, width, height);
			}
		};
		this.addRenderableWidget(imagebutton_jobs_xpgain_miner_break);
		imagebutton_jobs_xpgain_miner_smelt = new ImageButton(this.leftPos + 40, this.topPos + 11, 32, 32,
				new WidgetSprites(Identifier.parse("palamod:textures/screens/furnace_recipe32_xpgain.png"), Identifier.parse("palamod:textures/screens/furnace_recipe32_xpgain_hover.png")), e -> {
					int x = PalahelpJobsxpgainScreen.this.x;
					int y = PalahelpJobsxpgainScreen.this.y;
					if (IsModeMinerJobsXpgainProcedure.execute(entity)) {
						ClientPacketDistributor.sendToServer(new PalahelpJobsxpgainButtonMessage(5, x, y, z));
						PalahelpJobsxpgainButtonMessage.handleButtonAction(entity, 5, x, y, z);
					}
				}) {
			@Override
			public void extractContents(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY, float partialTicks) {
				guiGraphics.blit(RenderPipelines.GUI_TEXTURED, sprites.get(isActive(), isHoveredOrFocused()), getX(), getY(), 0, 0, width, height, width, height);
			}
		};
		this.addRenderableWidget(imagebutton_jobs_xpgain_miner_smelt);
		imagebutton_jobs_xpgain_hunter_smelt = new ImageButton(this.leftPos + 40, this.topPos + 75, 32, 32,
				new WidgetSprites(Identifier.parse("palamod:textures/screens/furnace_recipe32_xpgain.png"), Identifier.parse("palamod:textures/screens/furnace_recipe32_xpgain_hover.png")), e -> {
					int x = PalahelpJobsxpgainScreen.this.x;
					int y = PalahelpJobsxpgainScreen.this.y;
					if (IsModeHunterJobsXpgainProcedure.execute(entity)) {
						ClientPacketDistributor.sendToServer(new PalahelpJobsxpgainButtonMessage(6, x, y, z));
						PalahelpJobsxpgainButtonMessage.handleButtonAction(entity, 6, x, y, z);
					}
				}) {
			@Override
			public void extractContents(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY, float partialTicks) {
				guiGraphics.blit(RenderPipelines.GUI_TEXTURED, sprites.get(isActive(), isHoveredOrFocused()), getX(), getY(), 0, 0, width, height, width, height);
			}
		};
		this.addRenderableWidget(imagebutton_jobs_xpgain_hunter_smelt);
		imagebutton_jobs_xpgain_alchi_craft = new ImageButton(this.leftPos + 40, this.topPos + 107, 32, 32,
				new WidgetSprites(Identifier.parse("palamod:textures/screens/crafting_recipe_xpgain32.png"), Identifier.parse("palamod:textures/screens/crafting_recipe_xpgain32_hover.png")), e -> {
					int x = PalahelpJobsxpgainScreen.this.x;
					int y = PalahelpJobsxpgainScreen.this.y;
					if (IsModeAlchiJobsXpgainProcedure.execute(entity)) {
						ClientPacketDistributor.sendToServer(new PalahelpJobsxpgainButtonMessage(7, x, y, z));
						PalahelpJobsxpgainButtonMessage.handleButtonAction(entity, 7, x, y, z);
					}
				}) {
			@Override
			public void extractContents(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY, float partialTicks) {
				guiGraphics.blit(RenderPipelines.GUI_TEXTURED, sprites.get(isActive(), isHoveredOrFocused()), getX(), getY(), 0, 0, width, height, width, height);
			}
		};
		this.addRenderableWidget(imagebutton_jobs_xpgain_alchi_craft);
		imagebutton_jobs_xpgain_alchi_break = new ImageButton(this.leftPos + 8, this.topPos + 107, 32, 32,
				new WidgetSprites(Identifier.parse("palamod:textures/screens/breaking_recipe32_xpgain.png"), Identifier.parse("palamod:textures/screens/breaking_recipe32_xpgain_hover.png")), e -> {
					int x = PalahelpJobsxpgainScreen.this.x;
					int y = PalahelpJobsxpgainScreen.this.y;
					if (IsModeAlchiJobsXpgainProcedure.execute(entity)) {
						ClientPacketDistributor.sendToServer(new PalahelpJobsxpgainButtonMessage(8, x, y, z));
						PalahelpJobsxpgainButtonMessage.handleButtonAction(entity, 8, x, y, z);
					}
				}) {
			@Override
			public void extractContents(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY, float partialTicks) {
				guiGraphics.blit(RenderPipelines.GUI_TEXTURED, sprites.get(isActive(), isHoveredOrFocused()), getX(), getY(), 0, 0, width, height, width, height);
			}
		};
		this.addRenderableWidget(imagebutton_jobs_xpgain_alchi_break);
		imagebutton_jobs_xpgain_hunter_kill = new ImageButton(this.leftPos + 8, this.topPos + 75, 32, 32,
				new WidgetSprites(Identifier.parse("palamod:textures/screens/killing_recipe32_xpgain.png"), Identifier.parse("palamod:textures/screens/killing_recipe32_xpgain_hover.png")), e -> {
					int x = PalahelpJobsxpgainScreen.this.x;
					int y = PalahelpJobsxpgainScreen.this.y;
					if (IsModeHunterJobsXpgainProcedure.execute(entity)) {
						ClientPacketDistributor.sendToServer(new PalahelpJobsxpgainButtonMessage(9, x, y, z));
						PalahelpJobsxpgainButtonMessage.handleButtonAction(entity, 9, x, y, z);
					}
				}) {
			@Override
			public void extractContents(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY, float partialTicks) {
				guiGraphics.blit(RenderPipelines.GUI_TEXTURED, sprites.get(isActive(), isHoveredOrFocused()), getX(), getY(), 0, 0, width, height, width, height);
			}
		};
		this.addRenderableWidget(imagebutton_jobs_xpgain_hunter_kill);
		imagebutton_screen_beta3_jobs_miner = new ImageButton(this.leftPos + 134, this.topPos + -21, 40, 40,
				new WidgetSprites(Identifier.parse("palamod:textures/screens/screen_beta3_jobs_miner.png"), Identifier.parse("palamod:textures/screens/screen_beta3_jobs_miner2.png")), e -> {
					int x = PalahelpJobsxpgainScreen.this.x;
					int y = PalahelpJobsxpgainScreen.this.y;
					if (true) {
						ClientPacketDistributor.sendToServer(new PalahelpJobsxpgainButtonMessage(10, x, y, z));
						PalahelpJobsxpgainButtonMessage.handleButtonAction(entity, 10, x, y, z);
					}
				}) {
			@Override
			public void extractContents(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY, float partialTicks) {
				guiGraphics.blit(RenderPipelines.GUI_TEXTURED, sprites.get(isActive(), isHoveredOrFocused()), getX(), getY(), 0, 0, width, height, width, height);
			}
		};
		this.addRenderableWidget(imagebutton_screen_beta3_jobs_miner);
		imagebutton_screen_beta3_jobs_hunter = new ImageButton(this.leftPos + 183, this.topPos + -21, 40, 40,
				new WidgetSprites(Identifier.parse("palamod:textures/screens/screen_beta3_jobs_hunter.png"), Identifier.parse("palamod:textures/screens/screen_beta3_jobs_hunter2.png")), e -> {
					int x = PalahelpJobsxpgainScreen.this.x;
					int y = PalahelpJobsxpgainScreen.this.y;
					if (true) {
						ClientPacketDistributor.sendToServer(new PalahelpJobsxpgainButtonMessage(11, x, y, z));
						PalahelpJobsxpgainButtonMessage.handleButtonAction(entity, 11, x, y, z);
					}
				}) {
			@Override
			public void extractContents(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY, float partialTicks) {
				guiGraphics.blit(RenderPipelines.GUI_TEXTURED, sprites.get(isActive(), isHoveredOrFocused()), getX(), getY(), 0, 0, width, height, width, height);
			}
		};
		this.addRenderableWidget(imagebutton_screen_beta3_jobs_hunter);
		imagebutton_screen_beta3_famer_jobs = new ImageButton(this.leftPos + 86, this.topPos + -21, 40, 40,
				new WidgetSprites(Identifier.parse("palamod:textures/screens/screen_beta3_famer_jobs.png"), Identifier.parse("palamod:textures/screens/screen_beta3_farm2.png")), e -> {
					int x = PalahelpJobsxpgainScreen.this.x;
					int y = PalahelpJobsxpgainScreen.this.y;
					if (true) {
						ClientPacketDistributor.sendToServer(new PalahelpJobsxpgainButtonMessage(12, x, y, z));
						PalahelpJobsxpgainButtonMessage.handleButtonAction(entity, 12, x, y, z);
					}
				}) {
			@Override
			public void extractContents(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY, float partialTicks) {
				guiGraphics.blit(RenderPipelines.GUI_TEXTURED, sprites.get(isActive(), isHoveredOrFocused()), getX(), getY(), 0, 0, width, height, width, height);
			}
		};
		this.addRenderableWidget(imagebutton_screen_beta3_famer_jobs);
		imagebutton_screen_beta3_jobs_alchi = new ImageButton(this.leftPos + 232, this.topPos + -20, 40, 40,
				new WidgetSprites(Identifier.parse("palamod:textures/screens/screen_beta3_jobs_alchi.png"), Identifier.parse("palamod:textures/screens/screen_beta3_jobs_alchi2.png")), e -> {
					int x = PalahelpJobsxpgainScreen.this.x;
					int y = PalahelpJobsxpgainScreen.this.y;
					if (true) {
						ClientPacketDistributor.sendToServer(new PalahelpJobsxpgainButtonMessage(13, x, y, z));
						PalahelpJobsxpgainButtonMessage.handleButtonAction(entity, 13, x, y, z);
					}
				}) {
			@Override
			public void extractContents(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY, float partialTicks) {
				guiGraphics.blit(RenderPipelines.GUI_TEXTURED, sprites.get(isActive(), isHoveredOrFocused()), getX(), getY(), 0, 0, width, height, width, height);
			}
		};
		this.addRenderableWidget(imagebutton_screen_beta3_jobs_alchi);
	}

	@Override
	protected void containerTick() {
		super.containerTick();
		this.imagebutton_jobs_xpgain_arrow_up.visible = PageUpPalahelpJobsXpGainLogicProcedure.execute(entity);
		this.imagebutton_jobs_xpgain_arrow_down.visible = PageDownPalahelpJobsXpGainLogicProcedure.execute(entity);
		this.imagebutton_jobs_xpgain_farmer_break.visible = IsModeFarmerJobsXpgainProcedure.execute(entity);
		this.imagebutton_jobs_xpgain_farmer_craft.visible = IsModeFarmerJobsXpgainProcedure.execute(entity);
		this.imagebutton_jobs_xpgain_miner_break.visible = IsModeMinerJobsXpgainProcedure.execute(entity);
		this.imagebutton_jobs_xpgain_miner_smelt.visible = IsModeMinerJobsXpgainProcedure.execute(entity);
		this.imagebutton_jobs_xpgain_hunter_smelt.visible = IsModeHunterJobsXpgainProcedure.execute(entity);
		this.imagebutton_jobs_xpgain_alchi_craft.visible = IsModeAlchiJobsXpgainProcedure.execute(entity);
		this.imagebutton_jobs_xpgain_alchi_break.visible = IsModeAlchiJobsXpgainProcedure.execute(entity);
		this.imagebutton_jobs_xpgain_hunter_kill.visible = IsModeHunterJobsXpgainProcedure.execute(entity);
	}
}