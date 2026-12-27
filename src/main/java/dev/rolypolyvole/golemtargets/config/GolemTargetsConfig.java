package dev.rolypolyvole.golemtargets.config;

import dev.rolypolyvole.golemtargets.GolemTargets;
import net.fabricmc.loader.api.FabricLoader;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

public class GolemTargetsConfig {

    private static final Path CONFIG_PATH = FabricLoader.getInstance().getConfigDir().resolve("golem-targets.properties");

    public static double IRON_GOLEM_RANGE = 48.0;
    public static double SNOW_GOLEM_RANGE = 48.0;

    public static double ironRangeSquared() {
        return IRON_GOLEM_RANGE * IRON_GOLEM_RANGE;
    }

    public static double snowRangeSquared() {
        return SNOW_GOLEM_RANGE * SNOW_GOLEM_RANGE;
    }

    public static void load() {
        if (!Files.exists(CONFIG_PATH)) {
            save();
            return;
        }

        Properties props = new Properties();

        try (InputStream input = Files.newInputStream(CONFIG_PATH)) {
            props.load(input);

            String oldRange = props.getProperty("range", "48.0");

            IRON_GOLEM_RANGE = Double.parseDouble(props.getProperty("range_iron", oldRange));
            SNOW_GOLEM_RANGE = Double.parseDouble(props.getProperty("range_snow", oldRange));

            if (!props.containsKey("range_iron") || !props.containsKey("range_snow")) save();
        } catch (IOException | NumberFormatException error) {
            save();
        }
    }

    public static void save() {
        Properties props = new Properties();

        props.setProperty("range_iron", String.valueOf(IRON_GOLEM_RANGE));
        props.setProperty("range_snow", String.valueOf(SNOW_GOLEM_RANGE));

        try (OutputStream out = Files.newOutputStream(CONFIG_PATH)) {
            props.store(out, "Golem Targets Config");
        } catch (IOException e) {
            GolemTargets.LOGGER.error(e.getMessage());
        }
    }
}
