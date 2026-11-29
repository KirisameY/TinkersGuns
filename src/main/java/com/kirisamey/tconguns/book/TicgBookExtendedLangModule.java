package com.kirisamey.tconguns.book;

import com.ibm.icu.impl.Pair;
import com.kirisamey.tconguns.datatype.LanguageEntry;
import com.kirisamey.tconguns.register.data.TicgLangModule;
import io.vavr.collection.List;

public class TicgBookExtendedLangModule extends TicgLangModule {
    public static final String EXT_KEY_PREFIX = "ticg.tinkerbook_ext.";

    public final static List<Pair<String, LanguageEntry>> LANG = List.<Pair<String, LanguageEntry>>of(
            Pair.of("materials_ticg_gun", new LanguageEntry("Gun Materials", "枪械材料")),
            Pair.of("materials_ticg_gun.subtext", new LanguageEntry(
                    "Materials used for creating firearms.",
                    "这些材料可以锻造出枪械。"
            )),
            Pair.of("materials_ticg_bullet", new LanguageEntry("Bullet Materials", "弹药材料")),
            Pair.of("materials_ticg_bullet.subtext", new LanguageEntry(
                    "Materials used for creating bullets for guns.",
                    "这些材料可以锻造出枪支所用的弹药。"
            ))
    );

    @Override protected void _collect(String locale) {
        for (var pair : LANG) {
            addBook(pair.first, pair.second.get(locale));
        }
    }

    private void addBook(String key, String value) {
        add(EXT_KEY_PREFIX.concat(key), value);
    }
}
