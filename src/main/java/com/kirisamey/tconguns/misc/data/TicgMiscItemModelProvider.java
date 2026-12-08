package com.kirisamey.tconguns.misc.data;

import com.kirisamey.tconguns.TconGuns;
import com.kirisamey.tconguns.misc.TicgMiscItems;
import net.minecraft.data.PackOutput;
import net.minecraftforge.client.model.generators.ItemModelProvider;
import net.minecraftforge.common.data.ExistingFileHelper;
import org.jetbrains.annotations.NotNull;

public class TicgMiscItemModelProvider extends ItemModelProvider {
    public TicgMiscItemModelProvider(PackOutput output, ExistingFileHelper existingFileHelper) {
        super(output, TconGuns.MODID, existingFileHelper);
    }

    @Override protected void registerModels() {
        basicItem(TicgMiscItems.BLAST_BULLET_HEAD_CORE.get());
    }

    @Override public @NotNull String getName() {
        return "Tinkers Guns Misc Item Model Generator";
    }
}
