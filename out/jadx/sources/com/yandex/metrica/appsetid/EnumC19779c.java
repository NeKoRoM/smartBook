package com.yandex.metrica.appsetid;

import com.mbridge.msdk.MBridgeConstans;

/* JADX INFO: renamed from: com.yandex.metrica.appsetid.c */
/* JADX INFO: loaded from: classes13.dex */
public enum EnumC19779c {
    UNKNOWN(""),
    APP(MBridgeConstans.DYNAMIC_VIEW_WX_APP),
    DEVELOPER("developer");


    /* JADX INFO: renamed from: b */
    private final String f144543b;

    EnumC19779c(String str) {
        this.f144543b = str;
    }

    /* JADX INFO: renamed from: a */
    public final String m129912a() {
        return this.f144543b;
    }
}
