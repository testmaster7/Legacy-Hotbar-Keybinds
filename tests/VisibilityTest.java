package dev.testmaster7.hotbar;

import java.nio.file.Files;

final class VisibilityTest {
    static void verify() throws Exception {
        var dir = Files.createTempDirectory("hotbar");
        var file = dir.resolve("test.txt");
        var state = new Visibility(file);
        assert state.enabled();
        state.toggle();
        var loaded = new Visibility(file);
        assert !loaded.enabled();
        loaded.toggle();
        assert new Visibility(file).enabled();
        Files.delete(file);
        Files.delete(dir);
    }
}
