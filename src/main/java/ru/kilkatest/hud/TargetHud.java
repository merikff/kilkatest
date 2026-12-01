context.drawText(
                    mc.textRenderer,
                    String.format(
                            Locale.ROOT,
                            "+%.1f Absorption",
                            absorption
                    ),
                    x + 103,
                    y + 24,
                    goldColor,
                    true
            );
        }

        // Фон HP
        rounded(
                context,
                x + 48, y + 40,
                118, 6,
                3,
                barColor
        );

        // Полоска HP
        int healthWidth =
                Math.round(118 * healthPercent);

        if (healthWidth > 0) {

            rounded(
                    context,
                    x + 48, y + 40,
                    healthWidth, 6,
                    3,
                    healthColor
            );
        }

        // Фон золотого здоровья
        rounded(
                context,
                x + 48, y + 51,
                118, 4,
                2,
                barColor
        );

        // Золотая полоска
        int absorptionWidth =
                Math.round(118 * absorptionPercent);

        if (absorptionWidth > 0) {

            rounded(
                    context,
                    x + 48, y + 51,
                    absorptionWidth, 4,
                    2,
                    goldColor
            );
        }
    }

    // Градиент HP: красный -> жёлтый -> зелёный
    private static int getHealthColor(float percent) {

        percent = Math.max(0, Math.min(1, percent));

        if (percent < 0.5f) {
            return interpolate(
                    0xFFFF4545,
                    0xFFFFC94A,
                    percent * 2f
            );
        }

        return interpolate(
                0xFFFFC94A,
                0xFF45D483,
                (percent - 0.5f) * 2f
        );
    }

    // Смешивание двух цветов
    private static int interpolate(
            int color1,
            int color2,
            float progress
    ) {

        progress = Math.max(0, Math.min(1, progress));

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

    // Управление прозрачностью
    private static int alpha(int color, float opacity) {

        int originalAlpha = (color >>> 24) & 255;

        int newAlpha = Math.round(
                originalAlpha * opacity
        );

        return (color & 0x00FFFFFF) | (newAlpha << 24);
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
        ); //не грусти пупсик
      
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
