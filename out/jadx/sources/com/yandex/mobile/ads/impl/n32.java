package com.yandex.mobile.ads.impl;

import android.text.TextUtils;
import java.net.URL;

/* JADX INFO: loaded from: classes2.dex */
public final class n32 {

    /* JADX INFO: renamed from: a */
    private final String f155787a;

    /* JADX INFO: renamed from: b */
    private final URL f155788b;

    /* JADX INFO: renamed from: c */
    private final String f155789c;

    private n32(String str, URL url, String str2) {
        this.f155787a = str;
        this.f155788b = url;
        this.f155789c = str2;
    }

    /* JADX INFO: renamed from: a */
    public static n32 m139018a(String str, URL url, String str2) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("VendorKey is null or empty");
        }
        if (TextUtils.isEmpty(str2)) {
            throw new IllegalArgumentException("VerificationParameters is null or empty");
        }
        return new n32(str, url, str2);
    }

    /* JADX INFO: renamed from: a */
    public static n32 m139019a(URL url) {
        return new n32(null, url, null);
    }

    /* JADX INFO: renamed from: a */
    public final URL m139020a() {
        return this.f155788b;
    }

    /* JADX INFO: renamed from: b */
    public final String m139021b() {
        return this.f155787a;
    }

    /* JADX INFO: renamed from: c */
    public final String m139022c() {
        return this.f155789c;
    }
}
