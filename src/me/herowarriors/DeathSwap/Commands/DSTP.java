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

public class DSTP
implements TabExecutor {
    private Main plugin;

    public DSTP(Main plugin) {
        this.plugin = plugin;
        plugin.getCommand("dstp").setExecutor((CommandExecutor)this);
        plugin.getCommand("dstp").setTabCompleter((TabCompleter)this);
    }

    public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
        if (!(sender instanceof Player)) {
            sender.sendMessage(ChatColor.RED + "Only player may execute this command");
            return true;
        }
        Player p = (Player)sender;
        if (Main.game.State == 0 || Main.game.InGame.contains(p.getUniqueId())) {
            p.sendMessage(ChatColor.RED + "Your not a spectator!");
            return true;
        }
        if (args.length == 0) {
            p.sendMessage(ChatColor.RED + "Usage: /dstp <player>");
            return true;
        }
        Player t = Bukkit.getPlayer((String)args[0]);
        if (t == null) {
            p.sendMessage(ChatColor.RED + args[0] + " is not online!");
        } else {
            p.teleport(t.getLocation());
            p.sendMessage(ChatColor.GREEN + "Teleported to: " + args[0]);
        }
        return true;
    }

    public List<String> onTabComplete(CommandSender sender, Command arg1, String arg2, String[] arg3) {
        ArrayList<String> list = new ArrayList<String>();
        if (arg3.length == 1) {
            for (UUID t : Main.game.InGame) {
                list.add(Bukkit.getPlayer((UUID)t).getName());
            }
        }
        return list;
    }
}
