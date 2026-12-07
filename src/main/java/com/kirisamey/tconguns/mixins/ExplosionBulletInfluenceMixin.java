package com.kirisamey.tconguns.mixins;

import com.kirisamey.tconguns.entity.projectiles.BlastBulletProjectile;
import com.kirisamey.tconguns.entity.projectiles.BulletProjectile;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Explosion;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(Explosion.class)
public class ExplosionBulletInfluenceMixin {
    @WrapOperation(
            method = "explode",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/entity/Entity;hurt(Lnet/minecraft/world/damagesource/DamageSource;F)Z",
                    remap = false
            ),
            remap = false
    )
    private boolean adjustDamage(Entity instance, DamageSource pSource, float pAmount, Operation<Boolean> original) {
        var explosion = (Explosion) (Object) this;
        var amount = pAmount;
        if (explosion instanceof BlastBulletProjectile.BulletExplosion bulletExplosion) {
            var dmg = bulletExplosion.getDamage();
            amount = (float) (amount * dmg / 7.0);
        }
        return original.call(instance, pSource, amount);
    }
}
