/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.netty.util.internal.ThreadLocalRandom
 *  net.md_5.bungee.api.ChatColor
 *  net.md_5.bungee.api.ChatMessageType
 *  net.md_5.bungee.api.chat.TextComponent
 *  org.bukkit.Bukkit
 *  org.bukkit.Chunk
 *  org.bukkit.GameMode
 *  org.bukkit.GameRule
 *  org.bukkit.Location
 *  org.bukkit.Sound
 *  org.bukkit.World
 *  org.bukkit.command.CommandSender
 *  org.bukkit.command.ConsoleCommandSender
 *  org.bukkit.entity.Entity
 *  org.bukkit.entity.EntityType
 *  org.bukkit.entity.Player
 *  org.bukkit.plugin.Plugin
 *  org.bukkit.potion.PotionEffect
 *  org.bukkit.potion.PotionEffectType
 *  org.bukkit.scheduler.BukkitScheduler
 *  org.bukkit.scoreboard.DisplaySlot
 *  org.bukkit.scoreboard.Objective
 *  org.bukkit.scoreboard.RenderType
 *  org.bukkit.scoreboard.Scoreboard
 *  org.bukkit.scoreboard.ScoreboardManager
 *  org.bukkit.util.Vector
 */
package me.herowarriors.DeathSwap.Game;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Random;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import me.herowarriors.DeathSwap.Database.YmlFile;
import me.herowarriors.DeathSwap.Lang;
import me.herowarriors.DeathSwap.Main;
import net.md_5.bungee.api.ChatColor;
import net.md_5.bungee.api.ChatMessageType;
import net.md_5.bungee.api.chat.TextComponent;
import org.bukkit.Bukkit;
import org.bukkit.Chunk;
import org.bukkit.GameMode;
import org.bukkit.GameRule;
import org.bukkit.Location;
import org.bukkit.Sound;
import org.bukkit.World;
import org.bukkit.command.CommandSender;
import org.bukkit.command.ConsoleCommandSender;
import org.bukkit.entity.Entity;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import org.bukkit.scheduler.BukkitScheduler;
import org.bukkit.scoreboard.DisplaySlot;
import org.bukkit.scoreboard.Objective;
import org.bukkit.scoreboard.RenderType;
import org.bukkit.scoreboard.Scoreboard;
import org.bukkit.scoreboard.ScoreboardManager;
import org.bukkit.util.Vector;

public class Game {
    Objective objective;
    public World world;
    public static HashMap<UUID, Location> Locations = new HashMap();
    public List<UUID> InGame = new ArrayList<UUID>();
    public List<UUID> RandomTP = new ArrayList<UUID>();
    public List<Location> RandomLoc = new ArrayList<Location>();
    public List<UUID[]> Pairs = new ArrayList<UUID[]>();
    public int State = 0;
    int Try = 0;
    int Trys = 0;
    Boolean TrySucces;
    public Boolean dev;
    int TotalTimer = 0;
    private List<ChunkLoadTask> chunkLoadQueue = new ArrayList<>();
    private int chunksLoadedThisTick = 0;
    private static final int MAX_CHUNKS_PER_TICK = 10;
    int MainTimer = 0;
    int Timer = 0;
    int Seconds = 0;
    int Minutes = 0;
    int UntilSwap = 0;
    int TotalSwap = 0;

