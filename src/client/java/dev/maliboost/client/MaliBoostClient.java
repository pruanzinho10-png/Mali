package dev.maliboost.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import org.lwjgl.glfw.GLFW;

public final class MaliBoostClient implements ClientModInitializer {
    private static volatile boolean hideParticles = true;
    private static KeyBinding toggleParticlesKey;

    public static boolean shouldHideParticles() {
        return hideParticles;
    }

    @Override
    public void onInitializeClient() {
        KeyBinding.Category category =
                KeyBinding.Category.create(Identifier.of("maliboost", "main"));

        toggleParticlesKey = KeyBindingHelper.registerKeyBinding(
                new KeyBinding(
                        "key.maliboost.toggle_particles",
                        InputUtil.Type.KEYSYM,
                        GLFW.GLFW_KEY_P,
                        category
                )
        );

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (toggleParticlesKey.wasPressed()) {
                hideParticles = !hideParticles;

                if (client.player != null) {
                    String state = hideParticles ? "ATIVADA" : "DESATIVADA";
                    client.player.sendMessage(
                            Text.literal("MaliBoost: partículas " + state),
                            true
                    );
                }
            }
        });
    }
}
