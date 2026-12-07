package com.kirisamey.tconguns.entity.projectiles;

import com.kirisamey.tconguns.attacking.TicgDamageTypes;
import com.kirisamey.tconguns.attacking.damagesources.GunDamageSource;
import com.kirisamey.tconguns.attacking.damagesources.GunExplosionDamageSource;
import com.kirisamey.tconguns.tools.TicgToolStats;
import net.minecraft.network.protocol.game.ClientboundExplodePacket;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Explosion;
import net.minecraft.world.level.ExplosionDamageCalculator;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.event.ForgeEventFactory;
import org.jspecify.annotations.Nullable;
import slimeknights.tconstruct.library.tools.nbt.IToolStackView;
import slimeknights.tconstruct.library.tools.nbt.ToolStack;

import java.util.List;

public class BlastBulletProjectile extends BulletProjectile {
    public BlastBulletProjectile(EntityType<? extends Projectile> entityType, Level level) {
        super(entityType, level);
    }

    public static final float MAX_VELOCITY = 32;

    @Override protected float getMaxVelocity() {
        return MAX_VELOCITY;
    }

    @Override protected Vec3 velocityLoss(IToolStackView bulletTool, Vec3 startPos, Vec3 motion, Vec3 finalTargetPos) {
        var va = bulletTool.getStats().get(TicgToolStats.BULLET_VELOCITY_ATTENUATION);
        var scale = Math.pow(0.99, va);
        return motion.scale(scale);
    }

    @Override protected void afterHit(HitResult hitResult) {
        super.afterHit(hitResult);
        if (level() instanceof ServerLevel serverLevel) {
            var radius = 2f;
            var removeBlock = false;
            var explosion = new BulletExplosion(
                    serverLevel, this, getOwner(), getGun(), getAmmo(),
                    position(), radius, false,
                    removeBlock ? Explosion.BlockInteraction.DESTROY : Explosion.BlockInteraction.KEEP
            );
            if (ForgeEventFactory.onExplosionStart(serverLevel, explosion)) return;

            explosion.explode();
            explosion.finalizeExplosion(true);

            for (ServerPlayer serverplayer : serverLevel.players()) {
                if (serverplayer.distanceToSqr(position()) < 4096.0D) {
                    serverplayer.connection.send(new ClientboundExplodePacket(
                            position().x, position().y, position().z, radius,
                            removeBlock ? explosion.getToBlow() : List.of(),
                            explosion.getHitPlayers().get(serverplayer)
                    ));
                }
            }
        }
    }

    public static class BulletExplosion extends Explosion {

        public BulletExplosion(
                ServerLevel level, Entity bullet, @Nullable Entity user, ItemStack gun, ItemStack ammo,
                Vec3 pos, float pRadius, boolean pFire,
                BlockInteraction pBlockInteraction
        ) {
            super(level, bullet, new GunExplosionDamageSource(level, bullet, user, gun, ammo), null, pos.x, pos.y, pos.z, pRadius, pFire, pBlockInteraction);
        }

    }
}
