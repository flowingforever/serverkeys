package io.github.flowingforever.serverkeys.screen;

import io.github.flowingforever.serverkeys.ServerKeysMod;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.network.chat.Component;

public class ServerKeyButtonWidget extends Button {

    public ServerKeyButtonWidget(int x, int y, int width, int height, Screen screen) {
        super(
                x,
                y,
                width,
                height,
                Component.empty(),
                button -> Minecraft.getInstance().setScreenAndShow(screen),
                DEFAULT_NARRATION
        );
    }

    @Override
    protected void extractContents(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float a) {
        graphics.blit(
                RenderPipelines.GUI_TEXTURED,
                this.isHoveredOrFocused() ? ServerKeysMod.from("selected_button.png") : ServerKeysMod.from("unselected_button.png"),
                this.getX(), this.getY(),
                20, 20, 20, 20, 20, 20
        );
    }
}
