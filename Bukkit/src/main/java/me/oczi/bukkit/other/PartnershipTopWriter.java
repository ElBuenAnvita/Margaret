package me.oczi.bukkit.other;

import com.github.benmanes.caffeine.cache.RemovalCause;
import com.github.benmanes.caffeine.cache.RemovalListener;
import me.oczi.bukkit.objects.collections.PartnershipTop;
import me.oczi.bukkit.objects.player.PlayerDataPair;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class PartnershipTopWriter implements RemovalListener<Integer, PlayerDataPair> {
  private final PartnershipTop top;

  public PartnershipTopWriter(PartnershipTop top) {
    this.top = top;
  }

  @Override
  public void onRemoval(@Nullable Integer key,
                        @Nullable PlayerDataPair value,
                        @NotNull RemovalCause cause) {
    top.clearPages();
  }
}
