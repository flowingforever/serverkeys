package io.github.flowingforever.serverkeys.util.network;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import net.minecraft.resources.Identifier;

@Getter
@RequiredArgsConstructor
public class KeyPressData {

    private final Identifier id;
    private final boolean release;

}
