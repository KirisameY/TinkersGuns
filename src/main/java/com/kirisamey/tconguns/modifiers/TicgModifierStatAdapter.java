package com.kirisamey.tconguns.modifiers;

import com.kirisamey.tconguns.tools.TicgToolStats;
import io.vavr.Function3;
import io.vavr.Tuple;
import io.vavr.Tuple3;
import io.vavr.control.Option;
import slimeknights.tconstruct.library.tools.stat.FloatToolStat;
import slimeknights.tconstruct.library.tools.stat.ModifierStatsBuilder;
import slimeknights.tconstruct.library.tools.stat.ToolStats;

public class TicgModifierStatAdapter {

    private static Option<Tuple3<FloatToolStat, Float, Float>> findTarget(FloatToolStat stat) {
        if (stat == ToolStats.DRAW_SPEED) return Option.of(Tuple.of(
                TicgToolStats.GUN_SHOT_SPEED,
                TicgToolStats.DynamicBaseFromVanilla.GUN.SHOT_SPEED,
                TicgToolStats.DynamicRateFromVanilla.GUN.SHOT_SPEED_FROM_DRAW_SPEED
        ));
        else if (stat == ToolStats.VELOCITY) return Option.of(Tuple.of(
                TicgToolStats.GUN_VELOCITY,
                TicgToolStats.DynamicBaseFromVanilla.GUN.VELOCITY,
                TicgToolStats.DynamicRateFromVanilla.GUN.VELOCITY
        ));
        else if (stat == ToolStats.PROJECTILE_DAMAGE) return Option.of(Tuple.of(
                TicgToolStats.GUN_ATTACK,
                TicgToolStats.DynamicBaseFromVanilla.GUN.ATTACK,
                TicgToolStats.DynamicRateFromVanilla.GUN.ATTACK_FROM_PROJECTILE_DAMAGE
        ));
        else if (stat == ToolStats.ACCURACY) return Option.of(Tuple.of(
                TicgToolStats.GUN_ACCURACY,
                TicgToolStats.DynamicBaseFromVanilla.GUN.ACCURACY,
                TicgToolStats.DynamicRateFromVanilla.GUN.ACCURACY
        ));

        return Option.none();
    }

    private static void applyDeliver(ModifierStatsBuilder builder, double value, FloatToolStat stat,
                                     Function3<Double, Double, Double, Double> calc,
                                     Function3<ModifierStatsBuilder, Double, FloatToolStat, Void> apply) {
        findTarget(stat).map(t -> t.apply((target, base, rate) -> {
            var finalValue = calc.apply(value, (double) base, (double) rate);
            apply.apply(builder, finalValue, target);
            return null;
        }));
    }

    public static void deliverUpdate(ModifierStatsBuilder builder, Float value, FloatToolStat stat) {
        applyDeliver(builder, value, stat, (v, base, rate) -> {
            return base + v * rate;
        }, (b, v, target) -> {
            target.update(b, (float) (double) v);
            return null;
        });
    }

    public static void deliverAdd(ModifierStatsBuilder builder, double value, FloatToolStat stat) {
        applyDeliver(builder, value, stat, (v, base, rate) -> {
            return v * rate;
        }, (b, v, target) -> {
            target.add(b, (float) (double) v);
            return null;
        });
    }

    public static void deliverPercent(ModifierStatsBuilder builder, double factor, FloatToolStat stat) {
        applyDeliver(builder, factor, stat, (v, base, rate) -> {
            return base;
        }, (b, v, target) -> {
            target.percent(b, (float) (double) v);
            return null;
        });
    }

    public static void deliverMultiply(ModifierStatsBuilder builder, double factor, FloatToolStat stat) {
        applyDeliver(builder, factor, stat, (v, base, rate) -> {
            return base;
        }, (b, v, target) -> {
            target.multiply(b, (float) (double) v);
            return null;
        });
    }

    public static void deliverMultiplyAll(ModifierStatsBuilder builder, double factor, FloatToolStat stat) {
        applyDeliver(builder, factor, stat, (v, base, rate) -> {
            return base;
        }, (b, v, target) -> {
            target.multiplyAll(b, (float) (double) v);
            return null;
        });
    }
}
