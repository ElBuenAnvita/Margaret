package me.oczi.bukkit.utils;

import org.bukkit.Bukkit;

/**
 * List of Minecraft sound keys used by the plugin.
 * Uses string sound keys for cross-version compatibility (1.12.2 - 1.21.11)
 * without relying on {@link org.bukkit.Sound} enum constants removed/changed in 1.21+.
 */
public enum VersionSound {
  ORB_PICKUP("entity.experience_orb.pickup", "entity.experience_orb.pickup"),
  LEVEL_UP("entity.player.levelup", "entity.player.levelup"),
  BURP("entity.player.burp", "entity.player.burp"),
  NOTE_PLING("block.note.pling", "block.note_block.pling");

  private final String legacyKey;
  private final String modernKey;

  VersionSound(String legacyKey, String modernKey) {
    this.legacyKey = legacyKey;
    this.modernKey = modernKey;
  }

  public String getSoundKey() {
    return getSoundKey(Bukkit.getBukkitVersion());
  }

  public String getSoundKey(String bukkitVersion) {
    return isLegacyVersion(bukkitVersion) ? legacyKey : modernKey;
  }

  static boolean isLegacyVersion(String bukkitVersion) {
    if (bukkitVersion == null || bukkitVersion.isEmpty()) {
      return false;
    }
    String[] parts = bukkitVersion.split("-")[0].split("\\.");
    if (parts.length < 2) {
      return false;
    }
    try {
      int major = Integer.parseInt(parts[0]);
      int minor = Integer.parseInt(parts[1]);
      return major == 1 && minor < 13;
    } catch (NumberFormatException ignored) {
      return false;
    }
  }
}