    public void Start(Boolean devv) {
        this.dev = devv;
        if (this.State != 0) {
            return;
        }
        if (!(Bukkit.getOnlinePlayers().size() > 1 || this.dev.booleanValue() && Bukkit.getOnlinePlayers().size() > 0)) {
            Bukkit.broadcastMessage((String)(ChatColor.RED + Lang.get("game.min_players")));
            return;
        }
        this.world = Bukkit.getServer().getWorld(Main.GetStringSetting("World"));
        if (this.world == null) {
            this.world = (World)Bukkit.getServer().getWorlds().get(0);
        }
        Bukkit.broadcastMessage((String)Lang.get("game.starting"));
        this.world.setTime(0L);
        this.InGame.clear();
        Locations.clear();
        ScoreboardManager manager = Bukkit.getScoreboardManager();
        Scoreboard board = manager.getMainScoreboard();
        if (board.getObjective("showhealth") != null) {
            board.getObjective("showhealth").unregister();
        }
        this.objective = board.registerNewObjective("showhealth", "health", "Health");
        this.objective.setDisplaySlot(DisplaySlot.PLAYER_LIST);
        this.objective.setRenderType(RenderType.HEARTS);
        for (Player p : Bukkit.getOnlinePlayers()) {
            this.InGame.add(p.getUniqueId());
            p.setGameMode(GameMode.SURVIVAL);
            p.getInventory().clear();
            
            // Give starting items based on config
            if (Main.GetStringSetting("GiveFood").equals("true")) {
                p.getInventory().addItem(new org.bukkit.inventory.ItemStack(org.bukkit.Material.COOKED_PORKCHOP, 20));
            }
            if (Main.GetStringSetting("GiveWaterBucket").equals("true")) {
                p.getInventory().addItem(new org.bukkit.inventory.ItemStack(org.bukkit.Material.WATER_BUCKET, 1));
            }
            
            for (PotionEffect effect : p.getActivePotionEffects()) {
                p.removePotionEffect(effect.getType());
            }
            p.addPotionEffect(new PotionEffect(PotionEffectType.RESISTANCE, Main.GetSetting("Safe"), 255));
            if (Main.GetStringSetting("RandomSpawn").equals("true")) {
                p.teleport(this.world.getSpawnLocation());
            }
            p.setHealth(19.0);
            p.setSaturation(20.0f);
            p.setFoodLevel(20);
            p.setFallDistance(0.0f);
            p.setExp(0.0f);
            p.setLevel(0);
            p.setFireTicks(0);
            YmlFile ymlfile = new YmlFile();
            ymlfile.WriteData(p, "Stats.Games", 1 + ymlfile.ReadData(p.getUniqueId(), "Stats.Games"));
        }
        if (Main.GetSetting("TeleportMode") == 4) {
            this.MakePairs();
        }
        for (World w : Bukkit.getWorlds()) {
            for (Entity e : w.getEntities()) {
                if (e.getType() != EntityType.ENDER_PEARL) continue;
                e.remove();
            }
            w.setGameRule(GameRule.SEND_COMMAND_FEEDBACK, false);
        }
        if (Main.GetSetting("TeleportMode") != 3) {
            Collections.shuffle(this.InGame);
        }
        Random rand = new Random();
        this.UntilSwap = rand.nextInt(Main.GetSetting("MaxTimer") + 1 - Main.GetSetting("MinTimer")) + Main.GetSetting("MinTimer");
        this.TotalTimer = 0;
        this.Timer = 0;
        this.Seconds = 0;
        this.Minutes = 0;
        this.MainTimer = 0;
        this.Trys = 0;
        this.TotalSwap = 0;
        ConsoleCommandSender console = Bukkit.getServer().getConsoleSender();
        Bukkit.getServer().dispatchCommand((CommandSender)console, String.format("advancement %s %s %s", "revoke", "@a", "everything"));
        if (Main.GetStringSetting("RandomSpawn").equals("true")) {
            for (Player p : Bukkit.getOnlinePlayers()) {
                p.teleport(this.GetRandomLocation(this.world));
            }
        }
        for (World w : Bukkit.getWorlds()) {
            w.setGameRule(GameRule.SEND_COMMAND_FEEDBACK, true);
            w.setGameRule(GameRule.DO_IMMEDIATE_RESPAWN, true);
        }
        
        // Queue chunks for gradual loading - prevents server freeze
        chunkLoadQueue.clear();
        for (Player p : Bukkit.getOnlinePlayers()) {
            Chunk ch = p.getLocation().getChunk();
            for (int i = -2; i < 3; i++) {
                for (int j = -2; j < 3; j++) {
                    chunkLoadQueue.add(new ChunkLoadTask(ch.getWorld(), ch.getX() + i, ch.getZ() + j));
                }
            }
        }
        Locations.put(UUID.randomUUID(), new Location(world, 0, 0, 0)); // Trigger chunk loading phase
        Bukkit.broadcastMessage((String)(ChatColor.GREEN + Lang.get("game.created_by") + ChatColor.GOLD + Lang.get("game.idea_by") + ChatColor.GREEN + "\n" + ChatColor.WHITE + Main.GetSettings2() + ChatColor.GOLD + "\n" + Lang.get("game.good_luck")));
        String devm = "";
        Boolean first = true;
        for (UUID uuid : this.InGame) {
            if (!first.booleanValue()) {
                devm = String.valueOf(devm) + ", ";
            }
            devm = String.valueOf(devm) + Bukkit.getPlayer((UUID)uuid).getName();
            first = false;
        }
        for (Player p : Bukkit.getOnlinePlayers()) {
            if (!p.isOp() || !this.dev.booleanValue()) continue;
            p.sendMessage(ChatColor.DARK_GREEN + Lang.get("game.next_teleport") + devm);
        }
        this.State = 1;
        this.Ticker();
    }

