package palamod.client.gui;

import palamod.world.inventory.SpecialmoneypanelMenu;

import palamod.network.SpecialmoneypanelButtonMessage;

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
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.components.Checkbox;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.GuiGraphicsExtractor;

import com.mojang.blaze3d.platform.InputConstants;

public class SpecialmoneypanelScreen extends AbstractContainerScreen<SpecialmoneypanelMenu> implements PalamodModScreens.ScreenAccessor {
	private final Level world;
	private final int x, y, z;
	private final Player entity;
	private boolean menuStateUpdateActive = false;
	private EditBox player_name;
	private EditBox money;
	private Checkbox custom_destructible;
	private Button button_give;
	private static final Identifier IMAGE_0 = Identifier.parse("palamod:textures/screens/specialmoneypanel.png");

	public SpecialmoneypanelScreen(SpecialmoneypanelMenu container, Inventory inventory, Component title) {
		super(container, inventory, title, 176, 224);
		this.world = container.world;
		this.x = container.x;
		this.y = container.y;
		this.z = container.z;
		this.entity = container.entity;
	}

	@Override
	public void updateMenuState(int elementType, String name, Object elementState) {
		menuStateUpdateActive = true;
		if (elementType == 0 && elementState instanceof String stringState) {
			if (name.equals("player_name"))
				player_name.setValue(stringState);
			else if (name.equals("money"))
				money.setValue(stringState);
		}
		if (elementType == 1 && elementState instanceof Boolean logicState) {
			if (name.equals("custom_destructible")) {
				if (custom_destructible.selected() != logicState)
					custom_destructible.onPress(null);
			}
		}
		menuStateUpdateActive = false;
	}

	@Override
	public void extractRenderState(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY, float partialTicks) {
		super.extractRenderState(guiGraphics, mouseX, mouseY, partialTicks);
		player_name.extractWidgetRenderState(guiGraphics, mouseX, mouseY, partialTicks);
		money.extractWidgetRenderState(guiGraphics, mouseX, mouseY, partialTicks);
	}

	@Override
	public void extractBackground(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY, float partialTicks) {
		super.extractBackground(guiGraphics, mouseX, mouseY, partialTicks);
		guiGraphics.blit(RenderPipelines.GUI_TEXTURED, IMAGE_0, this.leftPos + -1, this.topPos + 0, 0, 0, 176, 224, 176, 224);
	}

	@Override
	public boolean keyPressed(KeyEvent event) {
		int key = InputConstants.getKey(event).getValue();
		if (key == 256) {
			this.minecraft.player.closeContainer();
			return true;
		}
		if (player_name.isFocused())
			return player_name.keyPressed(event);
		if (money.isFocused())
			return money.keyPressed(event);
		return super.keyPressed(event);
	}

	@Override
	public void resize(int width, int height) {
		String player_nameValue = player_name.getValue();
		String moneyValue = money.getValue();
		super.resize(width, height);
		player_name.setValue(player_nameValue);
		money.setValue(moneyValue);
	}

	@Override
	protected void extractLabels(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY) {
		{
			String labelText = Component.translatable("gui.palamod.specialmoneypanel.label_specific_player").getString();
			if (labelText != null) {
				int lineY = 8;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 26, lineY, -12829636, false);
					lineY += this.font.lineHeight + 2;
				}
			}
		}
		{
			String labelText = Component.translatable("gui.palamod.specialmoneypanel.label_amount_of_money").getString();
			if (labelText != null) {
				int lineY = 40;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 26, lineY, -12829636, false);
					lineY += this.font.lineHeight + 2;
				}
			}
		}
		{
			String labelText = Component.translatable("gui.palamod.specialmoneypanel.label_item_default_money_item").getString();
			if (labelText != null) {
				int lineY = 74;
				for (String line : labelText.split("\\\\n|\\R")) {
					guiGraphics.text(this.font, line, 7, lineY, -12829636, false);
					lineY += this.font.lineHeight + 2;
				}
			}
		}
	}

	@Override
	public void init() {
		super.init();
		player_name = new EditBox(this.font, this.leftPos + 7, this.topPos + 18, 120, 20, Component.translatable("gui.palamod.specialmoneypanel.player_name"));
		player_name.setMaxLength(8192);
		player_name.setResponder(content -> {
			if (!menuStateUpdateActive)
				menu.sendMenuStateUpdate(entity, 0, "player_name", content, false);
		});
		player_name.setHint(Component.translatable("gui.palamod.specialmoneypanel.player_name"));
		this.addWidget(this.player_name);
		money = new EditBox(this.font, this.leftPos + 7, this.topPos + 50, 120, 20, Component.translatable("gui.palamod.specialmoneypanel.money"));
		money.setMaxLength(8192);
		money.setResponder(content -> {
			if (!menuStateUpdateActive)
				menu.sendMenuStateUpdate(entity, 0, "money", content, false);
		});
		money.setHint(Component.translatable("gui.palamod.specialmoneypanel.money"));
		this.addWidget(this.money);
		button_give = Button.builder(Component.translatable("gui.palamod.specialmoneypanel.button_give"), e -> {
			int x = SpecialmoneypanelScreen.this.x;
			int y = SpecialmoneypanelScreen.this.y;
			if (true) {
				ClientPacketDistributor.sendToServer(new SpecialmoneypanelButtonMessage(0, x, y, z));
				SpecialmoneypanelButtonMessage.handleButtonAction(entity, 0, x, y, z);
			}
		}).bounds(this.leftPos + 119, this.topPos + 90, 46, 20).build();
		this.addRenderableWidget(button_give);
		custom_destructible = Checkbox.builder(Component.translatable("gui.palamod.specialmoneypanel.custom_destructible"), this.font).pos(this.leftPos + 6, this.topPos + 114).onValueChange((checkbox, value) -> {
			if (!menuStateUpdateActive)
				menu.sendMenuStateUpdate(entity, 1, "custom_destructible", value, false);
		}).build();
		this.addRenderableWidget(custom_destructible);
	}
}