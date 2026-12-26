package nishio.visualswitchcraft;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.api.ModInitializer;
import net.minecraft.resources.Identifier;
import nishio.visualswitchcraft.Quest1.CubeRenderer;
import nishio.visualswitchcraft.Quest2.JumpEffectManager;
import nishio.visualswitchcraft.Quest3.FallEffectManager;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class VisualsAndWithcraftClient implements ClientModInitializer {
	public static final String MOD_ID = "visuals-and-withcraft-sidequest";

	// This logger is used to write text to the console and the log file.
	// It is considered best practice to use your mod id as the logger's name.
	// That way, it's clear which mod wrote info, warnings, and errors.
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitializeClient() {
		// This code runs as soon as Minecraft is in a mod-load-ready state.
		// However, some things (like resources) may still be uninitialized.
		// Proceed with mild caution.

		LOGGER.info("Hello Fabric world!");

		CubeRenderer.register();
		JumpEffectManager.register();
		FallEffectManager.register();
		ModShaders.register();
	}

	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}
}
