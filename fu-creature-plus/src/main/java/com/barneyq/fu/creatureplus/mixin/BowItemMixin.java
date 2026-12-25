package com.barneyq.fu.creatureplus.mixin;

import com.barneyq.fu.creatureplus.weapons.WeaponClass;
import com.barneyq.fu.creatureplus.weapons.WeaponMastery;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.BowItem;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(BowItem.class)
public abstract class BowItemMixin {
    @Redirect(
            method = "releaseUsing",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/item/BowItem;getPowerForTime(I)F"
            )
    )
    private static float cp$bowMasteryDrawSpeed(int ticks, @Local(argsOnly = true) LivingEntity entity) {
        if (entity instanceof ServerPlayer player
                && WeaponClass.fromStack(player.getWeaponItem()) == WeaponClass.BOW
                && WeaponMastery.rank(player, WeaponClass.BOW) >= 2) {
            ticks = Math.round(ticks * 1.05F);
        }
        return BowItem.getPowerForTime(ticks);
    }

    @ModifyVariable(
            method = "shootProjectile",
            at = @At("HEAD"),
            argsOnly = true,
            ordinal = 0
    )
    private float cp$bowMasteryArrowSpeed(float speed, @Local(argsOnly = true, ordinal = 0) LivingEntity shooter) {
        if (shooter instanceof ServerPlayer player
                && WeaponClass.fromStack(player.getWeaponItem()) == WeaponClass.BOW
                && WeaponMastery.rank(player, WeaponClass.BOW) >= 4) {
            return speed * 1.10F;
        }
        return speed;
    }
}
