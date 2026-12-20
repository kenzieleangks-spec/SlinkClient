package com.slink.client;

import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.player.PlayerEntity;

public class AutoGG {
    private static long lastSend = 0;

    public static void tick(MinecraftClient mc) {
        if (mc.player == null || mc.world == null) return;

        // Cooldown 3 detik biar nggak spam
        long now = System.currentTimeMillis();
        if (now - lastSend < 3000) return;

        // Deteksi ringan: kalau pemain pakai pedang & klik kiri menyerang, nanti bisa dikembangkan
        // Untuk sekarang cuma placeholder aman biar nggak error compile
    }

    public static void sendGG(MinecraftClient mc) {
        if (mc.player == null || mc.getNetworkHandler() == null) return;
        long now = System.currentTimeMillis();
        if (now - lastSend < 3000) return;
        lastSend = now;
        mc.player.networkHandler.sendChatCommand("gg");
    }
}
