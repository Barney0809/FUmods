package com.barneyq.fu.creatureplus.mixin;

import com.barneyq.fu.creatureplus.weapons.WeaponClass;
import com.barneyq.fu.creatureplus.weapons.WeaponMastery;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.TridentItem;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.ModifyConstant;

@Mixin(TridentItem.class)
public abstract class TridentItemMixin {
    @ModifyConstant(
            method = "releaseUsing",
            constant = @Constant(floatValue = 2.5F)
    )
    private float cp$tridentMasteryThrowSpeed(float velocity, @Local(argsOnly = true) LivingEntity entity) {
        if (entity instanceof ServerPlayer player
                && WeaponClass.fromStack(player.getWeaponItem()) == WeaponClass.TRIDENT
                && WeaponMastery.rank(player, WeaponClass.TRIDENT) >= 4) {
            return velocity * 1.10F;
        }
        return velocity;
    }
}
