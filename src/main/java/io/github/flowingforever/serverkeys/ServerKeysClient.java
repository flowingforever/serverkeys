package io.github.flowingforever.serverkeys;

import io.github.flowingforever.serverkeys.keymappings.ServerKeys;
import io.github.flowingforever.serverkeys.payloads.AddKeyPayload;
import io.github.flowingforever.serverkeys.payloads.HandshakePayload;
import io.github.flowingforever.serverkeys.payloads.KeyPressPayload;
import io.github.flowingforever.serverkeys.payloads.LoadKeysPayload;
import io.github.flowingforever.serverkeys.util.network.KeyAddData;
import io.github.flowingforever.serverkeys.util.saving.KeyMappingSaving;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.minecraft.resources.Identifier;

public class ServerKeysClient implements ClientModInitializer {

    @Override
    public void onInitializeClient() {

        PayloadTypeRegistry.clientboundPlay().register(AddKeyPayload.TYPE, AddKeyPayload.CODEC);
        PayloadTypeRegistry.serverboundPlay().register(HandshakePayload.TYPE, HandshakePayload.CODEC);
        PayloadTypeRegistry.serverboundPlay().register(KeyPressPayload.TYPE, KeyPressPayload.CODEC);
        PayloadTypeRegistry.clientboundPlay().register(LoadKeysPayload.TYPE, LoadKeysPayload.CODEC);

        ClientPlayConnectionEvents.DISCONNECT.register(((handler, client) -> ServerKeys.handleDisconnect()));
        ClientPlayConnectionEvents.JOIN.register((handler, sender, server) -> ServerKeys.handleConnect());

        ClientPlayNetworking.registerGlobalReceiver(AddKeyPayload.TYPE, ((payload, context) -> {

            KeyAddData data = new KeyAddData(
                    Identifier.fromNamespaceAndPath(payload.namespace(), payload.key()),
                    payload.name(),
                    payload.category(),
                    payload.defKey(),
                    new int[]{-1}
            );

            context.client().execute(() -> ServerKeys.add(data));
        }));

        ClientPlayNetworking.registerGlobalReceiver(LoadKeysPayload.TYPE, ((payload, context) -> context.client().execute(KeyMappingSaving::load)));

    }

}
