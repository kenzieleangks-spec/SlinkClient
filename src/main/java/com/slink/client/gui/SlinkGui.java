package com.slink.client.gui;

import com.slink.client.SlinkConfig;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

public class SlinkGui extends Screen {
    public SlinkGui() {
        super(Text.literal("SlinkClient GUI"));
    }

    @Override
    protected void init() {
        int y = 50;
        addToggle(y, "Fullbright", SlinkConfig.fullbright, v -> SlinkConfig.fullbright = v); y += 26;
        addToggle(y, "Custom Crosshair", SlinkConfig.customCrosshair, v -> SlinkConfig.customCrosshair = v); y += 26;
        addToggle(y, "Block Outline", SlinkConfig.blockOutline, v -> SlinkConfig.blockOutline = v); y += 26;
        addToggle(y, "Biome & Time HUD", SlinkConfig.biomeHud, v -> SlinkConfig.biomeHud = v); y += 26;
        addToggle(y, "Light Overlay", SlinkConfig.lightOverlay, v -> SlinkConfig.lightOverlay = v); y += 26;
        addToggle(y, "Pickup Toast", SlinkConfig.pickupToast, v -> SlinkConfig.pickupToast = v); y += 26;
        addToggle(y, "Potato Mode", SlinkConfig.potatoMode, v -> SlinkConfig.potatoMode = v); y += 26;

        addDrawableChild(ButtonWidget.builder(
            Text.literal("Done"),
            b -> close()
        ).dimensions(width / 2 - 40, height - 40, 80, 20).build());
    }

    private void addToggle(int y, String name, boolean initial, java.util.function.Consumer<Boolean> setter) {
        ButtonWidget[] btn = new ButtonWidget[1];
        btn[0] = ButtonWidget.builder(
            Text.literal(name + ": " + (initial ? "ON" : "OFF")),
            b -> {
                boolean now = !getState(name, initial);
                setter.accept(now);
                b.setMessage(Text.literal(name + ": " + (now ? "ON" : "OFF")));
            }
        ).dimensions(width / 2 - 90, y, 180, 20).build();
        addDrawableChild(btn[0]);
    }

    private boolean getState(String name, boolean fallback) {
        return switch (name) {
            case "Fullbright" -> SlinkConfig.fullbright;
            case "Custom Crosshair" -> SlinkConfig.customCrosshair;
            case "Block Outline" -> SlinkConfig.blockOutline;
            case "Biome & Time HUD" -> SlinkConfig.biomeHud;
            case "Light Overlay" -> SlinkConfig.lightOverlay;
            case "Pickup Toast" -> SlinkConfig.pickupToast;
            case "Potato Mode" -> SlinkConfig.potatoMode;
            default -> fallback;
        };
    }

    @Override
    public void render(DrawContext ctx, int mouseX, int mouseY, float delta) {
        ctx.fill(0, 0, width, height, 0xCC0B0F14);
        ctx.fill(0, 0, width, 30, 0xFF000000);
        ctx.drawText(textRenderer, "SLINK CLIENT", 10, 10, 0xFF00E5FF, true);
        ctx.drawText(textRenderer, "Right Shift = Tutup", width - 130, 10, 0xFF888888, true);
        super.render(ctx, mouseX, mouseY, delta);
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
}
