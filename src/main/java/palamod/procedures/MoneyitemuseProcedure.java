package palamod.procedures;

import palamod.init.PalamodModItems;
import palamod.init.PalamodModGameRules;

import palamod.PalamodMod;

import net.neoforged.neoforge.event.entity.item.ItemTossEvent;
import net.neoforged.fml.loading.FMLPaths;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.bus.api.Event;

import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.Vec2;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.Entity;
import net.minecraft.server.permissions.LevelBasedPermissionSet;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.network.chat.Component;
import net.minecraft.core.component.DataComponents;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.CommandSource;

import javax.annotation.Nullable;

import java.io.IOException;
import java.io.FileWriter;
import java.io.FileReader;
import java.io.File;
import java.io.BufferedReader;

@EventBusSubscriber
public class MoneyitemuseProcedure {
	@SubscribeEvent
	public static void onGemDropped(ItemTossEvent event) {
		execute(event, event.getPlayer().level(), event.getPlayer().getX(), event.getPlayer().getY(), event.getPlayer().getZ(), event.getPlayer(), event.getEntity().getItem());
	}

	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity, ItemStack itemstack) {
		execute(null, world, x, y, z, entity, itemstack);
	}

	private static void execute(@Nullable Event event, LevelAccessor world, double x, double y, double z, Entity entity, ItemStack itemstack) {
		if (entity == null)
			return;
		com.google.gson.JsonObject main_money = new com.google.gson.JsonObject();
		File money = new File("");
		if (!(world instanceof ServerLevel _serverLevelGR0 && _serverLevelGR0.getGameRules().get(PalamodModGameRules.DISABLEJOBSGAMERULE.get()))) {
			money = new File((FMLPaths.GAMEDIR.get().toString() + "/serverconfig/palamod/money/"), File.separator + (entity.getStringUUID() + ".json"));
			if (money.exists()) {
				if (PalamodModItems.MONEY_ITEM.get() == itemstack.getItem() || PalamodModItems.MONEY_1K.get() == itemstack.getItem()) {
					if (itemstack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag().getBooleanOr("Is_pname", false)) {
						if ((itemstack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag().getStringOr("Money_spename", "")).equals(entity.getDisplayName().getString())) {
							if (itemstack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag().getBooleanOr("destri_money", false)) {
								if (entity instanceof Player _player) {
									ItemStack _stktoremove = itemstack;
									_player.getInventory().clearOrCountMatchingItems(p -> _stktoremove.getItem() == p.getItem(), false, 1, _player.inventoryMenu.getCraftSlots());
								}
							}
							{
								com.google.gson.JsonObject _fm_main_money_read = new Object() {
									public com.google.gson.JsonObject read(File _file) {
										try (BufferedReader _reader = new BufferedReader(new FileReader(_file, java.nio.charset.StandardCharsets.UTF_8))) {
											com.google.gson.JsonElement _element = com.google.gson.JsonParser.parseReader(_reader);
											if (_element.isJsonObject())
												return _element.getAsJsonObject();
											if (_element.isJsonNull())
												return new com.google.gson.JsonObject();
											PalamodMod.LOGGER.error("JSON file " + _file + " does not contain a JSON object");
										} catch (IOException | RuntimeException e) {
											PalamodMod.LOGGER.error("Failed to read JSON file " + _file, e);
										}
										return null;
									}
								}.read(money);
								if (_fm_main_money_read != null) {
									main_money = _fm_main_money_read;
									main_money.addProperty("money", (itemstack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag().getDoubleOr("Money_amount", 0) + new Object() {
										public double get(com.google.gson.JsonObject _json, String _name) {
											try {
												return _json.get(_name).getAsDouble();
											} catch (Exception e) {
												return 0;
											}
										}
									}.get(main_money, "money")));
								}
							}
							try (FileWriter _fmJsonWriter = new FileWriter(money, java.nio.charset.StandardCharsets.UTF_8)) {
								_fmJsonWriter.write(new com.google.gson.GsonBuilder().setPrettyPrinting().disableHtmlEscaping().create().toJson(main_money));
							} catch (IOException e) {
								PalamodMod.LOGGER.error("Failed to write JSON file " + money, e);
							}
						} else {
							if (entity instanceof ServerPlayer _player)
								_player.sendSystemMessage(Component.literal("wrong player"), false);
						}
					} else {
						if (itemstack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag().getBooleanOr("destri_money", false)) {
							if (world instanceof ServerLevel _level)
								_level.getServer().getCommands().performPrefixedCommand(
										new CommandSourceStack(CommandSource.NULL, new Vec3(x, y, z), Vec2.ZERO, _level, LevelBasedPermissionSet.OWNER, Component.literal(""), _level.getServer()).withSuppressedOutput(),
										"kill @e[limit=1,sort=nearest,distance=1..5,type=item]");
						}
						{
							com.google.gson.JsonObject _fm_main_money_read = new Object() {
								public com.google.gson.JsonObject read(File _file) {
									try (BufferedReader _reader = new BufferedReader(new FileReader(_file, java.nio.charset.StandardCharsets.UTF_8))) {
										com.google.gson.JsonElement _element = com.google.gson.JsonParser.parseReader(_reader);
										if (_element.isJsonObject())
											return _element.getAsJsonObject();
										if (_element.isJsonNull())
											return new com.google.gson.JsonObject();
										PalamodMod.LOGGER.error("JSON file " + _file + " does not contain a JSON object");
									} catch (IOException | RuntimeException e) {
										PalamodMod.LOGGER.error("Failed to read JSON file " + _file, e);
									}
									return null;
								}
							}.read(money);
							if (_fm_main_money_read != null) {
								main_money = _fm_main_money_read;
								main_money.addProperty("money", (itemstack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag().getDoubleOr("Money_amount", 0) + new Object() {
									public double get(com.google.gson.JsonObject _json, String _name) {
										try {
											return _json.get(_name).getAsDouble();
										} catch (Exception e) {
											return 0;
										}
									}
								}.get(main_money, "money")));
							}
						}
						try (FileWriter _fmJsonWriter = new FileWriter(money, java.nio.charset.StandardCharsets.UTF_8)) {
							_fmJsonWriter.write(new com.google.gson.GsonBuilder().setPrettyPrinting().disableHtmlEscaping().create().toJson(main_money));
						} catch (IOException e) {
							PalamodMod.LOGGER.error("Failed to write JSON file " + money, e);
						}
					}
				}
			}
		} else {
			if (PalamodModItems.MONEY_ITEM.get() == itemstack.getItem() || PalamodModItems.MONEY_1K.get() == itemstack.getItem()) {
				MsgtellrawautosendProcedure.execute(world, x, y, z, Component.translatable("palamod.procedure.gamerule_disable_money").getString());
			}
		}
	}
}