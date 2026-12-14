package dev.testmaster7.hotbar;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.hud.VanillaHudElements;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.Identifier;
import org.lwjgl.glfw.GLFW;

public final class Hotbar implements ClientModInitializer {
    private static final String ID = "legacy_hotbar_keybinds";
    private static final Visibility visibility = new Visibility(
        FabricLoader.getInstance().getConfigDir().resolve(ID + ".txt"));
    private static final String[] keys = new String[9];
    private static final String[] labels = new String[9];
    private static String language;

    @Override
    public void onInitializeClient() {
        KeyBinding toggle = KeyBindingHelper.registerKeyBinding(
            new KeyBinding("key." + ID + ".toggle", GLFW.GLFW_KEY_I, KeyBinding.Category.MISC));
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (toggle.wasPressed()) {
                if (client.currentScreen == null && client.player != null) visibility.toggle();
            }
        });
        HudElementRegistry.attachElementAfter(VanillaHudElements.HOTBAR, Identifier.of(ID, "labels"), (ctx, tick) -> {
            MinecraftClient client = MinecraftClient.getInstance();
            if (!visibility.enabled() || client.options.hudHidden || client.player == null
                    || client.player.isSpectator() || !(client.getCameraEntity() instanceof PlayerEntity)) return;
            int left = ctx.getScaledWindowWidth() / 2 - 88;
            int top = ctx.getScaledWindowHeight() - 19;
            for (int i = 0; i < 9; i++) draw(ctx, i, left + i * 20, top);
        });
    }

    public static void draw(DrawContext ctx, int i, int x, int y) {
        if (i < 0 || !visibility.enabled()) return;
        MinecraftClient client = MinecraftClient.getInstance();
        KeyBinding binding = client.options.hotbarKeys[i];
        String key = binding.getBoundKeyTranslationKey();
        if (!client.options.language.equals(language)) {
            language = client.options.language;
            java.util.Arrays.fill(keys, null);
        }
        if (!key.equals(keys[i])) {
            labels[i] = Labels.shortName(key, binding.getBoundKeyLocalizedText().getString());
            keys[i] = key;
        }
        String label = labels[i];
        if (label.isEmpty()) return;
        var matrices = ctx.getMatrices();
        float scale = Math.min(2f / 3f, 15f / Math.max(1, client.textRenderer.getWidth(label)));
        matrices.pushMatrix();
        try {
            matrices.translate(x, y);
            matrices.scale(scale, scale);
            ctx.drawText(client.textRenderer, label, 0, 0, 0xCCFFFFFF, true);
        } finally {
            matrices.popMatrix();
        }
    }
}
