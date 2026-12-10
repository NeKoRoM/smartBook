package com.iab.omid.library.ironsrc;

import android.content.Context;

/* JADX INFO: loaded from: classes13.dex */
public final class Omid {
    private static C12762b INSTANCE = new C12762b();

    private Omid() {
    }

    public static void activate(Context context) {
        INSTANCE.m89909a(context.getApplicationContext());
    }

    public static String getVersion() {
        return INSTANCE.m89908a();
    }

    public static boolean isActive() {
        return INSTANCE.m89911b();
    }

    public static void updateLastActivity() {
        INSTANCE.m89912c();
    }
}
