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

public class DSStart
implements TabExecutor {
    private Main plugin;

    public DSStart(Main plugin) {
        this.plugin = plugin;
        plugin.getCommand("dsstart").setExecutor((CommandExecutor)this);
        plugin.getCommand("dsstart").setTabCompleter((TabCompleter)this);
    }

    public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
        if (!sender.hasPermission("ds.start")) {
            sender.sendMessage(ChatColor.RED + "You do not have permision to use this command!");
            return true;
        }
        if (Main.game.State != 0) {
            sender.sendMessage(ChatColor.RED + "A game is still active!");
            return true;
        }
        Boolean dev = args.length == 1 && args[0].equals("true");
        Main.game.Start(dev);
        return true;
    }

    public List<String> onTabComplete(CommandSender arg0, Command arg1, String arg2, String[] arg3) {
        ArrayList<String> list = new ArrayList<String>();
        return list;
    }
}
