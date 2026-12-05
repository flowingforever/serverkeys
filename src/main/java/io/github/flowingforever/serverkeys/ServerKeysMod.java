package io.github.flowingforever.serverkeys;

import net.fabricmc.api.ModInitializer;
import net.minecraft.resources.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ServerKeysMod implements ModInitializer {
    public static final Logger LOGGER = LoggerFactory.getLogger("serverkeys");

	@Override
	public void onInitialize() {
	}

    public static Identifier from(String value) {
        return Identifier.fromNamespaceAndPath("serverkeys", value);
    }

}