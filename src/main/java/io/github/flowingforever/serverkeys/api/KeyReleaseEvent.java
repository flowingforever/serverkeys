package io.github.flowingforever.serverkeys.api;

import org.bukkit.NamespacedKey;
import org.bukkit.entity.Player;
import org.bukkit.event.HandlerList;
import org.jetbrains.annotations.NotNull;

public class KeyReleaseEvent extends KeyEvent {
    private static final HandlerList handlers = new HandlerList();

    public KeyReleaseEvent(Player who, NamespacedKey id, boolean registered) {
        super(who, id, registered);
    }

    @Override
    public @NotNull HandlerList getHandlers() { return handlers; }

    public static HandlerList getHandlerList() { return handlers; }
}
