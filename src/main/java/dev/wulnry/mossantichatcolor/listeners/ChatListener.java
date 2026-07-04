package dev.wulnry.mossantichatcolor.listeners;

import dev.wulnry.mossantichatcolor.MossAntiChatColor;
import dev.wulnry.mossantichatcolor.utils.ColorUtils;
import io.papermc.paper.event.player.AsyncChatEvent;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.serializer.plain.PlainTextComponentSerializer;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class ChatListener implements Listener {

    private final MossAntiChatColor plugin;
    private Component cachedWarningMessage;
    
    // Önceden derlenmiş regex deseni (Pre-compiled Pattern) - Sıfır gecikme (Zero-lag)
    // - Klasik renkler: &a, &4, §a, §4 vb.
    // - Hex renkler: &#123456, #123456, &#sda vb. (geçersiz hex denemeleri dahil)
    // - MiniMessage etiketleri: <red>, <gradient>, <#123456> vb.
    private final Pattern colorPattern = Pattern.compile("(?i)(?:&|§)[0-9a-fk-or]|&#[a-zA-Z0-9]{1,6}|#[a-zA-Z0-9]{6}|<(/?)(?:[a-zA-Z_]+|#[a-zA-Z0-9]{6})(?:\\s*:\\s*[a-zA-Z0-9_\\-#]+)*>");

    public ChatListener(MossAntiChatColor plugin) {
        this.plugin = plugin;
        loadWarningMessage();
    }

    public void loadWarningMessage() {
        String prefix = plugin.getConfig().getString("prefix", "&#15FF08&lSkyBlock &8▸ ");
        String warningMsg = plugin.getConfig().getString("messages.no_permission", "&7Sohbette &#00D420renk kodu &7kullanmak için &#ffd500VIP &7veya üzeri bir yetkiye sahip olmalısınız!");
        this.cachedWarningMessage = ColorUtils.format(prefix + warningMsg);
    }

    @EventHandler(priority = EventPriority.LOWEST, ignoreCancelled = true)
    public void onPlayerChat(AsyncChatEvent event) {
        Player player = event.getPlayer();

        // Eğer oyuncunun bypass yetkisi varsa kontrole gerek yok
        if (player.hasPermission("moss.antichatcolor.bypass")) {
            return;
        }

        // Oyuncunun girdiği saf metni (plain text) al
        String plainMessage = PlainTextComponentSerializer.plainText().serialize(event.message());

        // Regex ile kontrol et
        Matcher matcher = colorPattern.matcher(plainMessage);
        
        if (matcher.find()) {
            // Eğer renk kodu veya tag bulunursa eventi anında iptal et
            event.setCancelled(true);
            
            // Oyuncuya modern, UTF-8 destekli uyarı gönder
            player.sendMessage(cachedWarningMessage);
        }
    }
}
