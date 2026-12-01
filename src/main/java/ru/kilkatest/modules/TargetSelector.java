package ru.kilkatest.modules;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.decoration.ArmorStandEntity;
import net.minecraft.client.MinecraftClient;

public class TargetSelector {

    private LivingEntity target;

    private double range = 5.0;

    public void update() {
        MinecraftClient mc = MinecraftClient.getInstance();

        if (mc.player == null || mc.world == null) {
            target = null;
            return;
        }

        target = null;

        double closestDistance = range;

        for (var entity : mc.world.getEntities()) {

            if (!(entity instanceof LivingEntity living)) {
                continue;
            }

            if (living == mc.player) {
                continue;
            }

            if (living instanceof ArmorStandEntity) {
                continue;
            }

            if (!living.isAlive()) {
                continue;
            }

            double distance = mc.player.distanceTo(living);

            if (distance < closestDistance) {
                closestDistance = distance;
                target = living;
            }
        }
    }

    public LivingEntity getTarget() {
        return target;
    }

    public double getRange() {
        return range;
    }

    public void setRange(double range) {
        this.range = range;
    }
}
