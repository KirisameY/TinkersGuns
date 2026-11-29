package com.kirisamey.tconguns.mixins;

import com.kirisamey.tconguns.book.TicgSectionTransformer;
import com.kirisamey.tconguns.book.content.BulletMaterialContent;
import com.kirisamey.tconguns.book.content.GunMaterialContent;
import com.kirisamey.tconguns.toolparts.materialstats.BulletHeadMaterialStats;
import com.kirisamey.tconguns.toolparts.materialstats.BulletShellMaterialStats;
import com.kirisamey.tconguns.toolparts.materialstats.GunpowderMaterialStats;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.resources.ResourceLocation;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import slimeknights.mantle.client.book.BookLoader;
import slimeknights.mantle.client.book.data.BookData;
import slimeknights.mantle.client.book.data.content.PageContent;
import slimeknights.mantle.client.book.repository.BookRepository;
import slimeknights.tconstruct.TConstruct;
import slimeknights.tconstruct.library.client.book.TinkerBook;
import slimeknights.tconstruct.library.client.book.content.AbstractMaterialContent;
import slimeknights.tconstruct.library.client.book.content.AmmoMaterialContent;
import slimeknights.tconstruct.library.client.book.sectiontransformer.materials.TierRangeMaterialSectionTransformer;
import slimeknights.tconstruct.library.materials.IMaterialRegistry;
import slimeknights.tconstruct.library.materials.MaterialRegistry;
import slimeknights.tconstruct.library.materials.definition.IMaterial;
import slimeknights.tconstruct.library.materials.definition.MaterialId;
import slimeknights.tconstruct.library.materials.definition.MaterialVariantId;
import slimeknights.tconstruct.library.materials.stats.MaterialStatsId;
import slimeknights.tconstruct.tools.stats.StatlessMaterialStats;

import java.util.Comparator;
import java.util.function.BiFunction;

@Mixin(TinkerBook.class)
public class TinkerBookAppendTicgInfoMixin {
    @WrapOperation(
            method = "initBook",
            at = @At(
                    value = "INVOKE",
                    target = "Lslimeknights/mantle/client/book/BookLoader;registerPageType(Lnet/minecraft/resources/ResourceLocation;Ljava/lang/Class;)V",
                    remap = false
            ),
            remap = false
    )
    private static void appendMaterialPageTypes(ResourceLocation id, Class<? extends PageContent> clazz, Operation<Void> original) {
        original.call(id, clazz);
        if (!id.equals(AmmoMaterialContent.ID)) return;

        BookLoader.registerPageType(GunMaterialContent.ID, GunMaterialContent.class);
        BookLoader.registerPageType(BulletMaterialContent.ID, BulletMaterialContent.class);
    }

    @WrapOperation(
            method = "initBook",
            at = @At(
                    value = "INVOKE",
                    target = "Lslimeknights/tconstruct/library/client/book/sectiontransformer/materials/TierRangeMaterialSectionTransformer;registerMaterialType(Lnet/minecraft/resources/ResourceLocation;Ljava/util/function/BiFunction;Ljava/util/Comparator;[Lslimeknights/tconstruct/library/materials/stats/MaterialStatsId;)V",
                    remap = false
            ),
            remap = false
    )
    private static void appendMaterialTypes(
            ResourceLocation id,
            BiFunction<MaterialVariantId, Boolean, AbstractMaterialContent> constructor,
            Comparator<IMaterial> sortComparator,
            MaterialStatsId[] stats,
            Operation<Void> original
    ) {
        original.call(id, constructor, sortComparator, stats);
        if (!id.equals(TConstruct.getResource("ammo"))) return;

        TierRangeMaterialSectionTransformer.registerMaterialType(
                GunMaterialContent.ID,
                GunMaterialContent::new,
                Comparator.naturalOrder(),
                GunMaterialContent.SUPPORT_STAT_TYPES.toJavaArray(MaterialStatsId[]::new)
        );
        TierRangeMaterialSectionTransformer.registerMaterialType(
                BulletMaterialContent.ID,
                BulletMaterialContent::new,
                Comparator.comparingInt(mat -> {
                    IMaterialRegistry registry = MaterialRegistry.getInstance();
                    MaterialId matId = mat.getIdentifier();
                    var result = 3;
                    if (registry.getMaterialStats(matId, BulletHeadMaterialStats.ID).isPresent()) result -= 2;
                    if (registry.getMaterialStats(matId, BulletShellMaterialStats.ID).isPresent()) result -= 1;
                    return result;
                }),
                BulletMaterialContent.SUPPORT_STAT_TYPES.toJavaArray(MaterialStatsId[]::new)
        );
    }

    @WrapOperation(
            method = "addStandardData",
            at = @At(
                    value = "INVOKE",
                    target = "Lslimeknights/mantle/client/book/data/BookData;addRepository(Lslimeknights/mantle/client/book/repository/BookRepository;)V",
                    ordinal = 0,
                    remap = false
            ),
            remap = false
    )
    private static void appendTicgSection(BookData instance, BookRepository repository, Operation<Void> original) {
        original.call(instance, repository);
        instance.addTransformer(TicgSectionTransformer.Instance);
    }
}
