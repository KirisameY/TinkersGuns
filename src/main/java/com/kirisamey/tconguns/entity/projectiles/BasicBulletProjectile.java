package com.kirisamey.tconguns.entity.projectiles;

import lombok.extern.log4j.Log4j2;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.level.Level;

@Log4j2
public class BasicBulletProjectile extends BulletProjectile {
    public BasicBulletProjectile(EntityType<? extends Projectile> entityType, Level level) {
        super(entityType, level);
    }

    public static final float MAX_VELOCITY = 2048;

    @Override protected float getMaxVelocity() {
        return MAX_VELOCITY;
    }
}
