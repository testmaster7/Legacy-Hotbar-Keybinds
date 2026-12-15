package dev.testmaster7.hotbar;

import java.util.Locale;

public final class Labels {
    public static int index(int slot, boolean creativeTab) {
        // Creative's inventory tab wraps player slots using screen indices.
        int index = creativeTab ? slot - 36 : slot;
        return index >= 0 && index < 9 ? index : -1;
    }

    static String shortName(String key, String localized) {
        return switch (key) {
            case "key.keyboard.unknown" -> "";
            case "key.mouse.left" -> "M1";
            case "key.mouse.right" -> "M2";
            case "key.mouse.middle" -> "M3";
            case "key.keyboard.caps.lock" -> "Cap";
            case "key.keyboard.left.shift" -> "LS";
            case "key.keyboard.right.shift" -> "RS";
            case "key.keyboard.left.control" -> "LC";
            case "key.keyboard.right.control" -> "RC";
            case "key.keyboard.left.alt" -> "LA";
            case "key.keyboard.right.alt" -> "RA";
            case "key.keyboard.space" -> "Spc";
            case "key.keyboard.backspace" -> "Bk";
            default -> {
                if (key.startsWith("key.mouse.")) yield "M" + key.substring(10);
                if (key.startsWith("key.keyboard.keypad.")) yield "N" + localized.substring(localized.lastIndexOf(' ') + 1);
                int count = localized.codePointCount(0, localized.length());
                yield count <= 1 ? localized.toUpperCase(Locale.ROOT)
                    : localized.substring(0, localized.offsetByCodePoints(0, Math.min(count, 3)));
            }
        };
    }
}
