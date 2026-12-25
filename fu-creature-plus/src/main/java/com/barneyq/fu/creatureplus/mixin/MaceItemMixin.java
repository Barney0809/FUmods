package com.barneyq.fu.creatureplus.mixin;

import com.barneyq.fu.creatureplus.weapons.WeaponClass;
import com.barneyq.fu.creatureplus.weapons.WeaponMastery;
import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.MaceItem;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.ModifyConstant;

@Mixin(MaceItem.class)
public abstract class MaceItemMixin {
    @ModifyReturnValue(
            method = "getAttackDamageBonus(Lnet/minecraft/world/entity/Entity;FLnet/minecraft/world/damagesource/DamageSource;)F",
            at = @At("RETURN")
    )
    private float cp$masterySmashBonus(float original, Entity target, float damage, DamageSource source) {
        if (source.getEntity() instanceof ServerPlayer player
                && WeaponMastery.rank(player, WeaponClass.MACE) >= 2) {
            return original * 1.10f;
        }
        return original;
    }

    @ModifyConstant(
            method = "knockback",
            constant = @Constant(doubleValue = 3.5D)
    )
    private static double cp$masterySmashRadius(double radius,
                                                 @Local(argsOnly = true, ordinal = 0) Entity source) {
        if (source instanceof ServerPlayer player
                && WeaponClass.fromStack(player.getWeaponItem()) == WeaponClass.MACE
                && WeaponMastery.rank(player, WeaponClass.MACE) >= 4) {
            return radius + 0.5D;
        }
        return radius;
    }
}
