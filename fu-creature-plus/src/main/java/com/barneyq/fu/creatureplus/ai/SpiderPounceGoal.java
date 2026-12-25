package com.barneyq.fu.creatureplus.ai;

import java.util.EnumSet;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.monster.spider.Spider;
import net.minecraft.world.phys.Vec3;

/**
 * Replaces the vanilla short leap with a longer, cooldown-based pounce.
 */
public class SpiderPounceGoal extends Goal {
    private final Spider spider;
    private int windup;
    private int nextPounceTick;

    public SpiderPounceGoal(Spider spider) {
        this.spider = spider;
        this.setFlags(EnumSet.of(Flag.MOVE, Flag.LOOK, Flag.JUMP));
    }

    @Override
    public boolean canUse() {
        LivingEntity target = this.spider.getTarget();
        if (target == null || !target.isAlive()) {
            return false;
        }
        if (this.spider.tickCount < this.nextPounceTick) {
            return false;
        }
        if (!this.spider.onGround() || this.spider.horizontalCollision) {
            return false;
        }

        double distanceSq = this.spider.distanceToSqr(target);
        if (distanceSq < 9.0 || distanceSq > 64.0) {
            return false;
        }
        if (!this.spider.getSensing().hasLineOfSight(target)) {
            return false;
        }

        return this.spider.getRandom().nextInt(4) == 0;
    }

    @Override
    public void start() {
        this.windup = 8;
        this.nextPounceTick = this.spider.tickCount + 80;
        this.spider.getNavigation().stop();
    }

    @Override
    public boolean canContinueToUse() {
        return this.windup > 0;
    }

    @Override
    public void tick() {
        LivingEntity target = this.spider.getTarget();
        if (target == null || !target.isAlive()) {
            this.windup = 0;
            return;
        }

        this.spider.getLookControl().setLookAt(target, 30.0F, 30.0F);
        this.spider.getNavigation().stop();

        if (--this.windup != 0) {
            return;
        }

        Vec3 direction = new Vec3(
                target.getX() - this.spider.getX(),
                0.0D,
                target.getZ() - this.spider.getZ()
        );
        if (direction.lengthSqr() < 1.0E-7D) {
            return;
        }

        double distance = Math.sqrt(this.spider.distanceToSqr(target));
        double speed = Math.min(1.0D, 0.45D + distance * 0.07D);
        direction = direction.normalize();
        this.spider.setDeltaMovement(direction.x * speed, 0.45D, direction.z * speed);
    }
}
