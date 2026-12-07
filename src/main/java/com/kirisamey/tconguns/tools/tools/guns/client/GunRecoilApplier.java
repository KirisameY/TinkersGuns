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
    private static double currentSpdY = 0;
    private static double currentRecoilY = 0;
    private static double returnFrom = 0;
    private static double returnSpeed = 1;

    private static double lastY = Float.NaN;

    private static double lastPartialTime = 0;

    public static void addRecoil(float recoil, float returnSpd) {
        Minecraft mc = Minecraft.getInstance();
        var player = mc.player;
        if (player == null) return;

        var addSpd = (double) -recoil * 0.678913;
        if (currentSpdY < 0) {
            var m = currentSpdY / addSpd;
            addSpd /= (m + 1);
        } else if (currentSpdY > 0) {
            addSpd -= currentSpdY;
        }
        currentSpdY += addSpd;

        returnSpeed = returnSpd / 2;
    }


    @SubscribeEvent
    public static void onComputeCameraAngles(ViewportEvent.ComputeCameraAngles event) {
        Minecraft mc = Minecraft.getInstance();
        var player = mc.player;
        if (player == null) return;

        var delta = (event.getPartialTick() + 1 - lastPartialTime) % 1f;
        lastPartialTime = event.getPartialTick();

        var currentY = player.getXRot();
        {
            var d = currentY - lastY;
            if (d > 0) currentRecoilY = Math.min(0, currentRecoilY + d);
        }

        var deltaY = 0d;
        {
            if (currentSpdY < 0) {
                deltaY = Math.max(currentSpdY * delta, -90 - currentY);
                currentRecoilY += deltaY;
                var a = returnSpeed * 91.78 * delta / 20;
                if (a >= -currentSpdY) {
                    currentSpdY = 0;
                    returnFrom = currentRecoilY + deltaY;
                } else {
                    currentSpdY += a;
                }
            } else if (currentRecoilY < 0) {
                var y = currentRecoilY / returnFrom;
                //y = (1 - Math.pow(1 - y, y));
                // 映射到前面大段加速後面小段剎車
                if (y > 0.1378) {
                    y = y - 0.1378 * 1.1378;
                } else {
                    y = (y - 0.1378) / (0.1391 + 0.001391);
                }

                // y = sin(t)
                // dy/dt = cos(t)
                //       = sqrt(1-sin(t)^2)
                //       = sqrt(1-y^2)
                // dy = sqrt(1-y^2) * dt
                var dy = Math.sqrt(1 - y * y) * delta / 20;

                var m = returnFrom / 180 + 0.5;

                var d = dy
                        * (Math.PI / 2) * returnSpeed * (1.9178 + 1.1378) * (1 + m) // t 軸縮放
                        * -returnFrom;                                              // y 軸縮放
                deltaY = Math.min(d, -currentRecoilY);
                currentRecoilY += deltaY;
            }
        }

        var newY = currentY + deltaY;
        player.setXRot((float) newY);
        lastY = newY;
    }
}
