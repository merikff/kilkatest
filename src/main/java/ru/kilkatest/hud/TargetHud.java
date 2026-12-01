// Фон полоски здоровья
        drawRoundedRect(
                context,
                x + 58,
                y + 47,
                120,
                7,
                3,
                BAR_BACKGROUND
        );

        // Заполнение здоровья
        int healthWidth =
                Math.round(120 * healthPercent);

        if (healthWidth > 0) {
            drawRoundedRect(
                    context,
                    x + 58,
                    y + 47,
                    healthWidth,
                    7,
                    3,
                    HEALTH_COLOR
            );
        }

        // Фон золотой полоски
        drawRoundedRect(
                context,
                x + 58,
                y + 61,
                120,
                5,
                2,
                BAR_BACKGROUND
        );

        // Золотое дополнительное здоровье
        int absorptionWidth =
                Math.round(120 * absorptionPercent);

        if (absorptionWidth > 0) {
            drawRoundedRect(
                    context,
                    x + 58,
                    y + 61,
                    absorptionWidth,
                    5,
                    2,
                    ABSORPTION_COLOR
            );
        }
    }

    // Рисование прямоугольника со скруглёнными углами
    private static void drawRoundedRect(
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

            double offset = 0;

            if (row < r) {
                double dy = r - row - 0.5;
                offset = r - Math.sqrt(r * r - dy * dy);

            } else if (row >= height - r) {
                double dy = row - (height - r) + 0.5;
                offset = r - Math.sqrt(r * r - dy * dy);
            }

            int inset = (int) Math.ceil(offset);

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
