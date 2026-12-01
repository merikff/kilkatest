
package ru.kilkatest;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;

import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.text.Text;

import org.lwjgl.glfw.GLFW;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import ru.kilkatest.modules.TargetSelector;
import ru.kilkatest.modules.TargetHud;
import ru.kilkatest.modules.KillAura;

public class KilkaTest implements ClientModInitializer {

    public static final String MOD_ID = "kilkatest";

    public static final Logger LOGGER =
            LoggerFactory.getLogger(MOD_ID);

    public static final TargetSelector TARGET_SELECTOR =
            new TargetSelector();

    public static final TargetHud TARGET_HUD =
            new TargetHud(TARGET_SELECTOR);

    public static final KillAura KILL_AURA =
            new KillAura(TARGET_SELECTOR);

    private static KeyBinding toggleKillAuraKey;

    @Override
    public void onInitializeClient() {

        toggleKillAuraKey =
                KeyBindingHelper.registerKeyBinding(
                        new KeyBinding(
                                "key.kilkatest.toggle_killaura",
                                InputUtil.Type.KEYSYM,
                                GLFW.GLFW_KEY_R,
                                "category.kilkatest"
                        )
                );

        ClientTickEvents.END_CLIENT_TICK.register(client -> {

            while (toggleKillAuraKey.wasPressed()) {

                KILL_AURA.toggle();

                if (client.player != null) {
                    String status = KILL_AURA.isEnabled()
                            ? "ON"
                            : "OFF";

                    client.player.sendMessage(
                            Text.literal("KillAura: " + status),
                            true
                    );
                }
            }

            TARGET_SELECTOR.update();
            KILL_AURA.tick();
        });

        HudRenderCallback.EVENT.register((context, tickCounter) -> {
            TARGET_HUD.render(context);
        });

        LOGGER.info("KilkaTest successfully loaded!");
    }
}
