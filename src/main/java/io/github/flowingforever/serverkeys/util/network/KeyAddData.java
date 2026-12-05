package io.github.flowingforever.serverkeys.util.network;


import lombok.Getter;
import lombok.RequiredArgsConstructor;
import net.minecraft.resources.Identifier;

@Getter
@RequiredArgsConstructor
public class KeyAddData {

    private final Identifier id;
    private final String name, category;
    private final int defKey;
    private final int[] modifiers;

}
