package dev.depthrod.mixin.client;

import dev.depthrod.DepthRodItem;
import dev.depthrod.ToggleDepthModePayload;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.Mouse;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Mouse.class)
public class MouseMixin {
    @Inject(method = "onMouseScroll", at = @At("HEAD"), cancellable = true)
    private void depthRod$onScroll(
            long window, double horizontal, double vertical, CallbackInfo ci) {
        MinecraftClient client = MinecraftClient.getInstance();

        if (client.player == null || client.currentScreen != null
                || vertical == 0 || !Screen.hasControlDown()) {
            return;
        }
        if (!(client.player.getMainHandStack().getItem() instanceof DepthRodItem)) {
            return;
        }

        if (!ClientPlayNetworking.canSend(ToggleDepthModePayload.ID)) {
            return;
        }

        ClientPlayNetworking.send(ToggleDepthModePayload.INSTANCE);
        ci.cancel();
    }
}