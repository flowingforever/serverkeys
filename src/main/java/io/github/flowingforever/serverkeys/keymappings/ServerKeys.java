package io.github.flowingforever.serverkeys.keymappings;

import io.github.flowingforever.serverkeys.util.KeyCategoryComparator;
import io.github.flowingforever.serverkeys.util.KeyModifierComparator;
import io.github.flowingforever.serverkeys.util.network.KeyAddData;
import io.github.flowingforever.serverkeys.util.saving.KeyMappingSaving;
import net.minecraft.resources.Identifier;

import java.util.*;

public final class ServerKeys {

    private static final Map<Identifier, ServerKey> CUSTOM_KEYS = new HashMap<>();
    private static final Set<Identifier> VANILLA_KEYS = new HashSet<>();

    private static final Comparator<ServerKey> CATEGORY_COMPARATOR = new KeyCategoryComparator(),
            MODIFIER_COMPARATOR = new KeyModifierComparator().reversed();

    public static Collection<ServerKey> getKeybinds() {
        return CUSTOM_KEYS.values();
    }

    public static void handleConnect() {
        // Clean up, then perform handshake protocol
        ServerKeys.clear();
        KeyPacketSending.sendHandshake();
    }

    public static void handleDisconnect() {
        // Clean up after disconnection
        KeyMappingSaving.save();
        ServerKeys.clear();
    }

    /* Custom sorting rules as running Collections.sort()
     will cause a crash, since these keybinds aren't
     registered the usual way. */
    public static List<ServerKey> getCategorySortedKeybinds() {
        List<ServerKey> set = new ArrayList<>(CUSTOM_KEYS.values());
        set.sort(CATEGORY_COMPARATOR);
        return set;
    }

    public static List<ServerKey> getModifierSortedKeybinds() {
        List<ServerKey> set = new ArrayList<>(CUSTOM_KEYS.values());
        set.sort(MODIFIER_COMPARATOR);
        return set;
    }

    public static Set<Identifier> getVanillaKeys() {
        return VANILLA_KEYS;
    }

    public static Identifier cleanIdentifier(String key) {
        return Identifier.fromNamespaceAndPath(Identifier.DEFAULT_NAMESPACE, key.replace("key.", "").replace(".", "").toLowerCase());
    }

    public static void clear() {
        VANILLA_KEYS.clear();
        CUSTOM_KEYS.clear();
    }

    public static void add(KeyAddData key) {
        Identifier id = key.getId();
        if (id.getNamespace().equals(Identifier.DEFAULT_NAMESPACE)) VANILLA_KEYS.add(id);
        else CUSTOM_KEYS.put(id, new ServerKey(key));
    }

}
