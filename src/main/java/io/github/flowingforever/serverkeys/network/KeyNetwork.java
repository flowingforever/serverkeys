package io.github.flowingforever.serverkeys.network;

import io.github.flowingforever.serverkeys.ServerKeys;
import io.github.flowingforever.serverkeys.api.KeyHandshakeEvent;
import io.github.flowingforever.serverkeys.api.KeyLoadEvent;
import io.github.flowingforever.serverkeys.api.KeyPressEvent;
import io.github.flowingforever.serverkeys.api.KeyReleaseEvent;
import io.github.flowingforever.serverkeys.config.KeyInfo;
import io.github.flowingforever.serverkeys.network.packets.AddKeyPacket;
import io.github.flowingforever.serverkeys.network.packets.LoadKeysPacket;
import org.bukkit.Bukkit;
import org.bukkit.NamespacedKey;
import org.bukkit.entity.Player;

public class KeyNetwork {

    public static void receiveKeyPress(Player player, String namespace, String key, boolean release) {
        // Read the key press ID then call the AriKeyPress event.
        boolean firstPress = !release;
        NamespacedKey id = NamespacedKey.fromString(namespace + ":" + key);

        if (ServerKeys.getPlugin().getConf().getKeyInfoList().containsKey(id)) {
            KeyInfo info = ServerKeys.getPlugin().getConf().getKeyInfoList().get(id);
            boolean eventCmd = ServerKeys.getPlugin().getConf().isEventOnCommand();

            if (firstPress) {
                if (!info.runCommand(player) || eventCmd) Bukkit.getPluginManager().callEvent(new KeyPressEvent(player, id, true));
                return;
            }

            if (!info.hasCommand() || eventCmd) Bukkit.getPluginManager().callEvent(new KeyReleaseEvent(player, id, true));
        } else {
            Bukkit.getPluginManager()
                    .callEvent(firstPress ? new KeyPressEvent(player, id, false) : new KeyReleaseEvent(player, id, false));
        }
    }

    public static void receiveGreeting(Player player) {
		/* Send this server's specified keybindings to the
		 client. This is delayed to make sure the client is properly
		 connected before attempting to send any data over. */
        Bukkit.getPluginManager().callEvent(new KeyHandshakeEvent(player));
        ServerKeys.logger().info("Received greeting from " + player.getName() + "!");

        Bukkit.getScheduler().runTaskLater(ServerKeys.getPlugin(), () -> {
            for (KeyInfo info : ServerKeys.getPlugin().getConf().getKeyInfoList().values())
                sendKeyInformation(player, info.getId(), info.getDef(), info.getName(), info.getCategory());

			/* Send the "load" packet after sending every keybinding packet, to tell
			 the client to load all the user-specific keybinds saved on their machine. */

            PacketManager.sendToClient(player, new LoadKeysPacket());
            Bukkit.getPluginManager().callEvent(new KeyLoadEvent(player));
            ServerKeys.logger().info("Sent keys to " + player.getName() + "!");
        }, 20);
    }

    // Simply send over the information in an add key packet.
    public static void sendKeyInformation(Player player, NamespacedKey id, int def, String name, String category) {

        PacketManager.sendToClient(player, new AddKeyPacket(id.getNamespace(), id.getKey(), def, name, category));

    }

}
