package com.trian.triantime.client;

import com.trian.triantime.TrianClock;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.world.clock.WorldClocks;
import net.minecraft.world.level.Level;
import net.minecraftforge.client.event.ViewportEvent;

/** Client-only code. Only ever referenced when running on the physical client. */
public final class TrianClient {
    // Target green and how far the sky/fog is pulled toward it at full strength.
    private static final float GREEN_R = 0.20F;
    private static final float GREEN_G = 0.95F;
    private static final float GREEN_B = 0.30F;
    private static final float MAX_BLEND = 0.85F;

    private TrianClient() {}

    public static void init() {
        ViewportEvent.ComputeFogColor.BUS.addListener(TrianClient::onFogColor);
    }

    private static void onFogColor(ViewportEvent.ComputeFogColor event) {
        ClientLevel level = Minecraft.getInstance().level;
        if (level == null || level.dimension() != Level.OVERWORLD) return;

        var clock = level.registryAccess().getOrThrow(WorldClocks.OVERWORLD);
        double hour = TrianClock.hourFromTicks(level.clockManager().getTotalTicks(clock));

        // 0 outside Trian, so Day and Night keep their normal colors.
        float blend = TrianClock.trianTint(hour) * MAX_BLEND;
        if (blend <= 0.0F) return;

        event.setRed(event.getRed() + (GREEN_R - event.getRed()) * blend);
        event.setGreen(event.getGreen() + (GREEN_G - event.getGreen()) * blend);
        event.setBlue(event.getBlue() + (GREEN_B - event.getBlue()) * blend);
    }
}
