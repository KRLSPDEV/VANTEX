package dev.krlspdev.vantex.config;

import dev.krlspdev.vantex.VantexClient;
import net.fabricmc.loader.api.FabricLoader;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

/**
 * Small, user-editable configuration stored in config/vantex.properties.
 */
public final class VantexConfig {
    private static final Path CONFIG_PATH =
            FabricLoader.getInstance().getConfigDir().resolve("vantex.properties");

    private static boolean particleDistanceCulling = true;
    private static double maxParticleDistance = 96.0;

    private VantexConfig() {
    }

    public static void load() {
        Properties properties = new Properties();

        if (Files.exists(CONFIG_PATH)) {
            try (InputStream input = Files.newInputStream(CONFIG_PATH)) {
                properties.load(input);
            } catch (IOException exception) {
                VantexClient.LOGGER.warn("Could not read VANTEX config; using defaults.", exception);
            }
        }

        particleDistanceCulling = Boolean.parseBoolean(
                properties.getProperty("particleDistanceCulling", "true"));

        try {
            maxParticleDistance = Double.parseDouble(
                    properties.getProperty("maxParticleDistance", "96.0"));
        } catch (NumberFormatException exception) {
            maxParticleDistance = 96.0;
            VantexClient.LOGGER.warn("Invalid maxParticleDistance; using 96.0 blocks.");
        }

        if (!Double.isFinite(maxParticleDistance)) {
            maxParticleDistance = 96.0;
        }

        save();
    }

    public static void save() {
        Properties properties = new Properties();
        properties.setProperty("particleDistanceCulling", Boolean.toString(particleDistanceCulling));
        properties.setProperty("maxParticleDistance", Double.toString(maxParticleDistance));
        properties.setProperty(
                "comment",
                "Set particleDistanceCulling=false or maxParticleDistance=0 to disable distance culling.");

        try {
            Files.createDirectories(CONFIG_PATH.getParent());
            try (OutputStream output = Files.newOutputStream(CONFIG_PATH)) {
                properties.store(output, "VANTEX Performance Client settings");
            }
        } catch (IOException exception) {
            VantexClient.LOGGER.warn("Could not save VANTEX config.", exception);
        }
    }

    public static boolean isParticleDistanceCullingEnabled() {
        return particleDistanceCulling && maxParticleDistance > 0.0;
    }

    public static double getMaxParticleDistanceSquared() {
        return maxParticleDistance * maxParticleDistance;
    }
}
