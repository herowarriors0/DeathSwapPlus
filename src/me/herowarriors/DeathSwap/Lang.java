package me.herowarriors.DeathSwap;

import java.util.HashMap;
import java.util.Map;

public class Lang {
    private static String currentLang = "en";
    private static Map<String, Map<String, String>> translations = new HashMap<>();
    
    static {
        // English translations
        Map<String, String> en = new HashMap<>();
        en.put("game.starting", "DeathSwap is starting soon!");
        en.put("game.created_by", "Death Swap, inspired by: ");
        en.put("game.idea_by", "SethBling-->bram2323");
        en.put("game.good_luck", "Good luck!");
        en.put("game.min_players", "At least 2 players are needed to start the game!");
        en.put("game.won", " won the game!");
        en.put("game.you_won", "You won!");
        en.put("game.nice_work", "Nice work!");
        en.put("game.you_lost", "You lost...");
        en.put("game.dropped_players", "Dropped players: ");
        en.put("game.teleported_to", "Teleported to: ");
        en.put("game.next_teleport", "Next teleportation round: ");
        en.put("game.swap_incoming", "SWAP INCOMING!");
        en.put("settings.swap_between", "The swap will occur between ");
        en.put("settings.and", " and ");
        en.put("settings.seconds", " seconds");
        en.put("settings.warning", "You'll get a warning ");
        en.put("settings.before_swap", " seconds before a swap");
        en.put("settings.safe", "You'll be ");
        en.put("settings.invincible", " seconds invincible after a swap");
        en.put("settings.teleport_method", "Teleportation is based on a ");
        en.put("settings.method", " method");
        en.put("settings.changed", "Setting '");
        en.put("settings.changed_to", "' changed to ");
        en.put("error.not_number", "The value is not a number!");
        en.put("error.min_timer", "MinTimer can't be more than MaxTimer or less than 1");
        en.put("error.max_timer", "MaxTimer can't be less than MinTimer or less than 1");
        en.put("error.less_than_zero", " can't be less than 0!");
        en.put("error.world_not_found", "Couldn't find world '");
        en.put("error.world_warning", "', it will use the default world if that world still doesnt exist at the start of the game!");
        en.put("usage.settings", "Usage: /dssettings <set> <MinTimer,MaxTimer,Warning,Safe,RandomSpawn,KillPearls,SendChunks,World,TeleportMode,Language,GiveWaterBucket,GiveFood> <value> (Time needs to be in ticks!)");
        en.put("usage.teleport_mode", "Usage: /dssettings set TeleportMode <random, circle, random_circle, fixed_circle, pairs>");
        en.put("usage.boolean", "Usage: /dssettings set ");
        en.put("usage.language", "Usage: /dssettings set Language <en, hu, de, es>");
        en.put("timer.swaps", "Swaps");
        en.put("timer.swap_in", "Swap:");
        en.put("timer.seconds_short", "s");
        en.put("timer.until", "until!");
        en.put("timer.safe", "[safe]");
        en.put("timer.dangerous", "[unsafe]");
        en.put("timer.time_since_swap", "Time since swap:");
        en.put("timer.swap_now", "SWAP!");
        en.put("game.stopped", "DeathSwap has stopped!");
        en.put("game.your_pair", "Your pair:");
        en.put("game.no_pairs", "No pairs!");
        en.put("game.pairs_title", "The pairs:");
        en.put("game.random_failed", "Failed to find random arrangement in");
        en.put("game.tries", "tries! Using random circle method instead!");
        en.put("game.happened_10_times", "This happened 10 times, you can switch to random circle mode to avoid these messages!");
        en.put("game.next_teleport_round", "Next teleportation round:");
        en.put("game.chunks_loading", "Loading chunks:");
        en.put("game.chunks_remaining", "remaining");
        en.put("game.chunks_loaded", "Chunks loaded! Game starting...");
        
        // Hungarian translations
        Map<String, String> hu = new HashMap<>();
        hu.put("game.starting", "A DeathSwap hamarosan kezdődik!");
        hu.put("game.created_by", "Death Swap, inspirálva: ");
        hu.put("game.idea_by", "SethBling-->bram2323");
        hu.put("game.good_luck", "Jó szerencsét!");
        hu.put("game.min_players", "Legalább 2 játékosra van szükség a játék indításához!");
        hu.put("game.won", " nyerte a játékot!");
        hu.put("game.you_won", "Te nyertél!");
        hu.put("game.nice_work", "Szép munka!");
        hu.put("game.you_lost", "Vesztettél...");
        hu.put("game.dropped_players", "Kiesett játékosok: ");
        hu.put("game.teleported_to", "Teleportálva ide: ");
        hu.put("game.next_teleport", "A következő teleportálási kör: ");
        hu.put("game.swap_incoming", "CSERE JÖN!");
        hu.put("settings.swap_between", "A csere ");
        hu.put("settings.and", " és ");
        hu.put("settings.seconds", " másodperc");
        hu.put("settings.warning", "Figyelmeztetést kapsz ");
        hu.put("settings.before_swap", " másodperccel a csere előtt");
        hu.put("settings.safe", "");
        hu.put("settings.invincible", " másodpercig sebezhetetlen leszel a csere után");
        hu.put("settings.teleport_method", "A teleportálás ");
        hu.put("settings.method", " módszerrel történik");
        hu.put("settings.changed", "Beállítás '");
        hu.put("settings.changed_to", "' megváltoztatva erre: ");
        hu.put("error.not_number", "Az érték nem szám!");
        hu.put("error.min_timer", "MinTimer nem lehet nagyobb mint MaxTimer vagy kisebb mint 1");
        hu.put("error.max_timer", "MaxTimer nem lehet kisebb mint MinTimer vagy kisebb mint 1");
        hu.put("error.less_than_zero", " nem lehet kisebb mint 0!");
        hu.put("error.world_not_found", "Nem található világ: '");
        hu.put("error.world_warning", "', az alapértelmezett világot fogja használni, ha ez a világ még mindig nem létezik a játék indításakor!");
        hu.put("usage.settings", "Használat: /dssettings <set> <MinTimer,MaxTimer,Warning,Safe,RandomSpawn,KillPearls,SendChunks,World,TeleportMode,Language,GiveWaterBucket,GiveFood> <érték> (Az időt tick-ben kell megadni!)");
        hu.put("usage.teleport_mode", "Használat: /dssettings set TeleportMode <random, circle, random_circle, fixed_circle, pairs>");
        hu.put("usage.boolean", "Használat: /dssettings set ");
        hu.put("usage.language", "Használat: /dssettings set Language <en, hu, de, es>");
        hu.put("timer.swaps", "Cserék");
        hu.put("timer.swap_in", "Csere:");
        hu.put("timer.seconds_short", "mp");
        hu.put("timer.until", "múlva!");
        hu.put("timer.safe", "[biztonságos]");
        hu.put("timer.dangerous", "[veszélyes]");
        hu.put("timer.time_since_swap", "Csere óta eltelt idő:");
        hu.put("timer.swap_now", "CSERE!");
        hu.put("game.stopped", "A DeathSwap leállt!");
        hu.put("game.your_pair", "Párod:");
        hu.put("game.no_pairs", "Nincsenek párok!");
        hu.put("game.pairs_title", "A párok:");
        hu.put("game.random_failed", "Nem sikerült véletlenszerű elrendezést találni");
        hu.put("game.tries", "próbálkozásból! Véletlenszerű kör módszert használok helyette!");
        hu.put("game.happened_10_times", "Ez már 10-szer előfordult, válthatsz véletlenszerű kör módra az üzenetek elkerülése érdekében!");
        hu.put("game.next_teleport_round", "A következő teleportálási kör:");
        hu.put("game.chunks_loading", "Chunkok betöltése:");
        hu.put("game.chunks_remaining", "maradt");
        hu.put("game.chunks_loaded", "Chunkok betöltve! Játék indul...");
        
        // German translations
        Map<String, String> de = new HashMap<>();
        de.put("game.starting", "DeathSwap startet bald!");
        de.put("game.created_by", "Death Swap, inspiriert von: ");
        de.put("game.idea_by", "SethBling-->bram2323");
        de.put("game.good_luck", "Viel Glück!");
        de.put("game.min_players", "Mindestens 2 Spieler werden benötigt, um das Spiel zu starten!");
        de.put("game.won", " hat das Spiel gewonnen!");
        de.put("game.you_won", "Du hast gewonnen!");
        de.put("game.nice_work", "Gute Arbeit!");
        de.put("game.you_lost", "Du hast verloren...");
        de.put("game.dropped_players", "Ausgeschiedene Spieler: ");
        de.put("game.teleported_to", "Teleportiert zu: ");
        de.put("game.next_teleport", "Nächste Teleportationsrunde: ");
        de.put("game.swap_incoming", "TAUSCH KOMMT!");
        de.put("settings.swap_between", "Der Tausch erfolgt zwischen ");
        de.put("settings.and", " und ");
        de.put("settings.seconds", " Sekunden");
        de.put("settings.warning", "Du bekommst eine Warnung ");
        de.put("settings.before_swap", " Sekunden vor einem Tausch");
        de.put("settings.safe", "Du bist ");
        de.put("settings.invincible", " Sekunden lang unverwundbar nach einem Tausch");
        de.put("settings.teleport_method", "Die Teleportation basiert auf einer ");
        de.put("settings.method", " Methode");
        de.put("settings.changed", "Einstellung '");
        de.put("settings.changed_to", "' geändert auf ");
        de.put("error.not_number", "Der Wert ist keine Zahl!");
        de.put("error.min_timer", "MinTimer kann nicht größer als MaxTimer oder kleiner als 1 sein");
        de.put("error.max_timer", "MaxTimer kann nicht kleiner als MinTimer oder kleiner als 1 sein");
        de.put("error.less_than_zero", " kann nicht kleiner als 0 sein!");
        de.put("error.world_not_found", "Welt nicht gefunden: '");
        de.put("error.world_warning", "', die Standardwelt wird verwendet, wenn diese Welt beim Spielstart noch nicht existiert!");
        de.put("usage.settings", "Verwendung: /dssettings <set> <MinTimer,MaxTimer,Warning,Safe,RandomSpawn,KillPearls,SendChunks,World,TeleportMode,Language,GiveWaterBucket,GiveFood> <Wert> (Zeit muss in Ticks angegeben werden!)");
        de.put("usage.teleport_mode", "Verwendung: /dssettings set TeleportMode <random, circle, random_circle, fixed_circle, pairs>");
        de.put("usage.boolean", "Verwendung: /dssettings set ");
        de.put("usage.language", "Verwendung: /dssettings set Language <en, hu, de, es>");
        de.put("timer.swaps", "Tausche");
        de.put("timer.swap_in", "Tausch:");
        de.put("timer.seconds_short", "s");
        de.put("timer.until", "bis!");
        de.put("timer.safe", "[sicher]");
        de.put("timer.dangerous", "[gefährlich]");
        de.put("timer.time_since_swap", "Zeit seit Tausch:");
        de.put("timer.swap_now", "TAUSCH!");
        de.put("game.stopped", "DeathSwap wurde gestoppt!");
        de.put("game.your_pair", "Dein Partner:");
        de.put("game.no_pairs", "Keine Paare!");
        de.put("game.pairs_title", "Die Paare:");
        de.put("game.random_failed", "Zufällige Anordnung konnte nicht gefunden werden in");
        de.put("game.tries", "Versuchen! Verwende stattdessen zufällige Kreismethode!");
        de.put("game.happened_10_times", "Dies ist 10 Mal passiert, Sie können auf zufällige Kreismethode umschalten, um diese Nachrichten zu vermeiden!");
        de.put("game.next_teleport_round", "Nächste Teleportationsrunde:");
        de.put("game.chunks_loading", "Chunks laden:");
        de.put("game.chunks_remaining", "verbleibend");
        de.put("game.chunks_loaded", "Chunks geladen! Spiel startet...");
        
        // Spanish translations
        Map<String, String> es = new HashMap<>();
        es.put("game.starting", "¡DeathSwap comenzará pronto!");
        es.put("game.created_by", "Death Swap, inspirado por: ");
        es.put("game.idea_by", "SethBling-->bram2323");
        es.put("game.good_luck", "¡Buena suerte!");
        es.put("game.min_players", "¡Se necesitan al menos 2 jugadores para comenzar el juego!");
        es.put("game.won", " ganó el juego!");
        es.put("game.you_won", "¡Ganaste!");
        es.put("game.nice_work", "¡Buen trabajo!");
        es.put("game.you_lost", "Perdiste...");
        es.put("game.dropped_players", "Jugadores eliminados: ");
        es.put("game.teleported_to", "Teletransportado a: ");
        es.put("game.next_teleport", "Siguiente ronda de teletransportación: ");
        es.put("game.swap_incoming", "¡INTERCAMBIO ENTRANTE!");
        es.put("settings.swap_between", "El intercambio ocurrirá entre ");
        es.put("settings.and", " y ");
        es.put("settings.seconds", " segundos");
        es.put("settings.warning", "Recibirás una advertencia ");
        es.put("settings.before_swap", " segundos antes de un intercambio");
        es.put("settings.safe", "Estarás ");
        es.put("settings.invincible", " segundos invencible después de un intercambio");
        es.put("settings.teleport_method", "La teletransportación se basa en un método ");
        es.put("settings.method", "");
        es.put("settings.changed", "Configuración '");
        es.put("settings.changed_to", "' cambiada a ");
        es.put("error.not_number", "¡El valor no es un número!");
        es.put("error.min_timer", "MinTimer no puede ser mayor que MaxTimer o menor que 1");
        es.put("error.max_timer", "MaxTimer no puede ser menor que MinTimer o menor que 1");
        es.put("error.less_than_zero", " no puede ser menor que 0!");
        es.put("error.world_not_found", "No se pudo encontrar el mundo '");
        es.put("error.world_warning", "', se usará el mundo predeterminado si ese mundo aún no existe al inicio del juego!");
        es.put("usage.settings", "Uso: /dssettings <set> <MinTimer,MaxTimer,Warning,Safe,RandomSpawn,KillPearls,SendChunks,World,TeleportMode,Language,GiveWaterBucket,GiveFood> <valor> (¡El tiempo debe estar en ticks!)");
        es.put("usage.teleport_mode", "Uso: /dssettings set TeleportMode <random, circle, random_circle, fixed_circle, pairs>");
        es.put("usage.boolean", "Uso: /dssettings set ");
        es.put("usage.language", "Uso: /dssettings set Language <en, hu, de, es>");
        es.put("timer.swaps", "Intercambios");
        es.put("timer.swap_in", "Intercambio:");
        es.put("timer.seconds_short", "s");
        es.put("timer.until", "hasta!");
        es.put("timer.safe", "[seguro]");
        es.put("timer.dangerous", "[peligroso]");
        es.put("timer.time_since_swap", "Tiempo desde intercambio:");
        es.put("timer.swap_now", "¡INTERCAMBIO!");
        es.put("game.stopped", "¡DeathSwap se ha detenido!");
        es.put("game.your_pair", "Tu pareja:");
        es.put("game.no_pairs", "¡No hay parejas!");
        es.put("game.pairs_title", "Las parejas:");
        es.put("game.random_failed", "No se pudo encontrar disposición aleatoria en");
        es.put("game.tries", "intentos! ¡Usando método de círculo aleatorio en su lugar!");
        es.put("game.happened_10_times", "Esto sucedió 10 veces, ¡puedes cambiar al modo de círculo aleatorio para evitar estos mensajes!");
        es.put("game.next_teleport_round", "Siguiente ronda de teletransportación:");
        es.put("game.chunks_loading", "Cargando chunks:");
        es.put("game.chunks_remaining", "restantes");
        es.put("game.chunks_loaded", "¡Chunks cargados! Iniciando juego...");
        
        translations.put("en", en);
        translations.put("hu", hu);
        translations.put("de", de);
        translations.put("es", es);
    }
    
    public static void setLanguage(String lang) {
        if (translations.containsKey(lang)) {
            currentLang = lang;
        }
    }
    
    public static String get(String key) {
        Map<String, String> lang = translations.get(currentLang);
        if (lang != null && lang.containsKey(key)) {
            return lang.get(key);
        }
        // Fallback to English
        Map<String, String> en = translations.get("en");
        if (en != null && en.containsKey(key)) {
            return en.get(key);
        }
        return key; // Return key if translation not found
    }
    
    public static String getCurrentLanguage() {
        return currentLang;
    }
}
