package com.kirisamey.tconguns.attacking.damagesources;

import com.kirisamey.tconguns.attacking.TicgDamageTypes;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageType;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class GunShootDamageSource extends GunDamageSource {
    public GunShootDamageSource(@NotNull ServerLevel level, @Nullable Entity pDirectEntity, @Nullable Entity pCausingEntity, ItemStack gunStack, ItemStack ammoStack) {
        super(level, TicgDamageTypes.GUN_SHOOT, pDirectEntity, pCausingEntity, gunStack, ammoStack);
    }
}
