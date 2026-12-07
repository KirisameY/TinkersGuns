package com.kirisamey.tconguns.attacking;

import com.kirisamey.tconguns.TconGuns;
import com.kirisamey.tconguns.datatype.LanguageEntry;
import io.vavr.collection.Map;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageType;
import org.apache.commons.codec.language.bm.Lang;

import java.util.ArrayList;
import java.util.HashMap;

public class TicgDamageTypes {

    public static final ArrayList<ResourceKey<DamageType>> FULL_LIST = new ArrayList<>();
    public static final HashMap<ResourceLocation, Map<String, LanguageEntry>> MSG_LANG = new HashMap<>();

    public static TypeGetter get(ServerLevel level) {
        return new TypeGetter(level);
    }

    public static final ResourceKey<DamageType> GUN_SHOOT = gunDamageType("gun_shoot",
            new LanguageEntry("%1$s was shot dead", "%1$s 被枪杀了"),
            new LanguageEntry("%1$s was shot dead by %2$s", "%1$s 被使用 %2$s 击毙"),
            new LanguageEntry("%1$s was killed by %3$s fired from %2$s", "%1$s 被 %2$s 中射出的 %3$s 击毙"),
            new LanguageEntry("%1$s was shot dead by %2$s", "%1$s 被 %2$s 击毙"),
            new LanguageEntry("%1$s was shot dead by %2$s's %3$s", "%1$s 被 %2$s 使用 %3$s 击毙"),
            new LanguageEntry("%1$s was killed by %4$s fired from %2$s's %3$s", "%1$s 被 %2$s 的 %3$s 中射出的 %4$s 击毙")
    );
    public static final ResourceKey<DamageType> GUN_EXPLOSION = gunDamageType("gun_explosion",
            new LanguageEntry("%1$s was dead in a explosion from blast bullet", "%1$s 被爆破彈炸死了"),
            new LanguageEntry("%1$s was dead in a explosion from blast bullet that fired from %2$s", "%1$s 被 %2$s 中射出的爆破彈炸死了"),
            new LanguageEntry("%1$s was dead in a explosion from %3$s fired from %2$s", "%1$s 被 %2$s 中射出的 %3$s 炸死了"),
            new LanguageEntry("%1$s was dead in a explosion from %2$s's blast bullet", "%1$s 被 %2$s 射出的爆破彈炸死了"),
            new LanguageEntry("%1$s was dead in a explosion from blast bullet that fired from %2$s's %3$s", "%1$s 被 %2$s 使用 %3$s 射出的爆破彈炸死了"),
            new LanguageEntry("%1$s was dead in a explosion from %4$s fired from %2$s's %3$s", "%1$s 被 %2$s 的 %3$s 中射出的 %4$s 炸死了")
    );


    private static ResourceKey<DamageType> gunDamageType(
            String id,
            LanguageEntry none, LanguageEntry gun, LanguageEntry gunAmmo,
            LanguageEntry source, LanguageEntry sourceGun, LanguageEntry sourceGunAmmo
    ) {
        return damageType(id, io.vavr.collection.HashMap.of(
                "", none,
                ".gun", gun,
                ".gun_ammo", gunAmmo,
                ".src", source,
                ".src.gun", sourceGun,
                ".src.gun_ammo", sourceGunAmmo
        ));
    }

    private static ResourceKey<DamageType> damageType(String id, Map<String, LanguageEntry> msg) {
        var result = ResourceKey.create(Registries.DAMAGE_TYPE, ResourceLocation.fromNamespaceAndPath(TconGuns.MODID, id));
        FULL_LIST.add(result);
        MSG_LANG.put(result.location(), msg);
        return result;
    }

    public static class TypeGetter {
        private TypeGetter(ServerLevel level) {
            this.level = level;
        }

        private final ServerLevel level;

        public Holder<DamageType> gunShot() {
            return get(GUN_SHOOT);
        }

        public Holder<DamageType> gunExplosion() {
            return get(GUN_EXPLOSION);
        }

        public Holder<DamageType> get(ResourceKey<DamageType> key) {
            return level.registryAccess().registryOrThrow(Registries.DAMAGE_TYPE).getHolderOrThrow(key);
        }
    }
}
