package ru.kilkatest;

import ru.kilkatest.modules.TargetSelector;
import net.fabricmc.api.ClientModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class KilkaTest implements ClientModInitializer {

    public static final String MOD_ID = "kilkatest";

    public static final Logger LOGGER =
            LoggerFactory.getLogger(MOD_ID);

    public static final TargetSelector TARGET_SELECTOR =
            new TargetSelector();

    @Override
    public void onInitializeClient() {
        LOGGER.info("KilkaTest successfully loaded!");
    }
}
