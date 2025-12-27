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

public class DSStop
implements TabExecutor {
    private Main plugin;

    public DSStop(Main plugin) {
        this.plugin = plugin;
        plugin.getCommand("dsstop").setExecutor((CommandExecutor)this);
        plugin.getCommand("dsstop").setTabCompleter((TabCompleter)this);
    }

    public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
        if (!sender.hasPermission("ds.stop")) {
            sender.sendMessage(ChatColor.RED + "You do not have permision to use this command!");
            return true;
        }
        if (Main.game.State != 1) {
            sender.sendMessage(ChatColor.RED + "There is no game active!");
            return true;
        }
        Main.game.Stop();
        return true;
    }

    public List<String> onTabComplete(CommandSender arg0, Command arg1, String arg2, String[] arg3) {
        ArrayList<String> list = new ArrayList<String>();
        return list;
    }
}
