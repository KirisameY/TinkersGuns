package com.kirisamey.tconguns.attacking.damagesources;

import com.kirisamey.tconguns.attacking.TicgDamageTypes;
import lombok.Getter;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageType;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import slimeknights.tconstruct.library.tools.helper.TooltipUtil;

public abstract class GunDamageSource extends DamageSource {
    public GunDamageSource(@NotNull ServerLevel level, ResourceKey<DamageType> type,
                           @Nullable Entity pDirectEntity, @Nullable Entity pCausingEntity,
                           ItemStack gunStack, ItemStack ammoStack) {
        super(TicgDamageTypes.get(level).get(type), pDirectEntity, pCausingEntity);

        this.gunStack = gunStack;
        this.ammoStack = ammoStack;
    }

    @Getter private final ItemStack gunStack;
    @Getter private final ItemStack ammoStack;


    @Override public @NotNull Component getLocalizedDeathMessage(@NotNull LivingEntity dead) {
        var msgKey = "death.attack.".concat(type().msgId());
        var killer = getEntity();

        var deadName = dead.getDisplayName();
        var killerName = killer == null ? null : killer.getDisplayName();
        var gunName = gunStack.hasCustomHoverName() || !TooltipUtil.getDisplayName(gunStack).isEmpty()
                ? gunStack.getHoverName() : null;
        var ammoName = ammoStack.hasCustomHoverName() || !TooltipUtil.getDisplayName(ammoStack).isEmpty()
                ? ammoStack.getHoverName() : null;

        if (killer == null) {
            if (gunName == null) {
                return Component.translatable(msgKey, deadName);
            } else if (ammoName == null) {
                return Component.translatable(msgKey.concat(".gun"), deadName, gunName);
            } else {
                return Component.translatable(msgKey.concat(".gun_ammo"), deadName, gunName, ammoName);
            }
        } else {
            if (gunName == null) {
                return Component.translatable(msgKey.concat(".src"), deadName, killerName);
            } else if (ammoName == null) {
                return Component.translatable(msgKey.concat(".src.gun"), deadName, killerName, gunName);
            } else {
                return Component.translatable(msgKey.concat(".src.gun_ammo"), deadName, killerName, gunName, ammoName);
            }
        }
    }
}
