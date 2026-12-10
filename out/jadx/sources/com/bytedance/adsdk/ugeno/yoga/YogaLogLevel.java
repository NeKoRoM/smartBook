package com.bytedance.adsdk.ugeno.yoga;

/* JADX INFO: loaded from: classes10.dex */
@com.bytedance.adsdk.ugeno.yoga.YFl.YFl
public enum YogaLogLevel {
    ERROR(0),
    WARN(1),
    INFO(2),
    DEBUG(3),
    VERBOSE(4),
    FATAL(5);

    private final int DSW;

    YogaLogLevel(int i3) {
        this.DSW = i3;
    }

    @com.bytedance.adsdk.ugeno.yoga.YFl.YFl
    public static YogaLogLevel fromInt(int i3) {
        if (i3 == 0) {
            return ERROR;
        }
        if (i3 == 1) {
            return WARN;
        }
        if (i3 == 2) {
            return INFO;
        }
        if (i3 == 3) {
            return DEBUG;
        }
        if (i3 == 4) {
            return VERBOSE;
        }
        if (i3 == 5) {
            return FATAL;
        }
        throw new IllegalArgumentException("Unknown enum value: ".concat(String.valueOf(i3)));
    }
}
