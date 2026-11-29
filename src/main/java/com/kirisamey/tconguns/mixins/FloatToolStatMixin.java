package com.kirisamey.tconguns.mixins;

import com.kirisamey.tconguns.modifiers.TicgModifierStatAdapter;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import slimeknights.tconstruct.library.tools.stat.FloatToolStat;
import slimeknights.tconstruct.library.tools.stat.ModifierStatsBuilder;

@Mixin(FloatToolStat.class)
public class FloatToolStatMixin {
    @Inject(
            method = "update(Lslimeknights/tconstruct/library/tools/stat/ModifierStatsBuilder;Ljava/lang/Float;)V",
            at = @At(value = "HEAD"),
            remap = false
    )
    private void deliverUpdate(ModifierStatsBuilder builder, Float value, CallbackInfo ci) {
        var instance = (FloatToolStat)(Object)this;
        TicgModifierStatAdapter.deliverUpdate(builder, value, instance);
    }
    @Inject(
            method = "add",
            at = @At(value = "HEAD"),
            remap = false
    )
    private void deliverAdd(ModifierStatsBuilder builder, double value, CallbackInfo ci) {
        var instance = (FloatToolStat)(Object)this;
        TicgModifierStatAdapter.deliverAdd(builder, value, instance);
    }

    @Inject(
            method = "percent",
            at = @At(value = "HEAD"),
            remap = false
    )
    private void deliverPercent(ModifierStatsBuilder builder, double factor, CallbackInfo ci) {
        var instance = (FloatToolStat)(Object)this;
        TicgModifierStatAdapter.deliverPercent(builder, factor, instance);
    }

    @Inject(
            method = "multiply",
            at = @At(value = "HEAD"),
            remap = false
    )
    private void deliverMultiply(ModifierStatsBuilder builder, double factor, CallbackInfo ci) {
        var instance = (FloatToolStat)(Object)this;
        TicgModifierStatAdapter.deliverMultiply(builder, factor, instance);
    }

    @Inject(
            method = "multiplyAll",
            at = @At(value = "HEAD"),
            remap = false
    )
    private void deliverMultiplyAll(ModifierStatsBuilder builder, double factor, CallbackInfo ci) {
        var instance = (FloatToolStat)(Object)this;
        TicgModifierStatAdapter.deliverMultiplyAll(builder, factor, instance);
    }
}
