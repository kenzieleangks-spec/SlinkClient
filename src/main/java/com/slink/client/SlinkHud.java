package com.slink.client;

import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.entity.ItemEntity;
import net.minecraft.util.math.BlockPos;

public class SlinkHud {
    public static void register() {
        HudRenderCallback.EVENT.register((ctx, tickCounter) -> {
            MinecraftClient mc = MinecraftClient.getInstance();
            if (mc.player == null || mc.world == null) return;

            TextRenderer tr = mc.textRenderer;
            int x = 5, y = 5;
            int scaledW = mc.getWindow().getScaledWidth();
            int scaledH = mc.getWindow().getScaledHeight();

            // 1. Biome & Time HUD (kiri atas)
            if (SlinkConfig.biomeHud) {
                String biome = mc.world.getBiome(mc.player.getBlockPos())
                        .getKey().map(k -> k.getValue().getPath()).orElse("unknown");
                biome = biome.replace('_', ' ');
                long dayTime = mc.world.getTimeOfDay() % 24000;
                int hour = (int) ((dayTime / 1000 + 6) % 24);
                int min = (int) ((dayTime % 1000) * 60 / 1000);
                long day = mc.world.getTimeOfDay() / 24000 + 1;

                ctx.fill(x - 2, y - 2, x + 130, y + 24, 0x880B0F14);
                ctx.drawText(tr, "🌿 " + capitalize(biome), x, y, 0xFF88FF88, true);
                ctx.drawText(tr, "☀ Day " + day + "  " + String.format("%02d:%02d", hour, min),
                        x, y + 11, 0xFFFFFFFF, true);
            }

            // 2. Light Level Overlay (kalau gelap)
            if (SlinkConfig.lightOverlay) {
                BlockPos pos = mc.player.getBlockPos();
                int light = mc.world.getLightLevel(pos);
                if (light <= 7) {
                    String txt = "Light: " + light;
                    int w = tr.getWidth(txt);
                    ctx.drawText(tr, txt, (scaledW - w) / 2, scaledH - 80,
                            light <= 3 ? 0xFFFF3333 : 0xFFFFAA00, true);
                }
            }

            // 3. Item Drop Nama & Jumlah (kayak "Leather x2")
            ItemEntity nearest = null;
            double best = 5.0;
            for (var e : mc.world.getEntities()) {
                if (e instanceof ItemEntity ie) {
                    double d = ie.distanceTo(mc.player);
                    if (d < best) {
                        best = d;
                        nearest = ie;
                    }
                }
            }
            if (nearest != null) {
                String name = nearest.getStack().getName().getString();
                int count = nearest.getStack().getCount();
                String label = name + " x" + count;
                int w = tr.getWidth(label);
                ctx.drawText(tr, label, (scaledW - w) / 2, scaledH / 2 - 40,
                        0xFFFFFFFF, true);
            }

            // 4. Pickup Toast (pojok kanan bawah sederhana)
            if (SlinkConfig.pickupToast) {
                var stack = mc.player.getMainHandStack();
                if (!stack.isEmpty()) {
                    String toast = "+ " + stack.getName().getString();
                    int w = tr.getWidth(toast);
                    int tx = scaledW - w - 10;
                    int ty = scaledH - 60;
                    ctx.fill(tx - 4, ty - 2, tx + w + 4, ty + 10, 0xAA0B0F14);
                    ctx.drawText(tr, toast, tx, ty, 0xFF00E5FF, true);
                }
            }

            // 5. Custom Crosshair
            if (SlinkConfig.customCrosshair) {
                int cx = scaledW / 2;
                int cy = scaledH / 2;
                ctx.fill(cx - 6, cy, cx + 6, cy + 1, SlinkConfig.crosshairColor);
                ctx.fill(cx, cy - 6, cx + 1, cy + 6, SlinkConfig.crosshairColor);
            }
        });
    }

    private static String capitalize(String s) {
        if (s == null || s.isEmpty()) return s;
        return Character.toUpperCase(s.charAt(0)) + s.substring(1);
    }
}
