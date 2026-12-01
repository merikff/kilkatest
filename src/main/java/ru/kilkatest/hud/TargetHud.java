
package ru.kilkatest.modules;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.entity.LivingEntity;

import java.util.Locale;

public class TargetHud {

    private final TargetSelector targetSelector;

    private static final int WIDTH = 190;
    private static final int HEIGHT = 62;

    public TargetHud(TargetSelector targetSelector) {
        this.targetSelector = targetSelector;
    }

    public void render(DrawContext context) {

        MinecraftClient mc = MinecraftClient.getInstance();

        if (mc.player == null || mc.world == null) {
            return;
        }

        LivingEntity target = targetSelector.getTarget();

        if (target == null || !target.isAlive()) {
            return;
        }

        int screenWidth = mc.getWindow().getScaledWidth();
        int screenHeight = mc.getWindow().getScaledHeight();

        int x = (screenWidth - WIDTH) / 2;
        int y = screenHeight / 2 + 25;

        float health = target.getHealth();
        float maxHealth = target.getMaxHealth();
        float absorption = target.getAbsorptionAmount();

        if (maxHealth <= 0) {
            return;
        }

        float healthPercent = clamp(health / maxHealth);
        float absorptionPercent = clamp(absorption / maxHealth);

        int healthColor = getHealthColor(healthPercent);

        int backgroundColor = 0xD9161922;
        int barBackground = 0xFF353945;
        int whiteColor = 0xFFFFFFFF;
        int goldColor = 0xFFFFC94A;

        // Основной фон
        rounded(
                context,
                x, y,
                WIDTH, HEIGHT,
                7,
                backgroundColor
        );

        // Имя цели
        String targetName = target.getName().getString();

        context.drawTextWithShadow(
                mc.textRenderer,
                targetName,
                x + 12,
                y + 9,
                whiteColor
        );

        // Текущее здоровье
        String healthText = String.format(
                Locale.ROOT,
                "%.1f / %.1f HP",
                health,
                maxHealth
        );

        context.drawTextWithShadow(
                mc.textRenderer,
                healthText,
                x + 12,
                y + 25,
                healthColor
        );

        // Поглощение
        if (absorption > 0) {

            String absorptionText = String.format(
                    Locale.ROOT,
                    "+%.1f Absorption",
                    absorption
            );

            context.drawTextWithShadow(
                    mc.textRenderer,
                    absorptionText,
                    x + 105,
                    y + 25,
                    goldColor
            );
        }

        // Фон полоски HP
        rounded(
                context,
                x + 12,
                y + 43,
                166,
                6,
                3,
                barBackground
        );

        // Полоска HP
        int healthWidth = Math.round(166 * healthPercent);

        if (healthWidth > 0) {
            rounded(
                    context,
                    x + 12,
                    y + 43,
                    healthWidth,
                    6,
                    3,
                    healthColor
            );
        }

        // Полоска Absorption
        if (absorption > 0) {

            int absorptionWidth = Math.round(
                    166 * absorptionPercent
            );

            if (absorptionWidth > 0) {
                rounded(
                        context,
                        x + 12,
                        y + 53,
                        absorptionWidth,
                        3,
                        1,
                        goldColor
                );
            }
        }
    }

    private static float clamp(float value) {
        return Math.max(0.0f, Math.min(1.0f, value));
    }

    // Красный -> жёлтый -> зелёный
    private static int getHealthColor(float percent) {

        percent = clamp(percent);

        if (percent < 0.5f) {
            return interpolate(
                    0xFFFF4545,
                    0xFFFFC94A,
                    percent * 2.0f
            );
        }

        return interpolate(
                0xFFFFC94A,
                0xFF45D483,
                (percent - 0.5f) * 2.0f
        );
    }

    private static int interpolate(
            int color1,
            int color2,
            float progress
    ) {

        progress = clamp(progress);

        int r1 = (color1 >> 16) & 255;
        int g1 = (color1 >> 8) & 255;
        int b1 = color1 & 255;

        int r2 = (color2 >> 16) & 255;
        int g2 = (color2 >> 8) & 255;
        int b2 = color2 & 255;

        int r = (int) (r1 + (r2 - r1) * progress);
        int g = (int) (g1 + (g2 - g1) * progress);
        int b = (int) (b1 + (b2 - b1) * progress);

        return 0xFF000000 | (r << 16) | (g << 8) | b;
    }

    // Скруглённый прямоугольник
    private static void rounded(
            DrawContext context,
            int x,
            int y,
            int width,
            int height,
            int radius,
            int color
    ) {

        if (width <= 0 || height <= 0) {
            return;
        }

        int r = Math.min(
                radius,
                Math.min(width / 2, height / 2)
        );

        for (int row = 0; row < height; row++) {

            double dy = 0;
            int inset = 0;

            if (row < r) {
                dy = r - row - 0.5;

                inset = (int) Math.ceil(
                        r - Math.sqrt(r * r - dy * dy)
                );

            } else if (row >= height - r) {

                dy = row - (height - r) + 0.5;

                inset = (int) Math.ceil(
                        r - Math.sqrt(r * r - dy * dy)
                );
            }

            context.fill(
                    x + inset,
                    y + row,
                    x + width - inset,
                    y + row + 1,
                    color
            );
        }
    }
}
