package me.oczi.bukkit;

import me.oczi.bukkit.listeners.PlayerListener;
import me.oczi.bukkit.objects.id.ApacheID;
import me.oczi.bukkit.utils.BukkitUtils;
import me.oczi.bukkit.utils.VersionSound;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Method;

import static org.junit.jupiter.api.Assertions.*;

class MargaretPhase1Test {

  @Test
  void apacheIdGeneratesAlphanumericIdsOfExpectedLength() {
    ApacheID id = new ApacheID(12);
    String first = id.getID();
    assertNotNull(first);
    assertEquals(12, first.length());
    assertTrue(first.matches("[0-9A-Za-z]{12}"));

    id.generateNewId();
    assertEquals(12, id.getID().length());
    assertTrue(id.getID().matches("[0-9A-Za-z]{12}"));
  }

  @Test
  void versionSoundResolvesKeysFor112And121() {
    assertEquals("block.note.pling", VersionSound.NOTE_PLING.getSoundKey("1.12.2-R0.1-SNAPSHOT"));
    assertEquals("block.note_block.pling", VersionSound.NOTE_PLING.getSoundKey("1.13.2-R0.1-SNAPSHOT"));
    assertEquals("block.note_block.pling", VersionSound.NOTE_PLING.getSoundKey("1.21.11-R0.1-SNAPSHOT"));
    assertEquals("entity.player.levelup", VersionSound.LEVEL_UP.getSoundKey("1.12.2-R0.1-SNAPSHOT"));
    assertEquals("entity.player.levelup", VersionSound.LEVEL_UP.getSoundKey("1.21.11-R0.1-SNAPSHOT"));
  }

  @Test
  void bukkitUtilsValidatesNamedColors() {
    assertTrue(BukkitUtils.isChatColor("gray"));
    assertTrue(BukkitUtils.isChatColor("DARK_AQUA"));
    assertFalse(BukkitUtils.isChatColor("not_a_real_color"));
    assertFalse(BukkitUtils.isChatColor(null));
  }

  @Test
  void partnerPvpLogicCancelsOnlyWhenPermittedAndDisabledByEitherPartner() throws Exception {
    Method method = PlayerListener.class.getDeclaredMethod(
        "shouldCancelPartnerPvp", boolean.class, boolean.class, boolean.class);
    method.setAccessible(true);

    // Partnership has PVP toggle permission
    assertFalse((Boolean) method.invoke(null, true, true, true));
    assertTrue((Boolean) method.invoke(null, true, false, true));
    assertTrue((Boolean) method.invoke(null, true, true, false));
    assertTrue((Boolean) method.invoke(null, true, false, false));

    // Partnership does NOT have PVP toggle permission
    assertFalse((Boolean) method.invoke(null, false, false, false));
  }
}
