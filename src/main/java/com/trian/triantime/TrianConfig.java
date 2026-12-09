package com.trian.triantime;

import net.minecraftforge.common.ForgeConfigSpec;

/** Common config: config/triantime-common.toml */
public final class TrianConfig {
    private static final ForgeConfigSpec.Builder BUILDER = new ForgeConfigSpec.Builder();

    public static final ForgeConfigSpec.BooleanValue ANNOUNCE_PHASES = BUILDER
            .comment("Broadcast a chat message to all players when the phase changes (Day -> Night -> Trian).")
            .define("announcePhaseChanges", true);

    public static final ForgeConfigSpec.IntValue CYCLE_LENGTH_TICKS = BUILDER
            .comment("How many ticks one full 36-hour Trian day lasts.",
                     "Vanilla's day/night cycle is 24000 ticks. If another mod changes your day length,",
                     "set this to that mod's full cycle length so Trian hours stay in step with the sky.")
            .defineInRange("cycleLengthTicks", 24000, 1200, 24_000_000);

    public static final ForgeConfigSpec.IntValue CYCLE_START_OFFSET_TICKS = BUILDER
            .comment("Shifts the Trian clock. The clock reads 8:00 (start of Day) when the overworld clock",
                     "tick (modulo cycleLengthTicks) equals this value.")
            .defineInRange("cycleStartOffsetTicks", 0, 0, 24_000_000);

    static final ForgeConfigSpec SPEC = BUILDER.build();

    private TrianConfig() {}
}
