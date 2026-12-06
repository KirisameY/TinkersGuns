package com.kirisamey.tconguns.entity.projectiles;

import com.kirisamey.tconguns.attacking.damagesources.GunShotDamageSource;
import com.kirisamey.tconguns.tools.TicgToolStats;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.level.ExplosionDamageCalculator;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import slimeknights.tconstruct.library.tools.nbt.IToolStackView;

public class BlastBulletProjectile extends BulletProjectile {
    public BlastBulletProjectile(EntityType<? extends Projectile> entityType, Level level) {
        super(entityType, level);
    }

    public static final float MAX_VELOCITY = 24;

    @Override protected float getMaxVelocity() {
        return MAX_VELOCITY;
    }

    @Override protected Vec3 velocityLoss(IToolStackView bulletTool, Vec3 startPos, Vec3 motion, Vec3 finalTargetPos) {
        var va = bulletTool.getStats().get(TicgToolStats.BULLET_VELOCITY_ATTENUATION);
        var scale = Math.pow(0.95, va);
        return motion.scale(scale);
    }

    @Override protected void afterHit(HitResult hitResult) {
        super.afterHit(hitResult);
        if (level() instanceof ServerLevel serverLevel) {
            serverLevel.explode(this,
                    new GunShotDamageSource(serverLevel, this, getOwner(), getGun(), getAmmo()),
                    null, // 1.20.1 好像不能通過這個實現自定義計算，我可能需要自己做個Explosion類型重載
                    position(), 2, false,
                    Level.ExplosionInteraction.NONE
            );
        }
    }
}
