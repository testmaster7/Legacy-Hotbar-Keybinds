package dev.testmaster7.hotbar.mixin;

import dev.testmaster7.hotbar.Hotbar;
import dev.testmaster7.hotbar.Labels;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ingame.CreativeInventoryScreen;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.screen.slot.Slot;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(HandledScreen.class)
abstract class SlotMixin {
    @Inject(method = "drawSlot", at = @At("TAIL"))
    private void legacyHotbarLabels(DrawContext ctx, Slot slot, int mouseX, int mouseY, CallbackInfo ci) {
        if (!(slot.inventory instanceof PlayerInventory)) return;
        boolean wrapped = (Object) this instanceof CreativeInventoryScreen screen && screen.isInventoryTabSelected();
        Hotbar.draw(ctx, Labels.index(slot.getIndex(), wrapped), slot.x, slot.y);
    }
}
