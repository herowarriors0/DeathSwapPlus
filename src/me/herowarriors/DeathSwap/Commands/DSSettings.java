/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.md_5.bungee.api.ChatColor
 *  org.bukkit.Bukkit
 *  org.bukkit.World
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
import org.bukkit.Bukkit;
import org.bukkit.World;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;
import org.bukkit.command.TabExecutor;

public class DSSettings
implements TabExecutor {
    private Main plugin;

    public DSSettings(Main plugin) {
        this.plugin = plugin;
        plugin.getCommand("dssettings").setExecutor((CommandExecutor)this);
        plugin.getCommand("dssettings").setTabCompleter((TabCompleter)this);
    }

    public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
        if (!sender.hasPermission("ds.settings")) {
            sender.sendMessage(ChatColor.RED + "You do not have permision to use this command!");
            return true;
        }
        if (args.length == 0) {
            sender.sendMessage(ChatColor.RED + "Usage: /dssettings <set,get,help>");
            return true;
        }
        if (args.length == 1 && args[0].equals("help")) {
            sender.sendMessage(ChatColor.GOLD + "'dssettings' help:");
            sender.sendMessage(ChatColor.DARK_GREEN + "... help : " + ChatColor.GREEN + "shows this page");
            sender.sendMessage(ChatColor.DARK_GREEN + "... get : " + ChatColor.GREEN + "sends all the settings with values");
            sender.sendMessage(ChatColor.DARK_GREEN + "... set : " + ChatColor.GREEN + "change a setting");
            sender.sendMessage(ChatColor.DARK_GREEN + "(use '/dssettings help set' for more info)");
        } else if (args.length == 2 && args[0].equals("help")) {
            sender.sendMessage(ChatColor.GOLD + "'dssettings set' help:");
            sender.sendMessage(ChatColor.DARK_GREEN + "... MinTimer : " + ChatColor.GREEN + "Set the minimum amount of time before a swap");
            sender.sendMessage(ChatColor.DARK_GREEN + "... MaxTimer : " + ChatColor.GREEN + "Set the maximum amount of time before a swap");
            sender.sendMessage(ChatColor.DARK_GREEN + "... Warning : " + ChatColor.GREEN + "Set the time you'll get a warning before a swap");
            sender.sendMessage(ChatColor.DARK_GREEN + "... Safe : " + ChatColor.GREEN + "Set the time of invincibility after a swap");
            sender.sendMessage(ChatColor.DARK_GREEN + "... World : " + ChatColor.GREEN + "Set the world where everyone will spawn in at the start");
            sender.sendMessage(ChatColor.DARK_GREEN + "... RandomSpawn : " + ChatColor.GREEN + "Set if everyone teleports to a random location at the start");
            sender.sendMessage(ChatColor.DARK_GREEN + "... KillPearls : " + ChatColor.GREEN + "Set to kill all enderpearls at a swap");
            sender.sendMessage(ChatColor.DARK_GREEN + "... SendChunks : " + ChatColor.GREEN + "Set to send chunks when at a swap (only disable this if you are getting errors!)");
            sender.sendMessage(ChatColor.DARK_GREEN + "... TeleportMode : " + ChatColor.GREEN + "Set the method that will be used when teleporting");
            sender.sendMessage(ChatColor.RED + "Time is measured in ticks! (20 Ticks is 1 second)");
            sender.sendMessage(ChatColor.DARK_GREEN + "(use '/dssettings help set TeleportMode' for more info)");
        } else if (args.length >= 3 && args[0].equals("help")) {
            sender.sendMessage(ChatColor.GOLD + "'dssettings set TeleportMode' help:");
            sender.sendMessage(ChatColor.DARK_GREEN + "... random : " + ChatColor.GREEN + "Players will be teleported to a random player (If it can't find a assortment in 500 trys it wil use the random circle method!)");
            sender.sendMessage(ChatColor.DARK_GREEN + "... circle : " + ChatColor.GREEN + "Players will swap in a random circle thats generated at the start of the game");
            sender.sendMessage(ChatColor.DARK_GREEN + "... random_circle : " + ChatColor.GREEN + "Circle method only the circle will change when a swap occurs");
            sender.sendMessage(ChatColor.DARK_GREEN + "... fixed_circle : " + ChatColor.GREEN + "Circle method only the circle won't change between games");
            sender.sendMessage(ChatColor.DARK_GREEN + "... pairs : " + ChatColor.GREEN + "Players will be teleported in pairs (If there is a uneven amount of players there wil be a 3 player pair)");
        } else if (args.length == 1 || args.length == 2) {
            if (args[0].equals("get")) {
                sender.sendMessage(Main.GetSettings());
            } else if (args[0].equals("set")) {
                sender.sendMessage(ChatColor.RED + "Usage: /dssettings <set> <MinTimer,MaxTimer,Warning,Safe,RandomSpawn,KillPearls,SendChunks,World,TeleportMode> <value> (Time needs to be in ticks!)");
            } else {
                sender.sendMessage(ChatColor.RED + "Usage: /dssettings <set,get,help>");
            }
        } else if (args.length >= 3) {
            if (args[0].equals("get")) {
                sender.sendMessage(Main.GetSettings());
            } else {
                if (args[0].equals("set")) {
                    sender.sendMessage(Main.SetSettings(args[1], args[2]));
                    return true;
                }
                sender.sendMessage(ChatColor.RED + "Usage: /dssettings <set,get,help>");
            }
        }
        return true;
    }

    public List<String> onTabComplete(CommandSender sender, Command cmd, String label, String[] args) {
        ArrayList<String> list = new ArrayList<String>();
        if (args.length == 1) {
            list.add("get");
            list.add("set");
            list.add("help");
        } else if (args.length == 2 && args[0].equals("set")) {
            list.add("MinTimer");
            list.add("MaxTimer");
            list.add("Warning");
            list.add("Safe");
            list.add("World");
            list.add("RandomSpawn");
            list.add("KillPearls");
            list.add("SendChunks");
            list.add("TeleportMode");
        } else if (args.length == 3 && args[0].equals("set") && args[1].equals("MinTimer")) {
            list.add("2400");
        } else if (args.length == 3 && args[0].equals("set") && args[1].equals("MaxTimer")) {
            list.add("6000");
        } else if (args.length == 3 && args[0].equals("set") && args[1].equals("Warning")) {
            list.add("200");
        } else if (args.length == 3 && args[0].equals("set") && args[1].equals("Safe")) {
            list.add("0");
        } else if (args.length == 3 && args[0].equals("set") && args[1].equals("RandomSpawn")) {
            list.add("true");
            list.add("false");
        } else if (args.length == 3 && args[0].equals("set") && args[1].equals("KillPearls")) {
            list.add("true");
            list.add("false");
        } else if (args.length == 3 && args[0].equals("set") && args[1].equals("SendChunks")) {
            list.add("true");
            list.add("false");
        } else if (args.length == 3 && args[0].equals("set") && args[1].equals("World")) {
            for (World world : Bukkit.getServer().getWorlds()) {
                list.add(world.getName());
            }
        } else if (args.length == 3 && args[0].equals("set") && args[1].equals("TeleportMode")) {
            list.add("circle");
            list.add("random");
            list.add("random_circle");
            list.add("fixed_circle");
            list.add("pairs");
        } else if (args.length == 2 && args[0].equals("help")) {
            list.add("set");
        } else if (args.length == 3 && args[0].equals("help")) {
            list.add("TeleportMode");
        }
        return list;
    }
}
