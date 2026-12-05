package com.kirisamey.tconguns.tools;

import com.kirisamey.tconguns.TconGuns;
import com.kirisamey.tconguns.datatype.LanguageEntry;
import com.kirisamey.tconguns.register.TicgPatternsBase;
import slimeknights.tconstruct.library.recipe.partbuilder.Pattern;

public class TicgToolPatterns extends TicgPatternsBase {
    public static final Pattern TINKER_GUN = pattern("tinker_gun", new LanguageEntry(
            "Tinker Gun", "工匠枪械"
    ), new LanguageEntry(
            """
                    Tinker Gun, the most powerful ranged weapons.
                    Tinker bullet is needed to be loaded as ammunition to shoot.""",
            """
                    工匠枪械是最为强力的远程武器。
                    需要装载工匠子弹来完成射击。"""
    ));

    public static final Pattern TINKER_BULLET = pattern("tinker_bullet", new LanguageEntry(
            "Tinker Bullet", "工匠子弹"
    ), new LanguageEntry(
            "Tinker Bullet, used as ammo for Tinker firearms.\n" +
                    "Using different types of components allows for the crafting of specialized ammunition at the Tinker Station.",
            "工匠子弹可用作工匠枪械的弹药。\n" +
                    "使用不同类型的部件可在工匠站上制造出特种弹药。"
    ));
}
