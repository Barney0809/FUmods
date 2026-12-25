package com.barneyq.fu.creatureplus.mixin;

import com.barneyq.fu.creatureplus.weapons.WeaponClass;
import com.barneyq.fu.creatureplus.weapons.WeaponMastery;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(LivingEntity.class)
public abstract class LivingEntitySpearMixin {
    @ModifyVariable(
            method = "stabAttack",
            at = @At("HEAD"),
            argsOnly = true,
            ordinal = 0
    )
    private float cp$spearMasteryChargeDamage(float damage) {
        LivingEntity living = (LivingEntity) (Object) this;
        if (living instanceof ServerPlayer player
                && WeaponClass.fromStack(player.getWeaponItem()) == WeaponClass.SPEAR
                && WeaponMastery.rank(player, WeaponClass.SPEAR) >= 4) {
            return damage * 1.10F;
        }
        return damage;
    }
}
