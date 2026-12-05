package com.kirisamey.tconguns.register.data;

import com.kirisamey.tconguns.register.TicgPatternsBase;

public class TicgPatternsLangModule extends TicgLangModule {
    @Override protected void _collect(String locale) {
        for (var pair : TicgPatternsBase.LANGUAGE_ENTRIES.entrySet()) {
            add(pair.getKey().toLanguageKey("pattern"), pair.getValue().get(locale));
        }
        for (var pair : TicgPatternsBase.LANGUAGE_DESC_ENTRIES.entrySet()) {
            add(pair.getKey().toLanguageKey("pattern", "description"), pair.getValue().get(locale));
        }
    }
}
