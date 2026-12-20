package com.slink.client.mixin;

import com.slink.client.SlinkConfig;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.util.math.Vec3d;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ClientWorld.class)
public class CustomSkyMixin {
    @Inject(method = "getSkyColor", at = @At("HEAD"), cancellable = true)
    private void forceSkyColor(Vec3d cameraPos, float tickDelta, CallbackInfoReturnable<Vec3d> cir) {
        if (!SlinkConfig.customSky) return;
        float r = ((SlinkConfig.skyColor >> 16) & 0xFF) / 255f;
        float g = ((SlinkConfig.skyColor >> 8) & 0xFF) / 255f;
        float b = (SlinkConfig.skyColor & 0xFF) / 255f;
        cir.setReturnValue(new Vec3d(r, g, b));
    }
}
