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
 *  org.bukkit.entity.Player
 */
package me.herowarriors.DeathSwap.Commands;

import java.util.ArrayList;
import java.util.List;
import me.herowarriors.DeathSwap.Game.Game;
import me.herowarriors.DeathSwap.Main;
import net.md_5.bungee.api.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;
import org.bukkit.command.TabExecutor;
import org.bukkit.entity.Player;

public class DSKill
implements TabExecutor {
    private Main plugin;

    public DSKill(Main plugin) {
        this.plugin = plugin;
        plugin.getCommand("dskill").setExecutor((CommandExecutor)this);
        plugin.getCommand("dskill").setTabCompleter((TabCompleter)this);
    }

    public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
        if (!(sender instanceof Player)) {
            sender.sendMessage(ChatColor.RED + "Only player may execute this command");
            return true;
        }
        Player p = (Player)sender;
        Game game = Main.game;
        if (game == null || game.State == 0) {
            p.sendMessage(ChatColor.RED + "Your not in a game!");
            return true;
        }
        p.setHealth(0.0);
        return true;
    }

    public List<String> onTabComplete(CommandSender arg0, Command arg1, String arg2, String[] arg3) {
        ArrayList<String> list = new ArrayList<String>();
        return list;
    }
}
