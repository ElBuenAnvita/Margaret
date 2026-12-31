package me.oczi.bukkit.utils;

import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.ChatColor;

public enum MargaretColor {

  BASE(NamedTextColor.GRAY),
  RELEVANT(NamedTextColor.DARK_AQUA),
  IRRELEVANT(NamedTextColor.DARK_GRAY),
  IMPORTANT(NamedTextColor.BLUE),
  WARNING(NamedTextColor.RED);

  private final NamedTextColor textColor;

  MargaretColor(NamedTextColor textColor) {
    this.textColor = textColor;
  }

  public NamedTextColor getDefaultTextColor() {
    return textColor;
  }

  public ChatColor getChatColor() {
    return ChatColor.valueOf(textColor.toString().toUpperCase());
  }
}
