package com.kirisamey.tconguns.tools.data;

import com.kirisamey.tconguns.register.data.TicgLangModule;
import com.kirisamey.tconguns.tools.TicgTools;

public class TicgToolLangModule extends TicgLangModule {
    @Override protected void _collect(String locale) {
        TicgTools.LANGUAGE_ENTRIES.forEach((id, entry) -> {
            add(id.toLanguageKey("item"), entry._1.get(locale));
            add(id.toLanguageKey("item", "description"), entry._2.get(locale));
        });
    }
}
