package com.kirisamey.tconguns.materials.dynamics.gun;

import com.kirisamey.tconguns.materials.dynamics.DynamicMaterialStatsGeneratorBase;
import com.kirisamey.tconguns.toolparts.materialstats.BarrelMaterialStats;
import com.kirisamey.tconguns.tools.TicgToolStats;
import org.jetbrains.annotations.NotNull;
import slimeknights.tconstruct.library.materials.definition.MaterialId;
import slimeknights.tconstruct.library.materials.stats.IMaterialStats;
import slimeknights.tconstruct.library.materials.stats.MaterialStatsId;
import slimeknights.tconstruct.tools.stats.LimbMaterialStats;

import java.util.Map;
import java.util.Optional;

public class DynamicBarrelStatsGenerator extends DynamicMaterialStatsGeneratorBase<BarrelMaterialStats, LimbMaterialStats> {

    @Override protected String getName() {
        return "Dynamic Barrel Stats Generator";
    }

    @Override protected MaterialStatsId getMatId() {
        return BarrelMaterialStats.ID;
    }

    @Override
    protected Optional<LimbMaterialStats> getContext(MaterialId mat, Map<MaterialStatsId, IMaterialStats> stats) {
        var limb = stats.getOrDefault(LimbMaterialStats.ID, null);
        if (!(limb instanceof LimbMaterialStats limbStats)) return Optional.empty();
        return Optional.of(limbStats);
    }

    @Override protected @NotNull BarrelMaterialStats calculateStat(LimbMaterialStats limbStats) {
        var dur = limbStats.durability();
        var velocity = TicgToolStats.DynamicBaseFromVanilla.GUN.VELOCITY + limbStats.velocity() * TicgToolStats.DynamicRateFromVanilla.GUN.VELOCITY;
        var accuracy = TicgToolStats.DynamicBaseFromVanilla.GUN.ACCURACY + limbStats.accuracy() * TicgToolStats.DynamicRateFromVanilla.GUN.ACCURACY;
        return new BarrelMaterialStats(dur, velocity, accuracy);
    }
}
