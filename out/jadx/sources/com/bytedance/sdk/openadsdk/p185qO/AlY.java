package com.bytedance.sdk.openadsdk.p185qO;

import com.json.C13977r8;

/* JADX INFO: loaded from: classes9.dex */
public enum AlY {
    TYPE_2G("2g"),
    TYPE_3G(C13977r8.f102825a),
    TYPE_4G("4g"),
    TYPE_5G("5g"),
    TYPE_WIFI(C13977r8.f102826b),
    TYPE_MOBILE("mobile"),
    TYPE_UNKNOWN("unknown");

    private String qsH;

    AlY(String str) {
        this.qsH = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.qsH;
    }
}
