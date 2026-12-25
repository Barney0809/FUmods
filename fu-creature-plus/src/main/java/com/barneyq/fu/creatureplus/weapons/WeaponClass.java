package com.barneyq.fu.creatureplus.weapons;

import net.minecraft.tags.ItemTags;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.item.BowItem;
import net.minecraft.world.item.CrossbowItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.MaceItem;
import net.minecraft.world.item.TridentItem;

import java.util.Set;

public enum WeaponClass {
    SWORD("sword", "剑术", PreyType.MELEE, DamageType.MELEE),
    AXE("axe", "斧术", PreyType.MELEE, DamageType.MELEE),
    SPEAR("spear", "矛术", PreyType.MELEE, DamageType.MELEE),
    BOW("bow", "弓术", PreyType.RANGED, DamageType.RANGED),
    CROSSBOW("crossbow", "弩术", PreyType.RANGED, DamageType.RANGED),
    TRIDENT("trident", "三叉戟", PreyType.ALL, DamageType.RANGED),
    MACE("mace", "重锤", PreyType.ALL, DamageType.MELEE);

    /**
     * Monsters whose primary attack is ranged. Everything else hostile is
     * treated as melee. Mixed monsters are intentionally assigned one side:
     * piglins, drowned, dragon and wither are ranged; warden, creeper and
     * piglin brutes are melee.
     */
    private static final Set<EntityType<?>> RANGED_MOBS = Set.of(
            EntityTypes.SKELETON,
            EntityTypes.STRAY,
            EntityTypes.BOGGED,
            EntityTypes.PARCHED,
            EntityTypes.PILLAGER,
            EntityTypes.EVOKER,
            EntityTypes.WITCH,
            EntityTypes.BLAZE,
            EntityTypes.GHAST,
            EntityTypes.SHULKER,
            EntityTypes.GUARDIAN,
            EntityTypes.ELDER_GUARDIAN,
            EntityTypes.BREEZE,
            EntityTypes.DROWNED,
            EntityTypes.WITHER,
            EntityTypes.ENDER_DRAGON,
            EntityTypes.PIGLIN
    );

    private final String id;
    private final String displayName;
    private final PreyType preyType;
    private final DamageType damageType;

    WeaponClass(String id, String displayName, PreyType preyType, DamageType damageType) {
        this.id = id;
        this.displayName = displayName;
        this.preyType = preyType;
        this.damageType = damageType;
    }

    public String id() {
        return id;
    }

    public String displayName() {
        return displayName;
    }

    public boolean isPrey(Entity entity) {
        return switch (preyType) {
            case ALL -> true;
            case MELEE -> !isRangedMob(entity);
            case RANGED -> isRangedMob(entity);
        };
    }

    public static boolean isRangedMob(Entity entity) {
        return RANGED_MOBS.contains(entity.getType());
    }

    public boolean isMeleeWeapon() {
        return damageType == DamageType.MELEE;
    }

    public boolean isRangedWeapon() {
        return damageType == DamageType.RANGED;
    }

    public String preyDescription() {
        return switch (preyType) {
            case ALL -> "所有敌对怪物";
            case MELEE -> "近战怪物";
            case RANGED -> "远程怪物";
        };
    }

    public String rankTwoPerk() {
        return switch (this) {
            case SWORD -> "横扫 +10%";
            case AXE -> "破盾时间 +0.5 秒";
            case SPEAR -> "攻击距离 +0.25";
            case BOW -> "拉弓速度 +5%";
            case CROSSBOW -> "装填速度 +10%";
            case TRIDENT -> "投掷伤害 +10%";
            case MACE -> "下落攻击 +10%";
        };
    }

    public String rankFourPerk() {
        return switch (this) {
            case SWORD -> "护甲穿透 +10%";
            case AXE -> "对甲伤害 +10%";
            case SPEAR -> "冲锋伤害 +10%";
            case BOW -> "箭矢速度 +10%";
            case CROSSBOW -> "弩箭穿透 +1";
            case TRIDENT -> "投掷速度 +10%";
            case MACE -> "冲击范围 +0.5 格";
        };
    }

    public static WeaponClass fromStack(ItemStack stack) {
        if (stack == null || stack.isEmpty()) {
            return null;
        }
        if (stack.is(ItemTags.SWORDS)) {
            return SWORD;
        }
        if (stack.is(ItemTags.AXES)) {
            return AXE;
        }
        if (stack.is(ItemTags.SPEARS)) {
            return SPEAR;
        }
        if (stack.getItem() instanceof BowItem) {
            return BOW;
        }
        if (stack.getItem() instanceof CrossbowItem) {
            return CROSSBOW;
        }
        if (stack.getItem() instanceof TridentItem) {
            return TRIDENT;
        }
        if (stack.getItem() instanceof MaceItem) {
            return MACE;
        }
        return null;
    }

    public enum PreyType {
        MELEE,
        RANGED,
        ALL
    }

    public enum DamageType {
        MELEE,
        RANGED
    }
}
