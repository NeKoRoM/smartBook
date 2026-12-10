package com.iab.omid.library.unity3d;

import android.content.Context;

/* JADX INFO: loaded from: classes4.dex */
public final class Omid {
    private static C12859b INSTANCE = new C12859b();

    private Omid() {
    }

    public static void activate(Context context) {
        INSTANCE.m90397a(context.getApplicationContext());
    }

    public static String getVersion() {
        return INSTANCE.m90396a();
    }

    public static boolean isActive() {
        return INSTANCE.m90399b();
    }

    public static void updateLastActivity() {
        INSTANCE.m90400c();
    }
}
