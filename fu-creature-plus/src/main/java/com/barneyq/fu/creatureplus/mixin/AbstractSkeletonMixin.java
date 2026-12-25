package com.barneyq.fu.creatureplus.mixin;

import com.barneyq.fu.creatureplus.ai.SkeletonVariants;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.TickTask;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.monster.skeleton.AbstractSkeleton;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.entity.projectile.ProjectileUtil;
import net.minecraft.world.entity.projectile.arrow.AbstractArrow;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(AbstractSkeleton.class)
public abstract class AbstractSkeletonMixin {
    private static final int SHOT_INTERVAL_TICKS = 2;

    @Inject(
            method = "performRangedAttack(Lnet/minecraft/world/entity/LivingEntity;F)V",
            at = @At("TAIL")
    )
    private void cp$scheduleExtraShots(LivingEntity target, float power, CallbackInfo ci) {
        AbstractSkeleton self = (AbstractSkeleton) (Object) this;

        // 所有使用弓的骷髅变种都生效：skeleton / stray / bogged / parched。
        // wither skeleton 走近战，不会调用 performRangedAttack。
        if (!(self.level() instanceof ServerLevel serverLevel)) {
            return;
        }

        ItemStack weapon = self.getItemInHand(
                ProjectileUtil.getWeaponHoldingHand(self, Items.BOW)
        );
        ItemStack projectile = self.getProjectile(weapon);

        MinecraftServer server = serverLevel.getServer();
        int extraShots = SkeletonVariants.extraShots(self);
        for (int i = 1; i <= extraShots; i++) {
            int delay = i * SHOT_INTERVAL_TICKS;
            server.schedule(new TickTask(server.getTickCount() + delay, () -> {
                if (!self.isAlive() || !target.isAlive()) {
                    return;
                }
                if (self.level() != serverLevel || target.level() != serverLevel) {
                    return;
                }
                cp$shootExtra(self, serverLevel, target, power, weapon, projectile);
            }));
        }
    }

    private static void cp$shootExtra(
            AbstractSkeleton self,
            ServerLevel level,
            LivingEntity target,
            float power,
            ItemStack weapon,
            ItemStack projectile
    ) {
        AbstractSkeletonInvoker invoker = (AbstractSkeletonInvoker) (Object) self;
        AbstractArrow arrow = invoker.cp$getArrow(projectile, power, weapon);

        // 与 AbstractSkeleton.performRangedAttack 的瞄准计算保持一致
        double dx = target.getX() - self.getX();
        double dy = target.getY(0.3333333333333333D) - arrow.getY();
        double dz = target.getZ() - self.getZ();
        double horizontal = Math.sqrt(dx * dx + dz * dz);

        Projectile.spawnProjectileUsingShoot(
                arrow,
                level,
                projectile,
                dx,
                dy + horizontal * arrow.getTrajectoryCorrectionFactor(),
                dz,
                1.6F,
                self.rangedAttackUncertainty(level)
        );
    }
}
