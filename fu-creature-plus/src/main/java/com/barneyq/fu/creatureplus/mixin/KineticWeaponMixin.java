package com.barneyq.fu.creatureplus.mixin;

import java.util.Collection;
import java.util.function.Predicate;

import com.barneyq.fu.creatureplus.ai.SpearLagCompensation;
import com.mojang.datafixers.util.Either;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.component.AttackRange;
import net.minecraft.world.item.component.KineticWeapon;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(KineticWeapon.class)
public abstract class KineticWeaponMixin {
    @Redirect(
            method = "damageEntities",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/entity/projectile/ProjectileUtil;getHitEntitiesAlong(Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/item/component/AttackRange;Ljava/util/function/Predicate;Lnet/minecraft/world/level/ClipContext$Block;)Lcom/mojang/datafixers/util/Either;"
            )
    )
    private static Either<BlockHitResult, Collection<EntityHitResult>> cp$lagCompensateSpearCharge(
            Entity attacker,
            AttackRange range,
            Predicate<Entity> predicate,
            ClipContext.Block block
    ) {
        return SpearLagCompensation.getHitEntitiesAlong(attacker, range, predicate, block);
    }
}
