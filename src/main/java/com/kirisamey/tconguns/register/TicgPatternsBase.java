package com.kirisamey.tconguns.register;

import com.kirisamey.tconguns.TconGuns;
import com.kirisamey.tconguns.datatype.LanguageEntry;
import com.kirisamey.tconguns.toolparts.TicgToolPartPatterns;
import com.kirisamey.tconguns.tools.TicgToolPatterns;
import io.vavr.collection.List;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.Nullable;
import slimeknights.tconstruct.library.recipe.partbuilder.Pattern;

import java.util.ArrayList;
import java.util.HashMap;

public abstract class TicgPatternsBase {
    public static final ArrayList<Pattern> FULL_LIST = new ArrayList<>();
    public static final HashMap<ResourceLocation, LanguageEntry> LANGUAGE_ENTRIES = new HashMap<>();
    public static final HashMap<ResourceLocation, LanguageEntry> LANGUAGE_DESC_ENTRIES = new HashMap<>();

    private static final List<Class<?>> IMPLS = List.of(
            TicgToolPatterns.class,
            TicgToolPartPatterns.class
    );

    static {
        for (var clas : IMPLS) {
            try {
                Class.forName(clas.getName());
            } catch (ClassNotFoundException e) {
                throw new RuntimeException(e);
            }
        }
    }


    protected static Pattern pattern(String name, LanguageEntry title) {
        return pattern(name, title, null);
    }

    protected static Pattern pattern(String name, LanguageEntry title, @Nullable LanguageEntry desc) {
        var id = ResourceLocation.fromNamespaceAndPath(TconGuns.MODID, name);
        LANGUAGE_ENTRIES.put(id, title);
        if (desc != null) LANGUAGE_DESC_ENTRIES.put(id, desc);
        var result = new Pattern(id);
        FULL_LIST.add(result);
        return result;
    }
}
