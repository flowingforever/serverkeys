package io.github.flowingforever.serverkeys.util;

import io.github.flowingforever.serverkeys.ServerKeysMod;
import net.minecraft.resources.Identifier;

public class KeyPacketChannels {

    public static final Identifier HANDSHAKE_CHANNEL = ServerKeysMod.from("greeting");
    public static final Identifier ADD_KEY_CHANNEL = ServerKeysMod.from("addkey");
    public static final Identifier LOAD_CHANNEL = ServerKeysMod.from("load");
    public static final Identifier KEY_CHANNEL = ServerKeysMod.from("keybind");

}
