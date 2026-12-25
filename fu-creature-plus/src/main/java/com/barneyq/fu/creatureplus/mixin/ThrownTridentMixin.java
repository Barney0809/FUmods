package com.barneyq.fu.creatureplus.mixin;

import com.barneyq.fu.creatureplus.weapons.WeaponClass;
import com.barneyq.fu.creatureplus.weapons.WeaponMastery;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.projectile.arrow.ThrownTrident;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(ThrownTrident.class)
public abstract class ThrownTridentMixin {
    @Redirect(
            method = "onHitEntity(Lnet/minecraft/world/phys/EntityHitResult;)V",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/entity/Entity;hurtOrSimulate(Lnet/minecraft/world/damagesource/DamageSource;F)Z"
            )
    )
    private boolean cp$applyRangedMastery(Entity target, DamageSource source, float amount) {
        ThrownTrident trident = (ThrownTrident) (Object) this;
        double bonus = WeaponMastery.projectileBonus(trident.getOwner(), trident.getWeaponItem());
        float damage = (float) (amount + bonus);

        if (trident.getOwner() instanceof ServerPlayer player
                && WeaponClass.fromStack(trident.getWeaponItem()) == WeaponClass.TRIDENT
                && WeaponMastery.rank(player, WeaponClass.TRIDENT) >= 2) {
            // Rank II trident: the thrown hit is 10% stronger.
            damage *= 1.10f;
        }
        return target.hurtOrSimulate(source, damage);
    }
}
