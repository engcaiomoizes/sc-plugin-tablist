package br.com.caiomoizes.scTabList;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.Bukkit;
import org.bukkit.plugin.PluginManager;
import org.bukkit.plugin.java.JavaPlugin;

public final class SCTabList extends JavaPlugin {

    private static SCTabList instance;

    public static SCTabList getInstance() {
        return instance;
    }

    @Override
    public void onEnable() {
        instance = this;

        Bukkit.getServer().getConsoleSender().sendMessage(Component.text("[SC-TabList] Ativado!", NamedTextColor.GREEN));

        saveDefaultConfig();

        PluginManager pm = Bukkit.getPluginManager();
        pm.registerEvents(new Events(this), this);
    }

    @Override
    public void onDisable() {
        Bukkit.getServer().getConsoleSender().sendMessage(Component.text("[SC-TabList] Desativado!", NamedTextColor.RED));
    }
}
