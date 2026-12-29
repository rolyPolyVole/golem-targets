package dev.rolypolyvole.golemtargets.util;

import dev.rolypolyvole.golemtargets.config.GolemTargetsConfig;
import net.minecraft.world.entity.ai.goal.target.TargetGoal;
import net.minecraft.world.entity.animal.golem.AbstractGolem;
import net.minecraft.world.entity.animal.golem.SnowGolem;
import net.minecraft.world.entity.player.Player;

@SuppressWarnings("DataFlowIssue")
public class GolemTargetGoal extends TargetGoal {

    private final AbstractGolem golem;

    public GolemTargetGoal(AbstractGolem golem) {
        super(golem, false);
        this.golem = golem;
    }

    @Override
    public boolean canUse() {
        GolemContainer container = ((GolemTargetAccessor) golem).golemTargets$getContainer();

        Player closest = null;
        double closestDist = Double.MAX_VALUE;

        for (Player player : golem.level().players()) {
            if (player.isSpectator() || player.isCreative()) continue;
            if (!container.isTarget(player)) continue;

            double dist = player.distanceToSqr(golem);
            if (dist > rangeSquared()) continue;

            if (dist < closestDist) {
                closestDist = dist;
                closest = player;
            }
        }

        this.targetMob = closest;

        return this.targetMob != null;
    }

    @Override
    public boolean canContinueToUse() {
        if (!(this.targetMob instanceof Player player) || !player.isAlive()) return false;
        if (player.isSpectator() || player.isCreative()) return false;
        if (player.distanceToSqr(golem) > rangeSquared()) return false;

        return ((GolemTargetAccessor) golem).golemTargets$getContainer().isTarget(player);
    }

    @Override
    public void start() {
        this.mob.setTarget(this.targetMob);
    }

    @Override
    public void tick() {
        this.mob.setTarget(this.targetMob);
    }

    @Override
    public void stop() {
        this.targetMob = null;
        this.mob.setTarget(null);
    }

    private double rangeSquared() {
        return golem instanceof SnowGolem ? GolemTargetsConfig.snowRangeSquared() : GolemTargetsConfig.ironRangeSquared();
    }
}
