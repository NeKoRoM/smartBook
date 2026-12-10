package com.yandex.mobile.ads.impl;

import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public final class b30 {

    /* JADX INFO: renamed from: a */
    private static final HashSet<String> f150189a = new HashSet<>();

    /* JADX INFO: renamed from: b */
    private static String f150190b = "goog.exo.core";

    /* JADX INFO: renamed from: a */
    public static synchronized String m134177a() {
        return f150190b;
    }

    /* JADX INFO: renamed from: a */
    public static synchronized void m134178a(String str) {
        if (f150189a.add(str)) {
            f150190b += ", " + str;
        }
    }
}
