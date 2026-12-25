package dev.krlspdev.vantex;

import dev.krlspdev.vantex.config.VantexConfig;
import net.fabricmc.api.ClientModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class VantexClient implements ClientModInitializer {
    public static final String MOD_ID = "vantex";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitializeClient() {
        VantexConfig.load();
        LOGGER.info("VANTEX Performance Client {} initialized.", BuildInfo.VERSION);
        LOGGER.info("Particle distance culling: {} ({} block limit)",
                VantexConfig.isParticleDistanceCullingEnabled() ? "enabled" : "disabled",
                VantexConfig.getMaxParticleDistanceSquared() > 0
                        ? Math.sqrt(VantexConfig.getMaxParticleDistanceSquared()) : "unlimited");
    }
}
