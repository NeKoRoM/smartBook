package com.iab.omid.library.bytedance2;

import android.content.Context;

/* JADX INFO: loaded from: classes5.dex */
public final class Omid {
    private static C12674b INSTANCE = new C12674b();

    private Omid() {
    }

    public static void activate(Context context) {
        INSTANCE.m89465a(context.getApplicationContext());
    }

    public static String getVersion() {
        return INSTANCE.m89464a();
    }

    public static boolean isActive() {
        return INSTANCE.m89467b();
    }

    public static void updateLastActivity() {
        INSTANCE.m89468c();
    }
}
