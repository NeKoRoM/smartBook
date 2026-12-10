package com.bytedance.adsdk.ugeno.yoga;

/* JADX INFO: loaded from: classes2.dex */
public enum rkt {
    NO_WRAP(0, "nowrap"),
    WRAP(1, "wrap"),
    WRAP_REVERSE(2, "wrap_reverse");

    private final int AlY;

    /* JADX INFO: renamed from: wN */
    private final String f63837wN;

    rkt(int i3, String str) {
        this.AlY = i3;
        this.f63837wN = str;
    }

    public static rkt YFl(int i3) {
        if (i3 == 0) {
            return NO_WRAP;
        }
        if (i3 == 1) {
            return WRAP;
        }
        if (i3 == 2) {
            return WRAP_REVERSE;
        }
        throw new IllegalArgumentException("Unknown enum value: ".concat(String.valueOf(i3)));
    }

    public static rkt YFl(String str) {
        str.hashCode();
        switch (str) {
            case "nowrap":
                return NO_WRAP;
            case "wrap":
                return WRAP;
            case "wrap_reverse":
                return WRAP_REVERSE;
            default:
                throw new IllegalArgumentException("Unknown enum value: ".concat(str));
        }
    }

    public int YFl() {
        return this.AlY;
    }
}
