package com.kirisamey.tconguns.tools.tools.guns.client;

import com.kirisamey.tconguns.TconGuns;
import com.kirisamey.tconguns.utils.KrMathUtils;
import net.minecraft.client.Minecraft;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.ViewportEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = TconGuns.MODID, value = Dist.CLIENT, bus = Mod.EventBusSubscriber.Bus.FORGE)
public class GunRecoilApplier {

    private static float pendingRecoilY = 0;
    private static float currentRecoilY = 0;
    private static float currentSpd = 0;

    private static float returnSpeed = 1;

    private static float lastY = Float.NaN;

    private static double lastPartialTime = 0;

    public static void addRecoil(float recoil, float returnSpd) {
        Minecraft mc = Minecraft.getInstance();
        var player = mc.player;
        if (player == null) return;

        pendingRecoilY -= recoil;
        returnSpeed = returnSpd / 2;
    }


    @SubscribeEvent
    public static void onComputeCameraAngles(ViewportEvent.ComputeCameraAngles event) {
        Minecraft mc = Minecraft.getInstance();
        var player = mc.player;
        if (player == null) return;

        var delta = (event.getPartialTick() + 1 - lastPartialTime) % 1f;
        lastPartialTime = event.getPartialTick();

        var acc = 1f;

        double deltaY = 0;
        {
            // 計算後座影響
            var targetSpd = pendingRecoilY * 15;
            if (currentSpd > targetSpd) currentSpd = (float) Math.max(targetSpd, currentSpd + targetSpd * delta * acc);
        }

        {
            // 計算回正影響
            var targetSpd = -currentRecoilY * 10 * returnSpeed;
            if (currentSpd < targetSpd)
                currentSpd = (float) Math.min(targetSpd, currentSpd + targetSpd * 0.5 * delta * acc);
        }

        {
            // 回正閾值
            if (currentSpd > 0) pendingRecoilY = 0;
        }

        {
            // 應用後座
            if (currentSpd < 0) {
                var applied = Math.max(currentSpd / 20 * delta, pendingRecoilY);
                deltaY += applied;
                pendingRecoilY -= (float) applied;
                currentRecoilY += (float) applied;
            }
        }

        {
            // 計算玩家輸入
            var currentY = player.getXRot();
            if (!Float.isNaN(lastY)) {
                var d = currentY - lastY;
                if (d > 0) {
                    currentRecoilY += Math.min(d, -currentRecoilY);
                }
            }
        }

        {
            // 應用回正
            if (currentSpd > 0) {
                double overflow = 0;
                if (currentRecoilY < 0) {
                    var d = currentSpd * delta / 20;
                    if (d > -currentRecoilY) {
                        overflow = d + currentRecoilY;
                        d = -currentRecoilY;
                    }
                    deltaY += d;
                    currentRecoilY += (float) d;
                } else {
                    overflow = currentSpd * delta / 20;
                }
                currentRecoilY = (float) Math.min(0, currentRecoilY + overflow);
            }
        }

        {
            // 應用回正剎車
            if (currentSpd > 0) {
                var dampStartFrom = 5d;
                var currentRecoilYAbs = Math.abs(currentRecoilY);
                if (currentRecoilYAbs < dampStartFrom) {
                    var x = currentRecoilYAbs / dampStartFrom;
                    var rate = 1 - Math.pow(x, 2);
                    currentSpd *= (float) (rate * delta);
                }
            }
        }

        var newXRot = player.getXRot() + deltaY;
        player.setXRot((float) newXRot);
        lastY = (float) newXRot;
    }
}
