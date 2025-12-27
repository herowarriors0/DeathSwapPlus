/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.md_5.bungee.api.ChatColor
 *  org.bukkit.Bukkit
 *  org.bukkit.command.Command
 *  org.bukkit.command.CommandExecutor
 *  org.bukkit.command.CommandSender
 *  org.bukkit.command.TabCompleter
 *  org.bukkit.command.TabExecutor
 *  org.bukkit.entity.Player
 */
package me.herowarriors.DeathSwap.Commands;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import me.herowarriors.DeathSwap.Main;
import net.md_5.bungee.api.ChatColor;
import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;
import org.bukkit.command.TabExecutor;
import org.bukkit.entity.Player;

public class DSReady
implements TabExecutor {
    public static List<UUID> Ready = new ArrayList<UUID>();
    private Main plugin;

    public DSReady(Main plugin) {
        this.plugin = plugin;
        plugin.getCommand("dsready").setExecutor((CommandExecutor)this);
        plugin.getCommand("dsready").setTabCompleter((TabCompleter)this);
    }

    public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
        if (!(sender instanceof Player)) {
            sender.sendMessage("Only players may execute this command!");
            return true;
        }
        Player p = (Player)sender;
        if (Main.game.State != 0) {
            p.sendMessage(ChatColor.RED + "A game is still active!");
            return true;
        }
        if (args.length == 0) {
            if (Ready.contains(p.getUniqueId())) {
                Ready.remove(p.getUniqueId());
                Bukkit.broadcastMessage((String)(ChatColor.DARK_RED + p.getName() + ChatColor.RED + " is no longer ready! " + ChatColor.WHITE + "[" + ChatColor.GREEN + Ready.toArray().length + "/" + Bukkit.getOnlinePlayers().toArray().length + ChatColor.WHITE + "]"));
            } else {
                Ready.add(p.getUniqueId());
                Bukkit.broadcastMessage((String)(ChatColor.DARK_GREEN + p.getName() + ChatColor.GREEN + " is ready! " + ChatColor.WHITE + "[" + ChatColor.GREEN + Ready.toArray().length + "/" + Bukkit.getOnlinePlayers().toArray().length + ChatColor.WHITE + "]"));
                if (Ready.toArray().length == Bukkit.getOnlinePlayers().toArray().length) {
                    Bukkit.broadcastMessage((String)(ChatColor.GREEN + "You can start the game with /dsready start"));
                }
            }
        } else if (args[0].equals("get")) {
            if (Ready.contains(p.getUniqueId())) {
                p.sendMessage(ChatColor.GREEN + "You are ready " + ChatColor.WHITE + "[" + ChatColor.GREEN + Ready.toArray().length + "/" + Bukkit.getOnlinePlayers().toArray().length + ChatColor.WHITE + "]");
            } else {
                p.sendMessage(ChatColor.RED + "You are not ready " + ChatColor.WHITE + "[" + ChatColor.GREEN + Ready.toArray().length + "/" + Bukkit.getOnlinePlayers().toArray().length + ChatColor.WHITE + "]");
            }
        } else if (args[0].equals("start")) {
            if (Ready.toArray().length == Bukkit.getOnlinePlayers().toArray().length) {
                Ready.clear();
                Bukkit.broadcastMessage((String)(ChatColor.GOLD + p.getName() + ChatColor.GREEN + " has started the game!"));
                Main.game.Start(false);
            } else {
                p.sendMessage(ChatColor.RED + "Not everyone is ready yet! " + ChatColor.WHITE + "[" + ChatColor.GREEN + Ready.toArray().length + "/" + Bukkit.getOnlinePlayers().toArray().length + ChatColor.WHITE + "]");
            }
        }
        return true;
    }

    public List<String> onTabComplete(CommandSender arg0, Command arg1, String arg2, String[] arg3) {
        ArrayList<String> list = new ArrayList<String>();
        if (arg3.length == 1) {
            list.add("get");
            list.add("start");
        }
        return list;
    }
}
