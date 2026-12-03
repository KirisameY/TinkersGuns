package com.kirisamey.tconguns.syncing.gun;

import com.kirisamey.tconguns.gui.GunAmmoMenu;
import com.kirisamey.tconguns.tools.TicgToolTags;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.player.Inventory;

public class TicgGunAmmoInventoryServerHandler {

    public static void openInventory(ServerPlayer player) {
        var item = player.getItemInHand(InteractionHand.MAIN_HAND);
        var slot = player.getInventory().selected;
        if (!item.is(TicgToolTags.GUN)) {
            item = player.getItemInHand(InteractionHand.OFF_HAND);
            slot = Inventory.SLOT_OFFHAND;
        }
        if (!item.is(TicgToolTags.GUN)) return;

        var name = item.getHoverName();
        GunAmmoMenu.open(player, name, slot);
    }

}
