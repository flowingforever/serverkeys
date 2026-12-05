package io.github.flowingforever.serverkeys.api;

import lombok.Getter;
import org.bukkit.NamespacedKey;
import org.bukkit.entity.Player;
import org.bukkit.event.HandlerList;
import org.jetbrains.annotations.NotNull;

public class KeyPressEvent extends KeyEvent {

    private static final HandlerList handlers = new HandlerList();

    public KeyPressEvent(Player who, NamespacedKey id, boolean registered) {
        super(who, id, registered);
    }

    @Override
    public @NotNull HandlerList getHandlers() { return handlers; }

    public static HandlerList getHandlerList() { return handlers; }
}
