package com.bytedance.adsdk.ugeno.yoga;

/* JADX INFO: renamed from: com.bytedance.adsdk.ugeno.yoga.EH */
/* JADX INFO: loaded from: classes3.dex */
public enum EnumC5900EH {
    STATIC(0, "static"),
    RELATIVE(1, "relative"),
    ABSOLUTE(2, "absolute");

    private final int AlY;

    /* JADX INFO: renamed from: wN */
    private final String f63790wN;

    EnumC5900EH(int i3, String str) {
        this.AlY = i3;
        this.f63790wN = str;
    }

    public static EnumC5900EH YFl(int i3) {
        if (i3 == 0) {
            return STATIC;
        }
        if (i3 == 1) {
            return RELATIVE;
        }
        if (i3 == 2) {
            return ABSOLUTE;
        }
        throw new IllegalArgumentException("Unknown enum value: ".concat(String.valueOf(i3)));
    }

    public static EnumC5900EH YFl(String str) {
        str.hashCode();
        switch (str) {
            case "static":
                return STATIC;
            case "relative":
                return RELATIVE;
            case "absolute":
                return ABSOLUTE;
            default:
                throw new IllegalArgumentException("Unknown enum value: ".concat(str));
        }
    }

    public int YFl() {
        return this.AlY;
    }
}
