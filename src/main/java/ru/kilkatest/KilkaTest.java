package ru.kilkatest;

import ru.kilkatest.modules.TargetSelector:
import net.fabricmc.api.ClientModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class static TargetSelecrot TARGET_SELECTOR =
               new TargetSelector();
public class KilkaTest implements ClientModInitializer {

    public static final String MOD_ID = "kilkatest";
    public static final Logger LOGGER =
            LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitializeClient() {
        LOGGER.info("KilkaTest successfully loaded!");
    }
}
