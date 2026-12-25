package com.barneyq.fu.creatureplus.mixin;

import com.barneyq.fu.creatureplus.weapons.WeaponClass;
import com.barneyq.fu.creatureplus.weapons.WeaponMastery;
import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.projectile.arrow.AbstractArrow;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(AbstractArrow.class)
public abstract class AbstractArrowMixin {
    @Redirect(
            method = "onHitEntity(Lnet/minecraft/world/phys/EntityHitResult;)V",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/entity/Entity;hurtOrSimulate(Lnet/minecraft/world/damagesource/DamageSource;F)Z"
            )
    )
    private boolean cp$applyRangedMastery(Entity target, DamageSource source, float amount) {
        AbstractArrow arrow = (AbstractArrow) (Object) this;
        double bonus = WeaponMastery.projectileBonus(arrow.getOwner(), arrow.getWeaponItem());
        return target.hurtOrSimulate(source, (float) (amount + bonus));
    }

    @ModifyReturnValue(method = "getPierceLevel()B", at = @At("RETURN"))
    private byte cp$crossbowMasteryPierce(byte original) {
        AbstractArrow arrow = (AbstractArrow) (Object) this;
        if (arrow.getOwner() instanceof ServerPlayer player
                && WeaponClass.fromStack(arrow.getWeaponItem()) == WeaponClass.CROSSBOW
                && WeaponMastery.rank(player, WeaponClass.CROSSBOW) >= 4) {
            return (byte) (original + 1);
        }
        return original;
    }
}
