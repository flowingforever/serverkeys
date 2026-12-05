package io.github.flowingforever.serverkeys.keymappings;

import com.mojang.blaze3d.platform.InputConstants;
import io.github.flowingforever.serverkeys.ServerKeysMod;
import io.github.flowingforever.serverkeys.mixin.client.KeyMappingAccessor;
import io.github.flowingforever.serverkeys.payloads.HandshakePayload;
import io.github.flowingforever.serverkeys.payloads.KeyPressPayload;
import io.github.flowingforever.serverkeys.util.network.KeyPressData;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.client.KeyMapping;

public class KeyPacketSending {

    public static void sendHandshake() {
        ClientPlayNetworking.send(new HandshakePayload());
        ServerKeysMod.LOGGER.info("Attempting to send the handshake packet...");
    }

    public static KeyMapping getKeyBinding(InputConstants.Key code) {
        return KeyMappingAccessor.getKeyBindings().get(code);
    }

    public static void sendKey(KeyPressData data) {
        ClientPlayNetworking.send(new KeyPressPayload(data.getId().getNamespace(), data.getId().getPath(), data.isRelease()));
    }

}
