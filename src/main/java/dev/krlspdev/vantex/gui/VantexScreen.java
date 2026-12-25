package dev.krlspdev.vantex.gui;

import dev.krlspdev.vantex.config.VantexConfig;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;

/** Lightweight VANTEX control panel with live client telemetry. */
public final class VantexScreen extends Screen {
    private static final int PANEL_WIDTH = 330;
    private static final int PANEL_HEIGHT = 334;
    private int left;
    private int top;

    public VantexScreen() {
        super(Text.literal("VANTEX"));
    }

    @Override
    protected void init() {
        left = (width - PANEL_WIDTH) / 2;
        top = (height - PANEL_HEIGHT) / 2;
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        renderBackground(context, mouseX, mouseY, delta);
        left = (width - PANEL_WIDTH) / 2;
        top = (height - PANEL_HEIGHT) / 2;

        context.fill(left, top, left + PANEL_WIDTH, top + PANEL_HEIGHT, 0xF20B0D16);
        context.fill(left, top, left + PANEL_WIDTH, top + 3, 0xFF9B5CFF);
        context.fill(left + 12, top + 12, left + PANEL_WIDTH - 12, top + 13, 0xFF343044);

        context.drawTextWithShadow(textRenderer, Text.literal("VANTEX"), left + 18, top + 17, 0xFFFFFFFF);
        context.drawTextWithShadow(textRenderer, Text.literal("PERFORMANCE CONTROL"), left + 18, top + 31, 0xFFB7A4D8);

        drawFeature(context, top + 55, "Particle distance culling",
                VantexConfig.isParticleDistanceCullingEnabled(),
                "Limit: " + (int) VantexConfig.getMaxParticleDistance() + " blocks");
        drawFeature(context, top + 105, "Entity distance culling",
                VantexConfig.isEntityDistanceCullingEnabled(),
                "Limit: " + (int) VantexConfig.getMaxEntityDistance() + " blocks");

        drawFeature(context, top + 155, "Hostile mob hide",\n                VantexConfig.isHostileMobHideEnabled(),\n                "Hide hostile mobs behind blocks");\n\n        context.drawTextWithShadow(textRenderer, Text.literal("LIVE PERFORMANCE"), left + 208, top + 18, 0xFFB98BFF);
        context.fill(left + 16, top + 274, left + PANEL_WIDTH - 16, top + 225, 0xFF343044);

        int fps = MinecraftClient.getInstance().getCurrentFps();
        Runtime runtime = Runtime.getRuntime();
        long usedMiB = (runtime.totalMemory() - runtime.freeMemory()) / (1024L * 1024L);
        long maxMiB = runtime.maxMemory() / (1024L * 1024L);
        long allocatedMiB = runtime.totalMemory() / (1024L * 1024L);

        context.drawTextWithShadow(textRenderer, Text.literal("FPS"), left + 20, top + 235, 0xFFAAA6B8);
        context.drawTextWithShadow(textRenderer, Text.literal(Integer.toString(fps)), left + 72, top + 185, 0xFFFFFFFF);
        context.drawTextWithShadow(textRenderer, Text.literal("MEMORY"), left + 150, top + 185, 0xFFAAA6B8);
        context.drawTextWithShadow(textRenderer,
                Text.literal(usedMiB + " / " + maxMiB + " MiB"), left + 220, top + 185, 0xFFFFFFFF);

        context.drawTextWithShadow(textRenderer,
                Text.literal("Allocated: " + allocatedMiB + " MiB  •  Java heap in use: " + usedMiB + " MiB"),
                left + 20, top + 253, 0xFFAAA6B8);

        String particleState = VantexConfig.isParticleDistanceCullingEnabled() ? "Particle: ON" : "Particle: OFF";
        String entityState = VantexConfig.isEntityDistanceCullingEnabled() ? "Entity: ON" : "Entity: OFF";
        context.drawTextWithShadow(textRenderer, Text.literal(particleState), left + 20, top + 224,
                VantexConfig.isParticleDistanceCullingEnabled() ? 0xFFB98BFF : 0xFF888899);
        context.drawTextWithShadow(textRenderer, Text.literal(entityState), left + 150, top + 224,
                VantexConfig.isEntityDistanceCullingEnabled() ? 0xFFB98BFF : 0xFF888899);

        context.drawTextWithShadow(textRenderer,
                Text.literal("Click a feature to toggle it. Use +/- to adjust range."),
                left + 18, top + 300, 0xFFAAA6B8);
        context.drawTextWithShadow(textRenderer,
                Text.literal("Right Shift  •  ESC to close"),
                left + 18, top + 318, 0xFF9B5CFF);
        super.render(context, mouseX, mouseY, delta);
    }

