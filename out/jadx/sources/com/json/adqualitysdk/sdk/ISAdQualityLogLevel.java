package com.json.adqualitysdk.sdk;

/* JADX INFO: loaded from: classes.dex */
public enum ISAdQualityLogLevel {
    NONE(0),
    ERROR(1),
    WARNING(2),
    INFO(3),
    DEBUG(4),
    VERBOSE(5);


    /* JADX INFO: renamed from: ﻐ */
    private final int f96158;

    ISAdQualityLogLevel(int i3) {
        this.f96158 = i3;
    }

    public static ISAdQualityLogLevel fromInt(int i3) {
        if (i3 == 0) {
            return NONE;
        }
        if (i3 == 1) {
            return ERROR;
        }
        if (i3 == 2) {
            return WARNING;
        }
        if (i3 == 3) {
            return INFO;
        }
        if (i3 == 4) {
            return DEBUG;
        }
        if (i3 != 5) {
            return null;
        }
        return VERBOSE;
    }

    public final int getValue() {
        return this.f96158;
    }

    public final boolean shouldPrintLog(ISAdQualityLogLevel iSAdQualityLogLevel) {
        int i3 = this.f96158;
        return i3 != NONE.f96158 && i3 >= iSAdQualityLogLevel.f96158;
    }
}
