package dev.krlspdev.vantex.performance;

import dev.krlspdev.vantex.config.VantexConfig;
import net.minecraft.client.particle.BillboardParticle;
import net.minecraft.client.render.Camera;

import java.util.concurrent.atomic.LongAdder;

/**
 * Rendering-only particle distance culling.
 *
 * Particles continue ticking normally; this class only skips drawing particles
 * beyond the configured camera distance.
 */
public final class ParticleCulling {
    private static final LongAdder CULLED_THIS_SESSION = new LongAdder();

    private ParticleCulling() {
    }

    public static boolean shouldRender(BillboardParticle particle, Camera camera) {
        if (!VantexConfig.isParticleDistanceCullingEnabled()) {
            return true;
        }

        double distanceSquared = particle.getBoundingBox()
                .getCenter()
                .squaredDistanceTo(camera.getCameraPos());

        if (distanceSquared <= VantexConfig.getMaxParticleDistanceSquared()) {
            return true;
        }

        CULLED_THIS_SESSION.increment();
        return false;
    }

    public static long getCulledParticleCount() {
        return CULLED_THIS_SESSION.sum();
    }
}
