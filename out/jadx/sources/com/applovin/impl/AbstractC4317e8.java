package com.applovin.impl;

import android.os.Build;
import java.util.HashSet;

/* JADX INFO: renamed from: com.applovin.impl.e8 */
/* JADX INFO: loaded from: classes10.dex */
public abstract class AbstractC4317e8 {

    /* JADX INFO: renamed from: a */
    public static final String f54122a = "ExoPlayerLib/2.15.1 (Linux; Android " + Build.VERSION.RELEASE + ") ExoPlayerLib/2.15.1";

    /* JADX INFO: renamed from: b */
    private static final HashSet f54123b = new HashSet();

    /* JADX INFO: renamed from: c */
    private static String f54124c = "goog.exo.core";

    /* JADX INFO: renamed from: a */
    public static synchronized String m47499a() {
        return f54124c;
    }

    /* JADX INFO: renamed from: a */
    public static synchronized void m47500a(String str) {
        if (f54123b.add(str)) {
            f54124c += ", " + str;
        }
    }
}