    public void Stop() {
        if (this.State < 1) {
            return;
        }
        if (this.InGame.size() == 1) {
            Player tt = Bukkit.getPlayer((UUID)this.InGame.get(0));
            Bukkit.broadcastMessage((String)(ChatColor.GOLD + tt.getName() + ChatColor.RESET + ChatColor.GREEN + Lang.get("game.won")));
            for (Player t : Bukkit.getOnlinePlayers()) {
                if (Main.GetStringSetting("RandomSpawn").equals("true")) {
                    t.teleport(this.world.getSpawnLocation());
                }
                if (!t.getUniqueId().equals(tt.getUniqueId())) {
                    t.teleport(this.world.getSpawnLocation());
                    t.sendTitle(ChatColor.GOLD + tt.getName() + ChatColor.RESET + ChatColor.GREEN + Lang.get("game.won"), ChatColor.DARK_RED + Lang.get("game.you_lost"), 10, 80, 10);
                    t.playSound(t.getLocation(), Sound.ENTITY_ENDER_DRAGON_GROWL, 1.0f, 1.0f);
                    continue;
                }
                t.sendTitle(ChatColor.GOLD + Lang.get("game.you_won"), ChatColor.DARK_GREEN + Lang.get("game.nice_work"), 10, 80, 10);
                t.playSound(t.getLocation(), Sound.UI_TOAST_CHALLENGE_COMPLETE, 1.0f, 1.0f);
                YmlFile ymlfile = new YmlFile();
                ymlfile.WriteData(t, "Stats.Wins", 1 + ymlfile.ReadData(t.getUniqueId(), "Stats.Wins"));
                ymlfile.WriteData(t, "Stats.Time", ymlfile.ReadData(t.getUniqueId(), "Stats.Time") + this.TotalTimer);
            }
        } else {
            for (Player p : Bukkit.getOnlinePlayers()) {
                p.teleport(this.world.getSpawnLocation());
                p.playSound(p.getLocation(), Sound.ENTITY_ENDER_DRAGON_GROWL, 1.0f, 1.0f);
                YmlFile ymlfile = new YmlFile();
                ymlfile.WriteData(p, "Stats.Disconnected", 1 + ymlfile.ReadData(p.getUniqueId(), "Stats.Disconnected"));
            }
            Bukkit.broadcastMessage((String)Lang.get("game.stopped"));
        }
        ScoreboardManager manager = Bukkit.getScoreboardManager();
        this.objective.unregister();
        for (Player p : Bukkit.getOnlinePlayers()) {
            p.setGameMode(GameMode.SURVIVAL);
            p.setFallDistance(0.0f);
            p.setHealth(19.0);
            p.setSaturation(20.0f);
            p.setFoodLevel(20);
            p.setFireTicks(0);
            p.setScoreboard(manager.getMainScoreboard());
        }
        for (World w : Bukkit.getWorlds()) {
            for (Entity e : w.getEntities()) {
                if (e.getType() != EntityType.ENDER_PEARL) continue;
                e.remove();
            }
        }
        this.InGame.clear();
        this.State = 0;
    }

    public void RemovePlayer(Player p) {
        if (this.State != 1 || !this.InGame.contains(p.getUniqueId())) {
            return;
        }
        p.setGameMode(GameMode.SPECTATOR);
        p.setFireTicks(0);
        this.InGame.remove(p.getUniqueId());
        Bukkit.broadcastMessage((String)(ChatColor.DARK_RED + p.getName() + ChatColor.RED + " kiesett! " + ChatColor.DARK_GREEN + this.InGame.size() + ChatColor.GREEN + " maradt!"));
        p.getWorld().strikeLightningEffect(p.getLocation());
        YmlFile ymlfile = new YmlFile();
        ymlfile.WriteData(p, "Stats.Time", ymlfile.ReadData(p.getUniqueId(), "Stats.Time") + this.TotalTimer);
        if (Main.GetSetting("TeleportMode") == 4) {
            this.UpdatePairs(p.getUniqueId());
        }
        if (this.InGame.size() <= 1) {
            this.State = 2;
        }
    }

