package dev.testmaster7.hotbar;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.hud.VanillaHudElements;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.KeyMapping;
import net.minecraft.world.entity.player.Player;
import net.minecraft.resources.Identifier;
import com.mojang.blaze3d.platform.InputConstants;

public final class Hotbar implements ClientModInitializer {
    private static final String ID = "legacy_hotbar_keybinds";
    private static final Visibility visibility = new Visibility(
        FabricLoader.getInstance().getConfigDir().resolve(ID + ".txt"));
    private static final String[] keys = new String[9];
    private static final String[] labels = new String[9];
    private static String language;

    @Override
    public void onInitializeClient() {
        KeyMapping toggle = KeyMappingHelper.registerKeyMapping(
            new KeyMapping("key." + ID + ".toggle", InputConstants.KEY_I, KeyMapping.Category.MISC));
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (toggle.consumeClick()) {
                if (client.gui.screen() == null && client.player != null) visibility.toggle();
            }
        });
        HudElementRegistry.attachElementAfter(VanillaHudElements.HOTBAR, Identifier.fromNamespaceAndPath(ID, "labels"), (ctx, tick) -> {
            Minecraft client = Minecraft.getInstance();
            if (!visibility.enabled() || client.gui.hud.isHidden() || client.player == null
                    || client.player.isSpectator() || !(client.getCameraEntity() instanceof Player)) return;
            int left = ctx.guiWidth() / 2 - 88;
            int top = ctx.guiHeight() - 19;
            for (int i = 0; i < 9; i++) draw(ctx, i, left + i * 20, top);
        });
    }

    public static void draw(GuiGraphicsExtractor ctx, int i, int x, int y) {
        if (i < 0 || !visibility.enabled()) return;
        Minecraft client = Minecraft.getInstance();
        KeyMapping binding = client.options.keyHotbarSlots[i];
        String key = binding.saveString();
        if (!client.options.languageCode.equals(language)) {
            language = client.options.languageCode;
            java.util.Arrays.fill(keys, null);
        }
        if (!key.equals(keys[i])) {
            labels[i] = Labels.shortName(key, binding.getTranslatedKeyMessage().getString());
            keys[i] = key;
        }
        String label = labels[i];
        if (label.isEmpty()) return;
        var matrices = ctx.pose();
        float scale = Math.min(2f / 3f, 15f / Math.max(1, client.font.width(label)));
        matrices.pushMatrix();
        try {
            matrices.translate(x, y);
            matrices.scale(scale, scale);
            ctx.text(client.font, label, 0, 0, 0xCCFFFFFF, true);
        } finally {
            matrices.popMatrix();
        }
    }
}
