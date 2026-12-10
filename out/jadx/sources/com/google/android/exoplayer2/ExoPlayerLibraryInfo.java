package com.google.android.exoplayer2;

import java.util.HashSet;

/* JADX INFO: loaded from: classes6.dex */
@Deprecated
public final class ExoPlayerLibraryInfo {

    /* JADX INFO: renamed from: a */
    private static final HashSet f73539a = new HashSet();

    /* JADX INFO: renamed from: b */
    private static String f73540b = "goog.exo.core";

    /* JADX INFO: renamed from: a */
    public static synchronized void m67563a(String str) {
        if (f73539a.add(str)) {
            f73540b += ", " + str;
        }
    }
}
