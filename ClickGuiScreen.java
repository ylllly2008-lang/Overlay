package com.example.overlay.ui;

import com.example.overlay.ClientOverlayMod;
import com.example.overlay.module.Module;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public class ClickGuiScreen extends Screen {
    public ClickGuiScreen() {
        super(Component.literal("Overlay Menu"));
    }

    @Override
    protected void init() {
        int x = this.width / 2 - 110;
        int y = 40;

        for (Module module : ClientOverlayMod.MODULES.getModules()) {
            addRenderableWidget(Button.builder(
                    labelFor(module),
                    btn -> {
                        module.toggle();
                        btn.setMessage(labelFor(module));
                    }
            ).bounds(x, y, 220, 20).build());
            y += 26;
        }

        var te = ClientOverlayMod.MODULES.targetEditor;
        addRenderableWidget(Button.builder(
                Component.literal("Targets: Players=" + te.targetPlayers + " Mobs=" + te.targetMobs),
                btn -> {
                    te.targetMobs = !te.targetMobs;
                    btn.setMessage(Component.literal("Targets: Players=" + te.targetPlayers + " Mobs=" + te.targetMobs));
                }
        ).bounds(x, y + 8, 220, 20).build());
    }

    private Component labelFor(Module m) {
        return Component.literal(m.getName() + ": " + (m.isEnabled() ? "ON" : "OFF"));
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        super.render(graphics, mouseX, mouseY, partialTick);
        graphics.drawCenteredString(this.font, this.title, this.width / 2, 16, 0xFFFFFF);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
