package com.kirisamey.tconguns.attacking.data;

import com.kirisamey.tconguns.attacking.BulletAttackUtils;
import com.kirisamey.tconguns.attacking.TicgDamageTypes;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.damagesource.DamageType;

public class TicgDamageTypeBootstrap {
    public static void bootstrap(BootstapContext<DamageType> context) {
        TicgDamageTypes.FULL_LIST.stream().map(t -> ResourceKey.create(
                Registries.DAMAGE_TYPE, t.location()
        )).forEach(k -> context.register(
                // 这里的参数对应 JSON 中的字段：
                // msgId, exhaustion, scaling
                k, new DamageType(msg(k), 0.1f)
        ));
    }

    private static String msg(ResourceKey<?> key) {
        return key.location().toLanguageKey();
    }
}
