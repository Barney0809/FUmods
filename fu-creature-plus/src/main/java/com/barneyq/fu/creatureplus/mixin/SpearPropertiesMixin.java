package com.barneyq.fu.creatureplus.mixin;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.ToolMaterial;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(Item.Properties.class)
public abstract class SpearPropertiesMixin {
    /**
     * All seven spear items use Item.Properties.spear(ToolMaterial, ...).
     * The first float argument is attack speed; the second float argument is
     * KineticWeapon.damageMultiplier. Add 0.10 to that charge multiplier.
     */
    @ModifyVariable(
            method = "spear",
            at = @At("HEAD"),
            argsOnly = true,
            index = 3
    )
    private float cp$boostSpearChargeMultiplier(float original) {
        // Netherite's original multiplier is 1.20. Normal spears get +0.10,
        // netherite gets an extra +0.10 so it stays a tier above diamond at
        // the normal charge threshold (4.6 relative speed).
        if (Math.abs(original - 1.20F) < 1.0E-4F) {
            return original + 0.20F;
        }
        return original + 0.10F;
    }

    /**
     * Add +1 to the base attack damage of every spear. Only the spear(...)
     * call to attackDamageBonus() is redirected, so swords/axes are untouched.
     */
    @Redirect(
            method = "spear",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/item/ToolMaterial;attackDamageBonus()F"
            )
    )
    private float cp$boostSpearBaseDamage(ToolMaterial material) {
        return material.attackDamageBonus() + 1.0F;
    }
}
