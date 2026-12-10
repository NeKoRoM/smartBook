package com.json.adqualitysdk.sdk;

/* JADX INFO: loaded from: classes13.dex */
public enum ISAdQualityDeviceIdType {
    NONE(0),
    GAID(1),
    IDFA(2);


    /* JADX INFO: renamed from: ｋ */
    private final int f96154;

    ISAdQualityDeviceIdType(int i3) {
        this.f96154 = i3;
    }

    public static ISAdQualityDeviceIdType fromInt(int i3) {
        if (i3 == 0) {
            return NONE;
        }
        if (i3 == 1) {
            return GAID;
        }
        if (i3 != 2) {
            return null;
        }
        return IDFA;
    }

    public final int getValue() {
        return this.f96154;
    }
}
