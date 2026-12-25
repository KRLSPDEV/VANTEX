package dev.krlspdev.vantex.config;

import dev.krlspdev.vantex.VantexClient;
import net.fabricmc.loader.api.FabricLoader;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

/** User-editable settings stored in config/vantex.properties. */
public final class VantexConfig {
    private static final Path CONFIG_PATH =
            FabricLoader.getInstance().getConfigDir().resolve("vantex.properties");

    private static boolean particleDistanceCulling = true;
    private static double maxParticleDistance = 96.0;
    private static boolean entityDistanceCulling = true;
    private static double maxEntityDistance = 128.0;
    private static boolean hostileMobHide = false;

    private VantexConfig() {}

    public static void load() {
        Properties properties = new Properties();
        if (Files.exists(CONFIG_PATH)) {
            try (InputStream input = Files.newInputStream(CONFIG_PATH)) {
                properties.load(input);
            } catch (IOException exception) {
                VantexClient.LOGGER.warn("Could not read VANTEX config; using defaults.", exception);
            }
        }
        particleDistanceCulling = Boolean.parseBoolean(properties.getProperty("particleDistanceCulling", "true"));
        entityDistanceCulling = Boolean.parseBoolean(properties.getProperty("entityDistanceCulling", "true"));
        hostileMobHide = Boolean.parseBoolean(properties.getProperty("hostileMobHide", "false"));
        maxParticleDistance = readDistance(properties, "maxParticleDistance", 96.0);
        maxEntityDistance = readDistance(properties, "maxEntityDistance", 128.0);
        save();
    }

    private static double readDistance(Properties properties, String key, double fallback) {
        try {
            double value = Double.parseDouble(properties.getProperty(key, Double.toString(fallback)));
            return Double.isFinite(value) && value >= 0.0 ? value : fallback;
        } catch (NumberFormatException exception) {
            VantexClient.LOGGER.warn("Invalid {}; using {}.", key, fallback);
            return fallback;
        }
    }

    public static void save() {
        Properties properties = new Properties();
        properties.setProperty("particleDistanceCulling", Boolean.toString(particleDistanceCulling));
        properties.setProperty("maxParticleDistance", Double.toString(maxParticleDistance));
        properties.setProperty("entityDistanceCulling", Boolean.toString(entityDistanceCulling));
        properties.setProperty("maxEntityDistance", Double.toString(maxEntityDistance));
        properties.setProperty("hostileMobHide", Boolean.toString(hostileMobHide));
        try {
            Files.createDirectories(CONFIG_PATH.getParent());
            try (OutputStream output = Files.newOutputStream(CONFIG_PATH)) {
                properties.store(output, "VANTEX Performance Client settings");
            }
        } catch (IOException exception) {
            VantexClient.LOGGER.warn("Could not save VANTEX config.", exception);
        }
    }

    public static boolean isParticleDistanceCullingEnabled() { return particleDistanceCulling && maxParticleDistance > 0.0; }
    public static boolean isEntityDistanceCullingEnabled() { return entityDistanceCulling && maxEntityDistance > 0.0; }
    public static boolean isHostileMobHideEnabled() { return hostileMobHide; }
    public static double getMaxParticleDistanceSquared() { return maxParticleDistance * maxParticleDistance; }
    public static double getMaxEntityDistanceSquared() { return maxEntityDistance * maxEntityDistance; }
    public static double getMaxParticleDistance() { return maxParticleDistance; }
    public static double getMaxEntityDistance() { return maxEntityDistance; }

    public static void setParticleDistanceCulling(boolean enabled) { particleDistanceCulling = enabled; save(); }
    public static void setEntityDistanceCulling(boolean enabled) { entityDistanceCulling = enabled; save(); }
    public static void setHostileMobHide(boolean enabled) { hostileMobHide = enabled; save(); }
    public static void adjustParticleDistance(double amount) {
        maxParticleDistance = clamp(maxParticleDistance + amount, 16.0, 256.0);
        save();
    }
    public static void adjustEntityDistance(double amount) {
        maxEntityDistance = clamp(maxEntityDistance + amount, 32.0, 256.0);
        save();
    }
    private static double clamp(double value, double min, double max) {
        return Math.max(min, Math.min(max, value));
    }
}
