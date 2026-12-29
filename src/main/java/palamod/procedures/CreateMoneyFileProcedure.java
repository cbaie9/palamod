package palamod.procedures;

import palamod.init.PalamodModGameRules;

import palamod.PalamodMod;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.Entity;
import net.minecraft.server.level.ServerLevel;

import java.io.IOException;
import java.io.FileWriter;
import java.io.FileReader;
import java.io.File;
import java.io.BufferedReader;

public class CreateMoneyFileProcedure {
	public static void execute(LevelAccessor world, Entity entity) {
		if (entity == null)
			return;
		File money = new File("");
		com.google.gson.JsonObject money_main = new com.google.gson.JsonObject();
		money = ReadMoneyFileProcedure.execute(entity);
		if (!(world instanceof ServerLevel _serverLevelGR0 && _serverLevelGR0.getGameRules().get(PalamodModGameRules.DISABLEMONEYGAMERULE.get())) && !money.exists()) {
			try {
				File _fmParentDir = money.getAbsoluteFile().getParentFile();
				if (_fmParentDir != null)
					_fmParentDir.mkdirs();
				money.createNewFile();
			} catch (IOException e) {
				PalamodMod.LOGGER.error("Failed to create file " + money, e);
			}
			money_main.addProperty("money", 0);
			money_main.addProperty("player_name", (entity.getDisplayName().getString()));
			money_main.addProperty("formatVer", 1);
			try (FileWriter _fmJsonWriter = new FileWriter(money, java.nio.charset.StandardCharsets.UTF_8)) {
				_fmJsonWriter.write(new com.google.gson.GsonBuilder().setPrettyPrinting().disableHtmlEscaping().create().toJson(money_main));
			} catch (IOException e) {
				PalamodMod.LOGGER.error("Failed to write JSON file " + money, e);
			}
		} else {
			{
				com.google.gson.JsonObject _fm_money_main_read = new Object() {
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
				if (_fm_money_main_read != null) {
					money_main = _fm_money_main_read;
					if (!money_main.has("formatVer")) {
						PalamodMod.LOGGER.info("Upgrade money file format to v1");
						money_main.addProperty("player_name", (entity.getDisplayName().getString()));
						money_main.addProperty("formatVer", 1);
					}
				}
			}
			try (FileWriter _fmJsonWriter = new FileWriter(money, java.nio.charset.StandardCharsets.UTF_8)) {
				_fmJsonWriter.write(new com.google.gson.GsonBuilder().setPrettyPrinting().disableHtmlEscaping().create().toJson(money_main));
			} catch (IOException e) {
				PalamodMod.LOGGER.error("Failed to write JSON file " + money, e);
			}
		}
	}
}