package com.kirisamey.tconguns.attacking.damagesources;

import com.kirisamey.tconguns.attacking.TicgDamageTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class GunExplosionDamageSource extends GunDamageSource {
    public GunExplosionDamageSource(@NotNull ServerLevel level, @Nullable Entity pDirectEntity, @Nullable Entity pCausingEntity, ItemStack gunStack, ItemStack ammoStack) {
        super(level, TicgDamageTypes.GUN_EXPLOSION, pDirectEntity, pCausingEntity, gunStack, ammoStack);
    }
}
