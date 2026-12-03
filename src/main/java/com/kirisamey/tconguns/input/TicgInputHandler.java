package com.kirisamey.tconguns.input;

import com.kirisamey.tconguns.TconGuns;
import com.kirisamey.tconguns.syncing.gun.TicgGunAmmoInventoryServerHandler;
import com.kirisamey.tconguns.syncing.gun.TicgGunPackets2S;
import com.kirisamey.tconguns.syncing.gun.TicgGunSyncing;
import net.minecraft.client.Minecraft;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.InputEvent;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.network.PacketDistributor;
import org.lwjgl.glfw.GLFW;


@Mod.EventBusSubscriber(modid = TconGuns.MODID, value = Dist.CLIENT, bus = Mod.EventBusSubscriber.Bus.FORGE)
public class TicgInputHandler {

    private static long lastPressReload;
    private static boolean consumed = false;

    @SubscribeEvent
    public static void onKeyInput(InputEvent.Key event) {
        if (event.getKey() == TicgKeyMappings.RELOAD.getKey().getValue()) {
            if (event.getAction() == GLFW.GLFW_PRESS) {
                TicgGunSyncing.CHANNEL2S.send(PacketDistributor.SERVER.noArg(), TicgGunPackets2S.ReloadPressed.INSTANCE);
                lastPressReload = System.currentTimeMillis();
            } else if (event.getAction() == GLFW.GLFW_RELEASE) {
                consumed = false;
            }
        }
    }

    @SubscribeEvent
    public static void OnClientTick(TickEvent.ClientTickEvent event) {
        var mc = Minecraft.getInstance();
        if (mc.player == null) return;

        if (TicgKeyMappings.RELOAD.isDown() && !consumed) {
            long heldDuration = System.currentTimeMillis() - lastPressReload;
            if (heldDuration >= 200) {
                consumed = true;
                TicgGunSyncing.CHANNEL2S.send(PacketDistributor.SERVER.noArg(), TicgGunPackets2S.AmmoInventoryCalled.INSTANCE);
            }
        }
    }

}
