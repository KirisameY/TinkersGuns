package com.kirisamey.tconguns.mixins;

import com.kirisamey.tconguns.tools.TicgToolTags;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import slimeknights.tconstruct.library.tools.helper.TooltipUtil;
import slimeknights.tconstruct.library.tools.nbt.IToolStackView;

@Mixin(TooltipUtil.class)
public class TooltipUtilMixin {

    @WrapOperation(
            method = "getDefaultStats",
            at = @At(
                    value = "INVOKE",
                    target = "Lslimeknights/tconstruct/library/tools/nbt/IToolStackView;hasTag(Lnet/minecraft/tags/TagKey;)Z",
                    remap = false
            ),
            remap = false
    )
    private static boolean rangedTooltipsExcludeGun(IToolStackView instance, TagKey<Item> tag, Operation<Boolean> original) {
        return original.call(instance, tag) && !instance.hasTag(TicgToolTags.GUN);
    }
}
