package ru.kilkatest;

import net.fabricmc.api.ClientModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class KilkaTest implements ClientModInitializer {

    public static final String MOD_ID = "kilkatest";
    public static final Logger LOGGER =
            LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitializeClient() {
        LOGGER.info("KilkaTest successfully loaded!");
    }
}
