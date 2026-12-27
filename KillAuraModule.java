package com.example.overlay.module.impl;

import com.example.overlay.module.Module;
import net.minecraft.client.Minecraft;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;

public class KillAuraModule extends Module {
    private final TargetEditorModule targetEditor;
    private int cooldown = 0;

    public KillAuraModule(TargetEditorModule targetEditor) {
        super("KillAura", false);
        this.targetEditor = targetEditor;
    }

    @Override
    public void onTick(Minecraft client) {
        if (client.player == null || client.level == null || client.gameMode == null) return;

        if (cooldown > 0) {
            cooldown--;
            return;
        }

        if (client.player.getAttackStrengthScale(0.5f) < 0.95f) return;

        Entity target = null;
        double bestDist = Double.MAX_VALUE;
        for (Entity e : client.level.entitiesForRendering()) {
            if (!targetEditor.isValidTarget(e, client.player)) continue;
            double d = client.player.distanceToSqr(e);
            if (d < bestDist) {
                bestDist = d;
                target = e;
            }
        }

        if (target != null) {
            client.gameMode.attack(client.player, target);
            client.player.swing(InteractionHand.MAIN_HAND);
            cooldown = 2;
        }
    }
}
