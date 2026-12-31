package me.oczi.bukkit.other;

import com.github.benmanes.caffeine.cache.RemovalCause;
import com.github.benmanes.caffeine.cache.RemovalListener;
import me.oczi.bukkit.objects.Proposal;
import me.oczi.bukkit.objects.collections.CacheSet;
import me.oczi.bukkit.objects.player.MargaretPlayer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/**
 * {@link RemovalListener} for Proposal {@link CacheSet}.
 */
public class ProposalWriter
    implements RemovalListener<Proposal, Long> {

  @Override
  public void onRemoval(@Nullable Proposal proposal,
                        @Nullable Long value,
                        @NotNull RemovalCause cause) {
    if (proposal != null && !proposal.isEmpty()) {
      MargaretPlayer margaretPlayer = proposal.getSender();
      if (!margaretPlayer.isEmpty()) {
        margaretPlayer.clearCurrentProposal();
      }
    }
  }
}
