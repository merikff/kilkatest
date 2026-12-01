
package ru.kilkatest.modules;

import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.Hand;

public class KillAura {

    private final TargetSelector targetSelector;

    private boolean enabled = false;

    public KillAura(TargetSelector targetSelector) {
        this.targetSelector = targetSelector;
    }

    public void toggle() {
        enabled = !enabled;
    }

    public boolean isEnabled() {
        return enabled;
    }

    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
    }

    public void tick() {

        if (!enabled) {
            return;
        }

        MinecraftClient mc = MinecraftClient.getInstance();

        if (mc.player == null ||
            mc.world == null ||
            mc.interactionManager == null) {
            return;
        }

        LivingEntity target = targetSelector.getTarget();

        if (target == null || !target.isAlive()) {
            return;
        }

        double range = targetSelector.getRange();

        if (mc.player.distanceTo(target) > range) {
            return;
        }

        // Не атакуем, пока перезаряжается удар
        if (mc.player.getAttackCooldownProgress(0.5f) < 1.0f) {
            return;
        }

        // Атака цели
        mc.interactionManager.attackEntity(mc.player, target);

        // Анимация удара
        mc.player.swingHand(Hand.MAIN_HAND);
    }
}
