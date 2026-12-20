package com.slink.client.gui;

import com.slink.client.SlinkConfig;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

public class SlinkGui extends Screen {
    private int selectedTab = 0;
    private final String[] tabs = {"HUD", "World", "Style", "General"};

    public SlinkGui() {
        super(Text.literal("SlinkClient GUI"));
    }

    @Override
    protected void init() {
        // Tombol Done
        addDrawableChild(ButtonWidget.builder(
            Text.literal("✔ Done"),
            b -> close()
        ).dimensions(12, height - 30, 90, 20).build());

        // Sidebar kategori
        int ty = 50;
        for (int i = 0; i < tabs.length; i++) {
            final int idx = i;
            addDrawableChild(ButtonWidget.builder(
                Text.literal(tabs[i]),
                b -> {
                    selectedTab = idx;
                    clearAndInit();
                }
            ).dimensions(10, ty, 80, 20).build());
            ty += 24;
        }

        int x = 110;
        int y = 90;

        if (selectedTab == 0) { // HUD
            y = addSwitch(x, y, "Biome & Time HUD", SlinkConfig.biomeHud, v -> SlinkConfig.biomeHud = v);
            y = addSwitch(x, y, "Light Overlay", SlinkConfig.lightOverlay, v -> SlinkConfig.lightOverlay = v);
            y = addSwitch(x, y, "Pickup Toast", SlinkConfig.pickupToast, v -> SlinkConfig.pickupToast = v);
            y = addSwitch(x, y, "Potato Mode", SlinkConfig.potatoMode, v -> SlinkConfig.potatoMode = v);
            y = addSwitch(x, y, "Health Bar", SlinkConfig.healthBar, v -> SlinkConfig.healthBar = v);
            y = addSwitch(x, y, "Self Nametag F3", SlinkConfig.selfNametagF3, v -> SlinkConfig.selfNametagF3 = v);
        } else if (selectedTab == 1) { // World
            y = addSwitch(x, y, "Custom Sky", SlinkConfig.customSky, v -> SlinkConfig.customSky = v);
            y = addCycle(x, y, "Sky Preset", getSkyName(), b -> cycleSky(b));
            y = addSwitch(x, y, "Fullbright", SlinkConfig.fullbright, v -> SlinkConfig.fullbright = v);
            y = addSwitch(x, y, "DeathInfo", SlinkConfig.deathInfo, v -> SlinkConfig.deathInfo = v);
        } else if (selectedTab == 2) { // Style
            y = addSwitch(x, y, "Custom Crosshair", SlinkConfig.customCrosshair, v -> SlinkConfig.customCrosshair = v);
            y = addSwitch(x, y, "Block Outline", SlinkConfig.blockOutline, v -> SlinkConfig.blockOutline = v);
        } else { // General
            y = addSwitch(x, y, "Auto Sprint", SlinkConfig.autoSprint, v -> SlinkConfig.autoSprint = v);
            y = addSwitch(x, y, "Auto GG", SlinkConfig.autoGG, v -> SlinkConfig.autoGG = v);
        }
    }

    private int addSwitch(int x, int y, String name, boolean value, java.util.function.Consumer<Boolean> setter) {
        addDrawableChild(ButtonWidget.builder(
            Text.literal(name + ": " + (value ? "ON" : "OFF")),
            b -> {
                boolean now = !getBool(name);
                setter.accept(now);
                b.setMessage(Text.literal(name + ": " + (now ? "ON" : "OFF")));
            }
        ).dimensions(x, y, 200, 20).build());
        return y + 26;
    }

    private int addCycle(int x, int y, String name, String current, java.util.function.Consumer<ButtonWidget> action) {
        ButtonWidget[] btn = new ButtonWidget[1];
        btn[0] = ButtonWidget.builder(
            Text.literal(name + ": " + current),
            b -> action.accept(b)
        ).dimensions(x, y, 200, 20).build();
        addDrawableChild(btn[0]);
        return y + 26;
    }

    private boolean getBool(String name) {
        return switch (name) {
            case "Biome & Time HUD" -> SlinkConfig.biomeHud;
            case "Light Overlay" -> SlinkConfig.lightOverlay;
            case "Pickup Toast" -> SlinkConfig.pickupToast;
            case "Potato Mode" -> SlinkConfig.potatoMode;
            case "Health Bar" -> SlinkConfig.healthBar;
            case "Self Nametag F3" -> SlinkConfig.selfNametagF3;
            case "Custom Sky" -> SlinkConfig.customSky;
            case "Fullbright" -> SlinkConfig.fullbright;
            case "DeathInfo" -> SlinkConfig.deathInfo;
            case "Custom Crosshair" -> SlinkConfig.customCrosshair;
            case "Block Outline" -> SlinkConfig.blockOutline;
            case "Auto Sprint" -> SlinkConfig.autoSprint;
            case "Auto GG" -> SlinkConfig.autoGG;
            default -> false;
        };
    }

    // Sky preset
    private int skyIdx = 0;
    private final String[] skyNames = {"Clear Blue", "Sunset Orange", "Night Purple", "Pink Dream"};
    private final int[] skyColors = {0xFF00BFFF, 0xFFFF8C42, 0xFF6A0DAD, 0xFFFF69B4};

    private String getSkyName() {
        return skyNames[skyIdx];
    }

    private void cycleSky(ButtonWidget b) {
        skyIdx = (skyIdx + 1) % skyNames.length;
        SlinkConfig.skyColor = skyColors[skyIdx];
        b.setMessage(Text.literal("Sky Preset: " + skyNames[skyIdx]));
    }

    @Override
    public void render(DrawContext ctx, int mouseX, int mouseY, float delta) {
        ctx.fill(0, 0, width, height, 0xCC0B0F14);

        ctx.fill(0, 0, width, 36, 0xFF0F131A);
        ctx.drawText(textRenderer, "✦ SlinkClient", 12, 12, 0xFF00E5FF, true);
        ctx.drawText(textRenderer, "Right Shift = Tutup", width - 150, 12, 0xFF888888, true);

        ctx.fill(0, 36, 100, height, 0xAA0B0F14);

        int px = 110;
        int py = 50;
        ctx.fill(px, py, width - 20, height - 40, 0xAA121821);
        ctx.fill(px, py, width - 20, py + 1, 0xFF00E5FF);

        ctx.drawText(textRenderer, tabs[selectedTab], px + 10, py + 8, 0xFF00E5FF, true);

        super.render(ctx, mouseX, mouseY, delta);
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
}
