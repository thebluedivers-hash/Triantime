package com.trian.triantime;

/** The three phases of the 36-hour day. */
public enum TrianPhase {
    DAY("Day", "Daytime! Wake up! The day sure is bright!"),
    NIGHT("Night", "Nighttime! It's getting dark. Time to go to sleep."),
    TRIAN("Trian", "Triantime! Some people are awake, some others aren't... "
            + "Not too bright, but not too dark, but mostly... green.");

    public final String displayName;
    public final String announcement;

    TrianPhase(String displayName, String announcement) {
        this.displayName = displayName;
        this.announcement = announcement;
    }

    /**
     * @param hour hour of the 36-hour day, 0 (inclusive) to 36 (exclusive)
     */
    public static TrianPhase fromHour(double hour) {
        if (hour >= 8.0 && hour < 20.0) return DAY;     //  8:00 - 19:59
        if (hour >= 20.0 && hour < 32.0) return NIGHT;  // 20:00 - 31:59
        return TRIAN;                                   // 32:00 - 35:59 and 0:00 - 7:59
    }
}
