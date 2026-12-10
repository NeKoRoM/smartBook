package com.yandex.mobile.ads.impl;

import com.yandex.mobile.ads.instream.InstreamAdBreakType;

/* JADX INFO: loaded from: classes7.dex */
public enum nd1 {
    f155871c(InstreamAdBreakType.PREROLL),
    f155872d(InstreamAdBreakType.MIDROLL),
    f155873e(InstreamAdBreakType.POSTROLL),
    f155874f("standalone");


    /* JADX INFO: renamed from: b */
    private final String f155876b;

    nd1(String str) {
        this.f155876b = str;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.f155876b;
    }
}
