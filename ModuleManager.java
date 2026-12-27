package com.example.overlay.module;

import com.example.overlay.module.impl.*;
import net.minecraft.client.Minecraft;

import java.util.List;

public class ModuleManager {
    public final TargetEditorModule targetEditor = new TargetEditorModule();
    public final KillAuraModule killAura = new KillAuraModule(targetEditor);
    public final EspModule esp = new EspModule(targetEditor);
    public final FogModule fog = new FogModule();
    public final ChinaHatModule chinaHat = new ChinaHatModule();
    public final ItemPhysicsModule itemPhysics = new ItemPhysicsModule();

    private final List<Module> modules = List.of(
            killAura, esp, targetEditor, fog, chinaHat, itemPhysics
    );

    public List<Module> getModules() {
        return modules;
    }

    public void onTick(Minecraft client) {
        for (Module m : modules) {
            if (m.isEnabled()) {
                m.onTick(client);
            }
        }
    }
}
