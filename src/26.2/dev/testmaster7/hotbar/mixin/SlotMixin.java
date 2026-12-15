package dev.testmaster7.hotbar.mixin;

import dev.testmaster7.hotbar.Hotbar;
import dev.testmaster7.hotbar.Labels;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.inventory.CreativeModeInventoryScreen;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.Slot;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(AbstractContainerScreen.class)
abstract class SlotMixin {
    @Inject(method = "extractSlot", at = @At("TAIL"))
    private void legacyHotbarLabels(GuiGraphicsExtractor ctx, Slot slot, int mouseX, int mouseY, CallbackInfo ci) {
        if (!(slot.container instanceof Inventory)) return;
        boolean wrapped = (Object) this instanceof CreativeModeInventoryScreen screen && screen.isInventoryOpen();
        Hotbar.draw(ctx, Labels.index(slot.getContainerSlot(), wrapped), slot.x, slot.y);
    }
}
