package slimeknights.tconstruct.library.utils;

import com.google.common.collect.Maps;

import net.minecraft.util.text.TextFormatting;
import net.minecraft.util.text.translation.I18n;

import java.util.Map;

import slimeknights.tconstruct.library.Util;
import slimeknights.tconstruct.tools.TinkerMaterials;

public class HarvestLevels {

  public static final int STONE = 0;
  public static final int IRON = 1;
  public static final int DIAMOND = 2;
  public static final int OBSIDIAN = 3;
  public static final int COBALT = 4;

  private HarvestLevels() {
  } // non-instantiable

  /** Names added by other mods. The names of the built-in levels are translated when they are asked for. */
  public static final Map<Integer, String> harvestLevelNames = Maps.newHashMap();

  private static final Map<Integer, String> builtinColors = Maps.newHashMap();
  private static final Map<Integer, String> builtinKeys = Maps.newHashMap();

  public static String getHarvestLevelName(int num) {
    // looked up each time: the language is not loaded yet when the mod initializes, so a name translated there stays in English
    // custom names via resource pack.. deprecated
    String key = String.format("%s%d", "gui.mining", num);
    if(I18n.canTranslate(key)) {
      return I18n.translateToLocal(key);
    }
    // and new
    key = String.format("%s%d", "ui.mininglevel.", num);
    if(I18n.canTranslate(key)) {
      return I18n.translateToLocal(key);
    }
    if(harvestLevelNames.containsKey(num)) {
      return harvestLevelNames.get(num);
    }
    if(builtinKeys.containsKey(num)) {
      return builtinColors.get(num) + Util.translate(builtinKeys.get(num));
    }
    return String.valueOf(num);
  }

  public static void init() {
    addBuiltin(STONE, TinkerMaterials.stone.getTextColor(), "ui.mininglevel.stone");
    addBuiltin(IRON, TinkerMaterials.iron.getTextColor(), "ui.mininglevel.iron");
    addBuiltin(DIAMOND, TextFormatting.AQUA.toString(), "ui.mininglevel.diamond");
    addBuiltin(OBSIDIAN, TinkerMaterials.obsidian.getTextColor(), "ui.mininglevel.obsidian");
    addBuiltin(COBALT, TinkerMaterials.cobalt.getTextColor(), "ui.mininglevel.cobalt");
  }

  private static void addBuiltin(int level, String color, String key) {
    builtinColors.put(level, color);
    builtinKeys.put(level, key);
  }
}
