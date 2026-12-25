package com.barneyq.fu.creatureplus.ai;

import java.util.EnumSet;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.monster.illager.Pillager;
import net.minecraft.world.phys.Vec3;

/**
 * Makes pillagers back away and sidestep when a target gets too close.
 */
public class PillagerRetreatGoal extends Goal {
    private final Pillager pillager;
    private int retreatTicks;
    private int nextRetreatTick;

    public PillagerRetreatGoal(Pillager pillager) {
        this.pillager = pillager;
        this.setFlags(EnumSet.of(Flag.MOVE, Flag.LOOK));
    }

    @Override
    public boolean canUse() {
        LivingEntity target = this.pillager.getTarget();
        if (target == null || !target.isAlive()) {
            return false;
        }
        if (this.pillager.tickCount < this.nextRetreatTick) {
            return false;
        }
        return this.pillager.distanceToSqr(target) <= 36.0D;
    }

    @Override
    public void start() {
        LivingEntity target = this.pillager.getTarget();
        if (target == null) {
            return;
        }

        this.nextRetreatTick = this.pillager.tickCount + 80;
        this.retreatTicks = 20;

        Vec3 towardTarget = new Vec3(
                target.getX() - this.pillager.getX(),
                0.0D,
                target.getZ() - this.pillager.getZ()
        );
        Vec3 away = towardTarget.lengthSqr() > 1.0E-7D
                ? towardTarget.normalize().scale(-1.0D)
                : new Vec3(1.0D, 0.0D, 0.0D);
        Vec3 side = new Vec3(-away.z, 0.0D, away.x);
        if (this.pillager.getRandom().nextBoolean()) {
            side = side.scale(-1.0D);
        }

        Vec3 destination = this.pillager.position()
                .add(away.scale(3.0D))
                .add(side.scale(2.0D));
        this.pillager.getNavigation().moveTo(
                destination.x,
                destination.y,
                destination.z,
                1.2D
        );
    }

    @Override
    public boolean canContinueToUse() {
        return this.retreatTicks > 0
                && this.pillager.getTarget() != null
                && this.pillager.getTarget().isAlive();
    }

    @Override
    public void tick() {
        if (--this.retreatTicks <= 0) {
            this.pillager.getNavigation().stop();
        }
    }

    @Override
    public void stop() {
        this.pillager.getNavigation().stop();
    }
}
