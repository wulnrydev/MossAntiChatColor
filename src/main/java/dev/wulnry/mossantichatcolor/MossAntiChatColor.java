package dev.wulnry.mossantichatcolor;

import dev.wulnry.mossantichatcolor.listeners.ChatListener;
import org.bukkit.plugin.java.JavaPlugin;

public final class MossAntiChatColor extends JavaPlugin {

    @Override
    public void onEnable() {
        // Yapılandırma dosyasını kaydet
        saveDefaultConfig();

        // Event listener kaydı
        getServer().getPluginManager().registerEvents(new ChatListener(this), this);

        getLogger().info("MossAntiChatColor başarıyla aktifleştirildi!");
        getLogger().info("Yapımcı: wulnrydev");
    }

    @Override
    public void onDisable() {
        getLogger().info("MossAntiChatColor devre dışı bırakıldı!");
    }
}
