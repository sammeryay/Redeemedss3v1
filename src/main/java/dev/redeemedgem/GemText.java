package dev.redeemedgem;

import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.TextColor;
import org.bukkit.configuration.file.FileConfiguration;

/** Ability names, colors and hints, read from config.yml (shared by the tooltip and the chat messages). */
final class GemText {

    private GemText() { }

    /** The five powers. Left and Right each have two variations that share one slot and one cooldown. */
    enum Ability {
        PENANCE(GemState.Slot.LEFT, "penance", "Penance", "#FFD24A", "Hit a player"),
        HALO_RUSH(GemState.Slot.LEFT, "halo-rush", "Halo Rush", "#FFC21A", "Double hit the air"),
        RECKONING(GemState.Slot.MIDDLE, "reckoning", "Reckoning", "#FFB020", "Double right click, offhand"),
        HEAVENS_DIVE(GemState.Slot.RIGHT, "heavens-dive", "Heaven's Dive", "#FFE066", "Right click the air"),
        HEARTH(GemState.Slot.RIGHT, "hearth", "Sanctified Hearth", "#FF9A3C", "Right click the ground");

        private final GemState.Slot slot;
        private final String key;
        private final String defName;
        private final String defColor;
        private final String hint;

        Ability(GemState.Slot slot, String key, String defName, String defColor, String hint) {
            this.slot = slot;
            this.key = key;
            this.defName = defName;
            this.defColor = defColor;
            this.hint = hint;
        }

        GemState.Slot slot() {
            return slot;
        }

        String key() {
            return key;
        }

        /** Config path of this ability's section, with a trailing dot. */
        String base() {
            return "redeemed-gem.abilities." + key + ".";
        }

        String hint() {
            return hint;
        }
    }

    static String name(FileConfiguration c, Ability a) {
        return c.getString(a.base() + "name", a.defName);
    }

    static String colorHex(FileConfiguration c, Ability a) {
        return c.getString(a.base() + "color", a.defColor);
    }

    static TextColor color(FileConfiguration c, Ability a) {
        TextColor parsed = TextColor.fromHexString(colorHex(c, a));
        return parsed != null ? parsed : NamedTextColor.GOLD;
    }
}
