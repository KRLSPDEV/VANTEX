package dev.krlspdev.vantex;

import dev.krlspdev.vantex.config.VantexConfig;
import dev.krlspdev.vantex.gui.VantexScreen;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.util.Identifier;
import org.lwjgl.glfw.GLFW;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class VantexClient implements ClientModInitializer {
    public static final String MOD_ID = "vantex";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);
    private static KeyBinding openMenuKey;

    @Override
    public void onInitializeClient() {
        VantexConfig.load();
        openMenuKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.vantex.open_menu",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_RIGHT_SHIFT,
                KeyBinding.Category.MISC
        ));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (openMenuKey.wasPressed()) {
                if (client.currentScreen == null) {
                    client.setScreen(new VantexScreen());
                }
            }
        });

        LOGGER.info("VANTEX Performance Client {} initialized.", BuildInfo.VERSION);
        LOGGER.info("Particle distance culling: {}",
                VantexConfig.isParticleDistanceCullingEnabled() ? "enabled" : "disabled");
        LOGGER.info("Entity distance culling: {}",
                VantexConfig.isEntityDistanceCullingEnabled() ? "enabled" : "disabled");
    }
}
