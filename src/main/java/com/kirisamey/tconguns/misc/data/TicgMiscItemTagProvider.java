package com.kirisamey.tconguns.misc.data;

import com.kirisamey.tconguns.TconGuns;
import com.kirisamey.tconguns.misc.TicgMiscItems;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.ItemTagsProvider;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.common.data.ExistingFileHelper;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jspecify.annotations.NonNull;
import slimeknights.tconstruct.common.TinkerTags;

import java.util.concurrent.CompletableFuture;

public class TicgMiscItemTagProvider extends ItemTagsProvider {

    public TicgMiscItemTagProvider(PackOutput pOutput, CompletableFuture<HolderLookup.Provider> pLookupProvider,
                                   CompletableFuture<TagLookup<Block>> pBlockTags,
                                   @Nullable ExistingFileHelper existingFileHelper) {
        super(pOutput, pLookupProvider, pBlockTags, TconGuns.MODID, existingFileHelper);
    }

    @Override protected void addTags(HolderLookup.@NonNull Provider pProvider) {
        this.tag(TinkerTags.Items.PATTERNS).add(TicgMiscItems.BLAST_BULLET_HEAD_CORE.get());
//        this.tag(TinkerTags.Items.SINGLE_USE_CASTS).add(TicgMiscItems.BLAST_BULLET_HEAD_CORE.get());
    }

    @Override public @NotNull String getName() {
        return "Tinkers Guns Misc Item Tags Generator";
    }
}
