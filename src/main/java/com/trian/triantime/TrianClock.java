package com.trian.triantime;

import net.minecraft.server.MinecraftServer;
import net.minecraft.world.clock.WorldClocks;

/** Converts the overworld clock into the 36-hour Trian day. */
public final class TrianClock {
    private TrianClock() {}

    /** Server side: hour of the 36-hour day, 0.0 (inclusive) to 36.0 (exclusive). */
    public static double currentHour(MinecraftServer server) {
        var clock = server.registryAccess().getOrThrow(WorldClocks.OVERWORLD);
        return hourFromTicks(server.clockManager().getInstance(clock).totalTicks());
    }

    /** Shared by server and client: overworld clock ticks -> hour of the 36-hour day. */
    public static double hourFromTicks(long totalTicks) {
        long cycle = TrianConfig.CYCLE_LENGTH_TICKS.get();
        long offset = TrianConfig.CYCLE_START_OFFSET_TICKS.get();

        long tickInCycle = Math.floorMod(totalTicks - offset, cycle);
        double hoursIntoCycle = tickInCycle * 36.0 / cycle;

        // The cycle starts at 8:00, the start of Day.
        return (8.0 + hoursIntoCycle) % 36.0;
    }

    /**
     * How strongly the green sky tint applies, 0.0 to 1.0.
     * It is 0 at every moment outside Trian (32:00-7:59). The tint fades in over the first
     * 15 minutes of Trian and out over the last 15 minutes, so it never leaks into Night or Day.
     */
    public static float trianTint(double hour) {
        if (TrianPhase.fromHour(hour) != TrianPhase.TRIAN) return 0.0F;

        double intoTrian = hour >= 32.0 ? hour - 32.0 : hour + 4.0; // 0.0 .. 12.0
        double fadeHours = 0.25;
        double strength = Math.min(intoTrian, 12.0 - intoTrian) / fadeHours;
        return (float) Math.max(0.0, Math.min(1.0, strength));
    }

    public static String format(double hour) {
        int h = (int) Math.floor(hour);
        int m = (int) Math.floor((hour - h) * 60.0);
        return String.format("%d:%02d", h, m);
    }
}
