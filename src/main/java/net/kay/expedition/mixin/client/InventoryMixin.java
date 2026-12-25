package net.kay.expedition.mixin.client;

import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import net.kay.expedition.event.ModEvents;
import net.kay.expedition.event.client.ModClientEvents;
import net.kay.expedition.screen.client.ExpeditionInventoryScreen;
import net.minecraft.client.MouseHandler;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import net.minecraft.world.inventory.InventoryMenu;
import org.objectweb.asm.Opcodes;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.Objects;

@Mixin(MouseHandler.class)
public abstract class InventoryMixin {

    @Inject(
            method = "grabMouse",
            at = @At("HEAD"),
            cancellable = true
    )
    private void onReleaseMouse(CallbackInfo ci) {

        System.out.println(ModClientEvents.lastScreen);

        if (ModClientEvents.lastScreen instanceof ExpeditionInventoryScreen) {

            ci.cancel();

        }

    }

}
