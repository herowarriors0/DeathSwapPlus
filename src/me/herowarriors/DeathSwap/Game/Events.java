/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.md_5.bungee.api.ChatColor
 *  org.bukkit.Bukkit
 *  org.bukkit.GameMode
 *  org.bukkit.Location
 *  org.bukkit.entity.Player
 *  org.bukkit.event.EventHandler
 *  org.bukkit.event.Listener
 *  org.bukkit.event.entity.PlayerDeathEvent
 *  org.bukkit.event.player.PlayerJoinEvent
 *  org.bukkit.event.player.PlayerQuitEvent
 *  org.bukkit.plugin.Plugin
 *  org.bukkit.scheduler.BukkitScheduler
 *  org.bukkit.scoreboard.ScoreboardManager
 */
package me.herowarriors.DeathSwap.Game;

import me.herowarriors.DeathSwap.Commands.DSReady;
import me.herowarriors.DeathSwap.Database.YmlFile;
import me.herowarriors.DeathSwap.Game.Game;
import me.herowarriors.DeathSwap.Main;
import net.md_5.bungee.api.ChatColor;
import org.bukkit.Bukkit;
import org.bukkit.GameMode;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.PlayerDeathEvent;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.plugin.Plugin;
import org.bukkit.scheduler.BukkitScheduler;
import org.bukkit.scoreboard.ScoreboardManager;

public class Events
implements Listener {
    @EventHandler
    public void onPlayerJoin(PlayerJoinEvent event) {
        Player p = event.getPlayer();
        if (Main.game.State != 0) {
            p.setGameMode(GameMode.SPECTATOR);
        }
    }

    @EventHandler
    public void onPlayerDisconect(PlayerQuitEvent event) {
        Player p = event.getPlayer();
        Game game = Main.game;
        DSReady.Ready.remove(p.getUniqueId());
        if (game.State != 0) {
            if (game.InGame.contains(p.getUniqueId())) {
                YmlFile ymlfile = new YmlFile();
                ymlfile.WriteData(p, "Stats.Disconnected", 1 + ymlfile.ReadData(p.getUniqueId(), "Stats.Disconnected"));
            }
            game.RemovePlayer(p);
            if (Main.GetStringSetting("RandomSpawn").equals("true")) {
                p.teleport(Main.world.getSpawnLocation());
            }
            ScoreboardManager manager = Bukkit.getScoreboardManager();
            p.setScoreboard(manager.getNewScoreboard());
            p.setGameMode(GameMode.SURVIVAL);
        }
    }

    @EventHandler
    public void onPlayerDeath(PlayerDeathEvent event) {
        final Player p = event.getEntity();
        Game game = Main.game;
        final Location l = p.getLocation().clone();
        if (game.State != 0 && game.InGame.contains(p.getUniqueId())) {
            YmlFile ymlfile = new YmlFile();
            ymlfile.WriteData(p, "Stats.Deaths", 1 + ymlfile.ReadData(p.getUniqueId(), "Stats.Deaths"));
        }
        if (game.State != 0) {
            game.RemovePlayer(p);
            p.sendMessage(ChatColor.AQUA + "You can use /dstp <player> to teleport to players!");
            BukkitScheduler scheduler = Bukkit.getServer().getScheduler();
            scheduler.scheduleSyncDelayedTask((Plugin)Main.main, new Runnable(){

                @Override
                public void run() {
                    p.teleport(l);
                }
            }, 2L);
        }
    }
}
