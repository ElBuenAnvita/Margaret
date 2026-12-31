package me.oczi.bukkit.objects.id;

import java.util.concurrent.ThreadLocalRandom;

/**
 * {@link ID} implementation generating random alphanumeric IDs.
 */
public final class ApacheID implements ID {
  private static final char[] ALPHANUMERIC =
      "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz".toCharArray();

  private final int stringSize;
  private String id;

  public ApacheID(int i) {
    this.stringSize = i;
    generateNewId();
  }

  @Override
  public void generateNewId() {
    ThreadLocalRandom random = ThreadLocalRandom.current();
    char[] buffer = new char[stringSize];
    for (int i = 0; i < stringSize; i++) {
      buffer[i] = ALPHANUMERIC[random.nextInt(ALPHANUMERIC.length)];
    }
    this.id = new String(buffer);
  }

  @Override
  public String getID() {
    return id;
  }
}
