/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.md_5.bungee.api.ChatColor
 *  org.bukkit.Bukkit
 *  org.bukkit.World
 *  org.bukkit.configuration.file.FileConfiguration
 *  org.bukkit.event.Listener
 *  org.bukkit.plugin.Plugin
 *  org.bukkit.plugin.PluginDescriptionFile
 *  org.bukkit.plugin.java.JavaPlugin
 */
package me.herowarriors.DeathSwap;

import me.herowarriors.DeathSwap.Commands.DSInfo;
import me.herowarriors.DeathSwap.Commands.DSKill;
import me.herowarriors.DeathSwap.Commands.DSReady;
import me.herowarriors.DeathSwap.Commands.DSSettings;
import me.herowarriors.DeathSwap.Commands.DSStart;
import me.herowarriors.DeathSwap.Commands.DSStats;
import me.herowarriors.DeathSwap.Commands.DSStop;
import me.herowarriors.DeathSwap.Commands.DSTP;
import me.herowarriors.DeathSwap.Game.Events;
import me.herowarriors.DeathSwap.Game.Game;
import net.md_5.bungee.api.ChatColor;
import org.bukkit.Bukkit;
import org.bukkit.World;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.event.Listener;
import org.bukkit.plugin.Plugin;
import org.bukkit.plugin.PluginDescriptionFile;
import org.bukkit.plugin.java.JavaPlugin;