    public void MakePairs() {
        Player p2;
        Player p1;
        if (this.InGame.size() < 2) {
            return;
        }
        this.Pairs.clear();
        this.RandomTP.clear();
        this.RandomTP.addAll(this.InGame);
        Collections.shuffle(this.RandomTP);
        if (this.RandomTP.size() % 2 != 0) {
            this.Pairs.add(new UUID[]{this.RandomTP.get(this.RandomTP.size() - 1), this.RandomTP.get(this.RandomTP.size() - 2), this.RandomTP.get(this.RandomTP.size() - 3)});
            p1 = Bukkit.getPlayer((UUID)this.RandomTP.get(this.RandomTP.size() - 1));
            p2 = Bukkit.getPlayer((UUID)this.RandomTP.get(this.RandomTP.size() - 2));
            Player p3 = Bukkit.getPlayer((UUID)this.RandomTP.get(this.RandomTP.size() - 3));
            p1.sendMessage(ChatColor.GREEN + Lang.get("game.your_pair") + " " + ChatColor.GOLD + p3.getName() + ChatColor.GREEN + " --> " + ChatColor.GOLD + p1.getName() + ChatColor.GREEN + " --> " + ChatColor.GOLD + p2.getName());
            p2.sendMessage(ChatColor.GREEN + Lang.get("game.your_pair") + " " + ChatColor.GOLD + p1.getName() + ChatColor.GREEN + " --> " + ChatColor.GOLD + p2.getName() + ChatColor.GREEN + " --> " + ChatColor.GOLD + p3.getName());
            p3.sendMessage(ChatColor.GREEN + Lang.get("game.your_pair") + " " + ChatColor.GOLD + p2.getName() + ChatColor.GREEN + " --> " + ChatColor.GOLD + p3.getName() + ChatColor.GREEN + " --> " + ChatColor.GOLD + p1.getName());
            int Size = this.RandomTP.size();
            this.RandomTP.remove(Size - 1);
            this.RandomTP.remove(Size - 2);
            this.RandomTP.remove(Size - 3);
        }
        while (this.RandomTP.size() >= 2) {
            this.Pairs.add(new UUID[]{this.RandomTP.get(this.RandomTP.size() - 1), this.RandomTP.get(this.RandomTP.size() - 2)});
            p1 = Bukkit.getPlayer((UUID)this.RandomTP.get(this.RandomTP.size() - 1));
            p2 = Bukkit.getPlayer((UUID)this.RandomTP.get(this.RandomTP.size() - 2));
            p1.sendMessage(ChatColor.GREEN + Lang.get("game.your_pair") + " " + ChatColor.GOLD + p1.getName() + ChatColor.GREEN + " <--> " + ChatColor.GOLD + p2.getName());
            p2.sendMessage(ChatColor.GREEN + Lang.get("game.your_pair") + " " + ChatColor.GOLD + p2.getName() + ChatColor.GREEN + " <--> " + ChatColor.GOLD + p1.getName());
            int Size = this.RandomTP.size();
            this.RandomTP.remove(Size - 1);
            this.RandomTP.remove(Size - 2);
        }
        for (Player p : Bukkit.getOnlinePlayers()) {
            if ((!p.isOp() || !this.dev.booleanValue()) && this.InGame.contains(p.getUniqueId())) continue;
            this.ShowPairs(p);
        }
    }

    public void ShowPairs(Player p) {
        if (this.InGame.size() < 2) {
            p.sendMessage(ChatColor.RED + Lang.get("game.no_pairs"));
            return;
        }
        p.sendMessage(ChatColor.DARK_GREEN + Lang.get("game.pairs_title"));
        for (UUID[] uuids : this.Pairs) {
            Player p1 = Bukkit.getPlayer((UUID)uuids[0]);
            Player p2 = Bukkit.getPlayer((UUID)uuids[1]);
            if (uuids.length == 2) {
                p.sendMessage(ChatColor.GOLD + p1.getName() + ChatColor.GREEN + " <--> " + ChatColor.GOLD + p2.getName());
                continue;
            }
            Player p3 = Bukkit.getPlayer((UUID)uuids[2]);
            p.sendMessage(ChatColor.GOLD + p1.getName() + ChatColor.GREEN + " --> " + ChatColor.GOLD + p2.getName() + ChatColor.GREEN + " --> " + ChatColor.GOLD + p3.getName());
        }
    }

    public void Teleport0() {
        this.RandomTP.clear();
        this.RandomTP.addAll(this.InGame);
        this.Try = 0;
        this.TrySucces = true;
        this.Teleport00();
        if (!this.TrySucces.booleanValue()) {
            Collections.shuffle(this.InGame);
            this.Teleport1();
            return;
        }
        // Preload chunks before teleporting to reduce lag
        for (int i = 0; i < this.InGame.size(); i++) {
            Location loc = this.RandomLoc.get(i);
            if (loc != null) {
                loc.getChunk().load(true);
            }
        }
        for (UUID uuid : this.InGame) {
            Player p = Bukkit.getPlayer((UUID)uuid);
            Player t = Bukkit.getPlayer((UUID)this.RandomTP.get(this.InGame.indexOf(uuid)));
            p.teleport(this.RandomLoc.get(this.InGame.indexOf(uuid)));
            p.sendMessage(ChatColor.GREEN + Lang.get("game.teleported_to") + ChatColor.GOLD + t.getName());
            p.playSound(p.getLocation(), Sound.ENTITY_ENDERMAN_TELEPORT, 1.0f, 1.0f);
            p.addPotionEffect(new PotionEffect(PotionEffectType.RESISTANCE, Main.GetSetting("Safe"), 255));
        }
    }

