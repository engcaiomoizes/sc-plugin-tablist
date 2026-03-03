package br.com.caiomoizes.scTabList;

import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;

public class Events implements Listener {
    private final SCTabList plugin;
    private final TabListManager tabListManager;

    public Events(SCTabList plugin) {
        this.plugin = plugin;
        this.tabListManager = new TabListManager(plugin);
    }

    @EventHandler
    public void onPlayerJoinEvent(PlayerJoinEvent e) {
        Player p = e.getPlayer();

        tabListManager.setTabList(p);
    }
}
