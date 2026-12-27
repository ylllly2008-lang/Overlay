package com.example.overlay.module.impl;

import com.example.overlay.module.Module;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.player.Player;

public class TargetEditorModule extends Module {
    public double range = 4.2;
    public boolean targetPlayers = true;
    public boolean targetMobs = false;
    public boolean ignoreFriends = true;

    public TargetEditorModule() {
        super("TargetEditor", true);
    }

    public boolean isValidTarget(Entity entity, Player self) {
        if (!(entity instanceof LivingEntity living)) return false;
        if (entity == self || !living.isAlive()) return false;
        if (self.distanceTo(entity) > range) return false;

        if (entity instanceof Player) return targetPlayers;
        if (entity instanceof Mob) return targetMobs;
        return false;
    }
}
