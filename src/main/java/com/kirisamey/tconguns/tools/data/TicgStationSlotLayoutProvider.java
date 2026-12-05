package com.kirisamey.tconguns.tools.data;

import com.kirisamey.tconguns.TconGuns;
import com.kirisamey.tconguns.toolparts.TicgToolPartPatterns;
import com.kirisamey.tconguns.toolparts.TicgToolParts;
import com.kirisamey.tconguns.tools.TicgToolPatterns;
import com.kirisamey.tconguns.tools.TicgTools;
import net.minecraft.Util;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.crafting.Ingredient;
import org.jetbrains.annotations.NotNull;
import slimeknights.tconstruct.TConstruct;
import slimeknights.tconstruct.library.data.tinkering.AbstractStationSlotLayoutProvider;
import slimeknights.tconstruct.library.tools.layout.Patterns;

public class TicgStationSlotLayoutProvider extends AbstractStationSlotLayoutProvider {
    public TicgStationSlotLayoutProvider(PackOutput packOutput) {
        super(packOutput);
    }

    @Override protected void addLayouts() {
        // guns
        defineModifiable(TicgTools.GUN_SMALL)
                .sortIndex(SORT_RANGED)
                .addInputItem(TicgToolParts.GUNBODY_SMALL, 28, 30)
                .addInputItem(TicgToolParts.BARREL, 48, 30)
                .addInputItem(TicgToolParts.BOLT, 34, 50)
                .addInputItem(TicgToolParts.MAGAZINE, 54, 54)
                .addInputItem(TicgToolParts.GUN_HANDLE, 14, 50)
                .build();


//        // bullet
//        defineModifiable(TicgTools.BASE_BULLET)
//                .sortIndex(SORT_RANGED)
//                .addInputItem(TicgToolParts.BASE_BULLET_HEAD, 44, 30)
//                .addInputItem(TicgToolParts.BASE_BULLET_SHELL, 26, 48)
//                .addInputItem(TicgToolParts.GUNPOWDER, 52, 56)
//                .build();

        // bullet
        definePattern(TicgToolPatterns.TINKER_BULLET)
                .sortIndex(SORT_RANGED)
                .translationKey(Util.makeDescriptionId(
                        "pattern",
                        ResourceLocation.fromNamespaceAndPath(TconGuns.MODID, "tinker_bullet")
                ))
                .addInputPattern(TicgToolPartPatterns.BULLET_HEAD, 44, 30, Ingredient.of(
                        TicgToolParts.BASE_BULLET_HEAD,
                        TicgToolParts.BLAST_BULLET_HEAD
                ))
                .addInputItem(TicgToolParts.BASE_BULLET_SHELL, 26, 48)
                .addInputItem(TicgToolParts.GUNPOWDER, 52, 56);

    }

    @Override public @NotNull String getName() {
        return "Tinkers Guns Station Slot Layout Generator";
    }
}
