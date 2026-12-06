package io.github.flowingforever.serverkeys.screen;

import com.mojang.blaze3d.platform.InputConstants;
import io.github.flowingforever.serverkeys.keymappings.ServerKey;
import io.github.flowingforever.serverkeys.keymappings.ServerKeys;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Options;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.layouts.LinearLayout;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.options.OptionsSubScreen;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.util.Util;
import org.jetbrains.annotations.Nullable;

public class ServerKeybindOptions extends OptionsSubScreen {

    @Nullable
    public ServerKey selectedKey;
    public long lastKeySelection;
    private ServerKeyList serverKeyList;
    private Button resetButton;

    public ServerKeybindOptions(Screen lastScreen, Options options) {
        super(
                lastScreen,
                options,
                Component.translatable("serverkeys.controls.title")
        );
    }

    protected void addContents() {
        this.serverKeyList = this.layout.addToContents(new ServerKeyList(this, this.minecraft));
    }

    protected void addOptions() {
    }

    protected void addFooter() {
        this.resetButton = Button.builder(Component.translatable("controls.resetAll"), (_) -> {
            for(var key : ServerKeys.getKeybinds()) {
                key.setBoundKey(key.getKeyCode(), true);
            }

            this.serverKeyList.resetMappingAndUpdateButtons();
        }).build();
        LinearLayout linearLayout = this.layout.addToFooter(LinearLayout.horizontal().spacing(8));
        linearLayout.addChild(this.resetButton);
        linearLayout.addChild(Button.builder(CommonComponents.GUI_DONE, (_) -> this.onClose()).build());
    }

    protected void repositionElements() {
        this.layout.arrangeElements();
        this.serverKeyList.updateSize(this.width, this.layout);
    }

    public boolean mouseClicked(MouseButtonEvent mouseButtonEvent, boolean bl) {
        if (this.selectedKey != null) {
            this.selectedKey.setBoundKey(InputConstants.Type.MOUSE.getOrCreate(mouseButtonEvent.button()), true);
            this.selectedKey = null;
            this.serverKeyList.resetMappingAndUpdateButtons();
            return true;
        } else {
            return super.mouseClicked(mouseButtonEvent, bl);
        }
    }

    public boolean keyPressed(KeyEvent keyEvent) {
        if (this.selectedKey != null) {
            if (keyEvent.isEscape()) {
                this.selectedKey.setBoundKey(InputConstants.UNKNOWN, true);
            } else {
                this.selectedKey.setBoundKey(InputConstants.getKey(keyEvent), true);
            }

            this.selectedKey = null;
            this.lastKeySelection = Util.getMillis();
            this.serverKeyList.resetMappingAndUpdateButtons();
            return true;
        } else {
            return super.keyPressed(keyEvent);
        }
    }

    public void extractRenderState(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY, float partialTick) {
        super.extractRenderState(guiGraphics, mouseX, mouseY, partialTick);
        boolean bl = false;

        for (var key : ServerKeys.getKeybinds()) {
            if (!key.isDefault()) {
                bl = true;
                break;
            }
        }

        this.resetButton.active = bl;
    }
}
