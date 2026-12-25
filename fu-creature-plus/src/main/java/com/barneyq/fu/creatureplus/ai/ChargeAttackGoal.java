package com.barneyq.fu.creatureplus.ai;

import java.util.EnumSet;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.phys.Vec3;

/**
 * Wind-up then straight-line charge. Currently used by ravagers and piglin brutes.
 */
public class ChargeAttackGoal extends Goal {
    private final Mob mob;
    private int windup;
    private int chargeTicks;
    private int nextChargeTick;
    private boolean hit;
    private Vec3 chargeDirection = Vec3.ZERO;

    public ChargeAttackGoal(Mob mob) {
        this.mob = mob;
        this.setFlags(EnumSet.of(Flag.MOVE, Flag.LOOK));
    }

    @Override
    public boolean canUse() {
        LivingEntity target = this.mob.getTarget();
        if (target == null || !target.isAlive()) {
            return false;
        }
        if (this.mob.tickCount < this.nextChargeTick) {
            return false;
        }
        if (!this.mob.onGround()) {
            return false;
        }

        double distanceSq = this.mob.distanceToSqr(target);
        if (distanceSq < 16.0 || distanceSq > 144.0) {
            return false;
        }
        return this.mob.getSensing().hasLineOfSight(target);
    }

    @Override
    public void start() {
        this.windup = 20;
        this.chargeTicks = 0;
        this.hit = false;
        this.nextChargeTick = this.mob.tickCount + 100;
        this.mob.getNavigation().stop();
    }

    @Override
    public boolean canContinueToUse() {
        return this.windup > 0 || this.chargeTicks > 0;
    }

    @Override
    public void tick() {
        LivingEntity target = this.mob.getTarget();
        if (target == null || !target.isAlive()) {
            this.windup = 0;
            this.chargeTicks = 0;
            return;
        }

        this.mob.getLookControl().setLookAt(target, 30.0F, 30.0F);

        if (this.windup > 0) {
            this.mob.getNavigation().stop();
            if (--this.windup != 0) {
                return;
            }

            Vec3 direction = new Vec3(
                    target.getX() - this.mob.getX(),
                    0.0D,
                    target.getZ() - this.mob.getZ()
            );
            if (direction.lengthSqr() < 1.0E-7D) {
                this.chargeTicks = 0;
                return;
            }
            this.chargeDirection = direction.normalize();
            this.chargeTicks = 20;
            return;
        }

        if (this.chargeTicks <= 0) {
            return;
        }

        this.mob.setDeltaMovement(
                this.chargeDirection.x * 0.7D,
                this.mob.getDeltaMovement().y,
                this.chargeDirection.z * 0.7D
        );

        if (this.mob.horizontalCollision) {
            this.chargeTicks = 0;
            return;
        }

        if (!this.hit && this.mob.distanceToSqr(target) <= 4.0D) {
            if (this.mob.level() instanceof ServerLevel serverLevel) {
                this.mob.doHurtTarget(serverLevel, target);
            }
            this.hit = true;
            this.chargeTicks = 0;
            return;
        }

        this.chargeTicks--;
    }

    @Override
    public void stop() {
        this.windup = 0;
        this.chargeTicks = 0;
        this.mob.getNavigation().stop();
    }
}
