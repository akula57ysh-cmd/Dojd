package com.example.lessrain.mixin;

import net.minecraft.client.render.Camera;
import net.minecraft.client.render.WorldRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.concurrent.ThreadLocalRandom;

@Mixin(WorldRenderer.class)
public class WorldRendererMixin {

    // 0.9 = пропускаем 90% брызг, 1.0 = полностью выключить
    private static final double SPLASH_SKIP_CHANCE = 0.9;

    @Inject(method = "tickRainSplashing", at = @At("HEAD"), cancellable = true)
    private void lessrain$reduceSplashes(Camera camera, CallbackInfo ci) {
        if (ThreadLocalRandom.current().nextDouble() < SPLASH_SKIP_CHANCE) {
            ci.cancel();
        }
    }
}
