package com.barneyq.fu.bows.item;

import net.minecraft.core.Holder;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.entity.projectile.arrow.AbstractArrow;
import net.minecraft.world.item.BowItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.item.enchantment.ItemEnchantments;
import net.minecraft.world.level.Level;

/**
 * A bow whose arrows use a material-specific base damage.
 *
 * Quick Charge is allowed on the netherite bow through the crossbow
 * enchantment tag. BowItem itself never reads crossbow_charge_time, so the
 * effective draw time is compensated here. Multishot and Piercing are applied
 * by the normal projectile/enchantment pipeline once the enchantments are
 * present.
 */
public class MaterialBowItem extends BowItem {
    private final double arrowBaseDamage;

    public MaterialBowItem(Item.Properties properties, double arrowBaseDamage) {
        super(properties);
        this.arrowBaseDamage = arrowBaseDamage;
    }

    @Override
    protected Projectile createProjectile(
            Level level,
            LivingEntity shooter,
            ItemStack weapon,
            ItemStack projectile,
            boolean critical
    ) {
        Projectile created = super.createProjectile(level, shooter, weapon, projectile, critical);
        if (created instanceof AbstractArrow arrow) {
            arrow.setBaseDamage(this.arrowBaseDamage);
        }
        return created;
    }

    @Override
    public boolean releaseUsing(ItemStack stack, Level level, LivingEntity entity, int timeLeft) {
        int quickCharge = quickChargeLevel(stack);
        if (quickCharge > 0) {
            int usedTicks = this.getUseDuration(stack, entity) - timeLeft;
            float chargeFactor = Math.max(0.25F, 1.0F - 0.25F * quickCharge);
            int effectiveTicks = Math.round(usedTicks / chargeFactor);
            timeLeft = this.getUseDuration(stack, entity) - effectiveTicks;
        }
        return super.releaseUsing(stack, level, entity, timeLeft);
    }

    private static int quickChargeLevel(ItemStack stack) {
        ItemEnchantments enchantments = stack.getEnchantments();
        for (Holder<Enchantment> holder : enchantments.keySet()) {
            if (holder.is(Enchantments.QUICK_CHARGE)) {
                return enchantments.getLevel(holder);
            }
        }
        return 0;
    }
}
