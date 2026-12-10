package com.iab.omid.library.mmadbridge;

import android.content.Context;

/* JADX INFO: loaded from: classes3.dex */
public final class Omid {
    private static C12810b INSTANCE = new C12810b();

    private Omid() {
    }

    public static void activate(Context context) {
        INSTANCE.m90141a(context.getApplicationContext());
    }

    public static String getVersion() {
        return INSTANCE.m90140a();
    }

    public static boolean isActive() {
        return INSTANCE.m90143b();
    }

    public static void updateLastActivity() {
        INSTANCE.m90144c();
    }
}
