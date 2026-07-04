package dev.wulnry.mossantichatcolor.utils;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;

public class ColorUtils {
    
    // Hex (&#RRGGBB) ve klasik (&a) renkleri destekleyen serializer
    private static final LegacyComponentSerializer LEGACY_SERIALIZER = LegacyComponentSerializer.builder()
            .character('&')
            .hexCharacter('#')
            .hexColors()
            .build();
            
    public static Component format(String text) {
        if (text == null) return Component.empty();
        // Gelen metinde klasik § işaretlerini & ile değiştir
        String replaced = text.replace('§', '&');
        return LEGACY_SERIALIZER.deserialize(replaced);
    }
}
