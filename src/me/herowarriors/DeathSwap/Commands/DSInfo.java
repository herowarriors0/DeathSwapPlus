/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.md_5.bungee.api.ChatColor
 *  org.bukkit.command.Command
 *  org.bukkit.command.CommandExecutor
 *  org.bukkit.command.CommandSender
 *  org.bukkit.command.TabCompleter
 *  org.bukkit.command.TabExecutor
 */
package me.herowarriors.DeathSwap.Commands;

import java.util.ArrayList;
import java.util.List;
import me.herowarriors.DeathSwap.Main;
import net.md_5.bungee.api.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;
import org.bukkit.command.TabExecutor;

public class DSInfo
implements TabExecutor {
    private Main plugin;

    public DSInfo(Main plugin) {
        this.plugin = plugin;
        plugin.getCommand("dsinfo").setExecutor((CommandExecutor)this);
        plugin.getCommand("dsinfo").setTabCompleter((TabCompleter)this);
    }

    public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
        sender.sendMessage(ChatColor.GOLD + "Death Swap Info");
        sender.sendMessage(ChatColor.DARK_GREEN + "Creator of plugin: " + ChatColor.GREEN + "bram2323");
        sender.sendMessage(ChatColor.DARK_GREEN + "Original by: " + ChatColor.GREEN + "SethBling");
        sender.sendMessage(ChatColor.DARK_GREEN + "Version: " + ChatColor.GREEN + Main.Version);
        return true;
    }

    public List<String> onTabComplete(CommandSender arg0, Command arg1, String arg2, String[] arg3) {
        ArrayList<String> list = new ArrayList<String>();
        return list;
    }
}
