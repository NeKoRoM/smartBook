package com.bytedance.adsdk.ugeno.yoga;

/* JADX INFO: renamed from: com.bytedance.adsdk.ugeno.yoga.vc */
/* JADX INFO: loaded from: classes10.dex */
public enum EnumC5908vc {
    COLUMN(0, "column"),
    COLUMN_REVERSE(1, "column_reverse"),
    ROW(2, "row"),
    ROW_REVERSE(3, "row_reverse");


    /* JADX INFO: renamed from: vc */
    private final String f63840vc;

    /* JADX INFO: renamed from: wN */
    private final int f63841wN;

    EnumC5908vc(int i3, String str) {
        this.f63841wN = i3;
        this.f63840vc = str;
    }

    public static EnumC5908vc YFl(int i3) {
        if (i3 == 0) {
            return COLUMN;
        }
        if (i3 == 1) {
            return COLUMN_REVERSE;
        }
        if (i3 == 2) {
            return ROW;
        }
        if (i3 == 3) {
            return ROW_REVERSE;
        }
        throw new IllegalArgumentException("Unknown enum value: ".concat(String.valueOf(i3)));
    }

    public static EnumC5908vc YFl(String str) {
        str.hashCode();
        switch (str) {
            case "column_reverse":
                return COLUMN_REVERSE;
            case "column":
                return COLUMN;
            case "row_reverse":
                return ROW_REVERSE;
            case "row":
                return ROW;
            default:
                throw new IllegalArgumentException("Unknown enum value: ".concat(str));
        }
    }

    public int YFl() {
        return this.f63841wN;
    }
}
