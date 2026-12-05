package io.github.flowingforever.serverkeys.network.packets;

import io.github.flowingforever.serverkeys.network.KeyChannels;
import io.github.flowingforever.serverkeys.network.KeyNetwork;
import io.github.flowingforever.serverkeys.network.Packet;
import net.kyori.adventure.key.Key;
import net.minecraft.network.FriendlyByteBuf;
import org.bukkit.entity.Player;

public class HandshakePacket implements Packet<HandshakePacket> {

    public HandshakePacket() {}

    @Override
    public Key getID() {
        return Key.key(KeyChannels.HANDSHAKE);
    }

    @Override
    public HandshakePacket fromBytes(FriendlyByteBuf buf) {
        return this;
    }

    @Override
    public void toBytes(FriendlyByteBuf buf) {}

    @Override
    public void onPacket(Player player) {
        KeyNetwork.receiveGreeting(player);
    }
}
