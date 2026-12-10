package com.iab.omid.library.applovin;

import android.content.Context;

/* JADX INFO: loaded from: classes14.dex */
public final class Omid {
    private static C12626b INSTANCE = new C12626b();

    private Omid() {
    }

    public static void activate(Context context) {
        INSTANCE.m89221a(context.getApplicationContext());
    }

    public static String getVersion() {
        return INSTANCE.m89220a();
    }

    public static boolean isActive() {
        return INSTANCE.m89223b();
    }

    public static void updateLastActivity() {
        INSTANCE.m89224c();
    }
}
