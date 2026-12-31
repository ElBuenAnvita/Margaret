package me.oczi.bukkit.listeners;

import me.oczi.bukkit.objects.partnership.Partnership;
import me.oczi.bukkit.objects.player.MargaretPlayer;
import me.oczi.bukkit.utils.MargaretPlayers;
import me.oczi.bukkit.utils.PartnershipPermission;
import me.oczi.bukkit.utils.Partnerships;
import me.oczi.bukkit.utils.settings.PartnershipSetting;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.entity.Projectile;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.player.PlayerInteractEntityEvent;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.projectiles.ProjectileSource;

import java.util.UUID;

public class PlayerListener implements Listener {

  @EventHandler
  public void onPlayerJoin(PlayerJoinEvent e) {
    MargaretPlayers.loadMargaretPlayer(e.getPlayer());
  }

  @EventHandler
  public void onPlayerLeave(PlayerQuitEvent e) {
    MargaretPlayers.closeMargaretPlayer(e.getPlayer());
  }

  @EventHandler
  public void onPlayerInteractEntity(PlayerInteractEntityEvent e) {
    Entity entity = e.getRightClicked();
    if (!(entity instanceof Player)) {
      return;
    }

    Player player1 = e.getPlayer();
    MargaretPlayer margaretPlayer1 = MargaretPlayers
        .getAsMargaretPlayer(player1);
    if (!margaretPlayer1.havePartner()) {
      return;
    }
    if (player1.isSneaking()) {
      return;
    }

    Player player2 = (Player) entity;
    UUID partnerUuid = Partnerships.foundUuidOfPartner(margaretPlayer1);
    UUID uuid = player2.getUniqueId();
    if (!uuid.equals(partnerUuid)) {
      return;
    }
    MargaretPlayer margaretPlayer2 =
        MargaretPlayers.getAsMargaretPlayer(uuid);
    if (margaretPlayer2.isSetting(PartnershipSetting.ALLOW_MOUNT)) {
      if (player2.getPassengers().isEmpty() && player1.getVehicle() == null) {
        player2.addPassenger(player1);
      }
    }
  }

  @EventHandler
  public void onPvp(EntityDamageByEntityEvent e) {
    if (!(e.getEntity() instanceof Player)) {
      return;
    }
    Player attacker = resolveAttacker(e.getDamager());
    if (attacker == null) {
      return;
    }
    Player victim = (Player) e.getEntity();
    MargaretPlayer margaretVictim = MargaretPlayers
        .getAsMargaretPlayer(victim);
    if (!margaretVictim.havePartner()) {
      return;
    }

    UUID partnerUuid = Partnerships.foundUuidOfPartner(margaretVictim);
    if (!attacker.getUniqueId().equals(partnerUuid)) {
      return;
    }

    Partnership partnership = margaretVictim.getPartnership();
    MargaretPlayer margaretAttacker = MargaretPlayers
        .getAsMargaretPlayer(partnerUuid);
    if (margaretAttacker.isEmpty()) {
      return;
    }
    if (shouldCancelPartnerPvp(
        partnership.hasPermission(PartnershipPermission.PVP),
        margaretVictim.isSetting(PartnershipSetting.ALLOW_PVP),
        margaretAttacker.isSetting(PartnershipSetting.ALLOW_PVP))) {
      e.setCancelled(true);
    }
  }

  static Player resolveAttacker(Entity damager) {
    if (damager instanceof Player) {
      return (Player) damager;
    }
    if (damager instanceof Projectile) {
      ProjectileSource shooter = ((Projectile) damager).getShooter();
      if (shooter instanceof Player) {
        return (Player) shooter;
      }
    }
    return null;
  }

  static boolean shouldCancelPartnerPvp(boolean hasPvpPermission,
                                        boolean victimAllowsPvp,
                                        boolean attackerAllowsPvp) {
    return hasPvpPermission && (!victimAllowsPvp || !attackerAllowsPvp);
  }
}
