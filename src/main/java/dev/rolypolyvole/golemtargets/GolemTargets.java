package dev.rolypolyvole.golemtargets;

import dev.rolypolyvole.golemtargets.config.GolemTargetsConfig;
import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


public class GolemTargets implements ModInitializer {

    public static String MOD_ID = "golem-targets";
    public static Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        GolemTargetsConfig.load();
    }
}
