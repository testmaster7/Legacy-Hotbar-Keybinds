package dev.testmaster7.hotbar;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

final class Visibility {
    private final Path file;
    private boolean enabled = true;

    Visibility(Path file) {
        this.file = file;
        try {
            if (Files.exists(file)) enabled = !"false".equalsIgnoreCase(Files.readString(file).trim());
        } catch (IOException e) {
            warn(e);
        }
    }

    boolean enabled() { return enabled; }

    void toggle() {
        enabled = !enabled;
        try {
            Files.createDirectories(file.getParent());
            Files.writeString(file, Boolean.toString(enabled));
        } catch (IOException e) {
            warn(e);
        }
    }

    private static void warn(IOException e) {
        System.getLogger("Legacy Hotbar Keybinds").log(System.Logger.Level.WARNING, "Cannot access toggle preference", e);
    }
}
