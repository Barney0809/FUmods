package com.barneyq.fu.creatureplus.mixin;

import com.barneyq.fu.creatureplus.weapons.WeaponClass;
import com.barneyq.fu.creatureplus.weapons.WeaponMastery;
import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(LivingEntity.class)
public abstract class LivingEntityShieldMixin {
    @ModifyReturnValue(method = "getSecondsToDisableBlocking()F", at = @At("RETURN"))
    private float cp$axeMasteryShieldDisable(float original) {
        LivingEntity living = (LivingEntity) (Object) this;
        if (original > 0.0F
                && living instanceof ServerPlayer player
                && WeaponClass.fromStack(player.getWeaponItem()) == WeaponClass.AXE
                && WeaponMastery.rank(player, WeaponClass.AXE) >= 2) {
            return original + 0.5F;
        }
        return original;
    }
}
