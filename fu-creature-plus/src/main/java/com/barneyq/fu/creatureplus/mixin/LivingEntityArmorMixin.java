package com.barneyq.fu.creatureplus.mixin;

import com.barneyq.fu.creatureplus.weapons.WeaponClass;
import com.barneyq.fu.creatureplus.weapons.WeaponMastery;
import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(LivingEntity.class)
public abstract class LivingEntityArmorMixin {
    @ModifyReturnValue(
            method = "getDamageAfterArmorAbsorb(Lnet/minecraft/world/damagesource/DamageSource;F)F",
            at = @At("RETURN")
    )
    private float cp$masteryArmorModifier(float original, DamageSource source, float damage) {
        ItemStack weapon = source.getWeaponItem();
        if (weapon == null || !(source.getEntity() instanceof ServerPlayer player)) {
            return original;
        }

        WeaponClass weaponClass = WeaponClass.fromStack(weapon);
        if (weaponClass == WeaponClass.SWORD
                && WeaponMastery.rank(player, WeaponClass.SWORD) >= 4) {
            // Rank IV sword: treat the target's effective armor as 10% weaker.
            return original * 1.10f;
        }
        if (weaponClass == WeaponClass.AXE
                && WeaponMastery.rank(player, WeaponClass.AXE) >= 4
                && ((LivingEntity) (Object) this).getArmorValue() > 0) {
            return original * 1.10f;
        }
        return original;
    }
}
