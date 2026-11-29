package com.kirisamey.tconguns.book.content;

import com.kirisamey.tconguns.TconGuns;
import com.kirisamey.tconguns.toolparts.materialstats.*;
import io.vavr.collection.List;
import net.minecraft.resources.ResourceLocation;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import slimeknights.tconstruct.library.client.book.content.AbstractMaterialContent;
import slimeknights.tconstruct.library.materials.definition.MaterialId;
import slimeknights.tconstruct.library.materials.definition.MaterialVariantId;
import slimeknights.tconstruct.library.materials.stats.MaterialStatsId;
import slimeknights.tconstruct.library.utils.Util;

public class BulletMaterialContent extends AbstractMaterialContent {

    public static final ResourceLocation ID = ResourceLocation.fromNamespaceAndPath(TconGuns.MODID, "bullet_material");

    public static final List<MaterialStatsId> SUPPORT_STAT_TYPES = List.of(
            BulletHeadMaterialStats.ID,
            BulletShellMaterialStats.ID,
            GunpowderMaterialStats.ID
    );

    public BulletMaterialContent(MaterialVariantId materialVariant, boolean detailed) {
        super(materialVariant, detailed);
    }

    @Override public @NonNull ResourceLocation getId() {
        return ID;
    }

    @Override protected @Nullable MaterialStatsId getStatType(int index) {
        return index < SUPPORT_STAT_TYPES.length() ? SUPPORT_STAT_TYPES.get(index) : null;
    }

    @Override protected @NonNull String getTextKey(@NonNull MaterialId material) {
        if (this.detailed) {
            String primaryKey = String.format("material.%s.%s.ticg_bullet", material.getNamespace(), material.getPath());
            return Util.canTranslate(primaryKey) ? primaryKey : String.format("material.%s.%s.encyclopedia", material.getNamespace(), material.getPath());
        } else {
            return String.format("material.%s.%s.flavor", material.getNamespace(), material.getPath());
        }
    }

    @Override protected boolean supportsStatType(@NonNull MaterialStatsId statsId) {
        return SUPPORT_STAT_TYPES.contains(statsId);
    }
}
