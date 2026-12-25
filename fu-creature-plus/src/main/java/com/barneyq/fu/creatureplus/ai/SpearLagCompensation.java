package com.barneyq.fu.creatureplus.ai;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Deque;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.function.Predicate;

import com.mojang.datafixers.util.Either;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.ProjectileUtil;
import net.minecraft.world.item.component.AttackRange;
import net.minecraft.world.item.component.PiercingWeapon;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.Vec3;

/**
 * MC-310857: the client renders other entities about 3 ticks behind the
 * server-side position, but the spear hit scan uses the current server
 * position. While a player is performing a spear jab/charge, temporarily put
 * nearby hit targets back at the position the client was seeing, run the
 * vanilla scan, then restore them immediately.
 *
 * This works for both the jab (PiercingWeapon.attack) and the charge
 * (KineticWeapon.damageEntities), without changing the vanilla damage,
 * cooldown, range, or charge-condition logic.
 */
public final class SpearLagCompensation {
    public static final int CLIENT_INTERPOLATION_TICKS = 3;

    private static final Map<Entity, Deque<Vec3>> POSITION_HISTORY = new WeakHashMap<>();

    private SpearLagCompensation() {
    }

    public static void recordPosition(Entity entity) {
        if (entity.level().isClientSide()) {
            return;
        }

        Deque<Vec3> history = POSITION_HISTORY.computeIfAbsent(
                entity,
                ignored -> new ArrayDeque<>(CLIENT_INTERPOLATION_TICKS + 1)
        );
        history.addFirst(entity.position());
        while (history.size() > CLIENT_INTERPOLATION_TICKS + 1) {
            history.removeLast();
        }
    }

    private static Vec3 positionTicksAgo(Entity entity) {
        Deque<Vec3> history = POSITION_HISTORY.get(entity);
        if (history != null && history.size() > CLIENT_INTERPOLATION_TICKS) {
            int index = 0;
            for (Vec3 position : history) {
                if (index++ == CLIENT_INTERPOLATION_TICKS) {
                    return position;
                }
            }
        }

        // New entities or entities that did not tick yet do not have a full
        // history; approximate the same 3-tick offset with their current delta.
        return entity.position().subtract(entity.getKnownMovement().scale(CLIENT_INTERPOLATION_TICKS));
    }

    public static Either<BlockHitResult, Collection<EntityHitResult>> getHitEntitiesAlong(
            Entity attacker,
            AttackRange range,
            Predicate<Entity> predicate,
            ClipContext.Block block
    ) {
        if (!(attacker instanceof Player) || !(attacker.level() instanceof ServerLevel level)) {
            return ProjectileUtil.getHitEntitiesAlong(attacker, range, predicate, block);
        }

        AABB searchArea = attacker.getBoundingBox().inflate(16.0D);
        List<Entity> shifted = new ArrayList<>();
        List<Vec3> originalPositions = new ArrayList<>();

        for (Entity target : level.getEntities(
                attacker,
                searchArea,
                entity -> entity != attacker && PiercingWeapon.canHitEntity(attacker, entity)
        )) {
            Vec3 oldPosition = positionTicksAgo(target);
            Vec3 currentPosition = target.position();
            if (oldPosition.distanceToSqr(currentPosition) > 1.0E-7D) {
                shifted.add(target);
                originalPositions.add(currentPosition);
                target.setPos(oldPosition.x, oldPosition.y, oldPosition.z);
            }
        }

        try {
            return ProjectileUtil.getHitEntitiesAlong(attacker, range, predicate, block);
        } finally {
            for (int i = shifted.size() - 1; i >= 0; i--) {
                Entity target = shifted.get(i);
                Vec3 original = originalPositions.get(i);
                target.setPos(original.x, original.y, original.z);
            }
        }
    }
}