    public void Teleport00() {
        ++this.Try;
        if (this.Try == 500) {
            ++this.Trys;
            for (Player p : Bukkit.getOnlinePlayers()) {
                if (!p.isOp() || !this.dev.booleanValue()) continue;
                p.sendMessage(ChatColor.DARK_RED + Lang.get("game.random_failed") + " " + this.Try + " " + Lang.get("game.tries"));
                if (this.Trys != 10) continue;
                p.sendMessage(ChatColor.DARK_RED + Lang.get("game.happened_10_times"));
            }
            this.TrySucces = false;
            return;
        }
        this.RandomLoc.clear();
        Collections.shuffle(this.RandomTP);
        for (UUID uuid : this.InGame) {
            if (uuid.equals(this.RandomTP.get(this.InGame.indexOf(uuid)))) {
                this.Teleport00();
            }
            Player t = Bukkit.getPlayer((UUID)this.RandomTP.get(this.InGame.indexOf(uuid)));
            this.RandomLoc.add(t.getLocation());
        }
    }

    public void Teleport1() {
        Location location = null;
        String name = "";
        // Preload chunks before teleporting to reduce lag
        for (int i = 0; i < this.InGame.size(); i++) {
            UUID targetUuid = this.InGame.get((i + 1) % this.InGame.size());
            Player targetPlayer = Bukkit.getPlayer(targetUuid);
            if (targetPlayer != null) {
                targetPlayer.getLocation().getChunk().load(true);
            }
        }
        for (UUID uuid : this.InGame) {
            Player p = Bukkit.getPlayer((UUID)uuid);
            if (this.InGame.indexOf(uuid) == 0) {
                location = p.getLocation();
                name = p.getName();
            }
            if (this.InGame.indexOf(uuid) + 1 == this.InGame.size()) {
                p.teleport(location);
                p.sendMessage(ChatColor.GREEN + Lang.get("game.teleported_to") + ChatColor.GOLD + name);
                p.playSound(p.getLocation(), Sound.ENTITY_ENDERMAN_TELEPORT, 1.0f, 1.0f);
                p.addPotionEffect(new PotionEffect(PotionEffectType.RESISTANCE, Main.GetSetting("Safe"), 255));
                continue;
            }
            Player t = Bukkit.getPlayer((UUID)this.InGame.get(this.InGame.indexOf(uuid) + 1));
            p.teleport(t.getLocation());
            p.sendMessage(ChatColor.GREEN + Lang.get("game.teleported_to") + ChatColor.GOLD + t.getName());
            p.playSound(p.getLocation(), Sound.ENTITY_ENDERMAN_TELEPORT, 1.0f, 1.0f);
            p.addPotionEffect(new PotionEffect(PotionEffectType.RESISTANCE, Main.GetSetting("Safe"), 255));
        }
    }

    public void Teleport2() {
        if (this.InGame.size() <= 1) {
            this.Teleport1();
            return;
        }
        // Preload chunks before teleporting to reduce lag
        for (UUID[] uuids : this.Pairs) {
            Player p1 = Bukkit.getPlayer((UUID)uuids[0]);
            Player p2 = Bukkit.getPlayer((UUID)uuids[1]);
            if (p1 != null && p2 != null) {
                Chunk chunk = p2.getLocation().getChunk();
                chunk.load(true);
                if (uuids.length > 2) {
                    Player p3 = Bukkit.getPlayer((UUID)uuids[2]);
                    if (p3 != null) {
                        p3.getLocation().getChunk().load(true);
                    }
                }
            }
        }
        for (UUID[] uuids : this.Pairs) {
            Player p1 = Bukkit.getPlayer((UUID)uuids[0]);
            Player p2 = Bukkit.getPlayer((UUID)uuids[1]);
            Location location = p1.getLocation();
            p1.teleport(p2.getLocation());
            p1.sendMessage(ChatColor.GREEN + Lang.get("game.teleported_to") + ChatColor.GOLD + p2.getName());
            p1.playSound(p1.getLocation(), Sound.ENTITY_ENDERMAN_TELEPORT, 1.0f, 1.0f);
            p1.addPotionEffect(new PotionEffect(PotionEffectType.RESISTANCE, Main.GetSetting("Safe"), 255));
            if (uuids.length > 2) {
                Player p3 = Bukkit.getPlayer((UUID)uuids[2]);
                p2.teleport(p3.getLocation());
                p2.sendMessage(ChatColor.GREEN + Lang.get("game.teleported_to") + ChatColor.GOLD + p3.getName());
                p2.playSound(p2.getLocation(), Sound.ENTITY_ENDERMAN_TELEPORT, 1.0f, 1.0f);
                p2.addPotionEffect(new PotionEffect(PotionEffectType.RESISTANCE, Main.GetSetting("Safe"), 255));
                p3.teleport(location);
                p3.sendMessage(ChatColor.GREEN + Lang.get("game.teleported_to") + ChatColor.GOLD + p1.getName());
                p3.playSound(p3.getLocation(), Sound.ENTITY_ENDERMAN_TELEPORT, 1.0f, 1.0f);
                p3.addPotionEffect(new PotionEffect(PotionEffectType.RESISTANCE, Main.GetSetting("Safe"), 255));
                continue;
            }
            p2.teleport(location);
            p2.sendMessage(ChatColor.GREEN + Lang.get("game.teleported_to") + ChatColor.GOLD + p1.getName());
            p2.playSound(p2.getLocation(), Sound.ENTITY_ENDERMAN_TELEPORT, 1.0f, 1.0f);
            p2.addPotionEffect(new PotionEffect(PotionEffectType.RESISTANCE, Main.GetSetting("Safe"), 255));
        }
    }

