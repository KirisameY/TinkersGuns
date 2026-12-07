package com.kirisamey.tconguns.attacking.data;

import com.kirisamey.tconguns.attacking.TicgDamageTypes;
import com.kirisamey.tconguns.register.data.TicgLangModule;

public class TicgDamageTypeLangModule extends TicgLangModule {
    @Override protected void _collect(String locale) {
        TicgDamageTypes.MSG_LANG.forEach((resourceLocation, map) -> {
            map.forEach((s, entry) -> {
                var key = resourceLocation.toLanguageKey("death.attack").concat(s);
                add(key, entry.get(locale));
            });
        });
    }
}
