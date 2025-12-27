/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.configuration.file.YamlConfiguration
 *  org.bukkit.entity.Player
 */
package me.herowarriors.DeathSwap.Database;

import java.io.File;
import java.io.IOException;
import java.util.UUID;
import me.herowarriors.DeathSwap.Main;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;

public class YmlFile {
    Main plugin = (Main)Main.getPlugin(Main.class);

    public void fileCheck(Player player) {
        String playerName = player.getName();
        String playerUuid = player.getUniqueId().toString();
        File userdata = new File(this.plugin.getDataFolder(), String.valueOf(File.separator) + "PlayerDatabase");
        File f = new File(userdata, String.valueOf(File.separator) + playerUuid + ".yml");
        YamlConfiguration playerData = YamlConfiguration.loadConfiguration((File)f);
        if (!f.exists()) {
            try {
                playerData.createSection("Data");
                playerData.set("Data.Name", (Object)playerName);
                playerData.set("Data.UUID", (Object)playerUuid);
                playerData.createSection("Stats");
                playerData.set("Stats.Wins", (Object)0);
                playerData.set("Stats.Deaths", (Object)0);
                playerData.set("Stats.Disconnected", (Object)0);
                playerData.set("Stats.Games", (Object)0);
                playerData.set("Stats.Swaps", (Object)0);
                playerData.set("Stats.Time", (Object)0);
                playerData.save(f);
            }
            catch (IOException exception) {
                exception.printStackTrace();
            }
        }
    }

    public int ReadData(UUID uuid, String data) {
        File userdata = new File(this.plugin.getDataFolder(), String.valueOf(File.separator) + "PlayerDatabase");
        File f = new File(userdata, String.valueOf(File.separator) + uuid + ".yml");
        YamlConfiguration playerData = YamlConfiguration.loadConfiguration((File)f);
        if (!f.exists()) {
            return 0;
        }
        if (!playerData.contains(data)) {
            return 0;
        }
        int Data = (Integer)playerData.get(data);
        return Data;
    }

    public void WriteData(Player player, String data, Object value) {
        if (Main.game.dev.booleanValue()) {
            return;
        }
        String playerName = player.getName();
        String playerUuid = player.getUniqueId().toString();
        File userdata = new File(this.plugin.getDataFolder(), String.valueOf(File.separator) + "PlayerDatabase");
        File f = new File(userdata, String.valueOf(File.separator) + playerUuid + ".yml");
        YamlConfiguration playerData = YamlConfiguration.loadConfiguration((File)f);
        if (!f.exists()) {
            try {
                playerData.createSection("Data");
                playerData.set("Data.Name", (Object)playerName);
                playerData.set("Data.UUID", (Object)playerUuid);
                playerData.createSection("Stats");
                playerData.set("Stats.Wins", (Object)0);
                playerData.set("Stats.Deaths", (Object)0);
                playerData.set("Stats.Disconnected", (Object)0);
                playerData.set("Stats.Games", (Object)0);
                playerData.set("Stats.Swaps", (Object)0);
                playerData.set("Stats.Time", (Object)0);
                playerData.save(f);
            }
            catch (IOException exception) {
                exception.printStackTrace();
            }
        }
        playerData.set(data, value);
        try {
            playerData.save(f);
        }
        catch (IOException exception) {
            exception.printStackTrace();
        }
    }
}