    public void UpdatePairs(UUID uuid) {
        if (this.InGame.size() <= 1) {
            return;
        }
        for (UUID[] uuids : this.Pairs) {
            int Index = this.Pairs.indexOf(uuids);
            if (uuids.length == 3) {
                if (uuids[0].equals(uuid)) {
                    uuids = new UUID[]{uuids[1], uuids[2]};
                } else if (uuids[1].equals(uuid)) {
                    uuids = new UUID[]{uuids[0], uuids[2]};
                } else if (uuids[2].equals(uuid)) {
                    uuids = new UUID[]{uuids[0], uuids[1]};
                }
                this.Pairs.set(Index, uuids);
                continue;
            }
            if (uuids[0].equals(uuid)) {
                uuids = new UUID[]{uuids[1]};
            } else if (uuids[1].equals(uuid)) {
                uuids = new UUID[]{uuids[0]};
            }
            this.Pairs.set(Index, uuids);
        }
        UUID Change = null;
        UUID[] Change2 = null;
        if (this.InGame.size() % 2 == 0) {
            for (UUID[] uuids : this.Pairs) {
                if (uuids.length == 1) {
                    Change = uuids[0];
                    this.Pairs.remove(uuids);
                    continue;
                }
                if (uuids.length != 3) continue;
                Change2 = (UUID[])uuids.clone();
                this.Pairs.remove(uuids);
            }
            if (Change != null) {
                this.Pairs.add(new UUID[]{Change, Change2[2]});
                this.Pairs.add(new UUID[]{Change2[0], Change2[1]});
            }
        } else {
            for (UUID[] uuids : this.Pairs) {
                if (uuids.length == 1) {
                    Change = uuids[0];
                    this.Pairs.remove(uuids);
                    continue;
                }
                if (Change2 != null) continue;
                Change2 = (UUID[])uuids.clone();
                this.Pairs.remove(uuids);
            }
            this.Pairs.add(new UUID[]{Change2[0], Change2[1], Change});
        }
        for (UUID[] uuids : this.Pairs) {
            Player p2;
            Player p1;
            if (uuids.length == 2) {
                p1 = Bukkit.getPlayer((UUID)uuids[0]);
                p2 = Bukkit.getPlayer((UUID)uuids[1]);
                p1.sendMessage(ChatColor.GREEN + Lang.get("game.your_pair") + " " + ChatColor.GOLD + p1.getName() + ChatColor.GREEN + " <--> " + ChatColor.GOLD + p2.getName());
                p2.sendMessage(ChatColor.GREEN + Lang.get("game.your_pair") + " " + ChatColor.GOLD + p2.getName() + ChatColor.GREEN + " <--> " + ChatColor.GOLD + p1.getName());
                continue;
            }
            p1 = Bukkit.getPlayer((UUID)uuids[0]);
            p2 = Bukkit.getPlayer((UUID)uuids[1]);
            Player p3 = Bukkit.getPlayer((UUID)uuids[2]);
            p1.sendMessage(ChatColor.GREEN + Lang.get("game.your_pair") + " " + ChatColor.GOLD + p3.getName() + ChatColor.GREEN + " --> " + ChatColor.GOLD + p1.getName() + ChatColor.GREEN + " --> " + ChatColor.GOLD + p2.getName());
            p2.sendMessage(ChatColor.GREEN + Lang.get("game.your_pair") + " " + ChatColor.GOLD + p1.getName() + ChatColor.GREEN + " --> " + ChatColor.GOLD + p2.getName() + ChatColor.GREEN + " --> " + ChatColor.GOLD + p3.getName());
            p3.sendMessage(ChatColor.GREEN + Lang.get("game.your_pair") + " " + ChatColor.GOLD + p2.getName() + ChatColor.GREEN + " --> " + ChatColor.GOLD + p3.getName() + ChatColor.GREEN + " --> " + ChatColor.GOLD + p1.getName());
        }
        for (Player p : Bukkit.getOnlinePlayers()) {
            if ((!p.isOp() || !this.dev.booleanValue()) && this.InGame.contains(p.getUniqueId())) continue;
            this.ShowPairs(p);
        }
    }

