package io.github.flowingforever.serverkeys;

import io.github.flowingforever.serverkeys.config.KeysConfig;
import io.github.flowingforever.serverkeys.network.PacketManager;
import io.papermc.paper.command.brigadier.Commands;
import io.papermc.paper.plugin.lifecycle.event.types.LifecycleEvents;
import lombok.Getter;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.logging.Logger;

import static net.kyori.adventure.text.minimessage.MiniMessage.miniMessage;

@SuppressWarnings("UnstableApiUsage")
public final class ServerKeys extends JavaPlugin {
    @Getter
    private static ServerKeys plugin;

    @Getter
    private final KeysConfig conf = new KeysConfig();

    public static PacketManager packetManager;

    @Override
    public void onEnable() {

        plugin = this;

        packetManager = new PacketManager();
        packetManager.enable();

        getLifecycleManager().registerEventHandler(LifecycleEvents.COMMANDS, cmds -> {
            cmds.registrar().register(Commands.literal("serverkeys")
                            .requires(ctx -> ctx.getSender().isOp() || ctx.getSender().hasPermission("serverkeys.admin.reload"))
                            .then(Commands.literal("reload")
                                    .executes(ctx -> {
                                        ServerKeys.getPlugin().reload();
                                        ctx.getSource().getSender().sendMessage(miniMessage().deserialize("<green>The plugin has been reloaded!"));
                                        return 1;
                                    })
                            )
                    .build());
        });

        saveDefaultConfig();
        reload();

    }

    @Override
    public void onDisable() {

        if (packetManager != null) {
            packetManager.disable();
        }

        plugin = null;

    }

    public void reload() {

        reloadConfig();
        conf.reload(getConfig());

    }

    public static Logger logger() {
        return plugin.getLogger();
    }

}