public class Main
extends JavaPlugin {
    static FileConfiguration config;
    public static World world;
    public static World mainWorld;
    public static String Version;
    public static Main main;
    public static Game game;

    public void onEnable() {
        game = new Game();
        main = this;
        new DSSettings(this);
        new DSStart(this);
        new DSStop(this);
        new DSInfo(this);
        new DSReady(this);
        new DSKill(this);
        new DSTP(this);
        new DSStats(this);
        world = (World)this.getServer().getWorlds().get(0);
        mainWorld = (World)this.getServer().getWorlds().get(0);
        config = this.getConfig();
        config.addDefault("MinTimer", (Object)2400);
        config.addDefault("MaxTimer", (Object)6000);
        config.addDefault("Warning", (Object)200);
        config.addDefault("Safe", (Object)0);
        config.addDefault("TeleportMode", (Object)"random");
        config.addDefault("RandomSpawn", (Object)"true");
        config.addDefault("KillPearls", (Object)"true");
        config.addDefault("SendChunks", (Object)"true");
        config.addDefault("World", (Object)world.getName());
        config.addDefault("Language", (Object)"en");
        config.addDefault("GiveWaterBucket", (Object)"true");
        config.addDefault("GiveFood", (Object)"true");
        config.options().copyDefaults(true);
        this.saveConfig();
        String configLang = config.getString("Language", "en");
        if (configLang == null || (!configLang.equals("en") && !configLang.equals("hu") && !configLang.equals("de") && !configLang.equals("es"))) {
            System.out.println("[DeathSwapPlus] Invalid language '" + configLang + "' in config, defaulting to 'en'");
            configLang = "en";
            config.set("Language", (Object)"en");
            this.saveConfig();
        }
        Lang.setLanguage(configLang);
        System.out.println("[DeathSwapPlus] Language set to: " + configLang + " (current: " + Lang.getCurrentLanguage() + ")");
        PluginDescriptionFile pdf = this.getDescription();
        Version = pdf.getVersion();
        this.getServer().getPluginManager().registerEvents((Listener)new Events(), (Plugin)this);
        System.out.println("[DeathSwapPlus] Enabled plugin!");
    }

    public void onDisable() {
        config.options().copyDefaults(true);
        this.saveConfig();
    }

    public static String SetSettings(String Setting, String Value) {
        if (Setting.equals("MinTimer") || Setting.equals("MaxTimer") || Setting.equals("Warning") || Setting.equals("Safe")) {
            int Number2;
            try {
                Number2 = Integer.parseInt(Value);
            }
            catch (NumberFormatException e) {
                return ChatColor.RED + Lang.get("error.not_number");
            }
            if (Setting.equals("MinTimer") && (Number2 > (Integer)config.get("MaxTimer") || Number2 < 1)) {
                return ChatColor.RED + Lang.get("error.min_timer");
            }
            if (Setting.equals("MaxTimer") && (Number2 < (Integer)config.get("MinTimer") || Number2 < 1)) {
                return ChatColor.RED + Lang.get("error.max_timer");
            }
            if (Number2 < 0) {
                return ChatColor.RED + Setting + Lang.get("error.less_than_zero");
            }
            float Seconds = (float)Number2 / 20.0f;
            config.set(Setting, (Object)Number2);
            return ChatColor.GREEN + Lang.get("settings.changed") + Setting + Lang.get("settings.changed_to") + Seconds + Lang.get("settings.seconds");
        }
        if (Setting.equals("TeleportMode")) {
            if (Value.equals("random") || Value.equals("circle") || Value.equals("random_circle") || Value.equals("fixed_circle") || Value.equals("pairs")) {
                config.set(Setting, (Object)Value);
                if (Value.equals("pairs") && Main.game.State == 1) {
                    game.MakePairs();
                }
                return ChatColor.GREEN + Lang.get("settings.changed") + Setting + Lang.get("settings.changed_to") + Value;
            }
            return ChatColor.RED + Lang.get("usage.teleport_mode");
        }
        if (Setting.equals("Language")) {
            if (Value.equals("en") || Value.equals("hu") || Value.equals("de") || Value.equals("es")) {
                config.set(Setting, (Object)Value);
                main.saveConfig();
                Lang.setLanguage(Value);
                System.out.println("[DeathSwapPlus] Language changed to: " + Value + " (current: " + Lang.getCurrentLanguage() + ")");
                return ChatColor.GREEN + Lang.get("settings.changed") + Setting + Lang.get("settings.changed_to") + Value;
            }
            return ChatColor.RED + Lang.get("usage.language");
        }
        if (Setting.equals("RandomSpawn") || Setting.equals("KillPearls") || Setting.equals("SendChunks") || Setting.equals("GiveWaterBucket") || Setting.equals("GiveFood")) {
            if (Value.equals("true") || Value.equals("false")) {
                config.set(Setting, (Object)Value);
                return ChatColor.GREEN + Lang.get("settings.changed") + Setting + Lang.get("settings.changed_to") + Value;
            }
            return ChatColor.RED + Lang.get("usage.boolean") + Setting + " <true, false>";
        }
        if (Setting.equals("World")) {
            config.set(Setting, (Object)Value);
            Boolean exist = false;
            for (World world : Bukkit.getServer().getWorlds()) {
                if (!world.getName().equals(Value)) continue;
                exist = true;
            }
            if (!exist.booleanValue()) {
                return ChatColor.RED + Lang.get("error.world_not_found") + Value + Lang.get("error.world_warning");
            }
            return ChatColor.GREEN + Lang.get("settings.changed") + Setting + Lang.get("settings.changed_to") + Value;
        }
        return ChatColor.RED + Lang.get("usage.settings");
    }

    public static String GetSettings() {
        String Config = "MinTimer: " + config.get("MinTimer") + ", MaxTimer: " + config.get("MaxTimer") + ", Warning: " + config.get("Warning") + ", Safe: " + config.get("Safe") + ", TeleportMode: " + config.get("TeleportMode") + ", RandomSpawn: " + config.get("RandomSpawn") + ", World: " + config.get("World") + ", KillPearls: " + config.get("KillPearls") + ", SendChunks: " + config.get("SendChunks") + ", Language: " + config.get("Language") + ", GiveWaterBucket: " + config.get("GiveWaterBucket") + ", GiveFood: " + config.get("GiveFood");
        return Config;
    }

    public static String GetSettings2() {
        String Config = Lang.get("settings.swap_between") + ChatColor.GREEN + (float)((Integer)config.get("MinTimer")).intValue() / 20.0f + ChatColor.WHITE + Lang.get("settings.and") + ChatColor.GREEN + (float)((Integer)config.get("MaxTimer")).intValue() / 20.0f + ChatColor.WHITE + Lang.get("settings.seconds") + "\n" + Lang.get("settings.warning") + ChatColor.GREEN + (float)((Integer)config.get("Warning")).intValue() / 20.0f + ChatColor.WHITE + Lang.get("settings.before_swap") + "\n" + Lang.get("settings.safe") + ChatColor.GREEN + (float)((Integer)config.get("Safe")).intValue() / 20.0f + ChatColor.WHITE + Lang.get("settings.invincible") + "\n" + Lang.get("settings.teleport_method") + ChatColor.GREEN + config.get("TeleportMode") + ChatColor.WHITE + Lang.get("settings.method");
        return Config;
    }

    public static int GetSetting(String Setting) {
        if (Setting.equals("TeleportMode")) {
            if ("random".equals(config.get(Setting))) {
                return 0;
            }
            if ("circle".equals(config.get(Setting))) {
                return 1;
            }
            if ("random_circle".equals(config.get(Setting))) {
                return 2;
            }
            if ("fixed_circle".equals(config.get(Setting))) {
                return 3;
            }
            if ("pairs".equals(config.get(Setting))) {
                return 4;
            }
        }
        return (Integer)config.get(Setting);
    }

    public static String GetStringSetting(String Setting) {
        return config.getString(Setting);
    }
}
