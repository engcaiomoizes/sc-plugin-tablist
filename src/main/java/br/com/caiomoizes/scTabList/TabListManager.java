package br.com.caiomoizes.scTabList;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;
import org.bukkit.entity.Player;

import java.util.List;

public class TabListManager {
    private final SCTabList plugin;

    public TabListManager(SCTabList plugin) {
        this.plugin = plugin;
    }

    public void setTabList(Player p) {
        List<String> headerLines = plugin.getConfig().getStringList("tablist.header");
        List<String> footerLines = plugin.getConfig().getStringList("tablist.footer");

        headerLines.addFirst("");
        headerLines.addLast("");
        footerLines.addFirst("");
        footerLines.addLast("");

        String headerRaw = String.join("\n", headerLines)
                .replace("%player%", p.getName())
                .replace("%online%", String.valueOf(plugin.getServer().getOnlinePlayers().size()));

        String footerRaw = String.join("\n", footerLines)
                .replace("%player%", p.getName())
                .replace("%online%", String.valueOf(plugin.getServer().getOnlinePlayers().size()));

        Component header = LegacyComponentSerializer.legacyAmpersand().deserialize(headerRaw);
        Component footer = LegacyComponentSerializer.legacyAmpersand().deserialize(footerRaw);

        p.sendPlayerListHeaderAndFooter(header, footer);
    }
}