    private void drawFeature(DrawContext context, int y, String name, boolean enabled, String range) {
        int x1 = left + 16;
        int x2 = left + PANEL_WIDTH - 16;
        context.fill(x1, y, x2, y + 42, 0xFF191B28);
        context.fill(x1, y, x1 + 3, y + 42, enabled ? 0xFF9B5CFF : 0xFF555565);
        context.drawTextWithShadow(textRenderer, Text.literal(name), x1 + 11, y + 7, 0xFFFFFFFF);
        context.drawTextWithShadow(textRenderer, Text.literal(range), x1 + 11, y + 23, 0xFFAAA6B8);
        String state = enabled ? "ON" : "OFF";
        int stateColor = enabled ? 0xFFB98BFF : 0xFF888899;
        context.drawTextWithShadow(textRenderer, Text.literal(state), x2 - 48, y + 7, stateColor);
        context.fill(x2 - 46, y + 23, x2 - 26, y + 39, 0xFF343044);
        context.fill(x2 - 22, y + 23, x2 - 2, y + 39, 0xFF343044);
        context.drawCenteredTextWithShadow(textRenderer, Text.literal("-"), x2 - 36, y + 26, 0xFFFFFFFF);
        context.drawCenteredTextWithShadow(textRenderer, Text.literal("+"), x2 - 12, y + 26, 0xFFFFFFFF);
    }

    @Override
    public boolean mouseClicked(Click click, boolean doubled) {
        if (click.button() != org.lwjgl.glfw.GLFW.GLFW_MOUSE_BUTTON_1) {
            if (inside(mouseX, mouseY, left + 16, hostileY, left + PANEL_WIDTH - 16, hostileY + 42)) {\n            VantexConfig.setHostileMobHide(!VantexConfig.isHostileMobHideEnabled());\n            return true;\n        }\n        return super.mouseClicked(click, doubled);
        }
        double mouseX = click.x();
        double mouseY = click.y();
        int particleY = top + 55;
        int entityY = top + 105;\n        int hostileY = top + 155;
        if (inside(mouseX, mouseY, left + 16, particleY, left + PANEL_WIDTH - 16, particleY + 42)) {
            if (mouseX >= left + PANEL_WIDTH - 68 && mouseY >= particleY + 21) {
                VantexConfig.adjustParticleDistance(mouseX < left + PANEL_WIDTH - 40 ? -16 : 16);
            } else {
                VantexConfig.setParticleDistanceCulling(!VantexConfig.isParticleDistanceCullingEnabled());
            }
            return true;
        }
        if (inside(mouseX, mouseY, left + 16, entityY, left + PANEL_WIDTH - 16, entityY + 42)) {
            if (mouseX >= left + PANEL_WIDTH - 68 && mouseY >= entityY + 21) {
                VantexConfig.adjustEntityDistance(mouseX < left + PANEL_WIDTH - 40 ? -16 : 16);
            } else {
                VantexConfig.setEntityDistanceCulling(!VantexConfig.isEntityDistanceCullingEnabled());
            }
            return true;
        }
        return super.mouseClicked(click, doubled);
    }

    private static boolean inside(double x, double y, int left, int top, int right, int bottom) {
        return x >= left && x <= right && y >= top && y <= bottom;
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
}