    public void Timer() {
        block31: {
            Chunk chunk;
            block32: {
                block30: {
                    // Handle chunk loading phase
                    if (!Locations.isEmpty() && Locations.values().stream().anyMatch(loc -> loc.getY() == 0)) {
                        // Load chunks gradually
                        chunksLoadedThisTick = 0;
                        int totalChunks = chunkLoadQueue.size();
                        while (!chunkLoadQueue.isEmpty() && chunksLoadedThisTick < MAX_CHUNKS_PER_TICK) {
                            ChunkLoadTask task = chunkLoadQueue.remove(0);
                            task.world.getChunkAt(task.x, task.z).load(true);
                            chunksLoadedThisTick++;
                        }
                        
                        int loaded = chunkLoadQueue.size();
                        for (Player t : Bukkit.getOnlinePlayers()) {
                            t.spigot().sendMessage(ChatMessageType.ACTION_BAR, 
                                TextComponent.fromLegacyText(ChatColor.GREEN + Lang.get("game.chunks_loading") + " " + loaded + " " + Lang.get("game.chunks_remaining")));
                        }
                        
                        if (chunkLoadQueue.isEmpty()) {
                            Locations.clear();
                            Bukkit.broadcastMessage(ChatColor.GREEN + Lang.get("game.chunks_loaded"));
                        }
                        return;
                    }
                    if (!Locations.isEmpty()) {
                        return; // Safety check
                    }
                    if (this.State != 1) {
                        return;
                    }
                    --this.UntilSwap;
                    ++this.MainTimer;
                    ++this.TotalTimer;
                    ++this.Timer;
                    if (this.Timer == 20) {
                        ++this.Seconds;
                        this.Timer = 0;
                    }
                    if (this.Seconds == 60) {
                        ++this.Minutes;
                        this.Seconds = 0;
                    }
                    String TimerMessage = "";
                    TimerMessage = this.Seconds <= 9 ? String.valueOf(TimerMessage) + this.Minutes + ":0" + this.Seconds : String.valueOf(TimerMessage) + this.Minutes + ":" + this.Seconds;
                    TimerMessage = String.valueOf(TimerMessage) + ChatColor.GRAY + " " + Lang.get("timer.swaps") + " [" + ChatColor.DARK_GREEN + this.TotalSwap + ChatColor.GRAY + "]";
                    
                    // Show big title warning 10 seconds before swap
                    if (this.UntilSwap == 200) {
                        for (Player p : Bukkit.getOnlinePlayers()) {
                            p.sendTitle(ChatColor.DARK_RED + "" + ChatColor.BOLD + Lang.get("game.swap_incoming"), "", 10, 40, 10);
                            p.playSound(p.getLocation(), Sound.BLOCK_NOTE_BLOCK_PLING, 1.0f, 0.5f);
                        }
                    }
                    
                    if (Main.GetSetting("Warning") >= this.UntilSwap) {
                        BigDecimal US = new BigDecimal((float)this.UntilSwap / 20.0f);
                        TimerMessage = String.valueOf(TimerMessage) + ChatColor.DARK_RED + " " + Lang.get("timer.swap_in") + " " + US.setScale(1, RoundingMode.HALF_UP) + " " + Lang.get("timer.seconds_short") + " " + Lang.get("timer.until");
                    }
                    for (Player p : Bukkit.getOnlinePlayers()) {
                        if (this.MainTimer < Main.GetSetting("MinTimer")) {
                            p.spigot().sendMessage(ChatMessageType.ACTION_BAR, TextComponent.fromLegacyText((String)(ChatColor.GREEN + Lang.get("timer.safe") + " " + Lang.get("timer.time_since_swap") + " " + TimerMessage)));
                            continue;
                        }
                        p.spigot().sendMessage(ChatMessageType.ACTION_BAR, TextComponent.fromLegacyText((String)(ChatColor.RED + Lang.get("timer.dangerous") + " " + Lang.get("timer.time_since_swap") + " " + TimerMessage)));
                    }
                    if (this.UntilSwap == 0) {
                        Bukkit.broadcastMessage((String)(ChatColor.BOLD + Lang.get("timer.swap_now")));
                        this.Timer = 0;
                        this.Seconds = 0;
                        this.Minutes = 0;
                        this.MainTimer = 0;
                        ++this.TotalSwap;
                        int EPearl = 0;
                        if (Main.GetStringSetting("KillPearls").equals("true")) {
                            for (World w : Bukkit.getWorlds()) {
                                for (Entity e : w.getEntities()) {
                                    if (e.getType() != EntityType.ENDER_PEARL) continue;
                                    e.remove();
                                    ++EPearl;
                                }
                            }
                        }
                        if (EPearl > 0) {
                            for (Player p : Bukkit.getOnlinePlayers()) {
                                if (!p.isOp() || !this.dev.booleanValue()) continue;
                                p.sendMessage("Removed " + EPearl + " enderpearl(s)!");
                            }
                        }
                        for (UUID uuid : this.InGame) {
                            Player p = Bukkit.getPlayer((UUID)uuid);
                            YmlFile ymlfile = new YmlFile();
                            ymlfile.WriteData(p, "Stats.Swaps", 1 + ymlfile.ReadData(p.getUniqueId(), "Stats.Swaps"));
                        }
                    }
                    if (this.UntilSwap != 0 || Main.GetSetting("TeleportMode") != 0) break block30;
                    this.Teleport0();
                    Random rand = new Random();
                    this.UntilSwap = rand.nextInt(Main.GetSetting("MaxTimer") + 1 - Main.GetSetting("MinTimer")) + Main.GetSetting("MinTimer");
                    break block31;
                }
                if (this.UntilSwap != 0 || Main.GetSetting("TeleportMode") == 0 || Main.GetSetting("TeleportMode") == 4) break block32;
                this.Teleport1();
                Random rand = new Random();
                this.UntilSwap = rand.nextInt(Main.GetSetting("MaxTimer") + 1 - Main.GetSetting("MinTimer")) + Main.GetSetting("MinTimer");
                if (Main.GetSetting("TeleportMode") == 2) {
                    Collections.shuffle(this.InGame);
                }
                Boolean first = true;
                String devm = "";
                for (UUID uuid : this.InGame) {
                    if (!first.booleanValue()) {
                        devm = String.valueOf(devm) + ", ";
                    }
                    devm = String.valueOf(devm) + Bukkit.getPlayer((UUID)uuid).getName();
                    first = false;
                }
                for (Player p : Bukkit.getOnlinePlayers()) {
                    if (p.isOp() && this.dev.booleanValue()) {
                        p.sendMessage(ChatColor.DARK_GREEN + Lang.get("game.next_teleport_round") + " " + devm);
                    }
                }
                break block31;
            }
            if (this.UntilSwap != 0 || Main.GetSetting("TeleportMode") != 4) break block31;
            this.Teleport2();
            Random rand = new Random();
            this.UntilSwap = rand.nextInt(Main.GetSetting("MaxTimer") + 1 - Main.GetSetting("MinTimer")) + Main.GetSetting("MinTimer");
            for (Player p : Bukkit.getOnlinePlayers()) {
                if (p.isOp() && this.dev.booleanValue()) {
                    this.ShowPairs(p);
                }
            }
        }
    }

