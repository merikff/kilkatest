
package ru.kilkatest;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import ru.kilkatest.modules.TargetSelector;
import ru.kilkatest.modules.TargetHud;

public class KilkaTest implements ClientModInitializer {

    public static final String MOD_ID = "kilkatest";

    public static final Logger LOGGER =
            LoggerFactory.getLogger(MOD_ID);

    public static final TargetSelector TARGET_SELECTOR =
            new TargetSelector();

    public static final TargetHud TARGET_HUD =
            new TargetHud(TARGET_SELECTOR);

    @Override
    public void onInitializeClient() {

        // Обновление выбора цели каждый клиентский тик
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            TARGET_SELECTOR.update();
        });

        // Отрисовка Target HUD
        HudRenderCallback.EVENT.register((context, tickCounter) -> {
            TARGET_HUD.render(context);
        });

        LOGGER.info("KilkaTest successfully loaded!");
    }
}
