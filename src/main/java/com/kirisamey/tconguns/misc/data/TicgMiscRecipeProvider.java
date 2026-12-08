package com.kirisamey.tconguns.misc.data;

import com.kirisamey.tconguns.TconGuns;
import com.kirisamey.tconguns.misc.TicgMiscItems;
import com.kirisamey.tconguns.register.data.RecipeProviderBase;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.FinishedRecipe;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.recipes.ShapedRecipeBuilder;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Items;
import net.minecraftforge.common.Tags;
import org.jetbrains.annotations.NotNull;
import slimeknights.mantle.recipe.data.ICommonRecipeHelper;
import slimeknights.mantle.recipe.data.IRecipeHelper;
import slimeknights.mantle.recipe.helper.RecipeHelper;

import java.util.function.Consumer;

public class TicgMiscRecipeProvider extends RecipeProviderBase implements ICommonRecipeHelper {
    public TicgMiscRecipeProvider(PackOutput generator) {
        super(generator, TconGuns.MODID);
    }

    @Override protected void buildRecipes(Consumer<FinishedRecipe> consumer) {
        assert TicgMiscItems.BLAST_BULLET_HEAD_CORE.getId() != null;
        ShapedRecipeBuilder
                .shaped(RecipeCategory.MISC, TicgMiscItems.BLAST_BULLET_HEAD_CORE.get())
                .define('9', ItemTags.STONE_BUTTONS)
                .define('1', Items.TNT)
                .define('3', Tags.Items.INGOTS_IRON)
                .pattern(" 9 ")
                .pattern(" 1 ")
                .pattern(" 3 ")
                .unlockedBy("has_item", has(Items.TNT))
                .group(TicgMiscItems.BLAST_BULLET_HEAD_CORE.getId().toString())
                .save(consumer);
    }

    @Override public @NotNull String getName() {
        return "Tinkers Guns Misc Recipe Generator";
    }
}
