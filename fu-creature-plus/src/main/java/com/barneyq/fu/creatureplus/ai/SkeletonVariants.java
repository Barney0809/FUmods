package com.barneyq.fu.creatureplus.ai;

import java.util.Map;
import java.util.WeakHashMap;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.monster.skeleton.AbstractSkeleton;
import net.minecraft.world.entity.monster.skeleton.WitherSkeleton;

/**
 * Random ranged-skeleton variants, rolled once and persisted as entity tags:
 *   - five-shot: three normal shots plus two extra arrows (5 total)
 *   - fast: normal 3-shot, but the bow attack interval is reduced to 2/3
 *   - durable: normal 3-shot, max health doubled
 */
public final class SkeletonVariants {
    public static final String FIVE_SHOT_TAG = "cp_skeleton_variant_five";
    public static final String FAST_ATTACK_TAG = "cp_skeleton_variant_fast";
    public static final String DURABLE_TAG = "cp_skeleton_variant_durable";

    private static final Map<Entity, Boolean> FAST_INTERVAL_APPLIED = new WeakHashMap<>();

    private SkeletonVariants() {
    }

    public static void ensureVariant(Entity entity) {
        if (!(entity instanceof AbstractSkeleton skeleton) || skeleton instanceof WitherSkeleton) {
            return;
        }
        if (!(skeleton.level() instanceof ServerLevel)) {
            return;
        }

        boolean hasVariant = skeleton.entityTags().contains(FIVE_SHOT_TAG)
                || skeleton.entityTags().contains(FAST_ATTACK_TAG)
                || skeleton.entityTags().contains(DURABLE_TAG);

        if (!hasVariant) {
            int roll = skeleton.getRandom().nextInt(3);
            if (roll == 0) {
                skeleton.addTag(FIVE_SHOT_TAG);
            } else if (roll == 1) {
                skeleton.addTag(FAST_ATTACK_TAG);
            } else {
                skeleton.addTag(DURABLE_TAG);
                doubleMaxHealth(skeleton);
            }
        }

        // The goal is created in the constructor before NBT tags are loaded.
        // Reassess once per entity instance so loaded fast skeletons also get
        // the shortened cooldown; the goal setter itself applies the modifier.
        if (isFast(skeleton) && !FAST_INTERVAL_APPLIED.containsKey(skeleton)) {
            skeleton.reassessWeaponGoal();
            FAST_INTERVAL_APPLIED.put(skeleton, Boolean.TRUE);
        }
    }

    public static boolean isFast(Entity entity) {
        return entity.entityTags().contains(FAST_ATTACK_TAG);
    }

    public static int extraShots(AbstractSkeleton skeleton) {
        return skeleton.entityTags().contains(FIVE_SHOT_TAG) ? 4 : 2;
    }

    private static void doubleMaxHealth(AbstractSkeleton skeleton) {
        AttributeInstance maxHealth = skeleton.getAttribute(Attributes.MAX_HEALTH);
        if (maxHealth != null) {
            maxHealth.setBaseValue(maxHealth.getBaseValue() * 2.0D);
            skeleton.setHealth(skeleton.getMaxHealth());
        }
    }
}
