package com.kirisamey.tconguns.misc;

import com.kirisamey.tconguns.register.TicgModuleBase;
import net.minecraft.world.item.Item;
import net.minecraftforge.registries.RegistryObject;

public class TicgMiscItems extends TicgModuleBase {

    public static final RegistryObject<Item> TEST_ITEM = ITEMS.register(
            "test_item", () -> new Item(UNSTACKABLE_PROPS)
    );

    public static final RegistryObject<Item> BLAST_BULLET_HEAD_CORE = ITEMS.register(
            "blast_bullet_head_core", () -> new Item(STACK_16_PROPS)
    );


    static {
        miscTabDisplayItems((itemDisplayParameters, tab) -> {
//            tab.accept(TEST_ITEM.get());
           tab.accept(BLAST_BULLET_HEAD_CORE.get());
        });
    }
}
