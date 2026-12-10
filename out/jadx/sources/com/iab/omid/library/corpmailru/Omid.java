package com.iab.omid.library.corpmailru;

import android.content.Context;

/* JADX INFO: loaded from: classes6.dex */
public final class Omid {
    private static C12725b INSTANCE = new C12725b();

    private Omid() {
    }

    public static void activate(Context context) {
        INSTANCE.m89707a(context.getApplicationContext());
    }

    public static String getVersion() {
        return INSTANCE.m89706a();
    }

    public static boolean isActive() {
        return INSTANCE.m89709b();
    }
}
