package com.kirisamey.tconguns.reghub;

import com.kirisamey.tconguns.attacking.data.TicgDamageTypeLangModule;
import com.kirisamey.tconguns.book.TicgBookExtendedLangModule;
import com.kirisamey.tconguns.input.data.TicgKeyMappingsLangModule;
import com.kirisamey.tconguns.misc.data.TicgMiscLanguageModule;
import com.kirisamey.tconguns.modifiers.data.TicgModifiersLangModule;
import com.kirisamey.tconguns.register.data.TicgLangModule;
import com.kirisamey.tconguns.register.data.TicgPatternsLangModule;
import com.kirisamey.tconguns.sounds.data.TicgSoundsLangModule;
import com.kirisamey.tconguns.toolparts.data.TicgToolPartLangModule;
import com.kirisamey.tconguns.tools.data.TicgToolLangModule;
import com.kirisamey.tconguns.tools.tools.guns.data.TicgBoltTypeLangModule;

import java.util.List;
import java.util.function.Supplier;

class LangModulesHub {
    public static final List<Supplier<TicgLangModule>> GETTERS = List.of(
            TicgToolLangModule::new,
            TicgToolPartLangModule::new,
            TicgPatternsLangModule::new,
            TicgModifiersLangModule::new,
            TicgSoundsLangModule::new,
            TicgDamageTypeLangModule::new,
            TicgKeyMappingsLangModule::new,
            TicgBoltTypeLangModule::new,
            TicgBookExtendedLangModule::new,
            TicgMiscLanguageModule::new
    );
}