    public void Ticker() {
        BukkitScheduler scheduler = Bukkit.getServer().getScheduler();
        scheduler.scheduleSyncDelayedTask((Plugin)Main.main, new Runnable(){

            @Override
            public void run() {
                if (Game.this.State == 0) {
                    return;
                }
                Game.this.Timer();
                if (Game.this.State == 2) {
                    Game.this.State = 3;
                    BukkitScheduler scheduler = Bukkit.getServer().getScheduler();
                    scheduler.scheduleSyncDelayedTask((Plugin)Main.main, new Runnable(){

                        @Override
                        public void run() {
                            Game.this.Stop();
                        }
                    }, 69L);
                }
                Game.this.Ticker();
            }
        }, 1L);
    }

    public Location GetRandomLocation(World world) {
        Random random = new Random();
        Location loc = new Location(world, (double)(random.nextInt(6000000) - 3000000), 62.0, (double)(random.nextInt(6000000) - 3000000));
        if (world.getHighestBlockAt(loc).isLiquid()) {
            return this.GetRandomLocation(world);
        }
        loc = world.getHighestBlockAt(loc).getLocation().add(0.5, 1.0, 0.5);
        return loc;
    }

    // Helper class for chunk loading queue
    private static class ChunkLoadTask {
        World world;
        int x;
        int z;
        
        ChunkLoadTask(World world, int x, int z) {
            this.world = world;
            this.x = x;
            this.z = z;
        }
    }
}
