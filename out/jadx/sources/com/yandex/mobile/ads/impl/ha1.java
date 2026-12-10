package com.yandex.mobile.ads.impl;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes.dex */
public final class ha1 {

    /* JADX INFO: renamed from: a */
    private final String f153126a = "Yandex";

    /* JADX INFO: renamed from: b */
    private final String f153127b = "7.6.0";

    private ha1() {
    }

    /* JADX INFO: renamed from: a */
    public static ha1 m136934a() {
        if (TextUtils.isEmpty("Yandex")) {
            throw new IllegalArgumentException("Name is null or empty");
        }
        if (TextUtils.isEmpty("7.6.0")) {
            throw new IllegalArgumentException("Version is null or empty");
        }
        return new ha1();
    }

    /* JADX INFO: renamed from: b */
    public final String m136935b() {
        return this.f153126a;
    }

    /* JADX INFO: renamed from: c */
    public final String m136936c() {
        return this.f153127b;
    }
}
