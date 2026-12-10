package com.bytedance.adsdk.ugeno.yoga;

/* JADX INFO: renamed from: com.bytedance.adsdk.ugeno.yoga.nc */
/* JADX INFO: loaded from: classes10.dex */
public enum EnumC5905nc {
    UNDEFINED(0),
    EXACTLY(1),
    AT_MOST(2);

    private final int AlY;

    EnumC5905nc(int i3) {
        this.AlY = i3;
    }

    public static EnumC5905nc YFl(int i3) {
        if (i3 == 0) {
            return UNDEFINED;
        }
        if (i3 == 1) {
            return EXACTLY;
        }
        if (i3 == 2) {
            return AT_MOST;
        }
        throw new IllegalArgumentException("Unknown enum value: ".concat(String.valueOf(i3)));
    }
}
